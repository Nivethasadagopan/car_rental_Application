package carrental;

public final class RentalAgreement {
    private final String terms;
    private final double price;

    public RentalAgreement(String terms, double price) {
        this.terms = terms;
        this.price = price;
    }

    public String getTerms() { return terms; }
    public double getPrice() { return price; }
}
