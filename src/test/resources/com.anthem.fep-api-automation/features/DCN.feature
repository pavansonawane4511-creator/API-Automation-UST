@DCN
Feature: DCN Details

  Scenario: 1 DCN search value1 API For GA Qtest CaseID: TC-98629
    Given I read testdata for the test case "TC011"
    Given I setup basepath for "DCN"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "DCN API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "DCN API"

  Scenario: 2 DCN search value2 API For GA Qtest CaseID: TC-98629
    Given I read testdata for the test case "TC012"
    Given I setup basepath for "DCN"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "DCN API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "DCN API"

  Scenario: 3 DCN search value3 API For GA Qtest CaseID: TC-98629
    Given I read testdata for the test case "TC013"
    Given I setup basepath for "DCN"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "DCN API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "DCN API"

  Scenario: 4 DCN search value4 API For GA Qtest CaseID: TC-98629
    Given I read testdata for the test case "TC014"
    Given I setup basepath for "DCN"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "DCN API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "DCN API"

  Scenario: 5 DCN search value5 API For GA Qtest CaseID: TC-98629
    Given I read testdata for the test case "TC015"
    Given I setup basepath for "DCN"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "DCN API"
    Then I verify the Status Code of the API against "200"

  Scenario: 6 DCN search value6 API For TX Qtest CaseID: TC-98639
    Given I read testdata for the test case "TC016"
    Given I setup basepath for "DCN"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "DCN API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "DCN API"

  Scenario: 7 DCN search value7 API For VA Qtest CaseID:  TC-98640
    Given I read testdata for the test case "TC018" 
    Given I setup basepath for "DCN"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "DCN API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "DCN API"

  Scenario: 8 DCN search value8 API For CO Qtest CaseID: TC-98641
    Given I read testdata for the test case "TC019"
    Given I setup basepath for "DCN"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "DCN API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "DCN API"

  Scenario: 9 DCN search value9 API For NY Qtest CaseID: TC-98655
    Given I read testdata for the test case "TC020"
    Given I setup basepath for "DCN"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "DCN API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "DCN API"

  Scenario: 10 DCN search value10 API and input as Star for state Qtest CaseID: TC-98656
    Given I read testdata for the test case "TC021"
    Given I setup basepath for "DCN"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "DCN API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for DCN"

  Scenario: 11 DCN search value11 API and input as Star as for docctrlnum Qtest CaseID: TC-98657
    Given I read testdata for the test case "TC022"
    Given I setup basepath for "DCN"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "DCN API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for DCN"

  Scenario: 12 DCN search value for Negative Validation With out docctrlnum Qtest CaseID: TC-98658
    Given I read testdata for the test case "TC017"
    Given I setup basepath for "DCN"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "DCN API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for DCN"
 
  Scenario: 13 DCN search value for Negative Validation with Empty Body Qtest CaseID: TC-98661
    Given I setup basepath for "DCN"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "DCN API - EMPTY BODY"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for DCN"
