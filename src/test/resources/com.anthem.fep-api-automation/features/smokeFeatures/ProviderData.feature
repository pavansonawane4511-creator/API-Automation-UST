@ProviderData
Feature: Provider Data

  Scenario: 1 Provider Data API for StateID, PlanType and ProviderID Qtest CaseID: TC-99193 
    Given I read testdata for the test case "TC263"
    Given I setup basepath for "Provider Data - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Data API"
    Then I verify the Status Code of the API against "200"
    

  Scenario: 2 Provider Data API for StateID and ProviderID Qtest CaseID: TC-99198 
    Given I read testdata for the test case "TC264"
    Given I setup basepath for "Provider Data - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Data API"
    Then I verify the Status Code of the API against "200"
    