package com.finance.microservices.models.finnhubModel;

/**
 * POJO class to represent JSON response when stock is received
 */
public class StockQuotes {

    private Double c;
    private Double d;
    private Double dp;
    private Double h;
    private Double l;
    private Double o;
    private Double pc;
    private Double t;

    public Double getC() {
        return c;
    }

    public void setC(Double c) {
        this.c = c;
    }

    public Double getD() {
        return d;
    }

    public void setD(Double d) {
        this.d = d;
    }

    public Double getDp() {
        return dp;
    }

    public void setDp(Double dp) {
        this.dp = dp;
    }

    public Double getH() {
        return h;
    }

    public void setH(Double h) {
        this.h = h;
    }

    public Double getL() {
        return l;
    }

    public void setL(Double l) {
        this.l = l;
    }

    public Double getO() {
        return o;
    }

    public void setO(Double o) {
        this.o = o;
    }

    public Double getPc() {
        return pc;
    }

    public void setPc(Double pc) {
        this.pc = pc;
    }

    public Double getT() {
        return t;
    }

    public void setT(Double t) {
        this.t = t;
    }

    @Override
    public String toString() {
        return "StockQuotes{" +
                "c=" + c +
                ", d=" + d +
                ", dp=" + dp +
                ", h=" + h +
                ", l=" + l +
                ", o=" + o +
                ", pc=" + pc +
                ", t=" + t +
                '}';
    }
}
