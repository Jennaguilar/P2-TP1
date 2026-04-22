public class cuentaBancaria {
 //Encapsulación y protección de datos
private String numeroCuenta;
private float saldo;

// metodo para crear una cuenta bancaria
public cuentaBancaria(String numeroCuenta, float saldo) {
    this.numeroCuenta = numeroCuenta;
    this.saldo = saldo;

}

public String getNumeroCuenta() {
    return numeroCuenta;
}

public float getSaldo() {
    return saldo;
}


 //Método público que permite modificar el valor de saldo por medio de una operación
    public void depositar(double monto){
        if(monto > 0){
        this.saldo = this.saldo + monto;
        }else{
            System.err.println("No se puede depositar un monto negativo");
        }
    }
}