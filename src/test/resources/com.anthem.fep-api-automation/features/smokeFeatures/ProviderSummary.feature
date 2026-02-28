@ProviderSummary
Feature: Provider Summary
  I want to use this template for my feature file

  Scenario: 1 Provider Summary for Org ProviderID TC-99144 
    Given I read testdata for the test case "TC606"
    Given I setup basepath for "Provider Summary - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Summary API"
    Then I verify the Status Code of the API against "200"
    

  Scenario: 2 Provider Summary for Org ProviderID TC-99144 
    Given I read testdata for the test case "TC607"
    Given I setup basepath for "Provider Summary - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Provider Summary API"
    Then I verify the Status Code of the API against "200"
    
