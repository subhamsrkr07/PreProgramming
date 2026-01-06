

public class prog2 {
     public static void main(String[] args) {
        int a=2;
        int b=4;
        int choice=3;
        int res = choice==1?a+b:choice==2?a-b:choice==3?a*b:choice==4?a/b:choice==5?a%b:-1;
        System.out.println(res);
     }
}
