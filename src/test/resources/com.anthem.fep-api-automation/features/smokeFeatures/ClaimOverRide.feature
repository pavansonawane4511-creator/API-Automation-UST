@ClaimOverRide
Feature: ClaimOverRide Details

  Scenario: 1 ClaimOverRide Details with all the parameters Test Case ID: TC-98810
    Given I read testdata for the test case "TC729"
    Given I setup basepath for "ClaimOverRide"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimOverRide API"
    Then I verify the Status Code of the API against "200"
    

  Scenario: 2 ClaimOverRide Details with Mandatory Fields Test Case ID: TC-98810
    Given I read testdata for the test case "TC730"
    Given I setup basepath for "ClaimOverRide"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimOverRide API"
    Then I verify the Status Code of the API against "200"
    