package tema3;

public class CuentaBancariaStatic {

	
	private String titular;
    private double saldo;

    // Atributo estático que cuenta cuántas cuentas se han creado
    private static int totalCuentas = 0;

    // Constructor
    public CuentaBancariaStatic(String titular, double saldoInicial) {
        this.titular = titular;
        this.saldo = saldoInicial;
        totalCuentas++; // cada vez que se crea una cuenta, aumenta el contador
    }

    // Método para ingresar dinero 
    public void ingresar(double cantidad) {
        saldo += cantidad;
        System.out.println("Se ha ingresado " + cantidad + "€. Saldo actual: " + saldo + "€");
    }

    // Método para retirar dinero
    public void retirar(double cantidad) {
        if (cantidad <= saldo) {
            saldo -= cantidad;
            System.out.println("Se ha retirado " + cantidad + "€. Saldo actual: " + saldo + "€");
        } else {
            System.out.println("Saldo insuficiente para retirar " + cantidad + "€");
        }
    }

    // Método para consultar el saldo
    public double getSaldo() {
        return saldo;
    }

    // Método estático para obtener el número total de cuentas creadas
    public static int getTotalCuentas() {
        return totalCuentas;
    }
}
