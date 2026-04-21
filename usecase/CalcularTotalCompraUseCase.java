package usecase;

import domain.Compra;
import repository.CompraConfigRepository;

import java.util.HashMap;
import java.util.Map;

public class CalcularTotalCompraUseCase {

    private final CompraConfigRepository configRepository;

    public CalcularTotalCompraUseCase(CompraConfigRepository configRepository) {
        this.configRepository = configRepository;
    }

    public Map<String, Object> executar(double valor, String tipoCliente) {
        Compra compra = new Compra(
                valor,
                tipoCliente,
                configRepository.getPercentualDescontoVip(),
                configRepository.getPercentualDescontoAdicional(),
                configRepository.getValorMinimo()
        );

        double valorFinal = compra.calcularTotal();

        Map<String, Object> resultado = new HashMap<>();
        resultado.put("valor_original", compra.getValor());
        resultado.put("tipo_cliente", compra.getTipoCliente());
        resultado.put("valor_final", valorFinal);

        return resultado;
    }
}
