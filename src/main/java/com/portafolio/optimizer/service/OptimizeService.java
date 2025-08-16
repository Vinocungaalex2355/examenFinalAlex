package com.portafolio.optimizer.service;

import com.portafolio.optimizer.dto.ItemDto;
import com.portafolio.optimizer.dto.OptimizeInput;
import com.portafolio.optimizer.dto.OptimizeOutput;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class OptimizeService {

    public OptimizeOutput optimizar(OptimizeInput input) {
        // Validación: nombres únicos
        Set<String> names = new HashSet<>();
        for (ItemDto it : input.getObjetos()) {
            if (!names.add(it.getNombre())) {
                throw new IllegalArgumentException("Los nombres de objetos deben ser únicos");
            }
        }

        final int W = input.getCapacidad();
        if (W == 0 || input.getObjetos().isEmpty()) {
            return new OptimizeOutput(Collections.emptyList(), 0, 0);
        }

        final List<ItemDto> items = input.getObjetos();
        final int n = items.size();

        int[] peso = new int[n + 1];
        int[] val  = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            peso[i] = items.get(i - 1).getPeso();
            val[i]  = items.get(i - 1).getGanancia();
        }

        // DP 2D: dp[i][w] = ganancia máx usando los primeros i items con capacidad w
        int[][] dp = new int[n + 1][W + 1];
        for (int i = 1; i <= n; i++) {
            for (int w = 0; w <= W; w++) {
                dp[i][w] = dp[i - 1][w]; // no tomar i
                if (peso[i] <= w) {
                    dp[i][w] = Math.max(dp[i][w], dp[i - 1][w - peso[i]] + val[i]); // tomar i
                }
            }
        }

        // Reconstrucción exacta
        int w = W;
        List<Integer> selIdx = new ArrayList<>();
        for (int i = n; i >= 1; i--) {
            if (peso[i] <= w && dp[i][w] == dp[i - 1][w - peso[i]] + val[i]) {
                selIdx.add(i - 1); // índice en 'items'
                w -= peso[i];
            }
        }
        Collections.reverse(selIdx);

        List<String> seleccionados = new ArrayList<>();
        int pesoTotal = 0, gananciaTotal = 0;
        for (int idx : selIdx) {
            ItemDto it = items.get(idx);
            seleccionados.add(it.getNombre());
            pesoTotal += it.getPeso();
            gananciaTotal += it.getGanancia();
        }

        return new OptimizeOutput(seleccionados, gananciaTotal, pesoTotal);
    }
}
