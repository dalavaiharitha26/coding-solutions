import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
	        Scanner sc=new Scanner(System.in);
	        int a=sc.nextInt(),b=sc.nextInt(),c=sc.nextInt();
	        int sum=a+b+c;
	        if(sum>=120&&a>=35&&b>=35&&c>=35){
	           System.out.println("PASS");  
	        }
	        else{
	                System.out.println("FAIL");  
	        }
	}
}
