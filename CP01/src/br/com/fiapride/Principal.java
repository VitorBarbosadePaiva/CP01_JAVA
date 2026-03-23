package br.com.fiapride;

import br.com.fiapride.model.Veiculo;

public class Principal {

    public static void main(String[] args) {
        // Instanciando o objeto corrigido
        Veiculo v1 = new Veiculo();
        
        // Usando Setters para atribuir valores com segurança
        v1.setProprietario("Carlos");
        v1.setPlaca("ABC-1234");
        
        // Testando a segurança: Tentativa de valor negativo será ignorada ou validada
        v1.abastecer(50); 
        
        // Realizando o consumo
        v1.consumir(10);
        
        // Exibindo os dados usando Getters [cite: 63, 67]
        System.out.println("--- Relatório FiapRide ---");
        System.out.println("Dono: " + v1.getProprietario());
        System.out.println("Placa: " + v1.getPlaca());
        System.out.println("Gasolina Atual: " + v1.getNivelCombustivel() + "L");
    }
}