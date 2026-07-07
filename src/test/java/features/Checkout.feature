Feature: checkout feature testing
@PlaceOrder
Scenario Outline: verify placeOrder for Veg 
Given User is on GreenKart HomePage
When User searched with shortname <Vegetable> and extracted actual name of product
And User adds <Units> of that product to Cart
Then Cart is having added <Units> of <Vegetable>
And Apply,PlaceOrder buttons are Available as enabled

Examples:
|Vegetable|Units|
|Car|9|
|Beet|12|