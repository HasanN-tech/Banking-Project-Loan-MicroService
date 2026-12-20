package Tech.loan_service.model;

public class Loan {

    private Long id;
    private String customerName;
    private Double loanAmount;
    private Integer tenure;
    private String loanType;
    private String status;

    public Loan() {
    }

    public Loan(Long id, String customerName, Double loanAmount,
                Integer tenure, String loanType, String status) {
        this.id = id;
        this.customerName = customerName;
        this.loanAmount = loanAmount;
        this.tenure = tenure;
        this.loanType = loanType;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public Double getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(Double loanAmount) {
        this.loanAmount = loanAmount;
    }

    public Integer getTenure() {
        return tenure;
    }

    public void setTenure(Integer tenure) {
        this.tenure = tenure;
    }

    public String getLoanType() {
        return loanType;
    }

    public void setLoanType(String loanType) {
        this.loanType = loanType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}