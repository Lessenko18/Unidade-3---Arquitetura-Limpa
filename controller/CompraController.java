package controller;

import usecase.CalcularTotalCompraUseCase;

import java.util.HashMap;
import java.util.Map;

public class CompraController {

    private final CalcularTotalCompraUseCase calcularTotalCompraUseCase;

    public CompraController(CalcularTotalCompraUseCase calcularTotalCompraUseCase) {
        this.calcularTotalCompraUseCase = calcularTotalCompraUseCase;
    }

    public Map<String, Object> calcularTotal(Map<String, Object> request) {
        Map<String, Object> response = new HashMap<>();

        try {
            Double valor = (Double) request.get("valor");
            String tipoCliente = (String) request.get("tipo_cliente");

            if (valor == null || valor <= 0) {
                response.put("erro", "Valor inválido");
                response.put("status_code", 400);
                return response;
            }

            Map<String, Object> resultado = calcularTotalCompraUseCase.executar(valor, tipoCliente);
            response.putAll(resultado);
            response.put("status_code", 200);

        } catch (Exception e) {
            response.put("erro", e.getMessage());
            response.put("status_code", 500);
        }

        return response;
    }
}
