package Tech.loan_service.controller;

import Tech.loan_service.model.Loan;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    private final List<Loan> loans = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @GetMapping
    public List<Loan> getAllLoans() {
        return loans;
    }

    @PostMapping
    public Loan createLoan(@RequestBody Loan loan) {

        loan.setId(idGenerator.getAndIncrement());
        loan.setStatus("PENDING");

        loans.add(loan);

        return loan;
    }
@PutMapping("/{id}")
public Loan updateLoan(@PathVariable Long id,
                       @RequestBody Loan updatedLoan) {

    for (Loan loan : loans) {

        if (loan.getId().equals(id)) {

            loan.setCustomerName(updatedLoan.getCustomerName());
            loan.setLoanAmount(updatedLoan.getLoanAmount());
            loan.setTenure(updatedLoan.getTenure());
            loan.setLoanType(updatedLoan.getLoanType());

            return loan;
        }
    }

    return null;
}@DeleteMapping("/{id}")
public String deleteLoan(@PathVariable Long id) {

    for (Loan loan : loans) {

        if (loan.getId().equals(id)) {

            loans.remove(loan);

            return "Loan deleted successfully!";
        }
    }

    return "Loan not found!";
}
}