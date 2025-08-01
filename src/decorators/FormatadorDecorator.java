package decorators;

import core.Sensor;

public class FormatadorDecorator extends SensorDecorator {
        public FormatadorDecorator(Sensor sensor) {
        super(sensor);
    }

    @Override
    public String lerDados() {
        String leituraOriginal = sensor.lerDados();

        String leituraFormatada = leituraOriginal
            .replace("°C", " graus Celsius")
            .replace(":", " atual:");

        return ">>> " + leituraFormatada + " <<<";
    }
}
