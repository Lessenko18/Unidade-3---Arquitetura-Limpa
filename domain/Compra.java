package domain;

public class Compra {

    private final double valor;
    private final String tipoCliente;

    private final double percentualDescontoVip;
    private final double percentualDescontoAdicional;
    private final double valorMinimo;

    public Compra(double valor, String tipoCliente,
                  double percentualDescontoVip,
                  double percentualDescontoAdicional,
                  double valorMinimo) {

        if (valor <= 0) {
            throw new IllegalArgumentException("Valor inválido");
        }

        this.valor = valor;
        this.tipoCliente = tipoCliente;
        this.percentualDescontoVip = percentualDescontoVip;
        this.percentualDescontoAdicional = percentualDescontoAdicional;
        this.valorMinimo = valorMinimo;
    }

    public double calcularTotal() {
        double total = valor;

        if ("VIP".equals(tipoCliente)) {
            total = total * (1 - percentualDescontoVip);
        }

        if (valor > 100) {
            total = total * (1 - percentualDescontoAdicional);
        }

        if (total < valorMinimo) {
            total = valorMinimo;
        }

        return Math.round(total * 100.0) / 100.0;
    }

    public double getValor() {
        return valor;
    }

    public String getTipoCliente() {
        return tipoCliente;
    }
}
