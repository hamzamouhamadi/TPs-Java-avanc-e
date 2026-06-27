package Exercice_1;

public class NombreNegatifException extends RuntimeException {
    private int valeurErronee;
    public NombreNegatifException(int valeurErronee) {
        super("Nombre negatif interdit : " + valeurErronee);
        this.valeurErronee = valeurErronee;
    }

    public int getValeurErronee() {
        return valeurErronee;
    }
    //public NombreNegatifException() {
    //    super("Un nombre négatif n'est pas autorisé.");
    //}

}
