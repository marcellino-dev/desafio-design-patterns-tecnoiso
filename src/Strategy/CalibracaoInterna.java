package Strategy;

public class CalibracaoInterna implements TipoCalibracao {
    @Override
    public double calcularValor(double precoBase) {
        return precoBase * 1.0; // sem acréscimo, calibração simples
    }
}