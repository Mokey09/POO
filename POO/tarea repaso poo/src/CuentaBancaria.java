public class CuentaBancaria {
    private String IBAN;
    private String nombre;
    private String apellidos;
    private int Saldo = 0;


    public CuentaBancaria(String IBAN, String nombre, String apellidos) {
        this.IBAN = IBAN;
    this.nombre = nombre;
    this.apellidos = apellidos;
    }

    public String getTitular() {
        return nombre + " " + apellidos;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getIBAN() {
        return IBAN;
    }

    public void setIBAN(String IBAN) {
        this.IBAN = IBAN;
    }
    public int getSaldo() {
        return Saldo;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public void ingreso(float cantidad) {
        if (cantidad > 3000) {
            System.out.println("AVISO: Notificar a hacienda");
        } else {
            Saldo = (int) (getSaldo() + cantidad);
        }
    }

    public boolean retirada(float cantidad) {
        if (cantidad > 3000) {
            System.out.println("AVISO: Notificar a hacienda");
            return false;
        }
            if (getSaldo() - cantidad < 0) {
                return false;

            }
            Saldo = ((int) (getSaldo() - cantidad));
            return true;
    }
    public void imprimirCuenta(){
        System.out.println("Titular: " + getTitular() + " IBAN: " + getIBAN() + " Saldo: " + getSaldo() );
    }
}