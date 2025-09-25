public class Trabajador {
    private String nombre;
    private String NIT;
    private String direccion;
    protected double salarioBase;
    private int horasAusencia;


    public Trabajador() {
        this("", "", "", 0.0, 0);
    }

    public Trabajador(String nombre, String NIT, String direccion,
                      double salarioBase, int horasAusencia) {
        this.nombre = nombre;
        this.NIT = NIT;
        this.direccion = direccion;
        this.salarioBase = salarioBase;
        this.horasAusencia = horasAusencia;
    }

   
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getNIT() { return NIT; }
    public void setNIT(String NIT) { this.NIT = NIT; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public double getSalarioBase() { return salarioBase; }
    public void setSalarioBase(double salarioBase) { this.salarioBase = salarioBase; }

    public int getHorasAusencia() { return horasAusencia; }
    public void setHorasAusencia(int horasAusencia) { this.horasAusencia = horasAusencia; }

    public double tarifaHoraria() { return salarioBase / 192.0; }
    public double tarifaDiaria()  { return salarioBase / 24.0; }
    public double descuentoPorAusencias() { return tarifaHoraria() * Math.max(0, horasAusencia); }

    public double calcularSalario() { return salarioBase - descuentoPorAusencias(); }

    @Override
    public String toString() {
        return "Trabajador{" +
                "nombre='" + nombre + '\'' +
                ", NIT='" + NIT + '\'' +
                ", direccion='" + direccion + '\'' +
                ", salarioBase=" + salarioBase +
                ", horasAusencia=" + horasAusencia +
                '}';
    }
}
