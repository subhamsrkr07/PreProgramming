
public class Prog4 {
    public static void main(String[] args) {
        int attendence=85 ;
        int totalclass=100;
        double percentage=(attendence*100)/totalclass;
        String res = percentage>=90?"Eligible":"Not Eligible";
        System.out.println(res);
    }
}
