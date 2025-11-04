Feature: Validating Place API's

@AddPlace    @Regression                   
Scenario Outline: Verify if Place is being Succesfully added using AddPlaceAPI
                 
                Given Add Place Payload with "<Name>" , "<Language> ", "<Address>"
                When user calls "addPlaceAPI" API with "Post" http request
                Then the API call got success with status code 200
                And "status" in response body is "OK"
                And "scope" in response body is "APP"
                And verify place_id is created map to "<Name>" using "getPlaceAPI"

Examples:
                 |  Name    |  Language    |         Address               |
                 
                   |PerfHouse| German      | World Trade Center   |
       #          |Arithant     | English-CA|  Eon- Free Zone         | 
                   
 @DeletePlace                  
 Scenario: Verify if Delete Place functionality is wokring
                   
                Given DeletePlace Payload
                When user calls "deletePlaceAPI" API with "delete" http request
                Then the API call got success with status code 200
                And "status" in response body is "OK"                   