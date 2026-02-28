@NiteCrewLetter
Feature: NiteCrewLetter Details

  Scenario: 1 NiteCrewLetter Details with all the parameters Qtest CaseID: TC-98962
    Given I read testdata for the test case "TC764"
    Given I setup basepath for "NiteCrewLetter"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "NiteCrewLetter API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "NiteCrewLetter API"

Scenario: 2 NiteCrewLetter Details with all the parameters Qtest CaseID: TC-98962
    Given I read testdata for the test case "TC765"
    Given I setup basepath for "NiteCrewLetter"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "NiteCrewLetter API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "NiteCrewLetter API"

  Scenario: 3 NiteCrewLetter Details with all the parameters Qtest CaseID: TC-98962
    Given I read testdata for the test case "TC766"
    Given I setup basepath for "NiteCrewLetter"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "NiteCrewLetter API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "NiteCrewLetter API"

  Scenario: 4 NiteCrewLetter Details with all the parameters Qtest CaseID: TC-98962
    Given I read testdata for the test case "TC767"
    Given I setup basepath for "NiteCrewLetter"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "NiteCrewLetter API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "NiteCrewLetter API"

  Scenario: 5 NiteCrewLetter Details with all the parameters Qtest CaseID: TC-98962
    Given I read testdata for the test case "TC768"
    Given I setup basepath for "NiteCrewLetter"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "NiteCrewLetter API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "NiteCrewLetter API"

  Scenario: 6 NiteCrewLetter Details with Random Value Qtest CaseID: TC-98963 
    Given I read testdata for the test case "TC769"
    Given I setup basepath for "NiteCrewLetter"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "NiteCrewLetter API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "NiteCrewLetter API"

  Scenario: 7 NiteCrewLetter Details with Empty Body Qtest CaseID: TC-98964 
    Given I read testdata for the test case "TC770"
    Given I setup basepath for "NiteCrewLetter"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "NiteCrewLetter API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for NiteCrewLetter"

  Scenario: 8 NiteCrewLetter Details with Invalid ClaimNbr Qtest CaseID: TC-98965 
    Given I read testdata for the test case "TC771"
    Given I setup basepath for "NiteCrewLetter"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "NiteCrewLetter API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for NiteCrewLetter"

Scenario: 9 NiteCrewLetter Details with Unrec field Qtest CaseID: TC-98967 
    Given I read testdata for the test case "TC772"
    Given I setup basepath for "NiteCrewLetter"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "NiteCrewLetter API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for NiteCrewLetter"