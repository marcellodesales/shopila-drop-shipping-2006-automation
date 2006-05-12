package com.shopila.global;

public class MyTimer {

	private long startTime;
	
	public MyTimer(){
		this.startTime = System.currentTimeMillis();
	}
	
	public long getElapsedTime(){
		return System.currentTimeMillis() - this.startTime;
	}
}
