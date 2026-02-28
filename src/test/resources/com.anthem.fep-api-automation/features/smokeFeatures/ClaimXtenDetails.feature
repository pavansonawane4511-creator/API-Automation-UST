@ClaimXtenDetails
Feature: ClaimXten Details

  Scenario: 1 ClaimXten Details with claimStatus, patientDob, pageNumber, contractID, memberID, patientFirstName, planType, serviceFromDate, serviceToDate, offset For TC-99000 
    Given I read testdata for the test case "TC708"
    Given I setup basepath for "ClaimXten Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimXten Details API"
    Then I verify the Status Code of the API against "200"
    

  Scenario: 2 ClaimXten Details with claimStatus, patientDob, pageNumber, contractID, patientFirstName, serviceFromDate, offset for TC-99002 
    Given I read testdata for the test case "TC709"
    Given I setup basepath for "ClaimXten Details"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "ClaimXten Details API"
    Then I verify the Status Code of the API against "200"
    