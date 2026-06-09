import java.util.*;
class Main{
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in); 
      int total=0;
      System.out.println("Enter no of Students");
      int n=sc.nextInt();
      String names[]=new String[n];
      int marks[]=new int[n];
        int max=Integer.MIN_VALUE;
        int min=Integer.MAX_VALUE;
      for(int i=0;i<n;i++){
        sc.nextLine();
      System.out.println("Enter Student Name");
      names[i]=sc.nextLine();
      System.out.println("enter marks");
      marks[i]=sc.nextInt();
       total+=marks[i];
       if(marks[i]>max)
        max=marks[i];
    if(marks[i]<min)
        min=marks[i];
      }
      double avg=(double)total/n;
      System.out.println("\nStudent report");
      for(int i=0;i<n;i++){
        System.out.println(names[i]+":"+marks[i]);
      }
      System.out.println("Average"+":"+avg);
      System.out.println("Highest"+":"+max);
      System.out.println("Lowest"+":"+min);

    }
    
}