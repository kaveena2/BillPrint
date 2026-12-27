import java.util.*;
class BillPrint{
	public static void main(String [] args){
		System.out.println("================================================================================");
		System.out.println("__          __  _                           _          _ __  __            _                                                                        "); 
		System.out.println("\\ \\        / / | |                         | |        (_)  \\/  |          | |                                                                      ");
		System.out.println(" \\ \\  /\\  / /__| | ___ ___  _ __ ___  __   | |_ ___    _| \\  / | __ _ _ __| |_                                       ");
		System.out.println("  \\ \\/  \\/ /  _\\ |/ __/ _ \\|  _   _ \\/ _ \\ | __/ _ \\  | | |\\/| |/ _  |  __| __|                                     ");
		System.out.println("   \\  /\\  /  __/ | (_| (_) | | | | | | __/ | || (_) | | | |  | | (_| | |  | |_                                                   ");
		System.out.println("    \\/  \\/ \\___|_|\\___\\___/|_| |_| |_|\\___| \\__\\___|  |_|_|  |_|\\__ _|_|   \\__|                   ");     
		System.out.println("                                                                                                                                                                                               ");    
		System.out.println("=================================================================================");       
		Scanner input=new Scanner(System.in);

		 System.out.print("Enter Customer Phone NO : "); 
  		 String customerPhoneNo = input.nextLine(); 
   
  		 System.out.println(); 
 
   
  //Get User Name 
 		 System.out.print("Enter Customer Name : "); 
 		 String customerName = input.nextLine(); 
   
  
		System.out.println("\n================================================================================== \n"); 

		System.out.print("\nBasmathi Qty(Kg) : "); 
  int basamthiQTY = input.nextInt(); 
     
  System.out.print("\nDhal Qty(Kg) : "); 
  int dhalQTY = input.nextInt(); 
   
  System.out.print("\nSugar Qty(Kg) : "); 
  int sugarQTY = input.nextInt(); 
   
  System.out.print("\nHighland Qty : "); 
  int highlandQTY = input.nextInt(); 
   
  System.out.print("\nYoghurt Qty : "); 
  int YoghurtQTY = input.nextInt(); 
   
  System.out.print("\nflour Qty : "); 
  int flourQTY = input.nextInt(); 
   
  System.out.print("\nSoap Qty : "); 
  int SoapQTY = input.nextInt(); 
   
  System.out.println(); 

   //Fix Price 
  double basmathiPrice = 250.00; 
  double dhalPrice = 180.00; 
  double sugarPrice = 150.00; 
  double highlandPrice = 1200.00; 
  double YoghurtPrice = 520.00; 
  double flourPrice = 340.00; 
  double SoapPrice = 190.00; 
   
 //calculate item total price 
 
   
  double basmathiTotal = 125 * 10; 
  double dhalTotal = dhalPrice * dhalQTY; 
  double sugarTotal = sugarPrice * sugarQTY; 
  double highlandTotal = highlandPrice * highlandQTY; 
  double YoghurtTotal = YoghurtPrice * YoghurtQTY; 
  double flourTotal = flourPrice * flourQTY; 
  double SoapTotal = SoapPrice * SoapQTY; 
   
  //Calculate Total 
  double total = basmathiTotal + dhalTotal + sugarTotal + highlandTotal + YoghurtTotal + flourTotal + SoapTotal; 
   
  //Calculate Discount;   
  double discount = total * 0.1; 

   
  //calculate price 
  double price = total - discount; 
   
  System.out.println("+------------------------------------------------------------------+"); 
  System.out.println("|                 _   __   __           _____ _______              |");  
  System.out.println("|                (_) |  \\ /  |    /\\   |  __ \\__   __|             |"); 
  System.out.println("|                 _  | \\   / |   /  \\  | |__) | | |                |"); 
  System.out.println("|                | | | |\\ /| |  / /\\ \\ |  _  /  | |                |"); 
  System.out.println("|                | | | |   | | / ____ \\| | \\ \\  | |                |"); 
  System.out.println("|                |_| |_|   |_|/_/    \\_\\_|  \\_\\ |_|                |"); 
  System.out.println("|                     225,Galle Road,Panadura.                     |"); 
  System.out.println("|                                                                  |"); 

  System.out.println("+------------------------------------------------------------------+"); 
  System.out.printf("|                            #Tel  :%-31s| \n",customerPhoneNo); 
  System.out.printf("|                            #Name :%-31s| \n",customerName); 
  System.out.println("+------------------------------------------------------------------+"); 
  System.out.println("|              |    QTY     |     Unit Price   |         Price     |"); 
  System.out.println("+------------------------------------------------------------------+"); 
  System.out.printf ("|   #Basmathi  |    %-8d|      %-11.2f|       %-13.2f|\n",basamthiQTY, basmathiPrice, basmathiTotal); 
   
  System.out.printf ("|   #Dhal      |    %-8d|      %-11.2f|       %-13.2f|\n",dhalQTY, dhalPrice, dhalTotal); 
   
  System.out.printf ("|   #Sugar     |    %-8d|      %-11.2f|       %-13.2f|\n",sugarQTY, sugarPrice, sugarTotal); 
   
 
  System.out.printf ("|   #Highland  |    %-8d|      %-11.2f|       %-13.2f|\n",highlandQTY, highlandPrice, highlandTotal); 
   
  System.out.printf ("|   #Yoghurt   |    %-8d|      %-11.2f|       %-13.2f|\n",YoghurtQTY, YoghurtPrice, YoghurtTotal); 
   
  System.out.printf ("|   #flour     |    %-8d|      %-11.2f|       %-13.2f|\n",flourQTY, \flourPrice, flourTotal); 
   
  System.out.printf ("|   #Soap      |    %-8d|      %-11.2f|       %-13.2f|\n",SoapQTY,SoapPrice, SoapTotal); 
   
  System.out.println("+------------------------------------------------------------------+"); 
   
  System.out.printf("|                           |  Total          |    %-16.2f|\n",total); 
  System.out.println("+--------------------------+-----------------+---------------------+"); 
  System.out.printf("|                           |  Discount(10%%)  |    %-16.2f|\n",discount); 
  System.out.println("+--------------------------+-----------------+---------------------+"); 
  System.out.printf("|                           |  Price          |    %-16.2f|\n",price); 
  System.out.println("+------------------------------------------------------------------+"); 
   
  System.out.println('\n'); 
   
  System.out.print("Enter Cash Amount : "); 
  double cash = input.nextDouble(); 
   
  int change = (int) (cash - price); 
   
   
  System.out.println("+----------------+------------------+"); 
  System.out.printf ("|   %-13s|     %-13.2f|\n","Net Amount", price); 
  System.out.println("+----------------+------------------+"); 
  System.out.printf ("|   %-13s|     %-13.2f|\n","Cash", cash); 
  System.out.println("+----------------+------------------+"); 
  System.out.printf ("|   %-13s|     %-13d|\n","Change", change); 
  System.out.println("+----------------+------------------+"); 
   
  System.out.println('\n'); 

   //change calculation 
   
  //change = 5500 
  int r_5000 = change / 5000; // (5500 / 5000 = 1) 
  change = change % 5000; // (5500%5000 = 500) 
   
  //change = 500 
 
   
  int r_2000 = change / 2000; //( 500 / 2000 = 0) 
  change = change % 2000; // (500%2000 = 500) 
 
  //chnage = 500 
  int r_1000 = change / 1000;  
  change = change % 1000;  
   
  int r_500 = change / 500;  
  change = change % 500;  
   
  int r_100 = change / 100;  
  change = change % 100;  
   
  int r_50 = change / 50;  
  change = change % 50;  
   
  int r_20 = change / 20; 
    
  change = change % 20; //-> change % =  20; 
   
  int r_10 = change / 10;  
  change = change % 10;  
   
  int r_5 = change / 5;  
  change = change % 5;  
   
  int r_2 = change / 2;  
  change = change % 2;  
   
  int r_1 = change / 1;  
  change = change % 1;  
   
  int noOfCoins = r_5 + r_2 + r_1; 
  int noOfNotes = r_5000 + r_2000 + r_1000 + r_500 + r_100 + r_50 + r_20 + r_10;  
   
    System.out.println("+----------------+------------------+"); 
  System.out.printf ("|   %-13s|     %-13s\n|","Value", "NO"); 
  System.out.println("+----------------+------------------+"); 
  System.out.printf ("|   %-13s|     %-13d|\n","Rs 5000", r_5000); 
  System.out.println("+----------------+------------------+"); 
  System.out.printf ("|   %-13s|     %-13d|\n","Rs 2000", r_2000); 
  System.out.println("+----------------+------------------+"); 
  System.out.printf ("|   %-13s|     %-13d|\n","Rs 1000", r_1000); 
 
  System.out.println("+----------------+------------------+"); 
  System.out.printf ("|   %-13s|     %-13d|\n","Rs 500", r_500); 
  System.out.println("+----------------+------------------+"); 
  System.out.printf ("|   %-13s|     %-13d|\n","Rs 100", r_100); 
  System.out.println("+----------------+------------------+"); 
  System.out.printf ("|   %-13s|     %-13d|\n","Rs 50", r_50); 
  System.out.println("+----------------+------------------+"); 
  System.out.printf ("|   %-13s|     %-13d|\n","Rs 20", r_20); 
  System.out.println("+----------------+------------------+"); 
  System.out.printf ("|   %-13s|     %-13d|\n","Rs 10", r_10); 
  System.out.println("+----------------+------------------+"); 
  System.out.printf ("|   %-13s|     %-13d|\n","Rs 5", r_5); 
  System.out.println("+----------------+------------------+"); 
  System.out.printf ("|   %-13s|     %-13d|\n","Rs 2", r_2); 
  System.out.println("+----------------+------------------+"); 
  System.out.printf ("|   %-13s|     %-13d|\n","Rs 1", r_1); 
  System.out.println("+----------------+------------------+"); 
  System.out.printf ("|   %-13s|     %-13d|\n","No Of Notes", noOfNotes); 
  System.out.println("+----------------+------------------+"); 
  System.out.printf ("|   %-13s|     %-13d|\n","No of Coins", noOfCoins); 
  System.out.println("+----------------+------------------+"); 
   
  System.out.println('\n'); 

   
	

  
   


	}              

}