Feature: Coffee Cart Test
    Feature for Coffee Cart Test

#COFFEE HOME PAGE FUNCTION
#TC-001
    Scenario: customer add menu to cart
        Given customer enters coffee home page
        When customer clicking menu to add to cart
        Then menu should be added to cart
#TC-002
    Scenario: customer remove selected menu by total bar
        Given customer enters coffee home page
        And customer clicked add menu to cart
        And customer hover at total bar
        When customer click remove selected menu
        Then the menu should be removed
#TC-003
    Scenario: customer select Three menu to get discount promotion menu
        Given customer enters coffee home page
        When customer select Three menu to cart
        Then discount promotion menu should pop up on display
#TC-004
    Scenario: customer clicking add discount menu to cart
        Given customer enters coffee home page
        And customer selected three menu to cart
        When customer clicking add discount menu
        Then discount menu should be added to cart
#TC-005
    Scenario: customer clicking deny discount menu
        Given customer enters coffee home page
        And customer selected three menu to cart
        When customer clicking deny discount menu
        Then pop up promotion discount menu should hidden and no discount menu in cart
#TC-006
    Scenario: cart button should show number of selected menu correctly
        Given customer enters coffee home page
        And customer selected three menu to cart
        And customer added discount menu to cart
        Then cart button should show number of selected menu correctly
#TC-007
    Scenario: customer clicking cart button
        Given customer enters coffee home page
        When customer clicking cart button
        Then customer should nevigate to cart page
#TC-008
    Scenario: total price should be calculated correctly
        Given customer enters coffee home page
        And customer selected three menu to cart
        And customer added discount menu to cart
        Then total price should be calculated correctly

#CART PAGE FUNCTION
#TC-009
    Scenario: customer clicking add more item button
        Given customer enters coffee home page
        And customer added same menu two time
        And customer clicked cart button
        When customer clicking add more item button
        Then selected menu should be added one 
#TC-010
    Scenario: customer clicking decrease item button
        Given customer enters coffee home page
        And customer added same menu two time
        And customer clicked cart button
        When customer clicking decrease item button
        Then selected menu should be decrease one
#TC-011
    Scenario: customer clicking remove selected menu
        Given customer enters coffee home page
        And customer added same menu two time
        And customer clicked cart button
        When customer clicking remove selected menu
        Then selected menu should be removed

#TOTAL BAR FUNCTION
#TC-012
    Scenario: customer clicking total bar
        Given customer enters coffee home page
        And customer selected three menu to cart
        And customer added discount menu to cart
        When customer clicking total bar
        Then payment details should pop up on display
#TC-013
    Scenario: customer field valid information and check receive updates messages
        Given customer enters coffee home page
        And customer selected three menu to cart
        And customer added discount menu to cart
        And customer clicked total bar
        When customer field "testuser" "test@gmail.com" valid information and check receive updates messages
        Then success messages should show on display
#TC-014
    Scenario: customer field valid information and dose not check receive updates messages
        Given customer enters coffee home page
        And customer selected three menu to cart
        And customer added discount menu to cart
        And customer clicked total bar
        When customer field "testuser" "test@gmail.com" valid information and dose not check receive updates messages
        Then success messages should show on display
#TC-015
    Scenario Outline: customer field invalid information and click submit
        Given customer enters coffee home page
        And customer selected three menu to cart
        And customer added discount menu to cart
        And customer clicked total bar
        When customer field some "<name>" name or "<email>" email information and click submit
        Then payment details display should visible
        Examples: 
        | name | email |
        |  | test@gmail.com |
        | testuser | |
        |  |  |
        | testuser | testgmail.com |
        | testuser | @gmail |
        | testuser | @gmail.com |
        | testuser | testuser |