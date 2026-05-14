package desafios_praticos.classes_atributos_metodos.sensor_temperatura;

public class Main {
    public static void main(String[] args) {

        SensorTemperatura sensor = new SensorTemperatura();
        sensor.local = "Setor A";
        sensor.temperaturaAtual = 39.2;

        sensor.exibirRelatorio();

    }
}
