@CrossReference
Feature: Cross Reference Get

  Scenario: 1 Cross reference with NY State for Claim Type P for TC-98913 
    Given I read testdata for the test case "TC395"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 2 Cross reference with NY State for Claim Type P for TC-98913 
    Given I read testdata for the test case "TC396"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 3 Cross reference with NY State for Claim Type P for TC-98913 
    Given I read testdata for the test case "TC397"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 4 Cross reference with NY State for Claim Type I for TC-98932 
    Given I read testdata for the test case "TC398"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 5 Cross reference with GA State and FirstName for Claim Type I for TC-98933
    Given I read testdata for the test case "TC399"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 6 Cross reference with NY State for Claim Type I for TC-98934
    Given I read testdata for the test case "TC400"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 7 Cross reference with NY State for Claim Type D TC-98935
    Given I read testdata for the test case "TC401"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 8 Cross reference with NY State for Claim Type D for TC-98936 
    Given I read testdata for the test case "TC402"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 9 Cross reference with NY State for Claim Type D for TC-98937
    Given I read testdata for the test case "TC403"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 20 Cross reference with GA State input as LegacyID and NPI for ClaimType P for TC-98938
    Given I read testdata for the test case "TC414"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 21 Cross reference with GA State input as NPIID for ClaimType P for TC-98939 
    Given I read testdata for the test case "TC415"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 22 Cross reference with GA State input as TaxID for ClaimType P for TC-98940 
    Given I read testdata for the test case "TC416"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 23 Cross reference with GA State input as LegacyID for ClaimType I for TC-98941 
    Given I read testdata for the test case "TC417"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 24 Cross reference with GA State input as NPIID and TaxID for ClaimType I for  TC-98942 
    Given I read testdata for the test case "TC418"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 25 Cross reference with GA State input as TaxID for ClaimType I for TC-98945 
    Given I read testdata for the test case "TC419"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 26 Cross reference with GA State input as npiID for ClaimType D TC-98946 
    Given I read testdata for the test case "TC420"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 27 Cross reference with GA State input as LegacyID for ClaimType D for TC-98947
    Given I read testdata for the test case "TC421"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 28 Cross reference with GA State input as LegacyID and TaxID for ClaimType D for TC-98948
    Given I read testdata for the test case "TC422"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 29 Cross reference with VA State input as LegacyID and NPI for ClaimType I for TC-98949
    Given I read testdata for the test case "TC423"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 30 Cross reference with VA State input as NPIID Morethan 2 for ClaimType I for TC-98950 
    Given I read testdata for the test case "TC424"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 31 Cross reference with VA State input as TaxID for ClaimType I for TC-98951
    Given I read testdata for the test case "TC425"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 32 Cross reference with VA State input as LegacyID for ClaimType P for TC-98952
    Given I read testdata for the test case "TC426"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 33 Cross reference with VA State input as NPIID and TaxID for ClaimType P for  TC-98953
    Given I read testdata for the test case "TC427"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 34 Cross reference with VA State input as TaxID for ClaimType P for  TC-98954 
    Given I read testdata for the test case "TC428"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 35 Cross reference with VA State input as npiID for ClaimType D for TC-98955
    Given I read testdata for the test case "TC429"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 36 Cross reference with VA State input as LegacyID for ClaimType D for TC-98956 
    Given I read testdata for the test case "TC430"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 37 Cross reference with VA State input as LegacyID and TaxID for ClaimType D for TC-98957
    Given I read testdata for the test case "TC431"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 38 Cross reference with OH State input as LegacyID and NPI for ClaimType I for TC-98958
    Given I read testdata for the test case "TC444"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 39 Cross reference with OH State input as NPIID for ClaimType I for TC-98960
    Given I read testdata for the test case "TC445"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 40 Cross reference with OH State input as TaxID for ClaimType I for  TC-98961
    Given I read testdata for the test case "TC446"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 41 Cross reference with OH State input as LegacyID for ClaimType P
    Given I read testdata for the test case "TC447"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 42 Cross reference with OH State input as NPIID and TaxID for ClaimType P
    Given I read testdata for the test case "TC448"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 43 Cross reference with OH State input as TaxID for ClaimType P
    Given I read testdata for the test case "TC449"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 44 Cross reference with OH State input as npiID and LegacyID for ClaimType D
    Given I read testdata for the test case "TC450"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 45 Cross reference with OH State input as LegacyID,FirstName and LastName for ClaimType D
    Given I read testdata for the test case "TC451"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 46 Cross reference with OH State input as TaxID and lastName for ClaimType D
    Given I read testdata for the test case "TC452"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 47 Cross reference with WI State input as LegacyID and NPI for ClaimType I
    Given I read testdata for the test case "TC453"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 48 Cross reference with WI State input as NPIID for ClaimType I
    Given I read testdata for the test case "TC454"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 49 Cross reference with WI State input as TaxID for ClaimType I
    Given I read testdata for the test case "TC455"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 50 Cross reference with WI State input as LegacyID for ClaimType P
    Given I read testdata for the test case "TC456"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 51 Cross reference with WI State input as NPIID and TaxID for ClaimType P
    Given I read testdata for the test case "TC457"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 52 Cross reference with WI State input as TaxID for ClaimType P
    Given I read testdata for the test case "TC458"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 53 Cross reference with WI State input as Firstname,LastName and more than 2 npiID for ClaimType D
    Given I read testdata for the test case "TC459"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 54 Cross reference with WI State input as LegacyID for ClaimType D
    Given I read testdata for the test case "TC460"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 55 Cross reference with WI State input as Legacy and TaxID for ClaimType D
    Given I read testdata for the test case "TC461"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 56 Cross reference with MO State input as LegacyID and NPI for ClaimType I
    Given I read testdata for the test case "TC462"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 57 Cross reference with MO State input as NPIID for ClaimType I
    Given I read testdata for the test case "TC463"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 58 Cross reference with MO State input as TaxID for ClaimType I
    Given I read testdata for the test case "TC464"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 59 Cross reference with MO State input as LegacyID for ClaimType P
    Given I read testdata for the test case "TC465"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 60 Cross reference with MO State input as NPIID and TaxID for ClaimType P
    Given I read testdata for the test case "TC466"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 61 Cross reference with MO State input as TaxID for ClaimType P
    Given I read testdata for the test case "TC467"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 62 Cross reference with MO State input as npiID for ClaimType D
    Given I read testdata for the test case "TC468"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 63 Cross reference with MO State input as LegacyID for ClaimType D
    Given I read testdata for the test case "TC469"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 64 Cross reference with MO State input as Legacy and TaxID for ClaimType D
    Given I read testdata for the test case "TC470"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 65 Cross reference with KY State input as LegacyID and NPI for ClaimType I
    Given I read testdata for the test case "TC471"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 66 Cross reference with KY State input as NPIID for ClaimType I
    Given I read testdata for the test case "TC472"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 67 Cross reference with KY State input as TaxID for ClaimType I
    Given I read testdata for the test case "TC473"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 68 Cross reference with KY State input as LegacyID for ClaimType P
    Given I read testdata for the test case "TC474"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 69 Cross reference with KY State input as NPIID and TaxID for ClaimType P
    Given I read testdata for the test case "TC475"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 70 Cross reference with KY State input as TaxID for ClaimType P
    Given I read testdata for the test case "TC476"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 71 Cross reference with KY State input as npiID for ClaimType D
    Given I read testdata for the test case "TC477"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 72 Cross reference with KY State input as LegacyID for ClaimType D
    Given I read testdata for the test case "TC478"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 73 Cross reference with KY State input as Legacy and TaxID for ClaimType D
    Given I read testdata for the test case "TC479"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 74 Cross reference with IN State input as LegacyID and NPI for ClaimType I
    Given I read testdata for the test case "TC480"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 75 Cross reference with IN State input as NPIID for ClaimType I
    Given I read testdata for the test case "TC481"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 76 Cross reference with IN State input as TaxID for ClaimType I
    Given I read testdata for the test case "TC482"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 77 Cross reference with IN State input as LegacyID and LastName for ClaimType P
    Given I read testdata for the test case "TC483"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 78 Cross reference with IN State input as NPIID and TaxID for ClaimType P
    Given I read testdata for the test case "TC484"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 79 Cross reference with IN State input as TaxID and Firstname for ClaimType P
    Given I read testdata for the test case "TC485"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 80 Cross reference with IN State input as npiID for ClaimType D
    Given I read testdata for the test case "TC486"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

   Scenario: 81 Cross reference with IN State input as LegacyID,FirstName and LastName for ClaimType D Qtest CaseID: TC-98968 
    Given I read testdata for the test case "TC487"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

   Scenario: 82 Cross reference with IN State input as Legacy and TaxID for ClaimType D Qtest CaseID: TC-98996 
    Given I read testdata for the test case "TC488"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

   Scenario: 83 Cross reference with NV State input as LegacyID and NPI for ClaimType I Qtest CaseID: I TC-98997 
    Given I read testdata for the test case "TC489"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

 Scenario: 84 Cross reference with NV State input as NPIID for ClaimType I Qtest CaseID: TC-98997
    Given I read testdata for the test case "TC490"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

    Scenario: 85 Cross reference with NV State input as TaxID for ClaimType I Qtest CaseID: TC-98998 
    Given I read testdata for the test case "TC491"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 86 Cross reference with NV State input as LegacyID for ClaimType P Qtest CaseID: TC-98999 
    Given I read testdata for the test case "TC492"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

   Scenario: 87 Cross reference with NV State input as NPIID and TaxID for ClaimType P Qtest CaseID:TC-99001 
    Given I read testdata for the test case "TC493"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

   Scenario: 88 Cross reference with NV State input as TaxID for ClaimType P Qtest CaseID: 99004
    Given I read testdata for the test case "TC494"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 89 Cross reference with NV State input as npiID for ClaimType D Qtest CaseID: TC-99006 
    Given I read testdata for the test case "TC495"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 90 Cross reference with NV State input as LegacyID for ClaimType D Qtest CaseID: TC-99007 
    Given I read testdata for the test case "TC496"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 91 Cross reference with NV State input as LegacyID and TaxID for ClaimType D Qtest CaseID: TC-99009 
    Given I read testdata for the test case "TC497"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 92 Cross reference with CA State input as LegacyID and NPI for ClaimType I Qtest CaseID: TC-99010
    Given I read testdata for the test case "TC516"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 93 Cross reference with CA State input as NPIID for ClaimType I Qtest CaseID: TC-99011  
    Given I read testdata for the test case "TC517"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 94 Cross reference with CA State input as TaxID for ClaimType I Qtest CaseID: TC-99012  
    Given I read testdata for the test case "TC518"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 95 Cross reference with CA State input as LegacyID for ClaimType P Qtest CaseID: TC-99013
    Given I read testdata for the test case "TC519"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 96 Cross reference with CT State input as LegacyID and NPI for ClaimType I Qtest CaseID: TC-99014
    Given I read testdata for the test case "TC520"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 97 Cross reference with CT State input as NPIID for ClaimType I Qtest CaseID: TC-99015 
    Given I read testdata for the test case "TC521"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 98 Cross reference with CT State input as TaxID for ClaimType I Qtest CaseID: TC-99016 
    Given I read testdata for the test case "TC522"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 99 Cross reference with CT State input as LegacyID for ClaimType P Qtest CaseID: TC-99018 
    Given I read testdata for the test case "TC523"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 100 Cross reference with CT State input as NPIID and TaxID for ClaimType P Qtest CaseID: TC-99019
    Given I read testdata for the test case "TC524"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 101 Cross reference with CT State input as TaxID for ClaimType P Qtest CaseID: TC-99020 
    Given I read testdata for the test case "TC525"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 102 Cross reference with CT State input as npiID for ClaimType D Qtest CaseID: TC-99021 
    Given I read testdata for the test case "TC526"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 103 Cross reference with CT State input as LegacyID for ClaimType D Qtest CaseID: TC-99022 
    Given I read testdata for the test case "TC527"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 104 Cross reference with CT State input as Legacy and TaxID for ClaimType D Qtest CaseID: TC-99023
    Given I read testdata for the test case "TC528"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 105 Cross reference with NH State input as LegacyID and NPI for ClaimType I Qtest CaseID: TC-99026
    Given I read testdata for the test case "TC529"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 106 Cross reference with NH State input as NPIID for ClaimType I Qtest CaseID: TC-99027 
    Given I read testdata for the test case "TC530"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 107 Cross reference with NH State input as TaxID for ClaimType I Qtest CaseID: TC-99028 
    Given I read testdata for the test case "TC531"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 108 Cross reference with NH State input as LegacyID for ClaimType P Qtest CaseID: TC-99029
    Given I read testdata for the test case "TC532"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 109 Cross reference with NH State input as NPIID and TaxID for ClaimType P Qtest CaseID: TC-99030 
    Given I read testdata for the test case "TC533"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 110 Cross reference with NH State input as TaxID for ClaimType P Qtest CaseID: TC-99031
    Given I read testdata for the test case "TC534"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 111 Cross reference with NH State input as npiID for ClaimType D Qtest CaseID: TC-99032 
    Given I read testdata for the test case "TC535"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 112 Cross reference with NH State input as LegacyID for ClaimType D Qtest CaseID: TC-99089
    Given I read testdata for the test case "TC536"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 113 Cross reference with NH State input as Legacy and TaxID for ClaimType D Qtest CaseID: TC-99090
    Given I read testdata for the test case "TC537"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 114 Cross reference with ME State input as LegacyID and NPI for ClaimType I Qtest CaseID: TC-99091
    Given I read testdata for the test case "TC538"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 115 Cross reference with ME State input as NPIID for ClaimType I Qtest CaseID:TC-99092 
    Given I read testdata for the test case "TC539"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 116 Cross reference with ME State input and lastname as invalid Qtest CaseID: TC-99093 
    Given I read testdata for the test case "TC540"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Cross Reference"

  Scenario: 117 Cross reference with ME State input as LegacyID for ClaimType P Qtest CaseID: TC-99098 
    Given I read testdata for the test case "TC541"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

   Scenario: 118 Cross reference with ME State input as NPIID and TaxID for ClaimType P Qtest CaseID: TC-99099
    Given I read testdata for the test case "TC542"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

   Scenario: 119 Cross reference with ME State input as TaxID for ClaimType P Qtest CaseID: TC-99100
    Given I read testdata for the test case "TC543"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 120 Cross reference with ME State input as npiID for ClaimType D Qtest CaseID: TC-99101 
    Given I read testdata for the test case "TC544"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 121 Cross reference with ME State with Firstname and Invalid Qtest CaseID: TC-99102 
    Given I read testdata for the test case "TC545"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Cross Reference"

  Scenario: 122 Cross reference with ME State input as Legacy and TaxID for ClaimType D Qtest CaseID: TC-99103 
    Given I read testdata for the test case "TC546"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 123 Cross reference with GA State input as TaxID and Effective Date Qtest CaseID: TC-99105 
    Given I read testdata for the test case "TC548"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

   Scenario: 124 Cross reference with VA State input as LegacyID and cancel Date Qtest CaseID: TC-99106 
    Given I read testdata for the test case "TC549"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 125 Cross reference with NY with all inputs including effective and cancel Date Qtest CaseID: TC-99107 
    Given I read testdata for the test case "TC550"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

   Scenario: 126 Cross reference with IN with npiType,LegacyID and claimType Qtest CaseID: TC-99108 
    Given I read testdata for the test case "TC601"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 127 Cross reference with ME with npiType and taxID Qtest CaseID: TC-99109
    Given I read testdata for the test case "TC602"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 128 Cross reference with NH with claimType and npiID Qtest CaseID: TC-99111
    Given I read testdata for the test case "TC603"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 129 Cross reference with KY with all input fields including npi an claimType Qtest CaseID: TC-99112 
    Given I read testdata for the test case "TC604"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 130 Cross reference with Invalid npi and claimType Qtest CaseID:  TC-99114 
    Given I read testdata for the test case "TC605"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Cross Reference"

  Scenario: 131 Cross reference State with Random value Qtest CaseID: TC-99115 
    Given I read testdata for the test case "TC404"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 132 Cross reference with All the inputs Qtest CaseID: TC-99107
    Given I read testdata for the test case "TC405"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "200"
    Then I verify the data against DB for "Cross Reference API"

  Scenario: 133 Cross reference with out state Qtest CaseID: TC-99117 
    Given I read testdata for the test case "TC406"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Cross Reference"

  Scenario: 134 Cross reference with LegacyID Invalid Qtest CaseID: TC-99121 
    Given I read testdata for the test case "TC407"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Cross Reference"

  Scenario: 135 Cross reference Input with only state Qtest CaseID: TC-99122 
    Given I read testdata for the test case "TC408"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Cross Reference"

  Scenario: 136 Cross reference with TaxID as Invalid Qtest CaseID: TC-99123
    Given I read testdata for the test case "TC409"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Cross Reference"

  Scenario: 137 Cross reference with Empty Body Qtest CaseID: TC-99124
    Given I read testdata for the test case "TC410"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Cross Reference"

  Scenario: 138 Cross reference with NPI Invalid Input Qtest CaseID: TC-99125 
    Given I read testdata for the test case "TC411"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Cross Reference"

  Scenario: 139 Cross reference with State Invalid Input Qtest CaseID: TC-99126
    Given I read testdata for the test case "TC412"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Cross Reference"

  Scenario: 140 Cross reference with All Inputs Invalid Input Qtest CaseID: TC-99127 
    Given I read testdata for the test case "TC413"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Cross Reference"

  Scenario: 141 Cross reference with Unrecognized field Qtest CaseID: TC-99128
    Given I read testdata for the test case "TC547"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Cross Reference"

  Scenario: 142 Cross reference with Invalid NPIId Qtest CaseID: TC-99125
    Given I read testdata for the test case "TC706"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Cross Reference"

  Scenario: 143 Cross reference with Invalid Status Qtest CaseID: TC-99129
    Given I read testdata for the test case "TC707"
    Given I setup basepath for "Cross Reference"
    When I make a "POST" API call for the "Token Generator API#DCN"
    Then I save the auth key
    When I make a "POST" API call for the "Cross Reference API"
    Then I verify the Status Code of the API against "400"
    Then I verify the details of the API for errorcode "400 for Cross Reference"
  