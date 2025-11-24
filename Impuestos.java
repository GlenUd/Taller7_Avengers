public class Impuestos {


    public static double calcularAporteFondo(double pagoMensual) {
        return pagoMensual * 0.08;
    }

    public static double calcularImpuestoAnual(double pagoMensual) {
        double anual = pagoMensual * 12;
        double impuesto = 0.0;

        if (anual <= 50000) {
            impuesto = 0.0;
        } else if (anual <= 100000) {
            impuesto = (anual - 50000) * 0.10;
        } else if (anual <= 200000) {
            impuesto = (anual - 100000) * 0.20;
        } else { // > 200000
            impuesto = (anual - 200000) * 0.30;
        }

        return impuesto;
    }

    public static double calcularPagoNetoMensual(double pagoMensual) {
        double aporte = calcularAporteFondo(pagoMensual);
        double impuestoAnual = calcularImpuestoAnual(pagoMensual);
        double impuestoMensual = impuestoAnual / 12.0;
        return pagoMensual - aporte - impuestoMensual;
    }
}