package cmacica.exam.ms_loans_api.Service;

import cmacica.exam.ms_loans_api.Repository.LoanRepository;
import cmacica.exam.ms_loans_api.model.Loans;
import cmacica.exam.ms_loans_api.model.PricingRequest;
import cmacica.exam.ms_loans_api.model.PricingResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class LoanService {

    private final LoanRepository loanRepository;

    public Flux<Loans> getAllLoans() {
        return loanRepository.findAll();
    }

    public Mono<Loans> getLoanById(Long id) {
        return loanRepository.findById(id);
    }

    public Mono<Loans> createLoan(Loans loan) {
        return loanRepository.save(loan);
    }

    public Mono<Void> deleteLoan(Long id) {
        return loanRepository.deleteById(id);
    }
}