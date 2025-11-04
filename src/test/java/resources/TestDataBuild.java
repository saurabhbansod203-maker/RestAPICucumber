package resources;

import java.util.ArrayList;
import java.util.List;

import pojo.AddAPI;
import pojo.Location;

public class TestDataBuild {
	
	public AddAPI addPlacePayload(String Name, String Languange, String Address)
	
	{
	
		   AddAPI ap = new AddAPI();

		   ap.setAccuracy(40);
		   ap.setName(Name );
		   ap.setPhone_number("(+91) 983 893 3930");
		   ap.setAddress(Address);
		   ap.setWebsite("http://google.co.in");
		   
		   List<String> myList = new ArrayList <String>();	
		   
		   myList.add("sandal park");
		   myList.add("Shopping");
		    
		   ap.setTypes(myList);
		   
		   ap.setLanguage(Languange);
		   
		   Location lo = new Location();
		   
		   lo.setLat(-38.383497);
		   lo.setLng(33.427360);
		   ap.setLocation(lo);
		  
		   return ap;
		   
		   
		   }
	
	      public String deletePlacePayload(String place_ID)
	  
	   {
	   
	  
	   return "{\r\n    \"place_id\":\""+place_ID+"\" \r\n\r\n}"; 
		   
		 
	   
	   }
		   
	

}
