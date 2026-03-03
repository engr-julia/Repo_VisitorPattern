public class Telco implements TelcoSubscription {

    private int dataAllowance;
    private double promoPrice;
    private String telcoName;
    private boolean unliCallText;

    public Telco(int dataAllowance, double promoPrice, String telcoName, boolean unliCallText) {
        this.dataAllowance = dataAllowance;
        this.promoPrice = promoPrice;
        this.telcoName = telcoName;
        this.unliCallText = unliCallText;
    }

    public int getDataAllowance() {
        return dataAllowance;
    }

    public double getPromoPrice() {
        return promoPrice;
    }

    public String getTelcoName() {
        return telcoName;
    }

    public boolean hasUnliCallText() {
        return unliCallText;
    }

    @Override
    public String accept(PromoOffer visitor) {
        return visitor.visit(this);   // Double Dispatch happens here
    }
}