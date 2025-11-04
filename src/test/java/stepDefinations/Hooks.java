package stepDefinations;

import java.io.IOException;

import io.cucumber.java.Before;

public class Hooks {
	
	@Before("@DeletePlace")
	
	public void beforeScenario() throws IOException
	
	{
		// Execute the code only when place_id is null
		// Write the code that will give you place_id
		
		StepDefinations m = new StepDefinations();
		
		if(StepDefinations.place_ID==null)
			
		{
		
		m.add_place_payload_with("Keith", "French", "India");
		
		m.user_calls_api_with_http_request("addPlaceAPI", "POST");
		
		m.verify_place_id_is_created_map_to_using("Keith", "getPlaceAPI");
		
		}
		
		
	}
	
	

}
