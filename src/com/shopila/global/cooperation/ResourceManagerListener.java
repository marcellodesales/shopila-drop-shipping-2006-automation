/*
 * Created on 22/04/2004 10:51:13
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

import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Vector;

/**
 * @author Marcello Alves de Sales Junior <BR>
 * email: masj2@cin.ufpe.br <BR>
 * 22/04/2004 
 */
public class ResourceManagerListener {

	/**
	 * @uml.property  name="resourcesGathered"
	 * @uml.associationEnd  qualifier="key:java.lang.Object com.shopila.global.coorperation.AgentResourceIF"
	 */
	private Map<CooperableWorker,AgentResourceIF> resourcesGathered;
	
	private List<CooperableWorker> agentsList;
	
	public ResourceManagerListener(){
		this.agentsList = new Vector<CooperableWorker>();
		this.resourcesGathered = new Hashtable<CooperableWorker,AgentResourceIF>();
	}
	
	public void registerAgent(CooperableWorker agentResource){
		System.out.println("Registering "+agentResource);
		this.agentsList.add(agentResource);
	}
	
	public synchronized void gatherResourceFromAgent(CooperableWorker agent) {
		System.out.println("Gathering information from server "+agent);
		this.resourcesGathered.put(agent,agent.getResource());
	}
	
	private boolean stillWaiting(){
		boolean waiting = false;
		Iterator iter = this.agentsList.iterator(); 
		while (iter.hasNext()) {
			CooperableWorker agent = (CooperableWorker)iter.next();
			if (!agent.finishedProcess()){
				waiting = true;
				break;
			}
		}
		return waiting;
	}
	
	public void finishProcess(){
		while (this.stillWaiting()) {
			System.out.println("Waiting for resources...");
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		System.out.println("Finishing now...");
		Iterator iter = this.resourcesGathered.keySet().iterator(); 
		while (iter.hasNext()) {
			CooperableWorker agent = (CooperableWorker)iter.next();
			System.out.println(agent.getResource().getResourceAt(0));
		}
	}
}
