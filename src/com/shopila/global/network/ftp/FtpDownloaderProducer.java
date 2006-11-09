package com.shopila.global.network.ftp;

import java.io.IOException;

public class FtpDownloaderProducer implements Runnable {
	
	private FtpTaskStatusDispatcher ftpStatus;
	
	public FtpDownloaderProducer(FtpTaskStatusDispatcher fts){
		this.ftpStatus = fts;
	}

	public void run() {
		
		MyFTPClient ftp;
		try {
			ftp = new MyFTPClient("ftp.productsubmit.adcentral.yahoo.com","shopilacom","shopila507");
			ftp.download("1041304","base.txt","C:\\x.txt");								
			this.ftpStatus.downloaded("File Downloaded as C:\\x.txt");

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
