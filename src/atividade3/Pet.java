package atividade3;
public class Pet {
    
    // Atributos com os três tipos de visibilidade obrigatórios
    public String nome;          //public
    protected String especie;    //protected
    private int idade;           // private
    private double peso;         // private
    private int energia;         // private
    private int fome;            // private
    private int felicidade;      // private
    
    // ========== GETTERS E SETTERS ==========
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public int getEnergia() {
        return energia;
    }

    public void setEnergia(int energia) {
        this.energia = energia;
    }

    public int getFome() {
        return fome;
    }

    public void setFome(int fome) {
        this.fome = fome;
    }

    public int getFelicidade() {
        return felicidade;
    }

    public void setFelicidade(int felicidade) {
        this.felicidade = felicidade;
    }

    //MÉTODOS DE AÇÃO
    public void alimentar() {
        this.fome += 20;
        if (this.fome > 100) {
            this.fome = 100;
        }
        this.energia -= 5;
        if (this.energia < 0) {
            this.energia = 0;
        }
        System.out.println("Pet alimentado com sucesso!");
    }

    public void brincar() {
        this.felicidade += 20;
        this.energia -= 15;
        this.fome -= 10;

        //Garantir que os valores fiquem entre 0 e 100
        if (this.felicidade > 100) this.felicidade = 100;
        if (this.felicidade < 0) this.felicidade = 0;
        if (this.energia > 100) this.energia = 100;
        if (this.energia < 0) this.energia = 0;
        if (this.fome > 100) this.fome = 100;
        if (this.fome < 0) this.fome = 0;

        System.out.println("Pet brincou e se divertiu!");
    }

    public void dormir() {
        this.energia += 30;
        if (this.energia > 100) {
            this.energia = 100;
        }
        this.fome += 10;
        if (this.fome > 100) {
            this.fome = 100;
        }
        System.out.println("Pet dormiu e recuperou energia!");
    }

    public void verificarEstado() {
        if (this.felicidade >= 70) {
            System.out.println("Estado: Muito feliz");
        } else if (this.felicidade >= 40) {
            System.out.println("Estado: Feliz");
        } else {
            System.out.println("Estado: Triste");
        }

        if (this.energia < 20) {
            System.out.println("O pet esta cansado!");
        }
    }

    public void calcularBanho() {
        double valor;
        if (this.peso <= 5.0) {
            valor = 30.00;
        } else if (this.peso <= 10.0) {
            valor = 45.00;
        } else {
            valor = 60.00;
        }
        System.out.printf("Valor do banho: R$ %.2f%n", valor);
    }

    public void verificarSaude() {
        // Utilizando operadores lógicos (&&)
        boolean saudavel = (this.idade < 15) && (this.peso > 1.0) && (this.energia >= 30) && (this.fome >= 30);

        if (saudavel) {
            System.out.println("O pet esta saudavel!");
        } else {
            System.out.println("O pet NAO esta saudavel.");
        }
    }

    public void mostrarFicha() {
        System.out.println("\n===== FICHA DO PET =====");
        System.out.println("Nome: " + this.nome);
        System.out.println("Especie: " + this.especie);
        System.out.println("Idade: " + this.idade + " anos");
        System.out.println("Peso: " + this.peso + " kg");
        System.out.println("Energia: " + this.energia);
        System.out.println("Fome: " + this.fome);
        System.out.println("Felicidade: " + this.felicidade);

        // Estado atual
        System.out.print("Estado atual: ");
        if (this.felicidade >= 70) {
            System.out.println("Muito feliz");
        } else if (this.felicidade >= 40) {
            System.out.println("Feliz");
        } else {
            System.out.println("Triste");
        }

        if (this.energia < 20) {
            System.out.println("O pet esta cansado!");
        }
        System.out.println("========================");
    }
}
