@APCCode
Feature: APCCode Details

  Scenario: 1 APCCode Details with claimNbr,lineNbr,stateCode,subscriberId Qtest caseId: TC-98627
    Given I read testdata for the test case "TC748"
    Given I setup basepath for "APCCode"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "APCCode API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "APCCode API"

  Scenario: 2 APCCode Details with claimNbr,stateCode,subscriberId in request body Qtest caseId: TC-98610
    Given I read testdata for the test case "TC749"
    Given I setup basepath for "APCCode"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "APCCode API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "APCCode API"

  Scenario: 3 APCCode Details with claimNbr,lineNbr,subscriberId in request body  Qtest caseId: TC-98611
    Given I read testdata for the test case "TC750"
    Given I setup basepath for "APCCode"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "APCCode API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "APCCode API"

  Scenario: 4 APCCode Details ClaimNbr and subscriberId in request body  Qtest caseId: TC-98612
    Given I read testdata for the test case "TC751"
    Given I setup basepath for "APCCode"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "APCCode API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "APCCode API"

  Scenario: 5 APCCode Details with all the parameters APCCode Details with claimNbr,lineNbr,stateCode,subscriberId Qtest caseId: TC-98610
    Given I read testdata for the test case "TC752"
    Given I setup basepath for "APCCode"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "APCCode API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "APCCode API"

  Scenario: 6 APCCode Details claimNbr,stateID,subscriberId in request Qtest caseID: TC-98613 
    Given I read testdata for the test case "TC753"
    Given I setup basepath for "APCCode"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "APCCode API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "APCCode API"

  Scenario: 7 APCCode Details without State in request body Qtest caseId: TC-TC-98628
    Given I read testdata for the test case "TC754"
    Given I setup basepath for "APCCode"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "APCCode API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "APCCode API"

  Scenario: 8 APCCode Details Mandatory Fields claimNbr and subscriberID Qtest case: TC-TC-98630
    Given I read testdata for the test case "TC755"
    Given I setup basepath for "APCCode"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "APCCode API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "APCCode API"

  Scenario: 9 APCCode Details with Empty body Qtest caseId: TC-TC-98631
    Given I read testdata for the test case "TC756"
    Given I setup basepath for "APCCode"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "APCCode API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for APCCode"

  Scenario: 10 APCCode Details without Mandatory Fields Qtest caseID: TC-98633 
    Given I read testdata for the test case "TC757"
    Given I setup basepath for "APCCode"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "APCCode API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for APCCode"

  Scenario: 11 APCCode Details special char in CLaimNbr Qtest caseID: TC-98634
    Given I read testdata for the test case "TC758"
    Given I setup basepath for "APCCode"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "APCCode API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for APCCode"

  Scenario: 12 APCCode Details special char in SubscriberID Qtest caseID TC-98614 
    Given I read testdata for the test case "TC759"
    Given I setup basepath for "APCCode"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "APCCode API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for APCCode"

  Scenario: 13 APCCode Details special char in LineNbr Qtest case ID: TC-98635
    Given I read testdata for the test case "TC760"
    Given I setup basepath for "APCCode"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "APCCode API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for APCCode"

  Scenario: 14 APCCode Details special char in StateCode Qtest caseID: TC-98615
    Given I read testdata for the test case "TC761"
    Given I setup basepath for "APCCode"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "APCCode API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for APCCode"

  Scenario: 15 APCCode Details Unrecog field Qtest caseID: TC-98636
    Given I read testdata for the test case "TC762"
    Given I setup basepath for "APCCode"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "APCCode API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for APCCode"

  Scenario: 16 APCCode Details Random Value Qtest caseID: TC-98637
    Given I read testdata for the test case "TC763"
    Given I setup basepath for "APCCode"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "APCCode API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "APCCode API"