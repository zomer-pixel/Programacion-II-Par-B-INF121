package laboratorio2;
public class TestVector3D {
    public static void main(String[] args) {
        Vector3D a = new Vector3D(1, 2, 3);
        Vector3D b = new Vector3D(4, 5, 6);
        
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        System.out.println("Suma: " + a.suma(b));
        System.out.println("Escalar 2 * a: " + a.multiplicarEscalar(2));
        System.out.println("|a| = " + a.longitud());
        System.out.println("Normal de a: " + a.normalizar());
        System.out.println("a * b = " + a.productoEscalar(b));
        System.out.println("a * b = " + a.productoVectorial(b));
    }
}