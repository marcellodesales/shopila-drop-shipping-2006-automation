package com.shopila.global.network.ftp;

public class FtpTaskStatusDispatcher {
	
	private boolean ftpTaskNotFinished = true;
	private String message;
 
	public synchronized String getStatusMessageOnceTaskFinished() throws InterruptedException{
		while (this.ftpTaskNotFinished){
			this.wait();
		}
		this.ftpTaskNotFinished = true;
		this.notifyAll();
		return this.message;
	}
	
	public synchronized void downloaded(String message) throws InterruptedException{
		while(!this.ftpTaskNotFinished){
			this.wait();
		}
		this.ftpTaskNotFinished = false;
		this.message = message;
		this.notifyAll();
	}
	
	public static void main(String[] args) {
		FtpTaskStatusDispatcher status = new FtpTaskStatusDispatcher();
		new Thread(new FtpDownloaderProducer(status)).start();
		new Thread(new FtpMessengerConsumer(status)).start();		
	}
}
