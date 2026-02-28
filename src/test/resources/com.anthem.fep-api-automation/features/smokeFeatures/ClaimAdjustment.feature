@ClaimAdjustment
Feature: ClaimAdjustment

  Scenario: 1 ClaimAjustment with ClaimNbr, state and disposition with Test Case ID: TC-98643 
    Given I read testdata for the test case "TC793"
    Given I setup basepath for "ClaimAjustment"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimAjustment API"
    Then I verify the Status Code of the API against "200"
    

  Scenario: 2 ClaimAjustment with ClaimNbr, state and disposition with Test Case ID: TC-98643 
    Given I read testdata for the test case "TC794"
    Given I setup basepath for "ClaimAjustment"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimAjustment API"
    Then I verify the Status Code of the API against "200"
    