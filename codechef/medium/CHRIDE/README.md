# CHRIDE

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Ferris Wheel Rides

Chef wants to take  **$X$**  rides on a Ferris wheel. Each ride costs  **$P$**  coins. If Chef takes  **5 or more**  rides,  **one ride is free**. Chef has  **$M$**  coins.

Can Chef take all $X$ rides?

### Input Format

A single line containing three space-separated integers $X$, $P$ and $M$.

### Output Format

Print  **`YES`**  if Chef can take all $X$ rides, otherwise print  **`NO`**. Print in  **uppercase**.

### Constraints
- $1 \le X \le 100$
- $1 \le P \le 100$
- $0 \le M \le 10000$
### Sample 1:
Input
Output

```
3 10 30
```

```
YES
```

### Explanation:

Fewer than 5 rides, so no free ride. The cost is $3 \cdot 10 = 30$, and Chef has $30$ coins.

### Sample 2:
Input
Output

```
4 20 70
```

```
NO
```

### Explanation:

Fewer than 5 rides, so no free ride. The cost is $4 \cdot 20 = 80$, which is more than $70$.

### Sample 3:
Input
Output

```
6 10 50
```

```
YES
```

### Explanation:

Chef takes 6 rides, so one is free. He pays for $5$ rides: $5 \cdot 10 = 50$, and he has $50$ coins.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-30T15:06:47.304Z  

```java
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
	if(x>=5){
	        a=a-p;
	}
	 if(a<=m){
	  System.out.println("YES");
	}else{
	    	  System.out.println("NO");
	}
     }
	}


```

---

[View on CodeChef](https://www.codechef.com/problems/CHRIDE)