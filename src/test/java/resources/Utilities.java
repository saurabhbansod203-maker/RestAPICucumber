package resources;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Properties;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Utilities {
	
	public static RequestSpecification reqbody;
	
	public RequestSpecification requestSpecification() throws IOException
	
	{     
		  
	      if (reqbody == null)
	      {
		        PrintStream log= new PrintStream(new FileOutputStream("logging.txt"));
		        
		         reqbody = new RequestSpecBuilder().setBaseUri(getGlobalValue("baseUrl"))
                 .addQueryParam("key","qaclick123").addFilter(RequestLoggingFilter.logRequestTo(log))
                 .addFilter(ResponseLoggingFilter.logResponseTo(log))
                 .setContentType(ContentType.JSON).build();

	        return reqbody;
		   }
		       return reqbody;
		        
		  }
	
	
	  public String getGlobalValue (String Key) throws IOException
	  
	  {
		  
		  Properties prop = new Properties();
		  
		  FileInputStream fis = new FileInputStream("/Users/saurabhbansod/Desktop/Asus Computer/Eclipse Workspace 2020-09/CucumberFrameworkAPI/src/test/java/resources/global.properties");
		  
		   prop.load(fis);
		   
		   return prop.getProperty(Key);
		   
		   
		  
	  }

	         public String getJsonPath(Response response, String key)
		{	
		
	        	 String resp = response.asString();
	 			JsonPath js = new JsonPath(resp);
	 			return js.getString(key);
	 		
	 			
		
		}

}
