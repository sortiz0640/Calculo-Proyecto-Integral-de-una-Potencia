
// Metodos de interaccion con la consola

static BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
static PrintStream out = System.out;

void main() throws IOException {

    // Intervalo [0,2]

    double a = 0;
    double b = 2;
    double n; // Numero de subintervalos
    double h; // Ancho
    double areaExacta = 4.0;

    do {
        out.println("Ingrese el numero de subintervalos [Debe ser un numero par]");
        n = Integer.parseInt(in.readLine());
    } while (n%2 != 0);

    h = (b-a) / n; // Calculo del ancho
    double areaTrap = f(a) + f(b); // area del metodo del Trapecio
    double areaSimp = f(a) + f(b); // area del metodo de Simpson

    areaTrap = Trapecio(a, h, n, areaTrap);
    areaSimp = Simpson(a, h, n, areaSimp);

    double errorTrapecio = Math.abs(areaExacta - areaTrap);
    double errorSimpson = Math.abs(areaSimp - areaTrap);

    out.println("=============================================================");
    out.println("El area exacta de la funcion f(x) = x^3 es: " + areaExacta);
    out.println("=============================================================");
    out.println("Area calculada con el metodo del trapecio: " + areaTrap);
    out.println("Error Trapecio: " + errorTrapecio);
    out.println("=============================================================");
    out.println("Area calculada con el metodo de Simpson: " + areaSimp);
    out.println("Error simpson: " + errorSimpson);
    out.println("=============================================================");

}

double f(double x) {
    // f(x) = x^3
    return Math.pow(x, 3); // eleva x al cubo
}

double Trapecio(double a, double h, double n, double areaTrap) {

    double x;
    for (int i = 1; i < n; i++) {
        x = a+i* h;
        areaTrap = areaTrap + 2 * f(x);
    }

    return areaTrap = h/2* areaTrap;

}

double Simpson(double a, double h, double n, double areaSimp) {
    double x;
    for  (int i = 1; i < n; i++) {
        x = a + i * h;
        if (i%2 != 0) {
            areaSimp = areaSimp + 4 * f(x);
        } else {
            areaSimp = areaSimp + 2 * f(x);
        }
    }

    return areaSimp = h/3* areaSimp;
}

