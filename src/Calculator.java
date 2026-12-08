import java.util.Scanner;

public class Calculator {

	public static void main(String[] args) {
		double n1,n2,result=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a first number");
	    n1=sc.nextDouble();	
	    System.out.println("Enter second number");
	    n2=sc.nextDouble();
	    System.out.println("1: Add   2: Sub  3: Mul  4:Div  Enter your choice ");
	    int ch=sc.nextInt();	
	    switch(ch) {
	    case 1: result= n1+n2;
	            break;
	    case 2: result= n1-n2;
        break;
	    case 3: result= n1*n2;
        break;
	    case 4: if(n2!=0)  
	    	      {result= n1/n2;
	    	      
	    	      }
	              else {
	            	  System.out.println("Divide by Zero");
	              }

	    		break;
        default: System.out.println("Invalid choice");  System.exit(0);
	    }
		// TODO Auto-generated method stub
	    
	    System.out.println("Result="+result);
	}

}
