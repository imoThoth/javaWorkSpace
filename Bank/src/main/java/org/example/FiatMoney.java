package org.example;

public class FiatMoney extends Money{

    private static final Weight FIAT_MONEY_WEIGHT = Weight.LIGHT;
    private static final Boolean FIXED_INTRINSIC_VALUE = false;
    private static final Trust FIXED_TRUST = Trust.MEDIUM;
    private static final Boolean FIXED_FUNGIBILITY = true;

    protected final String fiatName;
    protected final String fiatCode;


    protected FiatMoney(String fiatName, String getFiatMoneyCountry){
        super(FIXED_INTRINSIC_VALUE, FIXED_FUNGIBILITY, FIXED_TRUST, FIAT_MONEY_WEIGHT);
        this.fiatName = fiatName;
        this.fiatCode = getFiatMoneyCountry;
    }

    public String getFiatName() {
        return fiatName;
    }

    public String getFiatCode() {
        return fiatCode;
    }

    @Override
    protected boolean isPortable() {
        return Weight.LIGHT == weight;
    }

    @Override
    void calculateTotalAmount(Currency currencyType, Boolean intrinsicValue){
        if(!intrinsicValue){
            if(Currency.FIAT == currencyType){
                System.out.println("There is an unlimited amount of money to print");
            }
        }
    }
}
