package HSBV.AccountOrg.service.impl;

import HSBV.AccountOrg.service.MathService;

import java.util.logging.Logger;

public class MathServiceImpl implements MathService {

    private static Logger logger = Logger.getLogger(MathServiceImpl.class.getName());

    @Override
    public Double sum(Double a, Double b) {
        logger.info("sum " + a + " " + b);
        return a + b;
    }

    @Override
    public Double sub(Double a, Double b) {
        return 0.0;
    }

    @Override
    public Double mul(Double a, Double b) {
        return 0.0;
    }

    @Override
    public Double div(Double a, Double b) {
        return 0.0;
    }

    @Override
    public Double mod(Double a, Double b) {
        return 0.0;
    }

    @Override
    public Double abs(Double a) {
        return 0.0;
    }
}
