package org.example;

import java.math.BigDecimal;

/**
 * Money can be defined as a way to store value
 *
 * TODO - use the four primary functuons of money in economics to upadate
 */
public abstract class Money {
    //just a representation of value
    protected Boolean intrinsicValue;
    protected Boolean fungible;
    protected Trust trust;
    protected Weight weight;

    protected Money(Boolean intrinsicValue, Boolean fungible, Trust trust, Weight weight){
        this.intrinsicValue = intrinsicValue;
        this.fungible = fungible;
        this.trust = trust;
        this.weight = weight;
    }

    abstract void calculateTotalAmount(Currency currencyType, Boolean intrinsicValue);
    abstract boolean isPortable();

}
