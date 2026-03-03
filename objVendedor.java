public class objVendedor 
{
    private String vendedor;
    private double[] ventas;

    public objVendedor() 
    {
        ventas = new double[12];
    }
    public objVendedor(String vendedor) {
        this.vendedor = vendedor;
        ventas = new double[12];
    }
    public String getVendedor() {
        return vendedor;
    }
    public void setVendedor(String vendedor) {
        this.vendedor = vendedor;
    }
    public double[] getVentas() {
        return ventas;
    }

    public void setVentaMes(int mes, double valor) {
        ventas[mes] = valor;
    }

    public double totalAnual() {

        double suma = 0;

        for (int i = 0; i < ventas.length; i++) {
            suma += ventas[i];
        }

        return suma;
    }
}
