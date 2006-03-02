package com.shopila.global.network.httpclient;

import org.apache.commons.httpclient.*;
import org.apache.commons.httpclient.cookie.CookiePolicy;
import org.apache.commons.httpclient.methods.*;

public class AmazonFormLogin {

	public static void main( String[] args ) {
	   String url = "https://www.amazon.com/gp/flex/sign-in/select.html/103-2232668-7857439?%5Fencoding=UTF8&protocol=https";
	   try {
	    HttpClient client = new HttpClient();
        //client.getHostConfiguration().setHost(url, 443, "https");
        //client.getParams().setCookiePolicy(CookiePolicy.BROWSER_COMPATIBILITY);
	    PostMethod method = new PostMethod(url);
	    method.setFollowRedirects(false);

		 // Configure the form parameters
		 method.addParameter( "path", "/gp/seller-account/inventory/list-inventory.html" );
		 method.addParameter( "useRedirectOnSuccess", "0" );
		 method.addParameter( "query", "showClosedListings=0&amp;submit.y=9&amp;pageNumber=2&amp;itemsPerPage=500&amp;submit.x=8&amp;sortBy=StartDateDesc" );
		 method.addParameter( "mode", "" );
		 method.addParameter( "pageAction", "/gp/seller-account/inventory/list-inventory.html" );
		 method.addParameter( "email", "amazon@shopila.com" );
		 method.addParameter( "action", "sign-in" );
		 method.addParameter( "login_password", "shopnow" );
		 method.addParameter( "image", "https://images-na.ssl-images-amazon.com/images/G/01/x-locale/common/buttons/sign-in-secure.gif" );
		 

		 // Execute the POST method
	    int statusCode = client.executeMethod( method );
	    if( statusCode != -1 ) {
	      String contents = method.getResponseBodyAsString();
	      method.releaseConnection();
	      System.out.println( contents );
	    }
	   }
	   catch( Exception e ) {
	    e.printStackTrace();
	   }
	 }
}
