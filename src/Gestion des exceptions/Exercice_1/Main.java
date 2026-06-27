package Exercice_1;

public class Main {
    static void main(String[] args) {

        try {
            EntierNaturel n = new EntierNaturel(5);
            System.out.println(n.getVal());
            n.decrementer();
            System.out.println(n.getVal());
            n.setVal(-3);
        } catch (NombreNegatifException e){
            System.out.println(e.getMessage());
        }
    }
}
