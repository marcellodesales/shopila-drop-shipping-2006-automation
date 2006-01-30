package com.shopila.global;

public class StatusOutput implements Runnable{

	private Thread statusThread;
	private String name;
	private boolean running;

	public StatusOutput(String className){
		this.name = className;
	}
	
	public void start() {
	    if (statusThread == null) {
	    	statusThread = new Thread(this, "Instantiating a Status thread on "+this.name);
	    	statusThread.start();
	    }
	}  
	
	public void stopStatus(){
		this.running = false;
	}
	
	public void run() {
		this.running = true;
		Thread myThread = Thread.currentThread();
		while(this.statusThread == myThread){
			try {
				Thread.yield();
	            Thread.sleep(3000);
	            System.out.println(this.running+" Running the thread monitoring for the class "+this.name);
	            Thread.sleep(1000);
	            System.out.println("Monitoring "+this.name);
	            Thread.sleep(1000);
	            System.out.println("Monitoring "+this.name);
	            Thread.sleep(1000);
	            System.out.println("Monitoring "+this.name);
	        } catch (InterruptedException e) {
	            //The VM doesn't want us to sleep anymore,
	            //so get back to work.
	        }		
		}
	}
	
	/**
	 * @param args
	 */
	/**
	 * @param args
	 */
	public static void main(String[] args) {

		StatusOutput c = new StatusOutput("New York");
		c.start();
		StatusOutput a = new StatusOutput("Marcello");
		a.start();
		StatusOutput b = new StatusOutput("Junior");
		b.start();
		
		b.stopStatus();
		c.stopStatus();
		a.stopStatus();
		c.stopStatus();
	}
}
