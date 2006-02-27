package com.shopila.global.network.httpclient;

import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.methods.GetMethod;

public class GetPage {

		 public static void main( String[] args ) {
		   String url = "http://www.google.com";
		   try {
		    HttpClient client = new HttpClient();
		    GetMethod method = new GetMethod( url );
		    method.setFollowRedirects( true );

		    // Execute the GET method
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
