package cmacica.exam.ms_loans_api.implementation;

import cmacica.exam.ms_loans_api.Service.PricingService;
import cmacica.exam.ms_loans_api.model.PricingRequest;
import cmacica.exam.ms_loans_api.model.PricingResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class PricingServiceImpl  implements PricingService {
    private final WebClient webClient;

    @Override
    public Mono<PricingResponse> getPricing(PricingRequest request) {
        return webClient.post()
                .uri("/getRate")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(PricingResponse.class);
    }

}
