package com.shopila.ebusiness.controller.automation;

import com.shopila.ebusiness.model.customerservices.SkuErrorList;

public final class CustomerServicesFeedbackController {

	public static void loadAndUpdateSkuProblems(){
		SkuErrorList.loadAndUpdateSkuProblems();
	}
}
