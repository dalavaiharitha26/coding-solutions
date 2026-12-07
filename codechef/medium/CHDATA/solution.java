import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc=new Scanner(System.in);
		int f=sc.nextInt(),c=sc.nextInt(),g=sc.nextInt();
		int cost=c*g;
		if(cost>f){
            System.out.println("A");
	}else if(cost<f){
	    System.out.println("B");
	}else{
	    System.out.println("equal");
	}
}
}
