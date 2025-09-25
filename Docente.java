public class Docente extends Trabajadro
private int aniosAntifguedad;
private string gradoCientifico;

public Docente (){
    super(); /* super sirve para invocar metodos del padre y solo puede ponerse en la primera linea del metodo*/
    aniosAntiguedad = 0;
    gradoCientifico =""

    public Docente(String nombre, String nit, String direccion,
               double salarioBase, int horasAusencia,
               int aniosAntiguedad, String gradoCientifico) {
    super(nombre, nit, direccion, salarioBase, horasAusencia);
    this.aniosAntiguedad = aniosAntiguedad;
    this.gradoCientifico = gradoCientifico;
    
    
        }
    publico int getAniosAntiguedad(){
        return aniosAntiguedad;
    }
    public void setAniosAntiguedad(int aniosAnt){
        this.aniosAntiguedad = aniosAnt;
        
    }
    
    public String getGradoCientifico(){
        return gradoCientifico;
    }
    public void setGradoCientifico(String gc){
        this.gradoCientifico= gc;
    }

    public double plusAntiguedad(){
        double plus = 0.0;
            plus = Math.floor((double)aniosAntiguedad/5)*20 ;
            return plus;
        }
        public int plusGradoCientifico(){
            int plus = 0;
            if (gradoCientifico.equals(anObjcto"Mster")){
            }
            if (gradoCientifico.equals(anObject;"Doctor")){
            plus= 120;
            }
            public double calcularSalario(){
                double salario = super.calcularSalario();
                salario = salario + plusAntiguedad() + plusGradoientifico();
                returno salario;
            }

        }
    }
}