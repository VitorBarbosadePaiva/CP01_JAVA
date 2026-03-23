package br.com.fiapride.model;

public class Veiculo {
    // Atributos privados para garantir o encapsulamento 
    private String proprietario;
    private String placa;
    private double nivelCombustivel;

    // Getters e Setters (A "blindagem" do código) 
    public String getProprietario() {
        return proprietario;
    }

    public void setProprietario(String proprietario) {
        this.proprietario = proprietario;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public double getNivelCombustivel() {
        return nivelCombustivel;
    }

    // Método para adicionar combustível com validação
    public void abastecer(double litros) {
        if (litros > 0) {
            this.nivelCombustivel += litros;
        } else {
            System.out.println("Erro: Quantidade de abastecimento deve ser positiva.");
        }
    }

    // Método para gastar combustível com validação
    public void consumir(double litros) {
        if (litros <= this.nivelCombustivel) {
            this.nivelCombustivel -= litros;
        } else {
            System.out.println("Erro: Combustível insuficiente para a viagem.");
        }
    }
}