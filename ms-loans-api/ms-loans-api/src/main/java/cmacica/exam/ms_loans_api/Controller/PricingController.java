package cmacica.exam.ms_loans_api.Controller;

import cmacica.exam.ms_loans_api.Service.LoanService;
import cmacica.exam.ms_loans_api.Service.PricingService;
import cmacica.exam.ms_loans_api.model.Loans;
import cmacica.exam.ms_loans_api.model.PricingRequest;
import cmacica.exam.ms_loans_api.model.PricingResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/pricing")
@RequiredArgsConstructor
@Slf4j
public class PricingController {
    private final PricingService pricingService;
    private final LoanService loanService;
    @PostMapping("/get")
    public  Mono<PricingResponse> calculatePricing(@RequestBody PricingRequest request) {
        log.info("Iniciando Loans");
        return pricingService.getPricing(request)
                .flatMap(loanResponse -> {
                        Loans loanObject = new Loans();
                        loanObject.setRate(loanResponse.getRate());
                        return loanService.createLoan(loanObject)
                                .thenReturn(loanResponse)
                                .onErrorResume(e -> {
                                    log.error("Error grabando loan en bd.");
                                    return Mono.just(loanResponse);
                                });
                    }
                );




    }
}
