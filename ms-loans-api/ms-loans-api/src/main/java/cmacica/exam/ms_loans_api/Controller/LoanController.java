package cmacica.exam.ms_loans_api.Controller;

import cmacica.exam.ms_loans_api.Service.LoanService;
import cmacica.exam.ms_loans_api.model.Loans;
import cmacica.exam.ms_loans_api.model.PricingResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/loans")
@RequiredArgsConstructor
public class LoanController {

    private final LoanService loanService;

    @GetMapping
    public Flux<Loans> getAllLoans() {
        return loanService.getAllLoans();
    }

    @GetMapping("/{id}")
    public Mono<Loans> getLoanById(@PathVariable Long id) {
        return loanService.getLoanById(id);
    }

    @PostMapping
    public Mono<Loans> createLoan(@RequestBody Loans loan) {
        return loanService.createLoan(loan);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> deleteLoan(@PathVariable Long id) {
        return loanService.deleteLoan(id);
    }
}