package Singleton;

public class CatalogoEquipamentos {
    // única instância da classe (Singleton)
    private static CatalogoEquipamentos instancia;

    private CatalogoEquipamentos() {
        // construtor privado impede criação externa com "new"
    }

    // ponto único de acesso à instância
    public static CatalogoEquipamentos getInstancia() {
        if (instancia == null) { // só cria se ainda não existe
            instancia = new CatalogoEquipamentos();
        }
        return instancia;
    }

    // retorna o preço base da calibração conforme o tipo de equipamento
    public double getPrecoBase(String tipoEquipamento) {
        switch (tipoEquipamento) {
            case "Manômetro": return 150.0;
            case "Paquímetro": return 90.0;
            case "Torquímetro": return 200.0;
            default: return 100.0;
        }
    }
}