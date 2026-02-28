@DCN
Feature: DCN Details

  Scenario: 1 DCN search value1 API For GA Qtest CaseID: TC-98629
    Given I read testdata for the test case "TC011"
    Given I setup basepath for "DCN"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "DCN API"
    Then I verify the Status Code of the API against "200"
    

  Scenario: 2 DCN search value2 API For GA Qtest CaseID: TC-98629
    Given I read testdata for the test case "TC012"
    Given I setup basepath for "DCN"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "DCN API"
    Then I verify the Status Code of the API against "200"
    
