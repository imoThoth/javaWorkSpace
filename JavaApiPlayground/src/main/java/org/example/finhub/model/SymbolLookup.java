package org.example.finhub.model;

import java.util.List;

public class SymbolLookup {

    private int count;
    List<SymbolResult> result;

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public List<SymbolResult> getResult() {
        return result;
    }

    public void setResult(List<SymbolResult> result) {
        this.result = result;
    }

    @Override
    public String toString() {
        return "SymbolLookup{" +
                "count=" + count +
                '}';
    }
}
