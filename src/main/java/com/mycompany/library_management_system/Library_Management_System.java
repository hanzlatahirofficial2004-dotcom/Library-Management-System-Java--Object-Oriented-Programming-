/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.library_management_system;

/**
 *
 * @author Boss
 */

import java.util.*;
 interface  Library
{
     
    void Display_Info();
    void Apply_Discount(double percentage);
    void Check_Expensive();
    
   
}

class Books implements Library
{
    String Name;
    String Author;
    int Pages;
    Double Price;
    Double Discounted_Price;
    char Character;
    int Digits;
    int Counting;
    
    void First_Screen()
    {
        System.out.println("Hi Hanzi....! Welcome To The Library");
    }
    
    void Second_Screen()
    {
        System.out.println("How Can I Help You Hanzi....? ");
    }
    
    void SetCharacter(char c)
    {
        Character = c;
    }
    
    
    void SetDigits(int d)
    {
        Digits = d;
    }
    
    
    void SetCounting(int C)
    {
        Counting = C;
    }
    
    
    
   
    Books(String n , String a , int p , double pr)
    {
      Name = n;
      Author = a;
      Pages = p;
      Price = pr;
    }
    
    public void Display_Info()
    {
       System.out.println("The Name Of The Book Is : " + Name); 
       System.out.println("The Author Of The Book Is : " + Author); 
       System.out.println("The Pages Of The Book Is : " + Pages); 
       System.out.println("The Price Of The Book Is : " + Price); 
        
    }
    public void Apply_Discount(double percentage)
    {
       double Discount = Price * percentage /100;
       Discounted_Price = Price - Discount;
       System.out.println("The Price After The Dic=scounted Price Of The Book Is : " + Discounted_Price);
    }
  public void Check_Expensive()
  {
     if(Discounted_Price>1000)  
     {
         System.out.println("This Book Is Expensive Because Its Price"
                 + " Is More Than 1000 After All the Discount");
     }
     else
     {
         System.out.println("This Book is Not Expensive Because The Price "
                 + "Of The Book After the Discount Is Less Than The 1000");
     }
  }
    
}

class Magazines implements Library
{
    String Name;
    String Author;
    int Pages;
    Double Price;
    Double Discounted_Price;
    
    Magazines(String n , String a , int p , double pr)
    {
      Name = n;
      Author = a;
      Pages = p;
      Price = pr;
    }
    
    public void Display_Info()
    {
       System.out.println("The Name Of The Magazine Is : " + Name); 
       System.out.println("The Author Of The Magazine Is : " + Author); 
       System.out.println("The Pages Of The Magazine Is : " + Pages); 
       System.out.println("The Price Of The Magazine Is : " + Price); 
        
    }
    public void Apply_Discount(double percentage)
    {
       double Discount = Price * percentage /100;
       Discounted_Price = Price - Discount;
       System.out.println("The Price After The Dicscounted Price Of The Magazine Is : " + Discounted_Price);
    }
  public void Check_Expensive()
  {
     if(Discounted_Price>1000)  
     {
         System.out.println("This Magazine Is Expensive Because Its Price"
                 + " Is More Than 1000 After All the Discount");
     }
     else
     {
         System.out.println("This Magazine is Not Expensive Because The Price "
                 + "Of The Magazine After the Discount Is Less Than The 1000");
     }
  }
    
}


class Articles implements Library
{
    String Name;
    String Author;
    int Pages;
    Double Price;
    Double Discounted_Price;
    
    Articles(String n , String a , int p , double pr)
    {
      Name = n;
      Author = a;
      Pages = p;
      Price = pr;
    }
    
    public void Display_Info()
    {
       System.out.println("The Name Of The Article Is : " + Name); 
       System.out.println("The Author Of The Article Is : " + Author); 
       System.out.println("The Pages Of The Article Is : " + Pages); 
       System.out.println("The Price Of The Article Is : " + Price); 
        
    }
    public void Apply_Discount(double percentage)
    {
       double Discount = Price * percentage /100;
       Discounted_Price = Price - Discount;
       System.out.println("The Price After The Dicscounted Price Of The Article Is : " + Discounted_Price);
    }
  public void Check_Expensive()
  {
     if(Discounted_Price>1000)  
     {
         System.out.println("This Article Is Expensive Because Its Price"
                 + " Is More Than 1000 After All the Discount");
     }
     else
     {
         System.out.println("This Article is Not Expensive Because The Price "
                 + "Of The Article After the Discount Is Less Than The 1000");
     }
  }
    
}
public class Library_Management_System {

    public static void main(String[] args) {
Scanner Hanzla = new Scanner(System.in);
ArrayList <Books> B = new ArrayList<>();

System.out.println("Enter The Digit That You Want To Create the List Of The Book : ");
int d = Hanzla.nextInt();

for(int i=0; i<d; i++)
{
    
    System.out.println("The Data Of The :  " + i+1+" Book Is : ");
    System.out.println("Enter The Name Of The Book Is : ");
    String name = Hanzla.next();
    
    System.out.println("Enter The Name Of The Author Of The Book Is : ");
    String Author = Hanzla.next();
    
    System.out.println("Enter The Pages Of The Book Is : ");
    int Page = Hanzla.nextInt();
    
    System.out.println("Enter The Price Of The Book Is : ");
    int price = Hanzla.nextInt();
    
    B.add(new Books(name , Author , price, Page));
    
}




ArrayList <Magazines> M = new ArrayList<>();

System.out.println("Enter The Digit That You Want To Create the List Of The Magazine : ");
 int b = Hanzla.nextInt();
 
 for(int i=0; i<b; i++)
{
    
   System.out.println("The Data Of The :  " + i+1+" Magazine Is : ");
     
    System.out.println("Enter The Name Of The MagazineIs : ");
    String name = Hanzla.next();
    
    System.out.println("Enter The Name Of The Author Of The Magazine Is : ");
    String Author = Hanzla.next();
    
    System.out.println("Enter The Pages Of The Magazine Is : ");
    int Page = Hanzla.nextInt();
    
    System.out.println("Enter The Price Of The Magazine Is : ");
    int price = Hanzla.nextInt();
    
    M.add(new Magazines(name , Author , price, Page));
    
}
 
 
 
 
 ArrayList <Articles> A = new ArrayList<>();

 System.out.println("Enter The Digit That You Want To Create the List Of The Article : ");
 int c = Hanzla.nextInt();

for(int i=0; i<c; i++)
{
    
   System.out.println("The Data Of The :  " + i+1+" Article Is : ");
     
    System.out.println("Enter The Name Of The Article : ");
    String name = Hanzla.next();
    
    System.out.println("Enter The Name Of The Author Of The Article Is : ");
    String Author = Hanzla.next();
    
    System.out.println("Enter The Pages Of The Article Is : ");
    int Page = Hanzla.nextInt();
    
    System.out.println("Enter The Price Of The Article Is : ");
    int price = Hanzla.nextInt();
    
    A.add(new Articles(name , Author , price, Page));
    
}

Books Sample = new Books("OOP" , "Hanzla" , 890 , 1240);

Magazines m = new Magazines ("OOP" , "Hanzla" , 890 , 1240);

Articles  a = new Articles("OOP" , "Hanzla" , 890 , 1240);
Sample.First_Screen();
Sample.Second_Screen();

System.out.println("Kindly Press A For Mainmenu Of The Library ");
System.out.println("Kindly Press B  For Order Something From Library ");
System.out.println("Kindly Press C For  Exit From the Library ");

char V = Hanzla.next().charAt(0);
Sample.SetCharacter(V);



if(V=='A')
{
  System.out.println("If You Wants To Take Some Information From Library "
          + "Kindly Press The Digits From The Following List");
  System.out.println("Kindly Press 1 For The Getting The Book's Related Data ");
  System.out.println("Kindly Press 2 For The Getting The Magazine's Related Data ");
  System.out.println("Kindly Press 3 For The Getting The Article's  Related Data ");
 
  
 System.out.println("Kindly Enter The Digit Here : ");
  int X = Hanzla.nextInt();
Sample.SetDigits(X);

if(X==1)
{
  for(Library C :B)
{
  C.Display_Info();
  C.Apply_Discount(20);
  C.Check_Expensive();
}  
}

else if(X==2)
{
  for(Library Z :M)
{
  Z.Display_Info();
  Z.Apply_Discount(20);
  Z.Check_Expensive();
}  
}

else if(X==3)
{
 for(Library W :A)
{
  W.Display_Info();
  W.Apply_Discount(20);
  W.Check_Expensive();
}   
}

else
{
    System.out.println("Kindly Enter The Digits From 1-3 Above");
}
  
}


else if(V=='B')
{
    System.out.println("What's You Wants To Order Hanzi From Library...? ");
    
    System.out.println("Kindly Press 1 For Ordering The Book From Library");
    System.out.println("Kindly Press 2 For Ordering The Magazine From Library");
    System.out.println("Kindly Press 3 For Ordering The Article From Library");

int n = Hanzla.nextInt();
Sample.SetCounting(n);

if(n==1)
{
    System.out.println("Your Book Is Ordered And "
            + "The Detailed About The Book Is Following");
    
    for(Library C :B)
{
  C.Display_Info();
  C.Apply_Discount(20);
  C.Check_Expensive();
}  
 
}

else if(n==2)
{
    System.out.println("Your Following Magazine Is Ordered And "
            + "The Detailed About The Magazine Is Following");
    
   for(Library Z :M)
{
  Z.Display_Info();
  Z.Apply_Discount(20);
  Z.Check_Expensive();
}   
 
}

else if(n==3)
{
    System.out.println("Your Following Article Is Ordered And"
            + " The Detailed About The Article Is Following");
    
   for(Library W :A)
{
  W.Display_Info();
  W.Apply_Discount(20);
  W.Check_Expensive();
}   
 
}

else
{
    System.out.println("Kindly Enter The Accurate Counting"
            + " Digit From 1-3 For Ordering Something From Library");
}
}

else if(V=='C')
{
    System.out.println("Thanks Hanzi For Using My Library... Have a Good Day Hanzi...!");
}

else
{
    System.out.println("Your Choosing Alphabets Is Wrong Kindly "
            + "Choose The Correct Alphbet From A-C  Above");
}
    

}
    }