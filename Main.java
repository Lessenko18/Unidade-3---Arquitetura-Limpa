import controller.CompraController;
import repository.CompraConfigRepository;
import usecase.CalcularTotalCompraUseCase;

import java.util.HashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        CompraConfigRepository repository = new CompraConfigRepository();
        CalcularTotalCompraUseCase useCase = new CalcularTotalCompraUseCase(repository);
        CompraController controller = new CompraController(useCase);

        // compra acima de 100
        Map<String, Object> request1 = new HashMap<>();
        request1.put("valor", 200.0);
        request1.put("tipo_cliente", "VIP");
        System.out.println("Caso 1: " + controller.calcularTotal(request1));

        // compra abaixo de 100
        Map<String, Object> request2 = new HashMap<>();
        request2.put("valor", 50.0);
        request2.put("tipo_cliente", "NORMAL");
        System.out.println("Caso 2: " + controller.calcularTotal(request2));

        // valor muito baixo
        Map<String, Object> request3 = new HashMap<>();
        request3.put("valor", 5.0);
        request3.put("tipo_cliente", "VIP");
        System.out.println("Caso 3: " + controller.calcularTotal(request3));

        // valor inválido
        Map<String, Object> request4 = new HashMap<>();
        request4.put("valor", -10.0);
        request4.put("tipo_cliente", "NORMAL");
        System.out.println("Caso 4: " + controller.calcularTotal(request4));
    }
}

// Enunciado
// O objetivo desta atividade é exercitar a separação de responsabilidades e a identificação de regras de negócio, aplicando princípios básicos de organização de código.

// Você deverá refatorar um código existente (spaghetti code), organizando a solução em uma estrutura mais clara, separando as responsabilidades entre controller, use case, domain e repository.

 

// Regras de negócio

// O sistema realiza o cálculo do valor final de uma compra com base nas seguintes regras:

// Cliente VIP recebe 10% de desconto
// Compras acima de 100 recebem 5% de desconto adicional
// O valor final da compra não pode ser menor que 10