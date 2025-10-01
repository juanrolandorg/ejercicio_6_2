public class App {
    public static void main(String[] args) throws Exception {
       //factura
       double IVA;
       double x;
       double total;

       x= 11.25;
       IVA= x *0.21;
    total= x - IVA;

       System.out.printf("%-20s %-20s", "Base imponible", x);
       System.out.println("");
       System.out.printf("%-20s %-20s", "IVA", IVA);
       System.out.println("");
       System.out.println("----------------------------");
       
       System.out.printf("%-20s %-20s", "Total", total);

    }
}
