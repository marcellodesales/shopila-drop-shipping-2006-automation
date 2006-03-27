package com.shopila.global.network.httpclient;

import org.apache.commons.httpclient.*;
import org.apache.commons.httpclient.cookie.CookiePolicy;
import org.apache.commons.httpclient.methods.*;

public class AmazonUploadForm {

	public static void main( String[] args ) {
	   String url = "https://secure.amazon.com/exec/panama/seller-admin/catalog-upload/purge-replace";
	   try {
	    HttpClient client = new HttpClient();
	    PostMethod method = new PostMethod(url);
	    method.setFollowRedirects(true);

		 // Configure the form parameters
		 method.addParameter( "fmt", "tab-delimited" );
		 method.addParameter( "enable-login-post", "" );
		 method.addParameter( "login-preserved-query-string", "fmt=tab-delimited" );
		 method.addParameter( "login_id", "amazon@shopila.com" );
		 method.addParameter( "login_password", "shopnow"); 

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
