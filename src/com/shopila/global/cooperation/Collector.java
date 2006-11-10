/*
 * Created on 22/04/2004 03:15:27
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

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;


/**
 * @author Marcello Alves de Sales Junior <BR>
 * email: masj2@cin.ufpe.br <BR>
 * 22/04/2004 
 */
public class Collector {
	
	private void collectValues() throws InterruptedException{
		
		ResourceManagerListener rm = new ResourceManagerListener();
		rm.registerAgent(new AmazonAgentUnit("AZ1",11000,rm));
		rm.registerAgent(new AmazonAgentUnit("AZ2",3000,rm));
		rm.registerAgent(new AmazonAgentUnit("AZ3",3000,rm));
		rm.registerAgent(new AmazonAgentUnit("AZ4",6000,rm));
		
		rm.finishProcess();
	}
	
	public static void main(String[] args) {
		
		try {
			new Collector().collectValues();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
