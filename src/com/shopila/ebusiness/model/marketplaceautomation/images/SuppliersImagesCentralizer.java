package com.shopila.ebusiness.model.marketplaceautomation.images;

import com.shopila.ebusiness.model.marketplaceautomation.images.SuppliersImagesManager.SupplierImageEnum;
import com.shopila.global.filemanager.FileManagerController;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.sql.SQLException;
import java.util.Map;
import java.util.StringTokenizer;

public class SuppliersImagesCentralizer {

	private static int alreadyMovedCount = 0;
	private static int movedImagesCount = 0;

	/**
	 * Singleton instance...
	 */
	private static SuppliersImagesCentralizer singleton;

	/**
	 * Private constructor for a singleton Design Pattern.
	 */
	private SuppliersImagesCentralizer() {
	}

	/**
	 * @return SuppliersImagesCentralizer Returns an instance of this singleton.
	 */
	public synchronized static SuppliersImagesCentralizer getInstance() {
		if (singleton == null) {
			singleton = new SuppliersImagesCentralizer();
		}
		return singleton;
	}
	
	protected static FilenameFilter getDefaultImageFilter(final String fileType){
		return new FilenameFilter() {
	        public boolean accept(File dir, String name) {
	            return !name.startsWith("."+fileType) && !name.endsWith(".db")
	            	 && (name.endsWith(fileType.toUpperCase()) || name.endsWith(fileType.toLowerCase()));
	        }
		};
	}
	
	public void centralizeManufacturerImages(String pathManufacturer, String manufacturerOnCenter) throws ClassNotFoundException, SQLException, IOException {
		
		FilenameFilter filter = new FilenameFilter(){
	        public boolean accept(File dir, String name) {
	            return !name.startsWith(".") && !name.endsWith(".db")
	            	 && (name.endsWith(".jpg") || name.endsWith(".JPG") || name.endsWith(".gif") || name.endsWith(".GIF"));
	        }		
		};
		
		Map<String,File> listFiles = SuppliersImagesManager.fileManager.getFileListFromDirectory(pathManufacturer,filter); 
		
		System.out.println("Starting renaming DBL images...");
		
		for (File file : listFiles.values()) {
			if (SuppliersImagesManager.fileManager.copyFile(file,new File(SuppliersImagesManager.IMAGES_CENTER_DIR_MANUFACTURERS+manufacturerOnCenter+"\\"+file.getName().toLowerCase().replace("-","").replace("_","").replace(" ","").replace("Logo","").replace("logo","").replace("LOGO",""))))
				System.out.println(file.getName()+": Moved Successfully!");
			else System.out.println("Error: "+file.getName()+" not moved...");					
		}		
	}
	
     /**
     * Removes spaces, dashes (-)... and put the correct case.
     * @param imageName
     * @return
     */
    private static String fixImageName(String imageName){
    	return imageName.toUpperCase().replace("-","").replace(" ","").replace("+","");
    }
    
	/**
	 * @param prefixManufac
	 * @param imageList
	 */
	private void processImages(String prefixManufac, String destPath, File[] imageList){
		
		if (imageList == null || imageList.length == 0 || prefixManufac == null){
			//It was a directory processed... go to the next... or the fist time...						
		} else {				
			
			System.out.println();
			System.out.println("===============================================");
			System.out.println("Copying images to the central directory "+destPath);
			System.out.println("...");
			System.out.println(imageList.length+" Images found on the given Path");
			
			String newImageName = "";
			for (File file : imageList) {
				System.out.println();
				newImageName = fixImageName(file.getName()).replace("_","").replace(".","").replace("left","").replace("right","").replace("front","").replace("angle","");
				newImageName = newImageName.substring(0,newImageName.length()-3) + ".jpg";
				newImageName = newImageName.toLowerCase();
				File fileOnCentral = new File(destPath,newImageName);
				if (fileOnCentral.exists()){ 
					System.out.println("File "+newImageName+" already exists on the central!");
					alreadyMovedCount++;
				} else {
					System.out.println("Moving file "+file.getName()+" to "+destPath+newImageName);					
					try {
						if (FileManagerController.getInstance().copyFile(file,new File(destPath+"\\"+newImageName))){
							System.out.println(file.getName()+": Moved Successfully!\nTo: "+newImageName);
							movedImagesCount++;
						} else System.out.println("Error: "+file.getName()+" image could not be moved...");
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					
				}
			}
			System.out.println();
			System.out.println("=============  END OF PROCESS   ==================");
			System.out.println("Images Moved: "+movedImagesCount);
			System.out.println("Images Already on Central: "+alreadyMovedCount);
		}
	}    

    private static void processPetraImages(File file, String prefixManufacturer) throws SQLException, ClassNotFoundException {
    	
        if (file.isDirectory()) {
        	
    		FilenameFilter filter = null;
        	
        	if (file.getName().indexOf("-") != -1){
        		StringTokenizer st = new StringTokenizer(file.getName(),"-");
        		prefixManufacturer = st.nextToken();
        		filter = getDefaultImageFilter(".jpg");
        	} else  {
        		prefixManufacturer = "";        		
        		filter = new FilenameFilter() {
        	        public boolean accept(File dir, String name) {
        	            return !name.startsWith(".") && !name.endsWith(".db");
        	        }
        	    };            	
        	}        	
            String[] children = file.list(filter);
            for (int i=0; i<children.length; i++) {
            	processPetraImages(new File(file, children[i]), prefixManufacturer);
            }
            
        } else {      	
        	
        	String newImageNameSKU = fixImageName(file.getName());        	        	        	
        	String directoryToCreate = SuppliersImagesManager.IMAGES_CENTER_DIR_SUPPLIERS+"petra\\";        	
        	File fileSelectedAlready = new File(directoryToCreate+newImageNameSKU);
        	
        	//must look for the sku+upc.jpg image
			if (fileSelectedAlready.exists()){
				System.out.println("Image SKU = "+newImageNameSKU+" already exists on images center as "+newImageNameSKU);
				alreadyMovedCount++;
			} else {	
				
				System.out.println("From: "+file);
				System.out.println("To: "+newImageNameSKU);
	        	System.out.println();
	        	System.out.println("==================================================== ");
	        	System.out.println("Copying file "+file.getName()+" to "+directoryToCreate+newImageNameSKU);
	        	//Copying on temp because it was not working for some images to the center...
	        	try {
					if (FileManagerController.getInstance().copyFile(file,new File(directoryToCreate+"\\"+newImageNameSKU))){
						System.out.println(file.getName()+": Moved Successfully! \n\r To: "+newImageNameSKU);
						movedImagesCount++;
					} else System.out.println("Error while moving file "+file.getName());
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
        	
        }
		System.out.println();
		System.out.println("Moved Images so far: "+movedImagesCount);
		System.out.println("Found on Image Central so far: "+alreadyMovedCount);
    }
    
    private static void processTballImages(File file) throws SQLException, ClassNotFoundException {
    	
        if (file.isDirectory()) {
        	
    		FilenameFilter filter = null;
        	
       		filter = new FilenameFilter() {
       	        public boolean accept(File dir, String name) {
       	            return !name.startsWith(".") && !name.endsWith(".db");
       	        }
       	    };            	
        	
            String[] children = file.list(filter);
            for (int i=0; i<children.length; i++) {
            	processTballImages(new File(file, children[i]));
            }
            
        } else {      	
        	
        	String newImageNameSKU = fixImageName(file.getName());        	        	        	        	
        	File fileSelectedAlready = new File(SupplierImageEnum.TBALL.getImageFullPathFrom(file.getName()));
        	
        	//must look for the sku+upc.jpg image
			if (fileSelectedAlready.exists()){
				System.out.println("Image SKU = "+newImageNameSKU+" already exists on images center as "+newImageNameSKU);
				alreadyMovedCount++;
			} else {	
				
				System.out.println("From: "+file);
				System.out.println("To: "+newImageNameSKU);
	        	System.out.println();
	        	System.out.println("==================================================== ");
	        	System.out.println("Copying file "+file.getName()+" to "+SupplierImageEnum.TBALL.getImageFullPathFrom(newImageNameSKU));
	        	//Copying on temp because it was not working for some images to the center...
	        	try {
					if (FileManagerController.getInstance().copyFile(file,new File(SupplierImageEnum.TBALL.getImageFullPathFrom(newImageNameSKU)))){
						System.out.println(file.getName()+": Moved Successfully! \n\r To: "+newImageNameSKU);
						movedImagesCount++;
					} else System.out.println("Error while moving file "+file.getName());
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
        	
        }
		System.out.println();
		System.out.println("Moved Images so far: "+movedImagesCount);
		System.out.println("Found on Image Central so far: "+alreadyMovedCount);
    }    
	
    private void processDBLImages(){
		final String extension = ".jpg";
		String dirImagesDBL = SuppliersImagesManager.IMAGES_CENTER_DIR_SUPPLIERS + "dbl\\";
		this.processImages("",dirImagesDBL,FileManagerController.getInstance().getFileList(new File(SuppliersImagesManager.IMAGES_DIR),getDefaultImageFilter(extension)));		
	}
	
	private void processDandHImages(){
		final String extension = ".jpg";
		String dirImagesDandH = SuppliersImagesManager.IMAGES_CENTER_DIR_SUPPLIERS + "dandh\\";
		this.processImages("",dirImagesDandH,FileManagerController.getInstance().getFileList(new File("K:\\suppliers data\\D&H\\images\\"),getDefaultImageFilter(extension)));		
	}
	
	private void processPetraImages(){
		try {
			processPetraImages(new File("K:\\suppliers data\\petra\\2006-10\\CD2\\300 jpgs\\"),null);
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}
	
	private void processTballImages(){
		try {
			processTballImages(new File("K:\\suppliers data\\tball"));
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void centralizeAllImagesFromSuppliers(){
		//this.processDBLImages();
		//this.processDandHImages();
		this.processPetraImages();
		//this.processTballImages();
	}
}
