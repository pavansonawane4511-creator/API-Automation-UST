@ContractID
Feature: Contract ID

  Scenario: 1 Contract ID Search with contractID for Test Case:  TC-98908
    Given I read testdata for the test case "TC072"
    Given I setup basepath for "Contract ID"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Contract ID API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Contract ID API"

  Scenario: 2 Contract ID Search with contractID for Test Case:  TC-98908
    Given I read testdata for the test case "TC073"
    Given I setup basepath for "Contract ID"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Contract ID API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Contract ID API"

  Scenario: 3 Contract ID Search with contractID for Test Case:  TC-98908
    Given I read testdata for the test case "TC074"
    Given I setup basepath for "Contract ID"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Contract ID API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Contract ID API"

  Scenario: 4 Contract ID Search with contractID for Test Case:  TC-98908
    Given I read testdata for the test case "TC075"
    Given I setup basepath for "Contract ID"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Contract ID API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Contract ID API"

  Scenario: 5 Contract ID Search with contractID for Test Case:  TC-98908
    Given I read testdata for the test case "TC076"
    Given I setup basepath for "Contract ID"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Contract ID API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Contract ID API"

  Scenario: 6 Contract ID Search with contractID for Test Case:  TC-98908
    Given I read testdata for the test case "TC077"
    Given I setup basepath for "Contract ID"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Contract ID API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Contract ID API"

  Scenario: 7 Contract ID Search with contractID for Test Case:  TC-98908
    Given I read testdata for the test case "TC078"
    Given I setup basepath for "Contract ID"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Contract ID API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Contract ID API"

  Scenario: 8 Contract ID Search with contractID for Test Case:  TC-98908
    Given I read testdata for the test case "TC079"
    Given I setup basepath for "Contract ID"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Contract ID API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Contract ID API"

  Scenario: 9 Contract ID Search with contractID for Test Case:  TC-98908
    Given I read testdata for the test case "TC080"
    Given I setup basepath for "Contract ID"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Contract ID API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Contract ID API"

  Scenario: 10 Contract ID with special chars for Test Case: TC-98907 
    Given I read testdata for the test case "TC081"
    Given I setup basepath for "Contract ID"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Contract ID API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Contract ID"

  Scenario: 11 Contract ID Input as Empty Body TC-98906 
    Given I read testdata for the test case "TC082"
    Given I setup basepath for "Contract ID"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Contract ID API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Contract ID"
