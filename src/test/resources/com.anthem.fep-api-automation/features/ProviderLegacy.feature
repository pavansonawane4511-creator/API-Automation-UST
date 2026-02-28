@ProviderLegacy
Feature: Provider Legacy
  I want to use this template for my feature file

  Scenario: 1 Provider Legacy with Mandatory Fields TC-99289  
    Given I read testdata for the test case "TC666"
    Given I setup basepath for "Provider Legacy - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Legacy API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Legacy API"

  Scenario: 2 Provider Legacy with MandatoryFields and taxId TC-99298
    Given I read testdata for the test case "TC667"
    Given I setup basepath for "Provider Legacy - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Legacy API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Legacy API"

  Scenario: 3 Provider Legacy with MandatoryFields and npi  TC-99292 
    Given I read testdata for the test case "TC668"
    Given I setup basepath for "Provider Legacy - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Legacy API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Legacy API"

  Scenario: 4 Provider Legacy with MandatoryFields and billingnpi TC-99294
    Given I read testdata for the test case "TC669"
    Given I setup basepath for "Provider Legacy - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Legacy API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Legacy API"

  Scenario: 5 Provider Legacy with MandatoryFields and taxonomy TC-99296 
    Given I read testdata for the test case "TC670"
    Given I setup basepath for "Provider Legacy - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Legacy API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Legacy API"

  Scenario: 6 Provider Legacy with MandatoryFields and taxid,npi  TC-99298 
    Given I read testdata for the test case "TC671"
    Given I setup basepath for "Provider Legacy - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Legacy API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Legacy API"

  Scenario: 7 Provider Legacy with MandatoryFields and taxonomy,billingnpi  TC-99300
    Given I read testdata for the test case "TC672"
    Given I setup basepath for "Provider Legacy - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Legacy API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Legacy API"

  Scenario: 8 Provider Legacy with MandatoryFields and taxonomy,billingnpi,npi TC-99301 
    Given I read testdata for the test case "TC673"
    Given I setup basepath for "Provider Legacy - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Legacy API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Legacy API"

  Scenario: 9 Provider Legacy with MandatoryFields and taxonomy,taxid,npi TC-99302
    Given I read testdata for the test case "TC674"
    Given I setup basepath for "Provider Legacy - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Legacy API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Legacy API"

  Scenario: 10 Provider Legacy with All Parameters TC-99303
    Given I read testdata for the test case "TC675"
    Given I setup basepath for "Provider Legacy - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Legacy API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Legacy API"

  Scenario: 11 Provider Legacy with Random Value TC-99286
    Given I read testdata for the test case "TC676"
    Given I setup basepath for "Provider Legacy - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Legacy API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Provider Legacy API"

  Scenario: 12 Provider Legacy without Mandatoryfields TC-99290 
    Given I read testdata for the test case "TC677"
    Given I setup basepath for "Provider Legacy - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Legacy API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Provider Legacy"

  Scenario: 13 Provider Legacy with Empty Body TC-99291
    Given I read testdata for the test case "TC678"
    Given I setup basepath for "Provider Legacy - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Legacy API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Provider Legacy"

  Scenario: 14 Provider Legacy with Invalid Mandatoryfields TC-99295
    Given I read testdata for the test case "TC679"
    Given I setup basepath for "Provider Legacy - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Legacy API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Provider Legacy"

  Scenario: 15 Provider Legacy with unrecognized field TC-99288 
    Given I read testdata for the test case "TC680"
    Given I setup basepath for "Provider Legacy - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Legacy API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Provider Legacy"

  Scenario: 16 Provider Legacy with optional field as invalid TC-99295
    Given I read testdata for the test case "TC681"
    Given I setup basepath for "Provider Legacy - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Legacy API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Provider Legacy"
