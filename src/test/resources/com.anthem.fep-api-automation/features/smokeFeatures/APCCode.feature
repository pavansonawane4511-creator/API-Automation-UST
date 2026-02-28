@APCCode
Feature: APCCode Details

  Scenario: 1 APCCode Details with claimNbr,lineNbr,stateCode,subscriberId Qtest caseId: TC-98627
    Given I read testdata for the test case "TC748"
    Given I setup basepath for "APCCode"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "APCCode API"
    Then I verify the Status Code of the API against "200"
    

  Scenario: 2 APCCode Details with claimNbr,stateCode,subscriberId in request body Qtest caseId: TC-98610
    Given I read testdata for the test case "TC749"
    Given I setup basepath for "APCCode"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "APCCode API"
    Then I verify the Status Code of the API against "200"
 