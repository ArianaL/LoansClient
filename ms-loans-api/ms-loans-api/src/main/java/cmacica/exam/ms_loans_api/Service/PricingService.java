package cmacica.exam.ms_loans_api.Service;
import cmacica.exam.ms_loans_api.model.PricingRequest;
import cmacica.exam.ms_loans_api.model.PricingResponse;
import reactor.core.publisher.Mono;

public interface PricingService {
    Mono<PricingResponse> getPricing(PricingRequest request);
}
