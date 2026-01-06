

public class prog3 {
    public static void main(String[] args) {
        int balance=5000;
        int amount=1000;
        int pin=1234;
        int choice=2;
        int res = choice==1?balance+amount:choice==2?(balance>=amount)?balance=balance-amount:-1:choice==3?balance:choice==4?pin+1457:0;
        System.out.println(res);
    }
}
