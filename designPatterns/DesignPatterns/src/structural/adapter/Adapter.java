package structural.adapter;

/**
 * The Max Problem -
 * Max employee wants him to refractor the payment gateway code to accept a new payment system
 * The payment gateway, only accepts objects from the old payment system Xpay
 * Create an structural.adapter to allow PayD objects in the payment gateway
 */

/**
 * Current XPAY Interface
 */

interface Xpay{

    public String getCreditCardNo();
    public String getCustomerName();
    public String getCardExpMonth();
    public String getCardExpYear();
    public Short getCardCVVNo();
    public Double getAmount();

    public void setCreditCardNo(String creditCardNo);
    public void setCustomerName(String customerName);
    public void setCardExpMonth(String cardExpMonth);
    public void setCardExpYear(String cardExpYear);
    public void setCardCVVNo(Short cardCVVNo);
    public void setAmount(Double amount);
}

/**
 * PayD interface
 */
interface PayD{
    public String getCustCardNo();
    public String getCardOwnerName();
    public String getCardExpMonthDate();
    public Integer getCVVNo();
    public Double getTotalAmount();

    public void setCustCardNo(String custCardNo);
    public void setCardOwnerName(String cardOwnerName);
    public void setCardExpMonthDate(String cardExpMonthDate);
    public void setCVVNo(Integer cVVNo);
    public void setTotalAmount(Double totalAmount);
}

/**
 * Xpay interface implementation
 */

class XpayImpl implements Xpay{

    private String getCreditCardNo;
    private String getCustomerName;
    private String getCardExpMonth;
    private String getCardExpYear;
    private Short getCardCVVNo;
    private Double getAmount;

    @Override
    public String getCreditCardNo() {
        return getCreditCardNo;
    }

    @Override
    public String getCustomerName() {
        return getCustomerName;
    }

    @Override
    public String getCardExpMonth() {
        return getCardExpMonth;
    }

    @Override
    public String getCardExpYear() {
        return getCardExpYear;
    }

    @Override
    public Short getCardCVVNo() {
        return getCardCVVNo;
    }

    @Override
    public Double getAmount() {
        return getAmount;
    }

    @Override
    public void setCreditCardNo(String creditCardNo) {
        this.getCreditCardNo = creditCardNo;
    }

    @Override
    public void setCustomerName(String customerName) {
        this.getCustomerName = customerName;
    }

    @Override
    public void setCardExpMonth(String cardExpMonth) {
        this.getCardExpMonth = cardExpMonth;
    }

    @Override
    public void setCardExpYear(String cardExpYear) {
        this.getCardExpYear = cardExpYear;
    }

    @Override
    public void setCardCVVNo(Short cardCVVNo) {
        this.getCardCVVNo = cardCVVNo;
    }

    @Override
    public void setAmount(Double amount) {
        this.getAmount = amount;
    }
}

/**
 * We create an structural.adapter, which wraps/is dependent on Xpay and implements the PayD interface
 * Makes use of object composition [has-a] relationship
 */
class XpayToPayDAdapter implements PayD{

    private String getCustCardNo;
    private String getCardOwnerName;
    private String getCardExpMonthDate;
    private Integer getCVVNo;
    private Double getTotalAmount;
    private final Xpay xpay;

    //object composition
    public XpayToPayDAdapter(Xpay xpay){
        this.xpay = xpay;
        setProp();
    }

    private void setProp(){
        setCardOwnerName(this.xpay.getCustomerName());
        setCustCardNo(this.xpay.getCreditCardNo());
        setCardExpMonthDate(this.xpay.getCardExpMonth() + "/" + this.xpay.getCardExpYear());
        setCVVNo(this.xpay.getCardCVVNo().intValue());
        setTotalAmount(this.xpay.getAmount());
    }

    @Override
    public String getCustCardNo() {
        return getCustCardNo;
    }

    @Override
    public String getCardOwnerName() {
        return getCardOwnerName;
    }

    @Override
    public String getCardExpMonthDate() {
        return getCardExpMonthDate;
    }

    @Override
    public Integer getCVVNo() {
        return getCVVNo;
    }

    @Override
    public Double getTotalAmount() {
        return getTotalAmount;
    }

    @Override
    public void setCustCardNo(String custCardNo) {
        this.getCustCardNo = custCardNo;
    }

    @Override
    public void setCardOwnerName(String cardOwnerName) {
        this.getCardOwnerName = cardOwnerName;
    }

    @Override
    public void setCardExpMonthDate(String cardExpMonthDate) {
        this.getCardExpMonthDate = cardExpMonthDate;
    }

    @Override
    public void setCVVNo(Integer cVVNo) {
        this.getCVVNo = cVVNo;
    }

    @Override
    public void setTotalAmount(Double totalAmount) {
        this.getTotalAmount = totalAmount;
    }
}


public class Adapter {

    public static void main(String[] args) {

        // Object for Xpay
        Xpay xpay = new XpayImpl();
        xpay.setCreditCardNo("4789565874102365");
        xpay.setCustomerName("Max Warner");
        xpay.setCardExpMonth("09");
        xpay.setCardExpYear("25");
        xpay.setCardCVVNo((short)235);
        xpay.setAmount(2565.23);

        PayD payD = new XpayToPayDAdapter(xpay);
        testPayD(payD);
    }

    private static void testPayD(PayD payD){
        System.out.println(payD.getCardOwnerName());
        System.out.println(payD.getCustCardNo());
        System.out.println(payD.getCardExpMonthDate());
        System.out.println(payD.getCVVNo().toString());
        System.out.println(payD.getTotalAmount().toString());
    }
}
