@NiteCrewLetter
Feature: NiteCrewLetter Details

  Scenario: 1 NiteCrewLetter Details with all the parameters Qtest CaseID: TC-98962
    Given I read testdata for the test case "TC764"
    Given I setup basepath for "NiteCrewLetter"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "NiteCrewLetter API"
    Then I verify the Status Code of the API against "200"
    

	Scenario: 2 NiteCrewLetter Details with all the parameters Qtest CaseID: TC-98962
    Given I read testdata for the test case "TC765"
    Given I setup basepath for "NiteCrewLetter"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "NiteCrewLetter API"
    Then I verify the Status Code of the API against "200"
    
