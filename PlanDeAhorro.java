package com.mycompany.plandeahorro;

import java.awt.Dimension;
import javax.swing.JOptionPane;
import java.text.DecimalFormat;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class PlanDeAhorro {

    public static void main(String[] args) {
        String nombre, telefono, domicilio;
        nombre = validarEntrada("Ingrese su nombre:", true);
        telefono = validarTelefono("Ingrese su teléfono:");
        domicilio = validarEntrada("Ingrese su domicilio:", false);

        int opcionPlazo = elegirOpcionPlazo();

        int plazoSemanas = calcularPlazoSemanas(opcionPlazo);

        double ingresosSemanales = validarDouble("Ingrese sus ingresos semanales:");
        double objetivoAhorro = validarDouble("Ingrese su objetivo de ahorro:");

        double gastosFijos = pedirEgresos("gastos fijos");
        double gastosServicios = pedirEgresos("gastos en servicios");
        double gastosEntretenimiento = pedirEgresos("gastos en entretenimiento");
        double gastosHormiga = pedirEgresos("gastos hormiga");

        double egresosTotales = gastosFijos + gastosServicios + gastosEntretenimiento + gastosHormiga;

        double saldoDisponible = ingresosSemanales - egresosTotales;

        double porcentajeAhorro = 0;
        if (saldoDisponible > 0) {
            porcentajeAhorro = validarDouble("Ingrese el porcentaje que desea ahorrar del dinero sobrante:");
        } else {
            JOptionPane.showMessageDialog(null, "No tiene saldo disponible para ahorrar. ¡Trate de reducir sus gastos!");
        }

        double cantidadAhorrarPorSemana = saldoDisponible * (porcentajeAhorro / 100);

        mostrarPlanAhorro(nombre, telefono, domicilio, ingresosSemanales, egresosTotales, objetivoAhorro, plazoSemanas, cantidadAhorrarPorSemana);

        sugerenciasAhorro(gastosHormiga, gastosEntretenimiento);
    }

    public static String validarEntrada(String mensaje, boolean soloLetras) {
        String entrada;
        do {
            entrada = JOptionPane.showInputDialog(null, mensaje);
            if (entrada == null || entrada.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Este campo es obligatorio. Por favor, ingrese un valor.");
            } else if (soloLetras && !entrada.matches("[a-zA-Z\\s]+")) {
                JOptionPane.showMessageDialog(null, "Por favor, ingrese solo letras para el nombre.");
                entrada = null;
            }
        } while (entrada == null || entrada.trim().isEmpty());
        return entrada;
    }

    public static String validarTelefono(String mensaje) {
        String telefono;
        do {
            telefono = JOptionPane.showInputDialog(null, mensaje);
            if (telefono == null || telefono.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Este campo es obligatorio. Por favor, ingrese un valor.");
            } else if (!telefono.matches("[0-9]+")) {
                JOptionPane.showMessageDialog(null, "Por favor, ingrese solo números para el teléfono.");
                telefono = null;
            }
        } while (telefono == null || telefono.trim().isEmpty());
        return telefono;
    }

    public static int elegirOpcionPlazo() {
        int opcion;
        do {
            try {
                opcion = Integer.parseInt(JOptionPane.showInputDialog(null,
                        "Elija el plazo de ahorro:\n"
                                + "1. Corto plazo (3 meses)\n"
                                + "2. Mediano plazo (6 meses)\n"
                                + "3. Largo plazo (12 meses)"));
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Por favor, ingrese un número válido.");
                opcion = -1;
            }
        } while (opcion < 1 || opcion > 3);
        return opcion;
    }

    public static int calcularPlazoSemanas(int opcionPlazo) {
        switch (opcionPlazo) {
            case 2:
                return 26;
            case 3:
                return 52;
            default:
                return 13;
        }
    }

    public static double validarDouble(String mensaje) {
        double valor;
        do {
            try {
                valor = Double.parseDouble(JOptionPane.showInputDialog(null, mensaje));
                if (valor < 0) {
                    JOptionPane.showMessageDialog(null, "Por favor, ingrese un número positivo.");
                    valor = -1;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Por favor, ingrese un número válido.");
                valor = -1;
            }
        } while (valor < 0);
        return valor;
    }

    public static double pedirEgresos(String tipoGasto) {
        return validarDouble("Ingrese sus gastos en " + tipoGasto + ":");
    }

    public static void mostrarPlanAhorro(String nombre, String telefono, String domicilio, double ingresosSemanales, double egresosTotales, double objetivoAhorro, int plazoSemanas, double cantidadAhorrarPorSemana) {
        DecimalFormat df = new DecimalFormat("#.##");

        double ahorroAcumulado = 0;

        StringBuilder planAhorro = new StringBuilder();
        planAhorro.append("Nombre: ").append(nombre).append("\n");
        planAhorro.append("Teléfono: ").append(telefono).append("\n");
        planAhorro.append("Domicilio: ").append(domicilio).append("\n");
        planAhorro.append("Ingresos semanales: $").append(df.format(ingresosSemanales)).append("\n");
        planAhorro.append("Egresos totales: $").append(df.format(egresosTotales)).append("\n");
        planAhorro.append("Objetivo de ahorro: $").append(df.format(objetivoAhorro)).append("\n");
        planAhorro.append("Plazo (semanas): ").append(plazoSemanas).append("\n");
        planAhorro.append("Cantidad a ahorrar por semana: $").append(df.format(cantidadAhorrarPorSemana)).append("\n\n");

        planAhorro.append("Desglose del plan de ahorro:\n");

        for (int semana = 1; semana <= plazoSemanas; semana++) {
            ahorroAcumulado += cantidadAhorrarPorSemana;
            planAhorro.append("Semana ").append(semana).append(": Ahorro $").append(df.format(cantidadAhorrarPorSemana)).append(", Acumulado $").append(df.format(ahorroAcumulado)).append("\n");
            if (ahorroAcumulado >= objetivoAhorro) {
                break;
            }
        }

        double semanasRestantes = Math.ceil((objetivoAhorro - ahorroAcumulado) / cantidadAhorrarPorSemana);
        if (semanasRestantes > 0) {
            planAhorro.append("\n¡No alcanzarás tu objetivo en el plazo seleccionado!\n");
            planAhorro.append("Semanas adicionales necesarias: ").append(df.format(semanasRestantes)).append("\n\n");
            planAhorro.append("Desglose de las semanas faltantes:\n");

            for (int semana = plazoSemanas + 1; semana <= plazoSemanas + semanasRestantes; semana++) {
                ahorroAcumulado += cantidadAhorrarPorSemana;
                planAhorro.append("Semana ").append(semana).append(": Ahorro $").append(df.format(cantidadAhorrarPorSemana)).append(", Acumulado $").append(df.format(ahorroAcumulado)).append("\n");
            }
        } else if (semanasRestantes < 0) {
            planAhorro.append("¡Alcanzarás tu objetivo antes del plazo seleccionado!\n");
            planAhorro.append("Semanas anticipadas: ").append(df.format(-semanasRestantes)).append("\n");
        } else {
            planAhorro.append("¡Objetivo alcanzado exactamente en el plazo seleccionado!\n");
        }

        JTextArea textArea = new JTextArea(planAhorro.toString());
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(500, 700));

        JOptionPane.showMessageDialog(null, scrollPane);
    }

    public static void sugerenciasAhorro(double gastosHormiga, double gastosEntretenimiento) {
        StringBuilder sugerencias = new StringBuilder();
        sugerencias.append("A continuación, algunas sugerencias para mejorar tu plan de ahorro:\n");

        if (gastosHormiga > 0) {
            sugerencias.append("- Considera reducir los gastos hormiga. Aunque individualmente parecen pequeños, pueden sumar una cantidad significativa a lo largo del tiempo.\n");
        }

        if (gastosEntretenimiento > 0) {
            sugerencias.append("- Revisa tus gastos en entretenimiento para identificar áreas donde puedas reducir los costos.\n");
        }

        JOptionPane.showMessageDialog(null, sugerencias.toString());
    }
}