import java.util.*;
import java.math.*;
public class vending_machine {
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        int cokecaine= 100;
        int limca= 67;
        int pepsinogen= 41;
        int fin=0;
        do{System.out.println("please choose 1 for cokecaine, 2 for limca, 3 for pepsinogen; please pay cash in full or higher amount. lower amount may result in error.");
        int choice=sc.nextInt();
        switch(choice){
            case 1:
                System.out.println("you chose cokecaine, please pay enter cash, price=100rs");
                double price1= sc.nextDouble();
                double diff1= price1-cokecaine;
                double abs1= Math.abs(diff1);
                if(cokecaine>price1){
                    System.out.println("more cash requires, amt to be paid: "+abs1);



                }
                else{
                    System.out.println("purchase valid, enjoy your cokecaine");
                    System.out.println("here is your change back"+diff1);
                }
                break;
            case 2:
                System.out.println("you chose limca, please pay enter cash, price=67rs");
                double price2= sc.nextDouble();
                double diff2= price2-limca;
                double abs2= Math.abs(diff2);
                if(limca>price2){
                    System.out.println("more cash requires, amt to be paid: "+abs2);

                }
                else{
                    System.out.println("purchase valid, enjoy your limca");
                    System.out.println("here is your change back"+diff2);
                }
                break;
            case 3:
                System.out.println("you chose pepsinogen, please pay enter cash, price=41rs");
                double price3= sc.nextDouble();
                double diff3= price3-pepsinogen;
                double abs3= Math.abs(diff3);
                if(pepsinogen>price3){
                    System.out.println("more cash requires, amt to be paid: "+abs3);

                }
                else{
                    System.out.println("purchase valid, enjoy your pepsinogen");
                    System.out.println("here is your change back"+diff3);
                }
                break;
            default:
                System.out.println("please try again.");

        }

        System.out.println("(1)do you want to continue shopping or (2)exit with your product");
         fin= sc.nextInt();
        switch(fin){
            case 1:
                System.out.println("welcome back");
                break;
            case 2:
                System.out.println("you have exited the sodabot, enjoy or goods");
                break;
            default:
                System.out.println("error try again");
        }
        }while(fin == 1);
    }
}
