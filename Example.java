import java.util.Scanner;
 class Example{
	public static void main(String args[]){
		Scanner input=new Scanner(System.in);
               System.out.println("===================================================================================   ");
               System.out.println("__          __  _                             _          _ __  __            _       "); 
               System.out.println("\\ \\        / / | |                           | |        (_)  \\/  |          | |            "); 
               System.out.println(" \\ \\  /\\  / /__| | ___ ___  _,__,___   ___   | |_ ___    _| \\  / | __,_ _,__| |_                  ");
               System.out.println("  \\ \\/  \\/ / _ \\ |/ __/ _ \\|  _   _ \\ / _ \\  | __/ _ \\  | | |\\/| |/ _  |  __| __|             ");
               System.out.println("   \\  /\\  /  __/ | (_| (_) | | | | | |  __/  | || (_) | | | |  | | (_| | |  | |_                   "); 
               System.out.println("    \\/  \\/ \\___|_|\\___\\___/|_| |_| |_|\\___|   \\__\\___/  |_|_|  |_|\\__,_|_|   \\__|             ");
               







                System.out.println("===================================================================================   ");

                
                 System.out.print("Enter the Customer Phone Number - ");
		 String Number=input.nextLine();
                System.out.println();
                  System.out.println();
               System.out.print("Enter the Customer Name - ");
		 String Name=input.nextLine();
                 System.out.println();
                  System.out.println();

             System.out.println("===================================================================================   ");
                  System.out.print("Basmathi Qty(Kg) -  ");
                  int Basmathi=input.nextInt();
                  System.out.println();
                  
                  System.out.print("Dhal Qty(Kg) -  ");
                  int Dhal=input.nextInt();
                  System.out.println();

                  System.out.print("Sugar Qty(Kg) -  ");
                  int Sugar=input.nextInt();
                  System.out.println();


                  System.out.print("Highland Qty -  ");
                  int Highland=input.nextInt();
                  System.out.println();


                  System.out.print("Yoghurt Qty -  ");
                  int Yoghurt=input.nextInt();
                  System.out.println();


                  System.out.print("Flour Qty(Kg) -  ");
                  int Flour=input.nextInt();
                  System.out.println();


                  System.out.print("Soap Qty -  ");
                  int Soap=input.nextInt();
                   System.out.println();


                       double Total = Basmathi*250.00+ Dhal *180.00+ Sugar*150.00+Highland*1200.00+Yoghurt*50.00+Flour*120.00+Soap*160.00;
                                    double Discount = Total * 10/ 100;
                                    double price = Total - Discount;










                 
                 
                 System.out.println( " +---------------------------------------------------------------------------------------------------------------------+   ");
                 System.out.println( " |                                                                                                                     |   ");
                 System.out.println( " |                                __  __            ______ __________                                                  |   ");
                 System.out.println( " |                           (_) |  \\/  |    /\\    |  __  \\__   ____|                                                  |   ");
                 System.out.println( " |                            _  |      |   /  \\   | |__)  | | |                                                       |   ");
                 System.out.println( " |                           | | | \\  / |  / /\\ \\  |      /  | |                                                       |   ");
                 System.out.println( " |                           | | | |\\/| | /      \\ |  _   \\  | |                                                       |   ");
                 System.out.println( " |                           | | | |  | |/ ______ \\| | \\   \\ | |                                                       |   ");
                 System.out.println( " |                           |_| |_|  |_/_/      \\_\\_|  \\ __\\|_|                                                       |   ");                                  
                 System.out.println( " |                                225,Galle Road,Panadura.                                                             |   ");               
                 System.out.println( " |                                                                                                                     |   ");
                 System.out.println( " +---------------------------------------------------------------------------------------------------------------------+   ");
                 System.out.println( " |                                        Tel  :   "      + Number + "                                                          |   ");
                 System.out.println( " |                                        Name :    "      + Name + "                                                           |   ");
                 System.out.println( " +--------------------------+------------------+--------------------------+--------------------------------------------+   ");
                  System.out.println(" |                          |   Qty            |  Unit price              |         Price                              |    ");
                  System.out.println(" +--------------------------+------------------+--------------------------+--------------------------------------------+   ");
                System.out.printf( "|%-20s| %-24d | %-30f | %-40f | ", "#Basmathi",Basmathi,250.0,(Basmathi*250.0)); 
		System.out.println("+--------------------------+------------------+--------------------------+--------------------------------------------+");
                System.out.printf( "|%-20s| %-24d | %-30f | %-40f | ", "#Dhal",Dhal,180.0,(Dhal*180.0)); 
		System.out.println("+--------------------------+------------------+--------------------------+--------------------------------------------+");
                System.out.printf( "|%-20s| %-24d | %-30f | %-40f | ", "#Sugar",Sugar,150.0,(Sugar*150.0)); 
		System.out.println("+--------------------------+------------------+--------------------------+--------------------------------------------+");
                System.out.printf( "|%-20s| %-24d | %-30f | %-40f | ", "#Highland",Highland,1200.0,(Highland*1200.0)); 
		System.out.println("+--------------------------+------------------+--------------------------+--------------------------------------------+");
                System.out.printf( "|%-20s| %-24d | %-30f | %-40f | ", "#Yoghurt",Yoghurt,50.0,(Yoghurt*50.0)); 
		System.out.println("+--------------------------+------------------+--------------------------+--------------------------------------------+");
                System.out.printf( "|%-20s| %-24d | %-30f | %-40f | ", "#Flour",Flour,120.0,(Basmathi*120.0)); 
		System.out.println("+--------------------------+------------------+--------------------------+--------------------------------------------+");
                System.out.printf( "|%-20s| %-24d | %-30f | %-40f | ", "#Soap",Soap,160.0,(Soap*160.0)); 
		System.out.println("+--------------------------+------------------+--------------------------+--------------------------------------------+");


                  System.out.println(" +--------------------------+------------------+--------------------------+--------------------------------------------+   ");                                                                                                            
                  System.out.println(" |                                             |      Total               |" +  Total   +                             "|   ");                                             
                  System.out.println(" |                                             + -------------------------+--------------------------------------------+  ");
                  System.out.println(" |                                             |       Discount(10%)      |" +   Discount +                         "  |   ");
                  System.out.println(" |                                             +--------------------------+--------------------------------------------+  ");
                  System.out.println(" |                                             |        Price             | " +  price  +                           "  |   ");
                  System.out.println(" +---------------------------------------------+--------------------------+--------------------------------------------+   ");  

                                 

           
          System.out.print("Enter the cash amount : ");
double cash = input.nextDouble();

int change = (int) (cash - price);

String border = "+----------------+----------------+";

System.out.println(border);
System.out.printf("|%-16s|%16.1f|%n", "Net Amount", price);
System.out.println(border);
System.out.printf("|%-16s|%16.1f|%n", "Cash", cash);
System.out.println(border);
System.out.printf("|%-16s|%16d|%n", "Change", change);
System.out.println(border);

int a,b,c,d,e,f,g,h,i,j,k,l,m;
a=change/5000;
change=change%5000;
b=change/2000;
change=change%2000;
c=change/1000;
change=change%1000;
d=change/500;
change=change%500;
e=change/100;
change=change%100;
f=change/50;
change=change%50;
g=change/20;
change=change%20;
h=change/10;
change=change%10;
i=change/5;
change=change%5;
j=change/2;
change=change%2;
k=change/1;
change=change%1;
m=i+j+k;
l=j+k+a+b+c+d+e+f+g+h;




String bordern = "+----------------|----------------+" ;
System.out.println(bordern);
System.out.printf(" |%-16s|%-16s|%n ","Value","No ");
System.out.println(bordern);
System.out.printf(" |%-16s|%16s|%n ","Rs.5000",a );
System.out.println(bordern);
System.out.printf(" |%-16s|%16s|%n ","Rs.2000",b);
System.out.println(bordern);
System.out.printf(" |%-16s|%16s|%n ","Rs.1000",c);
System.out.println(bordern);
System.out.printf(" |%-16s|%16s|%n ","Rs.500",d);
System.out.println(bordern);
System.out.printf(" |%-16s|%16s|%n ","Rs.100",e);
System.out.println(bordern);
System.out.printf(" |%-16s|%16s|%n ","Rs.50",f);
System.out.println(bordern);
System.out.printf(" |%-16s|%16s|%n ","Rs.20",g);
System.out.println(bordern);
System.out.printf(" |%-16s|%16s|%n ","Rs.10",h);
System.out.println(bordern);
System.out.printf(" |%-16s|%16s|%n ","Rs.5",i);
System.out.println(bordern);
System.out.printf(" |%-16s|%16s|%n ","Rs.2",j);
System.out.println(bordern);
System.out.printf(" |%-16s|%16s|%n ","Rs.1",k);
System.out.println(bordern);
System.out.printf(" |%-16s|%16s|%n ","No of Notes",l);
System.out.println(bordern);
System.out.printf(" |%-16s|%16s|%n ","No of coins",m);
System.out.println(bordern);
 System.out.println(" --------------------------------------------------------------------------------------------------------------------   ");
System.out.println("                                         THANK YOU FOR SHOPPING WITH US                                                  ");
System.out.println(" --------------------------------------------------------------------------------------------------------------------   ");




}












}
