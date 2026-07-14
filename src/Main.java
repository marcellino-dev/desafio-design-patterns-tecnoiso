import Facade.OrcamentoFacade;
import Strategy.CalibracaoRBC;
import Strategy.CalibracaoInterna;

public class Main { // nome da classe igual ao nome do arquivo (Main.java)
    public static void main(String[] args) {
        OrcamentoFacade facade = new OrcamentoFacade();

        // cliente pede calibração RBC de um manômetro
        facade.gerarOrcamento("Manômetro", new CalibracaoRBC());

        System.out.println();

        // cliente pede calibração interna de um paquímetro
        facade.gerarOrcamento("Paquímetro", new CalibracaoInterna());
    }
}