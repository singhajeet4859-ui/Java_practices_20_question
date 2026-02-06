import java.util.Scanner;
public class questions {
    public static void main(String[] args){
        q1();

    }
    
    public static void q1(){
        Scanner in=new Scanner(System.in);
        System.out.print("Enter the price: ");
        float price=in.nextFloat();
        System.out.print("Enter the quantity: ");
        int qty=in.nextInt();


        float totalBill=price*qty;
        float discount=0;
        if(totalBill>=5000){
                discount=totalBill*10/100;
        }

        else if(totalBill>=2000){
            discount=totalBill*5/100;
        }


        float discounted=totalBill-discount;
        float pay=discounted+discounted*18/100;


        System.out.println("PAYABLE Amount is: "+pay);
        in.close();

    }




    public static void q2(){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter basc salary: ");
        double Sal=sc.nextDouble();
        double hra;
        double da;
        if (Sal>=30000){
           hra=Sal*20/100;
           da=Sal*15/100;

        }
        else{
            hra=Sal*10/100;
            da=Sal*8/100;
        }
 
        double pf=Sal*12/100;
        double netSalary=Sal+hra+da-pf;
        System.out.println("Netsalary is: "+netSalary);
        sc.close();

    }
}