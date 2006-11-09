package com.shopila.global.network.ftp;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

import sun.net.TelnetInputStream;
import sun.net.TelnetOutputStream;
import sun.net.ftp.FtpClient;

public class MyFTPClient {

	private FtpClient ftpClient;

	public MyFTPClient(String address, String userName, String password) throws IOException{
		this.ftpClient = new FtpClient(address);
		this.ftpClient.login(userName,password);
	}
	
	public String getWelcomeMessage(){
		return this.ftpClient.welcomeMsg;
	}
	
	public void setBinaryMode() throws IOException{
		this.ftpClient.binary();
	}
	
	public void setAsciiMode() throws IOException{
		this.ftpClient.ascii();
	}
	
	/**
	 * @param dir
	 * @param fileName
	 * @throws IOException
	 */
	public void upload(File localFile, boolean isBinary, String remoteDir, String remoteFileName) throws IOException{
		if (remoteDir != null && !remoteDir.equals(""))
			this.ftpClient.cd(remoteDir);
		TelnetOutputStream tos = ftpClient.put(remoteFileName);
		if (isBinary){
			this.setBinaryMode();
			tos.binaryMode = true;
		} else {
			this.setAsciiMode();
			tos.binaryMode = false;
		}
		byte[] bytes = getBytesFromFile(localFile.getAbsoluteFile());
		tos.write(bytes);
		tos.close();
	}
	
	public void download(String remoteDir, String remoteFile, String saveAsLocalFile) throws IOException{
		
		if (remoteDir != null && !remoteDir.equals(""))
			this.ftpClient.cd(remoteDir);		
		TelnetInputStream tis = ftpClient.get(remoteFile);
		tis.binaryMode = false;					
		int quantityBytesRead = 0;
		byte[] bytesIn = new byte[16384];										
		FileOutputStream fop = new FileOutputStream(saveAsLocalFile);
		while ((quantityBytesRead = tis.read(bytesIn)) >= 0) {
			fop.write(bytesIn, 0, quantityBytesRead);
		}
		fop.close();				
		tis.close();
		synchronized (this) {			
			this.notifyAll();
		}
	}
	
	public void closeConnection() throws IOException{
		this.ftpClient.closeServer();
	}
	
	private static byte[] getBytesFromFile(File file) throws IOException {
        InputStream is = new FileInputStream(file);
    
        // Get the size of the file
        long length = file.length();
    
        // You cannot create an array using a long type.
        // It needs to be an int type.
        // Before converting to an int type, check
        // to ensure that file is not larger than Integer.MAX_VALUE.
        if (length > Integer.MAX_VALUE) {
            // File is too large
        }
    
        // Create the byte array to hold the data
        byte[] bytes = new byte[(int)length];
    
        // Read in the bytes
        int offset = 0;
        int numRead = 0;
        while (offset < bytes.length
               && (numRead=is.read(bytes, offset, bytes.length-offset)) >= 0) {
            offset += numRead;
        }
    
        // Ensure all the bytes have been read in
        if (offset < bytes.length) {
            throw new IOException("Could not completely read file "+file.getName());
        }
    
        // Close the input stream and return bytes
        is.close();
        return bytes;
    }
	
	public static void main(String[] args) throws IOException {

		MyFTPClient ftp = new MyFTPClient("ftp.productsubmit.adcentral.yahoo.com","shopilacom","shopila507");
		synchronized (ftp) {
			ftp.download("1041304","base.txt","C:\\x.txt");
			try {
				ftp.wait();
				System.out.println("Finished");
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		ftp.closeConnection();
		System.out.println("Download finished");

		
		Thread ftpconnection = new Thread("ftpUpload"){
			
			public void run(){
				FtpClient ftpClient;
				try {
//					ftpClient = new FtpClient("ftp.productsubmit.adcentral.yahoo.com");
//					ftpClient.login("shopilacom","shopila507");
//					System.out.println(ftpClient.welcomeMsg);				
//					ftpClient.cd("1041304");
//					ftpClient.ascii();

					ftpClient = new FtpClient("uploads.google.com");
					ftpClient.login("shopila","sh0pn0w");
					System.out.println(ftpClient.welcomeMsg);				
					ftpClient.binary();
					
					//Uploading a file
					TelnetOutputStream tos = ftpClient.put("shopila_google_base.zip");
					tos.binaryMode = true;
					//byte[] bytes = getBytesFromFile(new File("P:\\uploaded-files\\2006\\2006-11\\yahoo\\02\\data.txt"));
					byte[] bytes = getBytesFromFile(new File("P:\\uploaded-files\\2006\\2006-11\\googlebase\\02\\shopila_google_base.zip"));
					tos.write(bytes);
					tos.close();
					
					//Downloading a file
//					TelnetInputStream tis = ftpClient.get("base.txt");
//					tis.binaryMode = false;					
//					int quantityBytesRead = 0;
//					byte[] bytesIn = new byte[16384];										
//					FileOutputStream fop = new FileOutputStream("C:\\c.txt");
//					while ((quantityBytesRead = tis.read(bytesIn)) >= 0) {
//						fop.write(bytesIn, 0, quantityBytesRead);
//					}
//					fop.close();				
//					tis.close();
					
					ftpClient.closeServer();									
				} catch (IOException e) {
					e.printStackTrace();
				}
			}			
		};
//		ftpconnection.start();
		
//		System.out.println("File being sent to Yahoo...");
//		int counter = 0;
//		while(ftpconnection.isAlive()){			
//			Thread.sleep(1000);
//			if (++counter <= 5)
//				System.out.print(".");
//			else {
//				counter = 0;
//				System.out.println("File still being sent to Yahoo...");
//			}
//		}
//		System.out.println("File Transfer finished");
		
		
		
		//Download
		//MyFTPClient ftp = new MyFTPClient("ftp.productsubmit.adcentral.yahoo.com","shopilacom","shopila507");
		//ftp.download("1041304","base.txt","C:\\x.txt");
		
		//MyFTPClient ftp = new MyFTPClient("ftp.productsubmit.adcentral.yahoo.com","shopilacom","shopila507");
		//ftp.upload("")
	}
}