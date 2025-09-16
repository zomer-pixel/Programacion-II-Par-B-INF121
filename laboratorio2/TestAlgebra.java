package laboratorio2;
public class TestAlgebra {
    public static void main(String[] args) {
        AlgebraVectorial a = new AlgebraVectorial(1, 2, 3);
        AlgebraVectorial b = new AlgebraVectorial(2, 4, 6);

        System.out.println("a = " + a);
        System.out.println("b = " + b);

        System.out.println("Perpendicular (a b=0)? " + a.esPerpendicular(b,3));
        System.out.println("Paralelo (producto vectorial=0)? " + a.esParalelo(b,true));
        System.out.println("Proyeccion de a sobre b = " + a.proyeccionSobre(b));
        System.out.println("Componente de a en b = " + a.componenteSobre(b));
    }
}