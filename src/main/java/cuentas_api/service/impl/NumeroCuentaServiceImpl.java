package cuentas_api.service.impl;

import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import cuentas_api.service.NumeroCuentasService;

@Service
public class NumeroCuentaServiceImpl implements NumeroCuentasService {

    private final AtomicLong contador = new AtomicLong(100_000_000L);

    @Override
    public String siguiente() {
        return Long.toString(contador.getAndIncrement());
    }
}

