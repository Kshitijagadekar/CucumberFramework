Feature: Search and Place the order for Products
@OfferPage
Scenario Outline: Search Experience for product search in both home and offer page

Given User is on GreenCart Landing page
When user search with shortname <Name> and extracted actual name of product
Then user search for <Name> same shortname in offer page 
And validate product name in offer page matches with Landing Page

Examples:
| Name |
| Tom  |
| Beet |