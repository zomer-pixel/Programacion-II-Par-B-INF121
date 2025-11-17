class Persona:
    def __init__(self, nombre, edad, pesoPersona):
        self.nombre = nombre
        self.edad = edad
        self.pesoPersona = pesoPersona

class Cabina:
    def __init__(self, nroCabina):
        self.nroCabina = nroCabina
        self.personasAbordo = []

    def agregarPersona(self, persona):
        if len(self.personasAbordo) >= 10:
            print(f"Cabina {self.nroCabina} llena (10 personas).")
            return False
        peso_total = sum(p.pesoPersona for p in self.personasAbordo)
        if peso_total + persona.pesoPersona > 850:
            print(f"Cabina {self.nroCabina} excede peso máximo.")
            return False
        self.personasAbordo.append(persona)
        print(f"{persona.nombre} abordó la cabina {self.nroCabina}.")
        return True

    def calcularIngresoCabina(self):
        ingreso = 0
        for p in self.personasAbordo:
            if p.edad < 25 or p.edad > 60:
                ingreso += 1.5
            else:
                ingreso += 3
        return ingreso

    def calcularIngresoRegular(self):
        return sum(3 for p in self.personasAbordo if 25 <= p.edad <= 60)

    def cumpleReglas(self):
        return len(self.personasAbordo) <= 10 and sum(p.pesoPersona for p in self.personasAbordo) <= 850

class Linea:
    def __init__(self, color):
        self.color = color
        self.filaPersonas = []
        self.cabinas = []
        self.cantidadCabinas = 0

    def agregarPersona(self, persona):
        self.filaPersonas.append(persona)

    def agregarCabina(self, nroCab):
        cabina = Cabina(nroCab)
        self.cabinas.append(cabina)
        self.cantidadCabinas += 1

    def agregarPrimeraPersonaACabina(self, nroCabina):
        for cabina in self.cabinas:
            if cabina.nroCabina == nroCabina and self.filaPersonas:
                persona = self.filaPersonas.pop(0)
                cabina.agregarPersona(persona)
                return
        print(f"No se encontró la cabina {nroCabina} o no hay personas en fila.")

    def verificarCabinas(self):
        return all(cabina.cumpleReglas() for cabina in self.cabinas)

    def calcularIngresoTotal(self):
        return sum(cabina.calcularIngresoCabina() for cabina in self.cabinas)

    def calcularIngresoRegular(self):
        return sum(cabina.calcularIngresoRegular() for cabina in self.cabinas)

class MiTeleferico:
    def __init__(self):
        self.lineas = []
        self.cantidadIngresos = 0

    def agregarLinea(self, linea):
        self.lineas.append(linea)

    def agregarPersonaFila(self, persona, colorLinea):
        for linea in self.lineas:
            if linea.color == colorLinea:
                linea.agregarPersona(persona)
                return

    def agregarCabina(self, colorLinea):
        for linea in self.lineas:
            if linea.color == colorLinea:
                nro = linea.cantidadCabinas + 1
                linea.agregarCabina(nro)
                return

    def verificarCabinasTodas(self):
        return all(linea.verificarCabinas() for linea in self.lineas)

    def calcularIngresoTotal(self):
        self.cantidadIngresos = sum(linea.calcularIngresoTotal() for linea in self.lineas)
        return self.cantidadIngresos

    def mostrarLineaMayorIngresoRegular(self):
        mayor = None
        ingreso_max = 0
        for linea in self.lineas:
            ingreso = linea.calcularIngresoRegular()
            if ingreso > ingreso_max:
                ingreso_max = ingreso
                mayor = linea
        if mayor:
            print(f"Línea con más ingreso regular: {mayor.color} (Bs {ingreso_max})")
        else:
            print("No hay ingresos regulares.")


