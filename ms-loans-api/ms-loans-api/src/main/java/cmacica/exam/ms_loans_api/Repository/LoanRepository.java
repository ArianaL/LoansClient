package cmacica.exam.ms_loans_api.Repository;


import cmacica.exam.ms_loans_api.model.Loans;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoanRepository extends ReactiveCrudRepository<Loans, Long> {

}