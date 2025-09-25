public class NoDocente extends Trabajador{
   

    private int feriadosTrabajados; 

   
    public NoDocente() {
        super();
        this.feriadosTrabajados = 0;
    }

    public NoDocente(String nombre, String NIT, String direccion,
                     double salarioBase, int horasAusencia,
                     int feriadosTrabajados) {
        super(nombre, NIT, direccion, salarioBase, horasAusencia);
        this.feriadosTrabajados = Math.max(0, feriadosTrabajados);
    }

    
    public int getFeriadosTrabajados() {
        return feriadosTrabajados;
    }

    public void setFeriadosTrabajados(int feriadosTrabajados) {
        this.feriadosTrabajados = Math.max(0, feriadosTrabajados);
    }


    public double tarifaDiaria() {
        return salarioBase / 24.0;
    }

    
    public double extrasPorFeriados() {
        return tarifaDiaria() * 2.0 * feriadosTrabajados;
    }


    @Override
    public double calcularSalario() {
  
        return super.calcularSalario() + extrasPorFeriados();
    }

    @Override
    public String toString() {
        return "NoDocente{" +
                "nombre='" + getNombre() + '\'' +
                ", NIT='" + getNIT() + '\'' +
                ", direccion='" + getDireccion() + '\'' +
                ", salarioBase=" + getSalarioBase() +
                ", horasAusencia=" + getHorasAusencia() +
                ", feriadosTrabajados=" + feriadosTrabajados +
                '}';
    }
}

