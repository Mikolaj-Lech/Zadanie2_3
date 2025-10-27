import java.util.Scanner;

public class Main {
  public static void main(String[] args) 
  {
    Scanner scan = new Scanner(System.in);
    int x=0;
    int y=0;
    System.out.println("podaj x:");
    x=Integer.parseInt(scan.nextLine());
    System.out.println("podaj y:");
    y=Integer.parseInt(scan.nextLine());
    System.out.println("wynik: "+(x+y));
  }
}