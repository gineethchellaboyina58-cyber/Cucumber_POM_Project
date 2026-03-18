@tag
Feature: Stock Accounting management

 Background: Successful Login
		Given AS i user in Login Page
		When I enter Username "admin" and Password "master"
		Then Dashboard page should be Displayed
@Stock_Item_Page
 Scenario Outline: As I user enter multiple stock items
		When user navigate to stock item page
		And enter all the stock items with "<Stockname>","<Pprice>","<Sprice>","Notes"
		Then verify all the items added successfully
		When close browser
		  Examples:
				| Stockname  | Pprice | Sprice | Notes    |
				| Tata       | 85000  |  90000 | EV_ITEMS |
				| MG         | 95000  |  90000 | EV_ITEMS |
				| KIA        | 75000  |  80000 | EV_ITEMS |
				

@Supplier_Page
 Scenario Outline: As I User fill all supplier details
		When user navigate to the supplier page
		And fill all the supplier details with "<Name>", "<Address>", "<City>", "<Country>", "<Person>", "<Phone>", "<Email>", "<Mobile>", "<Notes>"
		Then verify all the supplier details added successfully
		When close browser
		 Examples:
		 		| Name      | Address | City    | Country | Person | Phone      | Email          | Mobile     | Notes |
		        | Dell Corp | Street 1| New York| USA     | John   | 1234567890 | dell@test.com  | 9876543210 | High  |
		        | Dell Corp | Street 1| New York| USA     | John   | 1234567890 | dell@test.com  | 9876543210 | High  |
		        | Dell Corp | Street 1| New York| USA     | John   | 1234567890 | dell@test.com  | 9876543210 | High  |
		        | Dell Corp | Street 1| New York| USA     | John   | 1234567890 | dell@test.com  | 9876543210 | High  |
		        


@Customer_Page
 Scenario Outline: As I user fill all the customer details
			When user navigate to the customer page
			And fill all the customer details with "<CName>", "<CAddress>", "<CCity>", "<CCountry>", "<CPerson>", "<CPhone>", "<CEmail>", "<CMobile>", "<CNotes>"
			Then verify all the customer details added successfully
			When close browser
			Examples:
					| CName     | CAddress | CCity  | CCountry| CPerson| CPhone     | CEmail         | CMobile    | CNotes|
			        | Dell Corp | Street 1| New York| USA     | John   | 1234567890 | dell@test.com  | 9876543210 | High  |
			        | Dell Corp | Street 1| New York| USA     | John   | 1234567890 | dell@test.com  | 9876543210 | High  |
			        | Dell Corp | Street 1| New York| USA     | John   | 1234567890 | dell@test.com  | 9876543210 | High  |
			        | Dell Corp | Street 1| New York| USA     | John   | 1234567890 | dell@test.com  | 9876543210 | High  |
			        
		



		