package com.shopila.global.network.httpclient;

import org.apache.commons.httpclient.*;
import org.apache.commons.httpclient.auth.HttpAuthRealm;
import org.apache.commons.httpclient.methods.*;

public class SecurePageAuthent {

	public static void main( String[] args ) {
	   if(args.length < 3 ) {
	    System.out.println( "Usage: java GetPageExample URL username password" );
	    System.exit( 0 );
	   }
	   String url = args[ 0 ];
	   String username = args[ 1 ];
	   String password = args[ 2 ];
	   try {
	    HttpClient client = new HttpClient();
	    client.getState().setCredentials(
	        new HttpAuthRealm(username, password),
	        new UsernamePasswordCredentials( username, password ) );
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
