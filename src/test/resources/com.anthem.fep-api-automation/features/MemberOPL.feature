@MemberOPL
Feature: Member OPL

  Scenario: 1 Member OPL with input as contractID Qtest CaseID: TC-98783
    Given I read testdata for the test case "TC322"
    Given I setup basepath for "Member OPL - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Member OPL API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Member OPL API"

  Scenario: 2 Member OPL with input as contractID and firstname Qtest CaseID: TC-98784
    Given I read testdata for the test case "TC323"
    Given I setup basepath for "Member OPL - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Member OPL API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Member OPL API"

  Scenario: 3 Member OPL with input as contractID and lastName Qtest CaseID: TC-98785
    Given I read testdata for the test case "TC324"
    Given I setup basepath for "Member OPL - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Member OPL API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Member OPL API"

  Scenario: 4 Member OPL with input as contractID and firstname and lastname Qtest CaseID: TC-98786 
    Given I read testdata for the test case "TC325"
    Given I setup basepath for "Member OPL - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Member OPL API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Member OPL API"

  Scenario: 5 Member OPL with input as contractID with Random value Qtest CaseID: TC-98787
    Given I read testdata for the test case "TC326" 
    Given I setup basepath for "Member OPL - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Member OPL API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Member OPL API"

  Scenario: 6 Member OPL with input as contractID as Input Qtest CaseID: TC-98783
    Given I read testdata for the test case "TC327"
    Given I setup basepath for "Member OPL - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Member OPL API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Member OPL API"

  Scenario: 7 Member OPL with input as contractID as Input Qtest CaseID: TC-98783
    Given I read testdata for the test case "TC328"
    Given I setup basepath for "Member OPL - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Member OPL API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Member OPL API"

  Scenario: 8 Member OPL with input as contractID and firstName as Input Qtest CaseID: TC-98784 
    Given I read testdata for the test case "TC329"
    Given I setup basepath for "Member OPL - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Member OPL API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Member OPL API"

  Scenario: 9 Member OPL with input as contractID and firstName as Input Qtest CaseID: TC-98784 
    Given I read testdata for the test case "TC330"
    Given I setup basepath for "Member OPL - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Member OPL API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Member OPL API"

  Scenario: 10 Member OPL with input as contractID and lastName as Input Qtest CaseID: TC-98785 
    Given I read testdata for the test case "TC331"
    Given I setup basepath for "Member OPL - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Member OPL API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Member OPL API"

  Scenario: 11 Member OPL with input as contractID and lastName as Input Qtest CaseID: TC-98785
    Given I read testdata for the test case "TC332"
    Given I setup basepath for "Member OPL - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Member OPL API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Member OPL API"

  Scenario: 12 Member OPL with input as contractID and lastName and Firstname as Input Qtest CaseID: TC-98786
    Given I read testdata for the test case "TC333"
    Given I setup basepath for "Member OPL - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Member OPL API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Member OPL API"

  Scenario: 13 Member OPL with Invalid data for contractID Qtest CaseID: TC-98788
    Given I read testdata for the test case "TC334"
    Given I setup basepath for "Member OPL - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Member OPL API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Member OPL"

  Scenario: 14 Member OPL with Invalid data for Firstname Qtest CaseID: TC-98791
    Given I read testdata for the test case "TC335"
    Given I setup basepath for "Member OPL - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Member OPL API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Member OPL API"

  Scenario: 15 Member OPL with Invalid data for lastname Qtest CaseID: TC-98792
    Given I read testdata for the test case "TC336" 
    Given I setup basepath for "Member OPL - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Member OPL API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Member OPL"

  Scenario: 16 Member OPL with Invalid data for lastname and Firstname Qtest CaseID: TC-98814 
    Given I read testdata for the test case "TC337"
    Given I setup basepath for "Member OPL - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Member OPL API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Member OPL API"

  Scenario: 17 Member OPL with Empty Body Qtest CaseID: TC-98815
    Given I read testdata for the test case "TC338"
    Given I setup basepath for "Member OPL - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Member OPL API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Member OPL"

  Scenario: 18 Member OPL with Invalid data for lastname and Firstname and ContractID Qtest CaseID: TC-98816
    Given I read testdata for the test case "TC339"
    Given I setup basepath for "Member OPL - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Member OPL API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Member OPL"
