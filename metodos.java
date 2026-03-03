import java.util.Scanner;

public class metodos {

    public objVendedor[] llenarVendedores(objVendedor[] v, Scanner sc) {

        for (int i = 0; i < v.length; i++) {

            System.out.print("Ingrese nombre del vendedor: ");
            String nombre = sc.next();

            v[i] = new objVendedor(nombre);

            for (int mes = 0; mes < 12; mes++) {

                System.out.print("Venta mes " + (mes+1) + ": ");
                double venta = sc.nextDouble();

                v[i].setVentaMes(mes, venta);
            }
        }

        return v;
    }

    public void vendedorMayorVenta(objVendedor[] v) {

        double mayor = 0;
        objVendedor mejor = null;

        for (int i = 0; i < v.length; i++) {

            double total = v[i].totalAnual();

            System.out.println("Total anual de " + v[i].getVendedor() + ": " + total);

            if (i == 0 || total > mayor) {
                mayor = total;
                mejor = v[i];
            }
        }

        System.out.println("Mejor vendedor: " + mejor.getVendedor());
        System.out.println("Total vendido en el año: " + mayor);
    }
}