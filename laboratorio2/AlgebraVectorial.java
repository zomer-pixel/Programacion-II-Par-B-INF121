package laboratorio2;
public class AlgebraVectorial {
    private double x, y, z;

    // ──────────────── CONSTRUCTORES CON SOBRECARGA ────────────────
    public AlgebraVectorial() {
        this(0, 0, 0);
    }
    public AlgebraVectorial(double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }
    // Constructor para vector bidimensional (z = 0)
    public AlgebraVectorial(double x, double y) {
        this(x, y, 0);
    }

    // ──────────────── OPERACIONES QUE USARE────────────────
    public double magnitud() {
        return Math.sqrt(x*x + y*y + z*z);
    }
    public AlgebraVectorial suma(AlgebraVectorial v) {
        return new AlgebraVectorial(x + v.x, y + v.y, z + v.z);
    }
    public AlgebraVectorial resta(AlgebraVectorial v) {
        return new AlgebraVectorial(x - v.x, y - v.y, z - v.z);
    }
    public AlgebraVectorial escalar(double r) {
        return new AlgebraVectorial(r * x, r * y, r * z);
    }
    public double productoEscalar(AlgebraVectorial v) {
        return x * v.x + y * v.y + z * v.z;
    }
    public AlgebraVectorial productoVectorial(AlgebraVectorial v) {
        double cx = y*v.z - z*v.y;
        double cy = z*v.x - x*v.z;
        double cz = x*v.y - y*v.x;
        return new AlgebraVectorial(cx, cy, cz);
    }

    // ──────────────── SOBRECARGA DE MÉTODOS PERPENDICULAR ────────────────
    public boolean esPerpendicular(AlgebraVectorial v) {
        return Math.abs(this.suma(v).magnitud() - this.resta(v).magnitud()) < 1e-9;
    }
   
    public boolean esPerpendicular(AlgebraVectorial v, int tipo) {
        if (tipo == 2)
            return Math.abs(this.resta(v).magnitud() - v.resta(this).magnitud()) < 1e-9;
      
        if (tipo == 3)
            return Math.abs(this.productoEscalar(v)) < 1e-9;

        if (tipo == 4) {
            double izq = Math.pow(this.suma(v).magnitud(), 2);
            double der = Math.pow(this.magnitud(), 2) + Math.pow(v.magnitud(), 2);
            return Math.abs(izq - der) < 1e-9;
        }
        return false;
    }

    // ──────────────── SOBRECARGA DE MÉTODOS PARALELO ────────────────
 
    public boolean esParalelo(AlgebraVectorial v) {
        if (v.x == 0 && v.y == 0 && v.z == 0) return false;
        double rx = (v.x != 0) ? x / v.x : 0;
        double ry = (v.y != 0) ? y / v.y : 0;
        double rz = (v.z != 0) ? z / v.z : 0;
        boolean condX = (v.x == 0 || Math.abs(rx - ry) < 1e-9 || Math.abs(rx - rz) < 1e-9);
        boolean condY = (v.y == 0 || Math.abs(ry - rx) < 1e-9 || Math.abs(ry - rz) < 1e-9);
        return condX && condY;
    }

    public boolean esParalelo(AlgebraVectorial v, boolean porProductoVectorial) {
        AlgebraVectorial c = this.productoVectorial(v);
        return Math.abs(c.x) < 1e-9 && Math.abs(c.y) < 1e-9 && Math.abs(c.z) < 1e-9;
    }

    // ──────────────── PROYECCIÓN Y COMPONENTE ────────────────
 
    public AlgebraVectorial proyeccionSobre(AlgebraVectorial v) {
        double escalar = this.productoEscalar(v) / Math.pow(v.magnitud(), 2);
        return v.escalar(escalar);
    }
    // h) Componente de a en la dirección de b
    public double componenteSobre(AlgebraVectorial v) {
        return this.productoEscalar(v) / v.magnitud();
    }

    @Override
    public String toString() {
        return String.format("(%.2f, %.2f, %.2f)", x, y, z);
    }
}