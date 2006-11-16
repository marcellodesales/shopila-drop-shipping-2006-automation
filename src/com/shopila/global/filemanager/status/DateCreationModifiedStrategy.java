package com.shopila.global.filemanager.status;

import java.io.DataInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.StringTokenizer;

public class DateCreationModifiedStrategy implements FileModificationStrategyIF {

	public boolean hasModified(String fileName, Date dayToCompare) {
		try	{ 
			//File with spaces might give errors
			Process ls_proc = Runtime.getRuntime().exec("cmd.exe /c dir " + fileName + " /tc");
			DataInputStream in = new DataInputStream(ls_proc.getInputStream());
			for (int i = 0; i < 5; i++ ){
				in.readLine(); 
			}
			String stuff = in.readLine();
			in.close();
			StringTokenizer st = new StringTokenizer(stuff);
			String dateC = st.nextToken();
			String todayDate = new SimpleDateFormat("MM/dd/yyyy").format(dayToCompare);				
			return dateC.equals(todayDate);
			
		} catch (IOException e1) {
			e1.printStackTrace();
			return false;
		}
	}

}
