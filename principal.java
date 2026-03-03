import java.util.Scanner;

public class principal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        metodos met = new metodos();

        objVendedor[] vendedores = new objVendedor[5];

        vendedores = met.llenarVendedores(vendedores, sc);

        met.vendedorMayorVenta(vendedores);
    }
}