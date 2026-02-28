@MemberDetail
Feature: MemberDetails

  Scenario: 1 MemberDetail API with State, city and ssn Qtest caseID: TC-98716 
    Given I read testdata for the test case "TC296"
    Given I setup basepath for "MemberDetail - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "MemberDetail API"
    Then I verify the Status Code of the API against "200"
   

	Scenario: 2 MemberDetail Data API with State, SSN and Firstname Qtest caseID: TC-98767 
    Given I read testdata for the test case "TC297"
    Given I setup basepath for "MemberDetail - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "MemberDetail API"
    Then I verify the Status Code of the API against "200"
   
