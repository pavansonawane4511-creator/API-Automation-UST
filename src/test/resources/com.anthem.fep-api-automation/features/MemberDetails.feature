@MemberDetail
Feature: MemberDetails

  Scenario: 1 MemberDetail API with State, city and ssn Qtest caseID: TC-98716 
    Given I read testdata for the test case "TC296"
    Given I setup basepath for "MemberDetail - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "MemberDetail API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "MemberDetail API"

	Scenario: 2 MemberDetail Data API with State, SSN and Firstname Qtest caseID: TC-98767 
    Given I read testdata for the test case "TC297"
    Given I setup basepath for "MemberDetail - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "MemberDetail API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "MemberDetail API"

	Scenario: 3 MemberDetail Data API with State, SSN and lastName Qtest caseID: TC-98768 
    Given I read testdata for the test case "TC298"
    Given I setup basepath for "MemberDetail - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "MemberDetail API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "MemberDetail API"

	Scenario: 4 MemberDetail Data API with State, SSN and Zip Qtest caseID: TC-98769
    Given I read testdata for the test case "TC299"
    Given I setup basepath for "MemberDetail - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "MemberDetail API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "MemberDetail API"

	Scenario: 5 MemberDetail Data API with State, SSN and middleName Qtest caseID: TC-98770 
    Given I read testdata for the test case "TC300"
    Given I setup basepath for "MemberDetail - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "MemberDetail API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "MemberDetail API"

	Scenario: 6 MemberDetail Data API with State, SSN and Firstname Qtest caseID: TC-98767
    Given I read testdata for the test case "TC301"
    Given I setup basepath for "MemberDetail - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "MemberDetail API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "MemberDetail API"

	Scenario: 7 MemberDetail Data API with State, SSN and Zip Qtest caseID: TC-98769
    Given I read testdata for the test case "TC302"
    Given I setup basepath for "MemberDetail - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "MemberDetail API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "MemberDetail API"

	Scenario: 8 MemberDetail Data API with State, City, firstName and lastName Qtest caseID: TC-98771
    Given I read testdata for the test case "TC303"
    Given I setup basepath for "MemberDetail - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "MemberDetail API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "MemberDetail API"

	Scenario: 9 MemberDetail Data API with State, firstName, middleName and lastName Qtest caseID: TC-98772 
    Given I read testdata for the test case "TC304"
    Given I setup basepath for "MemberDetail - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "MemberDetail API"
    Then I verify the Status Code of the API against "200"
   Then I verify the data against DB for "MemberDetail API"

	Scenario: 10 MemberDetail Data API with State, firstName, lastName and Zip Qtest caseID: TC-98773 
    Given I read testdata for the test case "TC305"
    Given I setup basepath for "MemberDetail - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "MemberDetail API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "MemberDetail API"

	Scenario: 11 MemberDetail Data API with State, City, SSN, Zip, firstName, MiddleName and lastname Qtest caseID: TC-98774 
    Given I read testdata for the test case "TC306"
    Given I setup basepath for "MemberDetail - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "MemberDetail API"
    Then I verify the Status Code of the API against "200"
   Then I verify the data against DB for "MemberDetail API"

  Scenario: 12 MemberDetail API with State, city, ssn, zip and firstname Qtest caseID: TC-98775 
    Given I read testdata for the test case "TC307"
    Given I setup basepath for "MemberDetail - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "MemberDetail API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "MemberDetail API"

  Scenario: 13 MemberDetail with Empty Body Qtest caseID: TC-98776
    Given I read testdata for the test case "TC308"
    Given I setup basepath for "MemberDetail - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "MemberDetail API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for MemberDetail"

  Scenario: 14 MemberDetail with only ZipCode Qtest caseID: TC-98777
    Given I read testdata for the test case "TC309"
    Given I setup basepath for "MemberDetail - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "MemberDetail API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for MemberDetail"

  Scenario: 15 MemberDetail input with Invalid city format Qtest caseID: TC-98778
    Given I read testdata for the test case "TC310"
    Given I setup basepath for "MemberDetail - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "MemberDetail API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "MemberDetail API"

  Scenario: 16  MemberDetail input with Invalid SSN format Qtest caseID: TC-98780
    Given I read testdata for the test case "TC312"
    Given I setup basepath for "MemberDetail - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "MemberDetail API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for MemberDetail"

  Scenario: 17 MemberDetail input all fields with Invalid format Qtest caseID: TC-98781
    Given I read testdata for the test case "TC313"
    Given I setup basepath for "MemberDetail - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "MemberDetail API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for MemberDetail"

  Scenario: 18 MemberDetail API with State, DOB and SSN Qtest caseID: TC-98782
    Given I read testdata for the test case "TC314"
    Given I setup basepath for "MemberDetail - API"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "MemberDetail API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "MemberDetail API"
