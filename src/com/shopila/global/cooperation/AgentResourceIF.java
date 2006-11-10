package com.shopila.global.cooperation;

import java.util.Iterator;

public interface AgentResourceIF {

	public Iterator<?> resultIterator();
	
	public Object getResourceAt(int position);
}
