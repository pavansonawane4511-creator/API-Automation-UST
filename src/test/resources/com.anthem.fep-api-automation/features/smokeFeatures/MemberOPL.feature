@MemberOPL
Feature: Member OPL

  Scenario: 1 Member OPL with input as contractID Qtest CaseID: TC-98783
    Given I read testdata for the test case "TC322"
    Given I setup basepath for "Member OPL - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Member OPL API"
    Then I verify the Status Code of the API against "200"
    

  Scenario: 2 Member OPL with input as contractID and firstname Qtest CaseID: TC-98784
    Given I read testdata for the test case "TC323"
    Given I setup basepath for "Member OPL - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Member OPL API"
    Then I verify the Status Code of the API against "200"
    