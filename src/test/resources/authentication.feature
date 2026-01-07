Feature: Authentication Feature

  As a user having an account, i want to connect to Shopin with multiple credentials


@OCT-6754
  Scenario Outline: Authentication with valid credential

    Given User is on website page "https://shop-in.ovh/"
    And User clicks on myAccount
    When User enters a valid username "<username>" and a valid password "<password>" and clicks enter
    Then User should be redirected to secure page with "<username>"

    Examples:
      | username |password       |
      |amira     |amirabenahmed01|
      |amira     |amirabenahmed01hhhhh|





