public class TelcoAllowance implements PromoOffer {

    @Override
    public String visit(Telco telco) {
        return telco.getTelcoName() + " offers "
                + telco.getDataAllowance() + "GB data for ₱"
                + telco.getPromoPrice() + " per month.";
    }
}