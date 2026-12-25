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

  
   


	}              

}