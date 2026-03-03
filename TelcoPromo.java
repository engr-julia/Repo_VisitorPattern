public class TelcoPromo {

    public static void main(String[] args) {

        TelcoSubscription smart = new Telco(15, 500, "Smart", false);
        TelcoSubscription globe = new Telco(10, 450, "Globe", true);
        TelcoSubscription ditto = new Telco(8, 400, "Ditto", true);

        PromoOffer allowanceVisitor = new TelcoAllowance();
        PromoOffer unliVisitor = new UnliCallTextPackage();

        System.out.println("=== DATA ALLOWANCE OFFER ===");
        System.out.println(smart.accept(allowanceVisitor));
        System.out.println(globe.accept(allowanceVisitor));
        System.out.println(ditto.accept(allowanceVisitor));

        System.out.println("\n=== UNLI CALL & TEXT OFFER ===");
        System.out.println(smart.accept(unliVisitor));
        System.out.println(globe.accept(unliVisitor));
        System.out.println(ditto.accept(unliVisitor));
    }
}