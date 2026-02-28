@ContractID
Feature: Contract ID

  Scenario: 1 Contract ID Search with contractID for Test Case:  TC-98908
    Given I read testdata for the test case "TC072"
    Given I setup basepath for "Contract ID"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Contract ID API"
    Then I verify the Status Code of the API against "200"
    

  Scenario: 2 Contract ID Search with contractID for Test Case:  TC-98908
    Given I read testdata for the test case "TC073"
    Given I setup basepath for "Contract ID"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Contract ID API"
    Then I verify the Status Code of the API against "200"
    
