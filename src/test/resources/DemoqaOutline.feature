@DemoQaScenarioOutline

Feature: To do demoqa login credentials

Scenario Outline: To pass valid and invalid datas in  all textbox available

Given To open firefox browser window

When To launch the website url

And To enter "<firstnameDatas>" on firstname textbox

And To enter "<lastnameDatas>" on lastname textbox

And To enter "<emailDatas>" on email textbox

And To enter "<mobileDatas>" on mobile textbox

And To enter "<cityDatas>" on city textbox

And To enter "<messageDatas>" on message textbox

And To click the send button

Then To close the application


Examples: 
|firstnameDatas|lastnameDatas|			emailDatas	  	 |   mobileDatas | 	cityDatas 	|	messageDatas |
|		Rithuva|	Aravindh | 		facebook@gmail.com	 |   9874562384	 | Mannargudi	|	Python		 |
|		Rishika|		Rama | 		rn1502@gmail.com 	 |	 7894563219  | Pattukkottai |	Java		 |
|	   Ragunath|		Mohan| 	  narthanapugal@gmail.com|	8974523978	 |  Trichy		|	Selenium	 |
|	   Narthana|  Pugalendhi |    narthanaragu@gmail.com | 	 6987542359  |	Thanjavur 	|	Cucumber	 |