package com.shopila.global.cooperation;

import java.util.Iterator;
import java.util.List;

public class AgentResource implements AgentResourceIF{
	
	private List<?> results;
	
	public AgentResource(List<?> resourceResults){
		this.results = resourceResults;
	}
	
	public Iterator<?> resultIterator(){
		return this.results.iterator();
	}
	
	public Object getResourceAt(int position){
		return this.results.get(position);
	}
}
