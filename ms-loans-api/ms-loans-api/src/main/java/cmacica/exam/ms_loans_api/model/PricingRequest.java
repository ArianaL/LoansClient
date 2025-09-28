package cmacica.exam.ms_loans_api.model;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PricingRequest {
    private BigDecimal loanAmount;
    private  Integer term;
}
