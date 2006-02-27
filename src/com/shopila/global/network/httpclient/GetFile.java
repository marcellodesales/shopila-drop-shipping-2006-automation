package com.shopila.global.network.httpclient;

import java.io.BufferedInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;

import org.apache.commons.httpclient.*;
import org.apache.commons.httpclient.methods.*;

public class GetFile {
	
	 public static void main( String[] args ) {
	   if(args.length < 2 ) {
	    System.out.println( "Usage: java GetFileExample URL filename" );
	    System.exit( 0 );
	   }
	   String url = args[ 0 ];
	   String filename = args[1];
	   try {
	    HttpClient client = new HttpClient();
	    GetMethod method = new GetMethod( url );
	    method.setFollowRedirects( true );

	    // Execute the GET method
	    int statusCode = client.executeMethod( method );
	    if( statusCode != -1 ) {
	      System.out.println( "Reading file" );
	      InputStream is = method.getResponseBodyAsStream();
	      BufferedInputStream bis = new BufferedInputStream( is );
	      FileOutputStream fos = new FileOutputStream( filename );
	      byte[] bytes = new byte[ 8192 ];
	      int count = bis.read( bytes );
	      while( count != -1 && count <= 8192 ) {
	       System.out.print( "-" );
	       fos.write( bytes, 0, count );
	       count = bis.read( bytes );
	      }
	      if( count != -1 ) {
	       fos.write( bytes, 0, count );
	      }
	      fos.close();
	      bis.close();
	      method.releaseConnection();
	      System.out.println( "\nDone" );    
	    }
	   }
	   catch( Exception e ) {
	    e.printStackTrace();
	   }
	 }
}
