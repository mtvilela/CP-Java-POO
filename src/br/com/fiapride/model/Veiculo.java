package br.com.fiapride.model;

public class Veiculo {

    private String proprietario;
    private String placa;
    private double combustivel;

    // Construtor
    public Veiculo(String proprietario, String placa) {
        this.setProprietario(proprietario);
        this.setPlaca(placa);
        this.setCombustivel(0);
    }


    public void setProprietario(String proprietario) {
        this.proprietario = proprietario;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    // Getter
    public String getProprietario() {
        return proprietario;
    }

    public String getPlaca() {
        return placa;
    }

    public double getCombustivel() {
        return combustivel;
    }

    // Setter com validação
    public void setCombustivel(double combustivel) {
        if (combustivel >= 0) {
            this.combustivel = combustivel;
        } else {
            System.out.println("Erro: combustível não pode ser negativo.");
        }
    }

    // Métodos de negócio
    public void abastecer(double quantidade) {
        if (quantidade > 0) {
            combustivel += quantidade;
        } else {
            System.out.println("Erro: Valor precisa ser maior que zero.");
        }
    }

    public void consumir(double quantidade) {
        if (quantidade > 0 && quantidade <= combustivel) {
            combustivel -= quantidade;
        } else {
            System.out.println("Erro: combustível insuficiente ou valor inválido.");
        }
    }
}