void main() {
    String nome = IO.readln("Informe seu nome:");
    
    char genero = IO.readln("Informe seu gênero (M: masculino, F: feminino, N: prefiro não informar):").toUpperCase().charAt(0);
    
    double altura = Double.parseDouble(IO.readln("Informe sua altura em metros (ex: 1.75):"));
    double peso = Double.parseDouble(IO.readln("Informe seu peso em quilos (ex: 70.5):"));

    double imc = calcularIMC(peso, altura);

    classificarEExibir(nome, genero, imc);
}

double calcularIMC(double peso, double altura) {
    return peso / (altura * altura);
}

void classificarEExibir(String nome, char genero, double imc) {
    String classificacao = "";

    switch (genero) {
        case 'M':
            if (imc < 20) {
                classificacao = "Abaixo do Normal";
            } else if (imc < 25) { 
                classificacao = "Normal";
            } else if (imc < 30) { 
                classificacao = "Obesidade Leve";
            } else if (imc < 40) { 
                classificacao = "Obesidade Moderada";
            } else { 
                classificacao = "Obesidade Mórbida";
            }
            break;

        case 'F':
        case 'N': 
            if (imc < 19) {
                classificacao = "Abaixo do Normal";
            } else if (imc < 24) { 
                classificacao = "Normal";
            } else if (imc < 29) { 
                classificacao = "Obesidade Leve";
            } else if (imc < 39) { 
                classificacao = "Obesidade Moderada";
            } else { 
                classificacao = "Obesidade Mórbida";
            }
            break;

        default:
            System.out.println("\nErro: Gênero inválido. Digite M, F ou N.");
            return; 
    }

    System.out.println("\n--- Resultado ---");
    System.out.println("Nome: " + nome);
    System.out.println("Gênero: " + genero);
    System.out.printf("IMC: %.1f\n", imc); 
    System.out.println("Classificação: " + classificacao);
}