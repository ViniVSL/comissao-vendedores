package com.exemplo;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;
import java.text.DecimalFormat;

public class CalculadoraComissao {

    private static final String DADOS_VENDAS_JSON =
            "{\"vendas\": [" +
                    "  { \"vendedor\": \"João Silva\", \"valor\": 1200.50 }," +
                    "  { \"vendedor\": \"João Silva\", \"valor\": 950.75 }," +
                    "  { \"vendedor\": \"João Silva\", \"valor\": 1800.00 }," +
                    "  { \"vendedor\": \"João Silva\", \"valor\": 1400.30 }," +
                    "  { \"vendedor\": \"João Silva\", \"valor\": 1100.90 }," +
                    "  { \"vendedor\": \"João Silva\", \"valor\": 1550.00 }," +
                    "  { \"vendedor\": \"João Silva\", \"valor\": 1700.80 }," +
                    "  { \"vendedor\": \"João Silva\", \"valor\": 250.30 }," +
                    "  { \"vendedor\": \"João Silva\", \"valor\": 480.75 }," +
                    "  { \"vendedor\": \"João Silva\", \"valor\": 320.40 }," +
                    "  { \"vendedor\": \"Maria Souza\", \"valor\": 2100.40 }," +
                    "  { \"vendedor\": \"Maria Souza\", \"valor\": 1350.60 }," +
                    "  { \"vendedor\": \"Maria Souza\", \"valor\": 950.20 }," +
                    "  { \"vendedor\": \"Maria Souza\", \"valor\": 1600.75 }," +
                    "  { \"vendedor\": \"Maria Souza\", \"valor\": 1750.00 }," +
                    "  { \"vendedor\": \"Maria Souza\", \"valor\": 1450.90 }," +
                    "  { \"vendedor\": \"Maria Souza\", \"valor\": 400.50 }," +
                    "  { \"vendedor\": \"Maria Souza\", \"valor\": 180.20 }," +
                    "  { \"vendedor\": \"Maria Souza\", \"valor\": 90.75 }," +
                    "  { \"vendedor\": \"Carlos Oliveira\", \"valor\": 800.50 }," +
                    "  { \"vendedor\": \"Carlos Oliveira\", \"valor\": 1200.00 }," +
                    "  { \"vendedor\": \"Carlos Oliveira\", \"valor\": 1950.30 }," +
                    "  { \"vendedor\": \"Carlos Oliveira\", \"valor\": 1750.80 }," +
                    "  { \"vendedor\": \"Carlos Oliveira\", \"valor\": 1300.60 }," +
                    "  { \"vendedor\": \"Carlos Oliveira\", \"valor\": 300.40 }," +
                    "  { \"vendedor\": \"Carlos Oliveira\", \"valor\": 500.00 }," +
                    "  { \"vendedor\": \"Carlos Oliveira\", \"valor\": 125.75 }," +
                    "  { \"vendedor\": \"Ana Lima\", \"valor\": 1000.00 }," +
                    "  { \"vendedor\": \"Ana Lima\", \"valor\": 1100.50 }," +
                    "  { \"vendedor\": \"Ana Lima\", \"valor\": 1250.75 }," +
                    "  { \"vendedor\": \"Ana Lima\", \"valor\": 1400.20 }," +
                    "  { \"vendedor\": \"Ana Lima\", \"valor\": 1550.90 }," +
                    "  { \"vendedor\": \"Ana Lima\", \"valor\": 1650.00 }," +
                    "  { \"vendedor\": \"Ana Lima\", \"valor\": 75.30 }," +
                    "  { \"vendedor\": \"Ana Lima\", \"valor\": 420.90 }," +
                    "  { \"vendedor\": \"Ana Lima\", \"valor\": 315.40 }" +
                    "]}";

    public static void main(String[] args) {
        Map<String, Double> comissoesPorVendedor = new HashMap<>();

        JSONObject jsonObject = new JSONObject(DADOS_VENDAS_JSON);
        JSONArray vendas = jsonObject.getJSONArray("vendas");

        for (int i = 0; i < vendas.length(); i++) {
            JSONObject venda = vendas.getJSONObject(i);
            String vendedor = venda.getString("vendedor");
            double valorVenda = venda.getDouble("valor");

            double comissao = calcularComissao(valorVenda);

            double comissaoAtual = comissoesPorVendedor.getOrDefault(vendedor, 0.0);
            comissoesPorVendedor.put(vendedor, comissaoAtual + comissao);
        }

        imprimirResultados(comissoesPorVendedor);
    }

    private static double calcularComissao(double valorVenda) {
        double taxaComissao;

        if (valorVenda < 100.00) {
            taxaComissao = 0.0;
        } else if (valorVenda < 500.00) {
            taxaComissao = 0.01;
        } else {
            taxaComissao = 0.05;
        }

        return valorVenda * taxaComissao;
    }

    private static void imprimirResultados(Map<String, Double> comissoes) {
        DecimalFormat df = new DecimalFormat("#,##0.00");

        System.out.println("--- 💰 Cálculo de Comissão Total por Vendedor ---");
        for (Map.Entry<String, Double> entry : comissoes.entrySet()) {
            String vendedor = entry.getKey();
            double totalComissao = entry.getValue();
            System.out.println(vendedor + ": R$" + df.format(totalComissao));
        }
        System.out.println("-------------------------------------------------");
    }
}