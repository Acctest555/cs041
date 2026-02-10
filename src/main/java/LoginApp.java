import java.util.Scanner;
public class LoginApp {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("Enter name");
String  name= sc.nextLine();
System.out.println("enter password");
String pass = sc.nextLine();
if(name.equals("admin") && pass.equals("123"))
{
System.out.println("successful");
}
else
{
System.out.println("Access denied");
}
sc.close();
}
}