package Strategy;

public class CalibracaoRBC implements TipoCalibracao {
    @Override
    public double calcularValor(double precoBase) {
        return precoBase * 1.8; // certificado RBC tem custo maior (acreditação)
    }
}