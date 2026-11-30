import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
	Scanner sc=new Scanner(System.in);
	int x=sc.nextInt(),p=sc.nextInt(),m=sc.nextInt();
	int a=x*p;
	if(a>=m||x>5){
	    a=a-10;
	    System.out.println("YES");
	}
	else{
	     System.out.println("NO");
	}

	}
}
