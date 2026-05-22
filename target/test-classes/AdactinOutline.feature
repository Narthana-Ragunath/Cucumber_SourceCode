@AdactinOutline

Feature: To do Adactin Hotel login functionalities for multiple times

Scenario Outline: To pass valid and invalid for username and password

Given To use firefox browser  

When To launch the Adactin app url

And To fill values "<usernameDatas>" in desired name textbox

And To fill values "<passwordDatas>" in desired password textbox

And To click the button to enter 

Then To close the Adactin browser

Examples: 
|    usernameDatas  | passwordDatas	|
| 	harrypotter		|  janedoe@12  	|
| hermionegranger   |  johndoe@19  	|
| 	ronaldweasley	|	lisa@1208  	|
| 	rn15021992		| RaguNarthu1502|