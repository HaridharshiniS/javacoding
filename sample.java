1.sum of elements

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        int a = obj.nextInt();
        int b = obj.nextInt();
        System.out.println("The sum is " + sum(a, b));
    }
    public static int sum(int a, int b) {
        return a + b; 
    }
}


2.greater number

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        int a = obj.nextInt();
        int b = obj.nextInt();
        System.out.println("The greater is " + greater(a, b));
    }
    public static int greater(int a, int b) {
        if(a>b) return a ; 
        else return b;
    }
}


3.is_even

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.println("enter number");
        int a = obj.nextInt();
        
        System.out.println(" " + is_even(a));
    }
    public static boolean is_even(int a){
        if(a%2==0) return true ; 
        else return false;
    }
}


4.square of number

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.println("enter number");
        int a = obj.nextInt();
        
        System.out.println("the square of number :" + square(a));
    }
    public static int square(int a){
        return a*a;
       
    }
}


5.factorial

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.println("enter number");
        int a = obj.nextInt();
        
        System.out.println("the factorial of number :" + factorial(a));
    }
    public static int factorial(int a){
        int fact=1;
        for(int i=1;i<=a;i++){
            
         fact=fact*i;
        }
        return fact;
       
    }
}


6.pallindrome

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter a word:");
        String a = obj.nextLine();  
    
        a = a.toLowerCase();  
        if (pallindrome(a)) {
            System.out.println(a + " is a palindrome.");
        } else {
            System.out.println(a + " is not a palindrome.");
        }

        
    }
    public static boolean pallindrome(String a) {
        boolean flag = true;  
        for (int i = 0; i < a.length() / 2; i++) {
            if (a.charAt(i) != a.charAt(a.length() - i - 1)) {
                flag = false;
                break; 
            }
        }

        return flag; 
    }
}


7.area of rectangle

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        int a = obj.nextInt();
        int b = obj.nextInt();
        System.out.println("The area of rectangle is " + area(a, b));
    }
    public static int area(int a, int b) {
         return a*b ; 
        
    }
}

8.reverse String

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter a word:");
        String a = obj.nextLine();  
        System.out.println("The reverse of the entered word is: " + string_reverse(a));
    }
    public static String string_reverse(String a) {
        String reversedStr = "";
        for (int i = 0; i < a.length(); i++) {
            reversedStr = a.charAt(i) + reversedStr;
        }
        return reversedStr; 
    }
}

9.vowel count

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter a word:");
        String a = obj.nextLine();  
        System.out.println("The vowel count in the entered word: " + vowel(a));
    }
    public static int vowel(String a) {
        int count = 0;
        for (int i = 0; i < a.length(); i++) {
            char c = Character.toLowerCase(a.charAt(i)); 
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                count++; 
            }
        }
        return count; 
    }
}


10.smallest of three

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.println("enter three number");
        int a = obj.nextInt();
        int b = obj.nextInt();
        int c = obj.nextInt();
        
        System.out.println("The smallest of three is " + smallest(a,b,c));
    }
    public static int smallest(int a, int b,int c) {
         if(a<b&&a<c) return a; 
         else if(b<a&&b<c) return b;
         else return c;
        
    }
}


11.prime number

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter a number:");
        int a = obj.nextInt();

        if (prime(a)) {
            System.out.println("The entered number " + a + " is a prime number.");
        } else {
            System.out.println("The entered number " + a + " is not a prime number.");
        }
    }
public static boolean prime(int a) {
        if (a <= 1) {
            return false; 
        }

        int count = 0;
        for (int i = 1; i <= a; i++) {
            if (a % i == 0) {
                count++;
            }
        }
        return count == 2;
    }
}


12.fibonacci sequence

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        int n = obj.nextInt();
        System.out.println("The Fibonacci series is:");
        printFibonacci(n);
    }
    public static void printFibonacci(int n) {
        int a = 0, b = 1, c;

        for (int i = 1; i <= n; i++) {
            System.out.print(a + "\t"); 
            c = a + b; 
            a = b; 
            b = c; 
        }
    }
}


13.sum of digit

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter a number:");
        int a = obj.nextInt();

        System.out.println("the sum of digit is "+sumdigit(a));
    }
public static int sumdigit(int a) {
        int sum=0;
        while(a>0){
            sum+=a%10;
            a/=10;
            }
        return sum ;
    }
}


14.power 

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.println("enter two number");
        int a = obj.nextInt();
        int b = obj.nextInt();
        power(a,b);
        }
    public static void power(int a, int b) {
         double c =Math.pow(a, b);
         System.out.println("the result is "+(int)c);
         
        
    }
}



15.pallindrome

import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int n,a,rev=0;
        n=obj.nextInt();
        a=n;
        while(n>0){
            rev=(rev*10)+(n%10);
            n/=10;
        }
        if(a==rev){
            System.out.println("pallindrome\n");
        }
        else{
            System.out.println("Not a pallindrome");
        }
    }
}

16.Strig split

import java.util.Scanner;

class Main {

    public static void printWords(String s) {
        
        for (String val : s.split(" ")) {
            System.out.println(val);
        }
    }

    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in); 
        System.out.println("Enter a sentence: ");
        String str = obj.nextLine(); 
        
        printWords(str); 
        obj.close(); 
    }
}

17.Find Maximum

import java.util.Scanner;

class Main {

    public static void findMinMax() {
        Scanner obj = new Scanner(System.in);


        
        int n = obj.nextInt();


        if (n <= 0) {
            System.out.println("Invalid input. Number of elements must be greater than 0.");
            return;
        }


        int[] a = new int[n];


        System.out.println("Enter the elements:");
        for (int i = 0; i < n; i++) {
            a[i] = obj.nextInt();
        }


        int max = a[0];
        int min = a[0];


        for (int i = 1; i < n; i++) {
            if (a[i] > max) {
                max = a[i];
            }
            if (a[i] < min) {
                min = a[i];
            }
        }

        
        System.out.println("Maximum value: " + max);
        System.out.println("Minimum value: " + min);

        obj.close(); 
    }

    public static void main(String[] args) {
        findMinMax(); 
    }
}

18.Factorial

import java.util.Scanner;

class Main {

    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = obj.nextInt();

        int fact = 1;
        for (int i = 1; i <= n; i++) { 
            fact *= i; 
        }

        System.out.println("The factorial of the number is: " + fact);
    }
}

19.Sum of numbers

import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int n = scanner.nextInt();
        int first = 0, second = 1;
        int count = 0;
        while (count < n) {
            System.out.print(first + " ");
            int next = first + second;
            first = second;
            second = next;
            count++;
        }
    }
}

20.vowel count

public class Main{    
    public static void main(String[] args) {    
        int vCount = 0, cCount = 0;    
        String str = "This is a really simple sentence";    
        str = str.toLowerCase();    
        for(int i = 0; i < str.length(); i++) {    

            if(str.charAt(i) == 'a' || str.charAt(i) == 'e' || str.charAt(i) == 'i' || str.charAt(i) == 'o' || str.charAt(i) == 'u') {    
                   vCount++;    
            }    
             
        }    
        System.out.println("Number of vowels: " + vCount);    

    }    
}   

21.sum of array

import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int n=obj.nextInt();
        int a[]=new int[n];
        int sum=0;
        for(int i=1;i<=n;i++){
            sum+=i;
        }
        System.out.println(""+sum);

    }
}

22. maximum value

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.print("Enter the n value :");
        int n = obj.nextInt();
        int a[] = new int[n];
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            
            a[i] = obj.nextInt();
            if (max < a[i]) {
                max = a[i];
            }
        }

        System.out.println("Maximum value: " + max);
    }
}

23.count even

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.print("Enter the n value :");
        int n = obj.nextInt();
        int a[] = new int[n];
        int count=0;
	for (int i = 0; i < n; i++) {
            a[i] = obj.nextInt();
            if (a[i]%2==0) {
                count++;
            }
        }

        System.out.println("the count of even number is: " +count);
    }
}


24.reverse an array

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n = obj.nextInt();
        int[] a = new int[n];
        System.out.println("Enter the array elements:");
        for (int i = 0; i < n; i++) {
            a[i] = obj.nextInt();
        }
        int start=0,end = n - 1;
        while (start < end) {
            int temp = a[start];
            a[start] = a[end];
            a[end] = temp;
            start++;
            end--;
        }
        System.out.print("Reversed array: ");
        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
       }
}

25.Target number

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n = obj.nextInt();
        int[] a = new int[n];
    System.out.println("Enter the target number");
        int t=obj.nextInt();

        System.out.println("Enter the array elements:");
        for (int i = 0; i < n; i++) {
            a[i] = obj.nextInt();
        }
        for(int i=0;i<n;i++){
    if(t==a[i]){
        System.out.println("true");
    }
    }
    }
    }

26.frequency of number

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n = obj.nextInt();
        int[] a = new int[n];
        System.out.println("Enter the target number");
        int t=obj.nextInt();
        int count=0;
        System.out.println("Enter the array elements:");
        for (int i = 0; i < n; i++) {
            a[i] = obj.nextInt();
        }
        for(int i=0;i<n;i++){
    if(t==a[i]){
        count++;
    }
    }
    System.out.println("Frequency of number :"+count);
    }
    }

27.odd sum

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n = obj.nextInt();
        int[] a = new int[n];
        int sum=0;
        System.out.println("Enter the array elements:");
        for (int i = 0; i < n; i++) {
            a[i] = obj.nextInt();
            if(a[i]%2!=0){
                sum+=a[i];
            }
        }
        System.out.println("the odd sum :"+sum);
        
    }
    }


28.minimum value

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.print("Enter the n value :");
        int n = obj.nextInt();
        int a[] = new int[n];
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            
            a[i] = obj.nextInt();
            if (min >a[i]) {
                min = a[i];
            }
        }

        System.out.println("Minimum value: " + min);
    }
}

29.negative count

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n = obj.nextInt();
        int[] a = new int[n];
        int count=0;
        System.out.println("Enter the array elements:");
        for (int i = 0; i < n; i++) {
            a[i] = obj.nextInt();
            if(a[i]<0){
                count++;
            }
            
        }
        System.out.println("the negative count is :"+count);
        
    }
    }


30.length of array

public class Main {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        System.out.println("The length of the array is: " + arr.length);
    }
}


31.second largest

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.print("Enter the n value: ");
        int n = obj.nextInt();
         if (n < 2) {
            System.out.println("Array must have at least two elements.");
            return;
        }
        int[] arr = new int[n];
        System.out.println("Enter the array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = obj.nextInt();
        }
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            if (arr[i] > largest) {
                secondLargest = largest;
                largest = arr[i];
            } else if (arr[i] > secondLargest && arr[i] != largest) {
                secondLargest = arr[i];
            }
        }
         if (secondLargest == Integer.MIN_VALUE) {
            System.out.println("No second largest element found (all elements may be equal).");
        } else {
            System.out.println("The second largest element is: " + secondLargest);
        }

    }
}

32.Arithmetic operator

import java.util.*;
class main {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int a,b,c;
        a=obj.nextInt();
        b=obj.nextInt();
        c=obj.nextInt();
        int result=a+b*c;
        System.out.println("the result is "+result);
    }
}

33.multiplication

import java.util.*;
class main {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int n,b,c;
        n=obj.nextInt();
        b=n*n;
        c=b*n;
        System.out.println("the square is "+b);
        System.out.println("the cube is "+c);
    }
}

34.Quotient/Remainder
import java.util.*;
class main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        int a = obj.nextInt();
        int b = obj.nextInt();
        int q = a / b;
        int r = a % b;
         System.out.println("Quotient is: " + q);
        System.out.println("Remainder is: " + r);
        }
    }


35.Double

import java.util.*;
class main {
    public static void main(String[] args) {
         int num=10;
         num *=2;
         System.out.println("the result of double is "+num);
    }
}

36.Concatenation

import java.util.*;
class main {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String a,b,c;
        a=obj.nextLine();
        b=obj.nextLine();
        c=a+=b;
        System.out.println("The concatenation of string is : "+c);
    }
}


37.Largest among Two

import java.util.*;
class main {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int a,b;
        a=obj.nextInt();
        b=obj.nextInt();
        if(a>b){
            System.out.println("greater is "+a);
        }
        else if(b>a){
            System.out.println("greater is "+b);
        }
                else {
            System.out.println("number is equal");
        }
    }
}

38.Check number are equal

import java.util.*;
class main {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int a,b;
        a=obj.nextInt();
        b=obj.nextInt();
        if(a==b){
            System.out.println("The numbers are equal");
        }
       else {
            System.out.println("The numbers are not equal");
        }
    }
}


39.find number in range

import java.util.*;
class main {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int a,b;
        a=obj.nextInt();
       
        if(a>=1 && a<=1000){
            System.out.println("The number is in range ");
        }
       else {
            System.out.println("The number is not in range");
        }
    }
}

40.boolean

import java.util.*;
class main {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        boolean a,b,c;
        a=obj.nextBoolean();
        b=obj.nextBoolean();
        c=obj.nextBoolean();
       
        if((a&&b)||c){
            System.out.println("the condition is true ");
        }
       else {
            System.out.println("The condition is not true");
        }
    }
}





41.Bitwise operators:

import java.util.*;
class main {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int a,b,c,d,e;
        a=obj.nextInt();
        b=obj.nextInt();
        c=a&b;
        d=a|b;
        e=a^b;
        System.out.println("AND Operation is "+c);
        System.out.println("OR Operation is "+d);
        System.out.println("XOR Operation is "+e);
       }
}

42.left shift

import java.util.*;
class main {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int a,c;
        a=obj.nextInt();
        c=a<<3;
        System.out.println("result is  "+c);
        
       }
}

43.Ternary operator:

import java.util.*;
class main {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int a;
        a=obj.nextInt();
        System.out.println((a%2==0)?"the number is even":"the number is odd");
        }
}

44.greater of two

import java.util.*;
class main {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int a,b,c;
        a=obj.nextInt();
        b=obj.nextInt();
        c=(a>b)?a:b;
        System.out.println("the greater is "+c);
        }
}


45.Unary operators:

import java.util.*;
class main {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int a,b,c,d;
        a=obj.nextInt();
        int e=a;
        b=++a;
        c=--e;
        System.out.println("the increment is "+b);
        System.out.println("the decrement is "+c);
        }
}

46.negation

import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        boolean a;
        a = obj.nextBoolean();
        a =!a;
        System.out.println("Negation is " + a);
    }
}

47.input

import java.util.*;
class hari{
public static void main(String args[]){
int a;
Scanner obj=new Scanner(System.in);
a=obj.nextInt();
System.out.println("you entered:"+a);
}
}

50.length

import java.util.*;
class main{
public static void main(String []args){
String a;
int b;
Scanner obj=new Scanner(System.in);
a=obj.nextLine();
b=a.length();
System.out.print("" +a);
System.out.println(" Length:" +b);
}
}


51.sum

import java.util.*;
class main{
public static void main(String []args){

int a,b;
Scanner obj=new Scanner(System.in);
a=obj.nextInt();
b=obj.nextInt();
int c=a+b;
System.out.println(""+c);
}
}

52.input

import java.util.*;
class main{
public static void main(String []args){

int a,b,c;
Scanner obj=new Scanner(System.in);
a=obj.nextInt();
b=obj.nextInt();
c=obj.nextInt();

System.out.println(""+a);
System.out.println(""+b);
System.out.println(""+c);
}
}

53.float

import java.util.*;
class main{
public static void main(String []args){
float a;
Scanner obj=new Scanner(System.in);
a=obj.nextFloat();
System.out.printf("%.2f",a);
}
}

54.ascii

import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        char ch = obj.next().charAt(0);
        int as = (int) ch;
        System.out.println("ASCII value of " + ch + " is " + as);
        }
}


55.split

import java.util.*;
public class Main {
    public static void main(String[] args) {
        String sentence ;
        Scanner obj=new Scanner(System.in);
        sentence=obj.nextLine();
        String[] words = sentence.split(" ");
                for (String word : words) {
            System.out.println(word);
        }
    }
}


56.string

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
       
        String input = obj.nextLine().trim();  
        String[] names = input.split(" ");

        String firstName = names[0]; 
        String lastName = names[names.length - 1]; 
        System.out.println("First Name: " + firstName);
        System.out.println("Last Name: " + lastName);

    }
}


57.split sentence

import java.util.*;
public class Main {
    public static void main(String[] args) {
        String sentence ;
        Scanner obj=new Scanner(System.in);
        sentence=obj.nextLine();
        String[] words = sentence.split(" ");
                for (String word : words) {
            System.out.println(word);
        }
    }
}

                                                             
58. number find

import java.util.*;
class Main {
    public static void main(String[] args) {
       Scanner obj=new Scanner(System.in);
       int a;
        a=obj.nextInt();
        if(a>=1){
            System.out.println("number is positive "+a);
        }
       if(a<1){
            System.out.println("number is negative "+a);
       }
       if(a==0){
            System.out.println("number is zero "+a);
       }
    }
}


59.leap year

import java.util.*;
class Main {
    public static void main(String[] args) {
       Scanner obj=new Scanner(System.in);
       int a;
        a=obj.nextInt();
        if(a%4==0){
            if(a%100!=0){
            System.out.println("is leap year "+a);
        }
        }
        if(a%100==0&&a%400==0){
            System.out.println("is leap year "+a);
        }
        if(a%4!=0&&a%400!=0)
{
    System.out.println("is not leap year "+a);
}        
    }
}


60.voting

import java.util.*;
class Main {
    public static void main(String[] args) {
       Scanner obj=new Scanner(System.in);
       int a;
        a=obj.nextInt();
        if(a>=18){
           
            System.out.println("eligible for voting");
        }
        
        if(a<18){
            System.out.println("not eligible for voting");
        }
    }
}



61.is else condition


import java.util.*;
class Main {
    public static void main(String[] args) {
       Scanner obj=new Scanner(System.in);
       int a;
        a=obj.nextInt();
        if(a%2==0){
           
            System.out.println("number is even");
        }
        
        else{
            System.out.println("number is odd");
        }
    }
}


62.find maximum


import java.util.*;
class Main {
    public static void main(String[] args) {
       Scanner obj=new Scanner(System.in);
       int a,b;
        a=obj.nextInt();
        b=obj.nextInt();
        if(a>b){
           
            System.out.println("maximum number is "+a);
        }
        
        else{
            System.out.println("maximum number is "+b);
        }
    }
}


63.qualifies


import java.util.*;
class Main {
    public static void main(String[] args) {
       Scanner obj=new Scanner(System.in);
       int a,b;
        a=obj.nextInt();
        if(a>=40){
           
            System.out.println("qualifies for discount");
        }
        
        else{
            System.out.println("not qualifies for discount");
        }
    }
}


64.else if

import java.util.*;
class Main {
    public static void main(String[] args) {
       Scanner obj=new Scanner(System.in);
       int a;
        a=obj.nextInt();
        if(a>=80){
           
            System.out.println("grade A");
        }
        if(a>=70){
           
            System.out.println("grade B");
        }
        
        if(a>=60){
           
            System.out.println("grade C");
        }
        else{
            System.out.println("grade D");
        }
    }
}


65.find triangle

import java.util.*;
class Main {
    public static void main(String[] args) {
       Scanner obj=new Scanner(System.in);
       int a,b,c;
        a=obj.nextInt();
        b=obj.nextInt();
        c=obj.nextInt();
        if(a==b&&b==c){
           
            System.out.println("triangle is equilateral");
        }
       else if(a==b||b==c||c==a){
           
            System.out.println("triangle is Isosceles.");
        }
        
       
        else{
            System.out.println("triangle is Scalene");
        }
    }
}


66.find senior


import java.util.*;
class Main {
    public static void main(String[] args) {
       Scanner obj=new Scanner(System.in);
       int a;
        a=obj.nextInt();
        if(a<10){
           
            System.out.println("child");
        }
        else if(a>=15&&a<=18){
           
            System.out.println("teen");
        }
        
       else if(a>=18&&a<=40)
        {
            System.out.println("adult");
        }
        else{
            System.out.println("senior");
        }
    }
}



67.for loop

import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.print("Enter n value  :");
        int n = obj.nextInt();
        for(int i=1;i<=n;i++){
            System.out.println(""+i);
        }
    }
}
  

68.factorial

import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.print("Enter n value  :");
        int n = obj.nextInt();
        int fact=1;
        for(int i=1;i<=n;i++){
            fact*=i;
        }
        System.out.println("factorial "+fact);
    }
}
    

69.even number

import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.print("Enter n value  :");
        int n = obj.nextInt();
       
        for(int i=1;i<=n;i++){
           if(i%2==0){
               System.out.print("  "+i);
           }
        }
       
    }
}
     

70.multiplicaion

import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.print("Enter n value  :");
        int n = obj.nextInt();
       
        for(int i=1;i<=12;i++){
           System.out.println(n+ " x " + i + " = " + (n * i));
        }
       
    }
}
    

71.divide(3)

class Main {
    public static void main(String[] args) {
        int n=50;
       
        for(int i=1;i<=n;i++){
            if(i%3==0){
           continue;
        }
        System.out.println(i);
       
    }
}

}
    

72.While loop

class Main {
    public static void main(String[] args) {
        int i = 1; 
        int sum = 0; 
        while (i <= 100) {
            sum += i;
            i += 2;
        }

        
        System.out.println("Sum of odd number " + sum);
    }
}

73.reverse number

import java.util.*;
class Main {
    public static void main(String[] args) {
         Scanner obj=new Scanner(System.in);
         int n,rev=0; 
        n=obj.nextInt();
        
        while(n>0) {
            rev=(rev*10)+(n%10);
            n/=10;
        }
        System.out.println("reverse number " + rev);
    }
}

74.count

import java.util.*;
class Main {
    public static void main(String[] args) {
         Scanner obj=new Scanner(System.in);
         int n,rev=0; 
        n=obj.nextInt();
        int c=0;
        while(n>0) {
            
            n/=10;
            c++;
        }
        System.out.println("count is " + c);
    }
}


75.series

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        int n =obj.nextInt();
        int first = 0, second = 1;
        System.out.println("series");
        while (first <= n) {
            System.out.print(first + " ");
            int next = first + second;
            first = second;
            second = next;
        }
        }
}


76.negative number

import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);

        while (true) {
            System.out.println("Enter number: ");
            int n = obj.nextInt(); 
            if (n < 0) {
                System.out.println("Negative number ");
                break; 
            }
            System.out.println(" " + n); 
        }

        }
}



77.do while

import java.util.Scanner;

public class ExitProgram {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input;

        do {
            System.out.print("Enter a value: ");
            input = scanner.nextLine();
        } while (!input.equalsIgnoreCase("exit"));

        System.out.println("Program terminated.");
        scanner.close();
    }
}

78.sum

import java.util.Scanner;

public class ExitProgram {
    public static void main(String[] args) {
        Scanner x = new Scanner(System.in);
        int n, sum = 0;
do {
            System.out.print("Enter a number : ");
            n = x.nextInt();

            if (n != 0) {
                sum += n;
            }

        } while (n != 0);

        System.out.println("The sum is: " + sum); 
        
    }
}

79.geometric sequence


import java.util.*;

public class Main{
    public static void main(String[] args) {
        Scanner obj= new Scanner(System.in);
        System.out.print("Enter the first term of the sequence: ");
        int firstTerm =obj.nextInt();
        System.out.print("Enter the common ratio: ");
        int ratio =obj.nextInt();
        int term = firstTerm, count = 1;
        System.out.println("The first 20 terms of geometric sequence are:");
        do {
            System.out.print(term + " ");
            term *= ratio;
            count++;
        } while (count <= 20);

}


80.negative number

import java.util.Scanner;

public class Countdown {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.print("Enter a starting number: ");
        int number =obj.nextInt();

        do {
            System.out.println(number);
            number--;
        } while (number >= 0);

        
    }
}


81.average

import java.util.Scanner;

public Main{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int sum = 0, count = 0, num;

        do {
            System.out.print("Enter a number (-1 to stop): ");
            num = scanner.nextInt();
            if (num != -1) {
                sum += num;
                count++;
            }
        } while (num != -1);

        if (count > 0) {
            double average = (double) sum / count;
            System.out.println("The average is: " + average);
        } else {
            System.out.println("No numbers were entered.");
        }

        scanner.close();
    }
}



82.mixed loop 

import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.print("Enter n value  :");
        int c=0;
        int n = obj.nextInt();
        if(n<=1){
            System.out.println("not prime");
        }
        else{
        for(int i=1;i<=n;i++){
            if(n%i==0){
                c++;
                break;
            }
            
        }
        if(c==2){
            System.out.println("prime");
        }
        else{
            System.out.println("not prime");
        }
        }
    }
}


83.prime


class Main {
    public static void main(String[] args) {
        int c = 0;
        int n = 100;  
        if (n <= 1) {
            System.out.println("not prime");
        } else {
            for (int i = 1; i <= n; i++) {
                if (n % i == 0) {
                    System.out.print(i + " ");
                    c++;
                }
            }
            
            if (c == 2) {
                System.out.println("\nprime");
            } else {
                System.out.println("\nnot prime");
            }
        }
    }
}


84.*pattern


import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of rows : ");
        int n = scanner.nextInt();
        for (int i = 1; i <= n; i++) 
            for (int j = i; j < n; j++) {
                System.out.print(" ");
            }
           
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("*");
            }
            
            System.out.println();
        }
         for (int i = n - 1; i >= 1; i--) {
           for (int j = n; j > i; j--) {
                System.out.print(" ");
            }
            
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("*");
            }
           System.out.println();
        }

       
    }
}


85.GCD

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int a = scanner.nextInt();
        System.out.print("Enter the second number: ");
        int b = scanner.nextInt();
         while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        System.out.println("GCD of the two numbers is: " + a);
        scanner.close();
    }
}

86.function reverseWords(str) {
   
    let wordsArray = str.split(" ");
    
   
    let reversedArray = wordsArray.reverse();
    
   
    let reversedString = reversedArray.join(" ");
    
    return reversedString;
}


console.log(reverseWords("hello world this is a test"));

87.function doubleAndSum(arr) {
   
    let sum = arr.reduce((total, num) => total + num * 2, 0);
    
    return sum;
}


console.log(doubleAndSum([1, 2, 3, 4])); 

88.function filterAndSquare(arr) {
   
    let evenNumbers = arr.filter(num => num % 2 === 0);
    
    
    let squaredNumbers = evenNumbers.map(num => num * num);
    
    return squaredNumbers;
}


console.log(filterAndSquare([7, 8, 9, 10])); 

89.function sumEvenNumbers(arr) {
    let sum = 0;
    
   
    for (let num of arr) {
        if (num % 2 === 0) {
            sum += num;
        }
    }
    
    return sum;
}


console.log(sumEvenNumbers([1, 2, 3, 4, 5, 6])); 

90.function capitalizeVowels(str) {
    
    const vowels = ['a', 'e', 'i', 'o', 'u'];

   
    let result = '';
    
    for (let char of str) {
      
        if (vowels.includes(char.toLowerCase())) {
            result += char.toUpperCase();
        } else {
            
            result += char;
        }
    }
    
    return result;
}


console.log(capitalizeVowels("javascript")); 

91.function findFirstNegative(arr) {
   
    for (let i = 0; i < arr.length; i++) {
        if (arr[i] < 0) {
            return i; 
}
    }
    
    
    return -1;
}
console.log(findFirstNegative([4, 2, 1, -3, 5, -1])); 

92.function generatePattern(n) {
    let pattern = '';
    
    for (let i = 1; i <= n; i++) {
        
        pattern += '*'.repeat(i) + '\n';
    }
    
    return pattern.trim(); 
}


console.log(generatePattern(3));


93.function duplicateArray(arr) {
    let result = [];
    arr.forEach(num => {
        result.push(num, num);
    });
    return result;
}


console.log(duplicateArray([1, 2, 3]));

 94.function expandString(str) {
    let result = '';
    
    for (let i = 0; i < str.length; i += 2) {
        let char = str[i];
        let count = parseInt(str[i + 1]);
        
        for (let j = 0; j < count; j++) {
            result += char;
        }
    }
    
    return result;
}


console.log(expandString("a3b2"));

95.function countCharOccurrences(str, char) {
    let count = 0;
    
    for (let i = 0; i < str.length; i++) {
        if (str[i] === char) {
            count++;
        }
    }
    
    return count;
}


console.log(countCharOccurrences("hello world", "l")); 

96.Fibonacci series

import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        int num, a = 0, b = 1, c;
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the number of terms:");
        num = in.nextInt();
        System.out.println("Fibonacci Series:");
        
        for (int i = 0; i < num; i++) {
            System.out.print(a + " ");
            c = a + b;
            a = b;
            b = c;
        }
    }
}

97.Armstrong 

import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int originalNumber = scanner.nextInt();

        int num = originalNumber;
        int result = 0;
        int digits = String.valueOf(num).length();

        while (num > 0) {
            int digit = num % 10;
            result += Math.pow(digit, digits);
            num /= 10;
        }

        if (result == originalNumber) {
            System.out.println(originalNumber + " is an Armstrong number.");
        } else {
            System.out.println(originalNumber + " is not an Armstrong number.");
        }
    }
}

98.right rotate an array

import java.util.Scanner;

public class RotateArrayRight {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i < n; i++)
            arr[i] = sc.nextInt();
        int k = sc.nextInt();
        k = k % n;

        reverse(arr, 0, n - 1);
        reverse(arr, 0, k - 1);
        reverse(arr, k, n - 1);

        for(int num : arr)
            System.out.print(num + " ");
    }

    public static void reverse(int[] arr, int start, int end) {
        while(start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
}

99.pascalsTriangle

import java.util.Scanner;

public class triangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt(); 

        for (int i = 0; i < rows; i++) {
            // Print spaces for triangle shape
            for (int space = 0; space < rows - i - 1; space++) {
                System.out.print("  ");
            }

            int num = 1;
            for (int j = 0; j <= i; j++) {
                System.out.print(num + "   ");
                num = num * (i - j) / (j + 1);
            }
            System.out.println();
        }
    }
}


100.remove duplicate

import java.util.Scanner;

public class RemoveDuplicates {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();  
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            if (result.indexOf(String.valueOf(ch)) == -1) {
                result.append(ch);
            }
        }

        System.out.println("String after removing duplicates:");
        System.out.println(result);
    }
}








































































 









































































































































