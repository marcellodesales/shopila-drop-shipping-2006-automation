package com.shopila.global.cooperation;

public class AmazonAgentUnit extends AgentUnitObserver {

	public AmazonAgentUnit(String server, int resource, ResourceManagerListener rm) {
		super(server, resource, rm);
		// TODO Auto-generated constructor stub
	}

	@Override
	protected void doTask() {
		System.out.println("Downloading page");
		System.out.println("Parsing the page");
		System.out.println("Got the lowest prices");
	}

}
