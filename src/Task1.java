public class Task1 {
    public static void main(String[] args) {
        double GrossMaas = 2000;
        double Vergi = 0.14;
        double VergiMeblegi;
        VergiMeblegi = GrossMaas * Vergi;
        double NetSalary = GrossMaas - VergiMeblegi;
        System.out.println("GrossMaas : " + GrossMaas  + " AZN");
        System.out.println("Vergi : " + VergiMeblegi + " AZN");
        System.out.println("Size Catan Xalis Maas : " + NetSalary + " AZN");

    }
}
