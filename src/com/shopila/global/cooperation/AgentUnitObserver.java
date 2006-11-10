/*
 * Created on 22/04/2004 03:08:27
 * Motorola Brazil Design Center
 * Software Test Program
 * CIn / UFPE / Brazil
 * 
 * Copyright © 2004 by Motorola Inc.
 * This document and the information contained in it is 
 * CONFIDENTIAL INFORMATION of Motorola, and shall not be
 * used, or published, or disclosed, or disseminated outside
 * of Motorola in whole or in part without Motorola’s consent.
 * 
 * This document contains trade secrets of Motorola. Reverse 
 * engineering of any or all of the information in this 
 * document is prohibited. The copyright notice does not imply
 * publication of this document.
 * */
 
package com.shopila.global.cooperation;

import java.util.List;
import java.util.Vector;

/**
 * @author  Marcello Alves de Sales Junior <BR>  email: masj2@cin.ufpe.br <BR>  22/04/2004
 */
public abstract class AgentUnitObserver extends Thread implements CooperableWorker {

	public AgentResourceIF value;
	private String server;
	private int timeToRunResource;
	private ResourceManagerListener rm;
	private boolean finishedProcess;
	
	public AgentUnitObserver(String server, int resource, ResourceManagerListener rm){
		this.server = server;
		this.timeToRunResource = resource;
		this.rm = rm;
		this.setDaemon(true);
		this.start();
	}
	
	protected abstract void doTask();
	
	public void addListener(ResourceManagerListener rm){
		this.rm = rm;
	}
	
	public void callListeners(){
		this.rm.gatherResourceFromAgent(this);
	}
	
	public String getServerName(){
		return this.server;
	}
	
	public void run(){
		System.out.println("I'm going to run...");
		try {			
			Thread.yield();
			Thread.sleep(this.timeToRunResource);
			this.doTask();
			List<Double> value = new Vector<Double>();
			value.add(new Double("3.0"));
			this.value = new AgentResource(value);
			System.out.println("Ok... checked from the server..."+this.server);
			this.finishedProcess = true;
			this.callListeners();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public AgentResourceIF getResource() {
		// TODO Auto-generated method stub
		return this.value;
	}

	public boolean finishedProcess() {
		// TODO Auto-generated method stub
		return this.finishedProcess;
	}
}
