
public class TopFiveSalesmenScript {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TopFive();
	}
	
	
	
	public static void TopFive()
	{
		Salesman[] allSalesmen = new Salesman[20];
		Salesman Jordie = new Salesman("Jordie",68.36);
		allSalesmen[0] = Jordie;
		Salesman Bob = new Salesman("Bob",40.36);
		allSalesmen[1] = Bob; 
		Salesman Rob = new Salesman("Rob",41.36);
		allSalesmen[2] = Rob;
		Salesman John = new Salesman("John",45.36);
		allSalesmen[3] = John;
		Salesman Robert = new Salesman("Robert",40.36);
		allSalesmen[4] = Robert;
		Salesman Liam = new Salesman("Liam",67.36);
		allSalesmen[5] = Liam;
		Salesman Casey = new Salesman("Casey",90.36);
		allSalesmen[6] = Casey;
		Salesman Doug = new Salesman("Doug",21.36);
		allSalesmen[7] = Doug;
		Salesman Parker = new Salesman("Parker",4.36);
		allSalesmen[8] = Parker;
		Salesman Taylor = new Salesman("Taylor",74.36);
		allSalesmen[9] = Taylor;
		Salesman Jackie = new Salesman("Jackie",101.36);
		allSalesmen[10] = Jackie;
		Salesman Tanner = new Salesman("Tanner",53.36);
		allSalesmen[11] = Tanner;
		Salesman Patrick = new Salesman("Patrick",28.36);
		allSalesmen[12] = Patrick;
		Salesman Troy = new Salesman("Troy",17.36);
		allSalesmen[13] = Troy;
		Salesman Peter = new Salesman("Peter",69.36);
		allSalesmen[14] = Peter;
		Salesman Matthew = new Salesman("Matthew",140.36);
		allSalesmen[15] = Matthew;
		Salesman Richard = new Salesman("Richard",32.36);
		allSalesmen[16] = Richard;
		Salesman Edward = new Salesman("Edward",9.36);
		allSalesmen[17] = Edward;
		Salesman Peyton = new Salesman("Peyton",31.36);
		allSalesmen[18] = Peyton;
		Salesman William = new Salesman("William",50.36);
		allSalesmen[19] = William;
		
		
		Salesman[] topFive = new Salesman[5];
		//Fill topFive with empty variables
		for(int i = 0; i < topFive.length; i++)
		{
			Salesman make = new Salesman("", -1);
			topFive[i] = make;
			topFive[i].name = "";
			topFive[i].revenue = -1;
		}
		
		//Look for highest revenues
		for(int i = 0; i < allSalesmen.length; i++)
		{
			if(allSalesmen[i].revenue > topFive[topFive.length - 1].revenue)
			{
				topFive[topFive.length - 1].name = allSalesmen[i].name;
				topFive[topFive.length - 1].revenue = allSalesmen[i].revenue;
				
				for(int j = topFive.length - 1; j > 0; j--)
				{
					if(topFive[j].revenue > topFive[j-1].revenue)
					{
						Salesman temp = new Salesman(topFive[j-1].name, topFive[j-1].revenue); 
						topFive[j-1] = topFive[j];
						topFive[j] = temp; 
					}
				}
				
			}
		}
		System.out.println("The top five salesmen are, in order: " + topFive[0].name + ", " + topFive[1].name + ", " + topFive[2].name + ", " + topFive[3].name + ", and " + topFive[4].name + ".");
	}
	

}
