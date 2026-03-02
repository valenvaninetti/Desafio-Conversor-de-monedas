import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.valen.conversordemonedas.modulos.ConsultaAPI;
import com.valen.conversordemonedas.modulos.Monedas;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) throws IOException, InterruptedException {

        String moneda1;
        String moneda2;
        Scanner lectura = new Scanner(System.in);
        Gson gson = new GsonBuilder().create();
        ConsultaAPI consulta = new ConsultaAPI();

        String menu = """
                ****************************************
                ****************************************
                Bienvenido al conversor de monedas!
                Que conversion desea realizar?
                1. Pesos Argentinos a dolares.
                2. Dolares a pesos Argentinos.
                3. Pesos Argentinos a reales.
                4. Reales a pesos Argentinos.
                5. Pesos Argentinos a euros.
                6. Euros a pesos Argentinos.
                0. Salir
                ****************************************
                ****************************************
                """;
        System.out.println(menu);

        while (true) {
            System.out.println(menu);
            int valor = lectura.nextInt();
            try {
                if (valor == 1) {
                    System.out.println("Ingrese el monto a convertir");
                    double montoConversion = lectura.nextDouble();
                    Monedas data = consulta.consultar("ARS");
                    double tasaUSD = data.getRates().get("USD");
                    double totalConvertido = montoConversion * tasaUSD;
                    System.out.println("Su total es " + totalConvertido);

                } else if (valor == 2) {
                    System.out.println("Ingrese el monto a convertir");
                    double montoConversion = lectura.nextDouble();
                    Monedas data = consulta.consultar("USD");
                    double tasaARS = data.getRates().get("ARS");
                    double totalConvertido = montoConversion * tasaARS;
                    System.out.println("Su total es " + totalConvertido);
                } else if (valor == 3) {
                    System.out.println("Ingrese el monto a convertir");
                    double montoConversion = lectura.nextDouble();
                    Monedas data = consulta.consultar("ARS");
                    double tasaBRL = data.getRates().get("BRL");
                    double totalConvertido = montoConversion * tasaBRL;
                    System.out.println("Su total es " + totalConvertido);
                } else if (valor == 4) {
                    System.out.println("Ingrese el monto a convertir");
                    double montoConversion = lectura.nextDouble();
                    Monedas data = consulta.consultar("BRL");
                    double tasaARS = data.getRates().get("ARS");
                    double totalConvertido = montoConversion * tasaARS;
                    System.out.println("Su total es " + totalConvertido);
                } else if (valor == 5) {
                    System.out.println("Ingrese el monto a convertir");
                    double montoConversion = lectura.nextDouble();
                    Monedas data = consulta.consultar("ARS");
                    double tasaEUR = data.getRates().get("EUR");
                    double totalConvertido = montoConversion * tasaEUR;
                    System.out.println("Su total es " + totalConvertido);
                } else if (valor == 6) {
                    System.out.println("Ingrese el monto a convertir");
                    double montoConversion = lectura.nextDouble();
                    Monedas data = consulta.consultar("EUR");
                    double tasaARS = data.getRates().get("ARS");
                    double totalConvertido = montoConversion * tasaARS;
                    System.out.println("Su total es " + totalConvertido);
                } else if (valor == 0) {
                    System.out.println("Gracias por usar nuestro conversor");
                    break;
                }else {
                    System.out.println("Porfavor ingrese un numero valido"); }
            }catch (InputMismatchException e){
                System.out.println("Ocurrio un erro, coloca tu monto en cantidad numerica!");
            }
            }


            }







        }





