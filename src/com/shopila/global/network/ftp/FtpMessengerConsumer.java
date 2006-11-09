package com.shopila.global.network.ftp;

public class FtpMessengerConsumer implements Runnable {

	private FtpTaskStatusDispatcher fts;
	
	public FtpMessengerConsumer(FtpTaskStatusDispatcher fts){
		this.fts = fts;
	}

	public void run() {
		
		try {
			System.out.println("Waiting to receive message");
			String message = this.fts.getStatusMessageOnceTaskFinished();
			System.out.println("The message was..."+message);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
}
