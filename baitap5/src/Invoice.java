public class Invoice {
    private int id ;
    private String invoiceCode ;
    private Double amount ;

    public Invoice(int id, String invoiceCode, Double amount) {
        this.id = id;
        this.invoiceCode = invoiceCode;
        this.amount = amount;
    }

    public Invoice(String invoiceCode, double amount, int i) {
    }

    public int getId() {
        return id;
    }

    public String getInvoiceCode() {
        return invoiceCode;
    }

    public Double getAmount() {
        return amount;
    }
    @Override
    public String toString() {
        return "ID :" + id + ", Ma hoa don " + invoiceCode + ", So tien : " + amount;
    }
}
