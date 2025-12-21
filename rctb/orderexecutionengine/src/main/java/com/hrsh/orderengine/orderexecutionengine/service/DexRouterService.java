package com.hrsh.orderengine.orderexecutionengine.service;



@Service
public class DexRouterService {
    public DexQuote bestQuote() {
        double raydium = 100 + Math.random() * 5;
        double meteora = 100 + Math.random() * 5;

        return raydium < meteora
                ? new DexQuote("Raydium", raydium)
                : new DexQuote("Meteora", meteora);
    }
}
