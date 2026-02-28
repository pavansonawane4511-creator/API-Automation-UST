@ClaimAdjustment
Feature: ClaimAdjustment

  Scenario: 1 ClaimAjustment with ClaimNbr, state and disposition with Test Case ID: TC-98643 
    Given I read testdata for the test case "TC793"
    Given I setup basepath for "ClaimAjustment"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimAjustment API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "ClaimAjustment API"

  Scenario: 2 ClaimAjustment with ClaimNbr, state and disposition with Test Case ID: TC-98643 
    Given I read testdata for the test case "TC794"
    Given I setup basepath for "ClaimAjustment"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimAjustment API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "ClaimAjustment API"

  Scenario: 3 ClaimAjustment with ClaimNbr, state and disposition with Test Case ID: TC-98643 
    Given I read testdata for the test case "TC795"
    Given I setup basepath for "ClaimAjustment"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimAjustment API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "ClaimAjustment API"

  Scenario: 4 ClaimAjustment with ClaimNbr, state and disposition with Test Case ID: TC-98643 
    Given I read testdata for the test case "TC796"
    Given I setup basepath for "ClaimAjustment"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimAjustment API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "ClaimAjustment API"

  Scenario: 5 ClaimAjustment with ClaimNbr, state and disposition with Test Case ID: TC-98643 
    Given I read testdata for the test case "TC797"
    Given I setup basepath for "ClaimAjustment"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimAjustment API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "ClaimAjustment API"

  Scenario: 6 ClaimAjustment with Empty Body with Test case ID: TC-98645 
    Given I read testdata for the test case "TC798"
    Given I setup basepath for "ClaimAjustment"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimAjustment API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for ClaimAjustment"

  Scenario: 7 Special char in claim number with Test Case ID: TC-98659
    Given I read testdata for the test case "TC799"
    Given I setup basepath for "ClaimAjustment"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimAjustment API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for ClaimAjustment"

  Scenario: 8 Special char in stateId with Test Case ID: TC-98648  
    Given I read testdata for the test case "TC800"
    Given I setup basepath for "ClaimAjustment"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimAjustment API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for ClaimAjustment"

  Scenario: 9 special char in despositionCode with Test Case ID: TC-98660
    Given I read testdata for the test case "TC801"
    Given I setup basepath for "ClaimAjustment"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimAjustment API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for ClaimAjustment"

  Scenario: 10 ClaimAjustment with unrecognized parameter with Test Case ID: TC-98646 
    Given I read testdata for the test case "TC802"
    Given I setup basepath for "ClaimAjustment"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimAjustment API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for ClaimAjustment"

 