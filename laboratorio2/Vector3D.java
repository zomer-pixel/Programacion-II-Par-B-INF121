package laboratorio2;
/* Celeste Zomer Choque Pillco
*/public class Vector3D {
    private double x;
    private double y;
    private double z;

    // ───────────── CONSTRUCTORES──────────── ─
    public Vector3D() {
        this(0,0,0);
    }

    public Vector3D(double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public double getZ() { return z; }

    // ───────────── OPERACIONES ─────────────
    // a) Suma de dos vectores
    public Vector3D suma(Vector3D v) {
        return new Vector3D(x + v.x, y + v.y, z + v.z);
    }

    // b) Multiplicación por un escalar
    public Vector3D multiplicarEscalar(double r) {
        return new Vector3D(r * x, r * y, r * z);
    }

    // c) Longitud (|a|)
    public double longitud() {
        return Math.sqrt(x*x + y*y + z*z);
    }

    // d) Vector normal (unitario)
    public Vector3D normalizar() {
        double m = longitud();
        if (m == 0) throw new ArithmeticException("No se puede normalizar un vector nulo");
        return new Vector3D(x/m, y/m, z/m);
    }

    // e) Producto escalar (a · b)
    public double productoEscalar(Vector3D v) {
        return x * v.x + y * v.y + z * v.z;
    }

    // f) Producto vectorial (a × b)
    public Vector3D productoVectorial(Vector3D v) {
        double cx = y * v.z - z * v.y;
        double cy = z * v.x - x * v.z;
        double cz = x * v.y - y * v.x;
        return new Vector3D(cx, cy, cz);
    }

    @Override
    public String toString() {
        return String.format("(%.2f, %.2f, %.2f)", x, y, z);
    }
}
