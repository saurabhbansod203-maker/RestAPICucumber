package stepDefinations;

import static io.restassured.RestAssured.given;

import static org.junit.Assert.*;

import java.io.IOException;

import resources.APIResources;
import resources.TestDataBuild;
import resources.Utilities;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class StepDefinations extends Utilities {

	   RequestSpecification res;
	   
	   ResponseSpecification resspec;
	   
	   Response response;
	   
	   TestDataBuild data = new TestDataBuild();
	   
	   static String place_ID;
	   
	   APIResources resourceAPI;
	   
	   

@Given("Add Place Payload with {string} , {string}, {string}")

       public void add_place_payload_with(String Name, String Languange, String Address) throws IOException
	   {
		   //Write code here that turns the phrase above into concrete actions
		   
		   res=given().spec(requestSpecification()).body(data.addPlacePayload(Name, Languange, Address));

	   }  
		   
	   
	   @When("user calls {string} API with {string} http request")
	   
	   public void user_calls_api_with_http_request(String resources, String method) 
	   
	   {
	       // Write code here that turns the phrase above into concrete actions
		   
		   resourceAPI = APIResources.valueOf(resources); // Constructor will be called when value is passed as here  addPlaceAPI is called 
		   
		   System.out.println(resourceAPI.getResources());
		   
		   resspec = new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
		   
		   if(method.equalsIgnoreCase("POST"))
		   		   
		   response = res.when().post(resourceAPI.getResources());
		   
		   else if(method.equalsIgnoreCase("GET"))
			   
			 response = res.when().get(resourceAPI.getResources());
		   
		   else if(method.equalsIgnoreCase("DELETE"))
			   
				 response = res.when().delete(resourceAPI.getResources());
				   
			   
	   }

	   @Then("the API call got success with status code {int}")
	   public void the_api_call_got_success_with_status_code(Integer int1) {
	       // Write code here that turns the phrase above into concrete actions
	          
		   assertEquals(response.getStatusCode(), 200);
	   }

	   @Then("{string} in response body is {string}")
	   
	   public void in_response_body_is(String key, String value) {
	       // Write code here that turns the phrase above into concrete actions
		   
			assertEquals(getJsonPath(response, key), value);
			

	   }

@Then("verify place_id is created map to {string} using {string}")

  public void verify_place_id_is_created_map_to_using(String expectedName, String resource) throws IOException {
   
	// Write code here that turns the phrase above into concrete actions
	
	
	place_ID= getJsonPath(response, "place_id");
	
	res=given().spec(requestSpecification()).queryParam("place_id", place_ID);
	
	user_calls_api_with_http_request(resource, "GET");
	
    String actualName= getJsonPath(response, "name");
	
	System.out.println("Actual name: " + actualName);
	
	System.out.println("Expected name: " + expectedName);
	
	assertEquals(actualName, expectedName);
	
}

@Given("DeletePlace Payload")

 public void delete_place_payload() throws IOException

{
    // Write code here that turns the phrase above into concrete actions
    
	res=given().spec(requestSpecification()).body(data.deletePlacePayload(place_ID));
	
	

    
}







			
		  } 
	   
	 