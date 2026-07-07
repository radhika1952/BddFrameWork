Feature:Searching feature of Products check
@searchFeature
Scenario Outline: verify search feature
Given User is on GreenKart HomePage
When User searched with shortname <Vegetable> and extracted actual name of product
Then User searched with same shortname <Vegetable> in offers page to check if proudct exists
Examples:
|Vegetable|
|Tom|
|Beet|


