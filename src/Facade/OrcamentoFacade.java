package Facade;

import Singleton.CatalogoEquipamentos;
import Strategy.TipoCalibracao;

public class OrcamentoFacade {
    private CatalogoEquipamentos catalogo = CatalogoEquipamentos.getInstancia();

    //método único que o cliente do sistema chama
    public void gerarOrcamento(String equipamento, TipoCalibracao tipoCalibracao) {
        double precoBase = catalogo.getPrecoBase(equipamento); // busca no catálogo
        double valorFinal = tipoCalibracao.calcularValor(precoBase); // aplica a estratégia

        System.out.println("Orçamento Tecnoiso ");
        System.out.println("Equipamento: " + equipamento);
        System.out.println("Valor final: R$ " + valorFinal);
    }
}