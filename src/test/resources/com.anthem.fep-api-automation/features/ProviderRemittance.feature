@ProviderRemittance
Feature: Provider Remittance
  I want to use this template for my feature file

  Scenario: 1 Provider Remittance API for Positive Scenario TC-99270
    Given I read testdata for the test case "TC685"
    Given I setup basepath for "Provider Remittance - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Remittance API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Remittance API"

  Scenario: 2 Provider Remittance API for Positive Scenario TC-99270
    Given I read testdata for the test case "TC686"
    Given I setup basepath for "Provider Remittance - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Remittance API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Remittance API"

  Scenario: 3 Provider Remittance API for Positive Scenario TC-99270
    Given I read testdata for the test case "TC687"
    Given I setup basepath for "Provider Remittance - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Remittance API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Remittance API"


  Scenario: 4 Provider Remittance API for Positive Scenario TC-99270
    Given I read testdata for the test case "TC689"
    Given I setup basepath for "Provider Remittance - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Remittance API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Remittance API"

  Scenario: 5 Provider Remittance API for Positive Scenario TC-99270
    Given I read testdata for the test case "TC690"
    Given I setup basepath for "Provider Remittance - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Remittance API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Remittance API"

  Scenario: 6 Provider Remittance API for Positive Scenario TC-99270
    Given I read testdata for the test case "TC691"
    Given I setup basepath for "Provider Remittance - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Remittance API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Remittance API"

  Scenario: 7 Provider Remittance API for Positive Scenario TC-99270
    Given I read testdata for the test case "TC692"
    Given I setup basepath for "Provider Remittance - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Remittance API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Remittance API"

  Scenario: 8 Provider Remittance API for Positive Scenario TC-99270
    Given I read testdata for the test case "TC693"
    Given I setup basepath for "Provider Remittance - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Remittance API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Remittance API"

  Scenario: 9 Provider Remittance API for Positive Scenario TC-99270
    Given I read testdata for the test case "TC694"
    Given I setup basepath for "Provider Remittance - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Remittance API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Remittance API"

  Scenario: 10 Provider Remittance API for Positive Scenario TC-99270
    Given I read testdata for the test case "TC695"
    Given I setup basepath for "Provider Remittance - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Remittance API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Remittance API"

  Scenario: 11 Provider Remittance API for Positive Scenario TC-99270
    Given I read testdata for the test case "TC696"
    Given I setup basepath for "Provider Remittance - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Remittance API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Remittance API"

  Scenario: 12 Provider Remittance API for Positive Scenario TC-99270
    Given I read testdata for the test case "TC697"
    Given I setup basepath for "Provider Remittance - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Remittance API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Remittance API"

  Scenario: 13 Provider Remittance API for Positive Scenario TC-99270
    Given I read testdata for the test case "TC698"
    Given I setup basepath for "Provider Remittance - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Remittance API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Remittance API"

  Scenario: 14 Provider Remittance API for Empty body TC-99270
    Given I read testdata for the test case "TC700"
    Given I setup basepath for "Provider Remittance - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Remittance API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Provider Remittance API"

  Scenario: 15 Provider Remittance API for Invaid ProviderId TC-99274 
    Given I read testdata for the test case "TC701"
    Given I setup basepath for "Provider Remittance - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Remittance API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Remittance API"
    
  Scenario: 16 Provider Remittance API for Invaid PlanID TC-99283
    Given I read testdata for the test case "TC702"
    Given I setup basepath for "Provider Remittance - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Remittance API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Provider Remittance API"

  Scenario: 17 Provider Remittance API for Invaid State TC-99276 
    Given I read testdata for the test case "TC703"
    Given I setup basepath for "Provider Remittance - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Remittance API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Provider Remittance API"

  Scenario: 18 Provider Remittance API for Invaid for all parameters  TC-99275
    Given I read testdata for the test case "TC704"
    Given I setup basepath for "Provider Remittance - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Remittance API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Provider Remittance API"

  Scenario: 19 Provider Remittance API for Unrec Field TC-99273 
    Given I read testdata for the test case "TC705"
    Given I setup basepath for "Provider Remittance - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Remittance API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Provider Remittance API"
