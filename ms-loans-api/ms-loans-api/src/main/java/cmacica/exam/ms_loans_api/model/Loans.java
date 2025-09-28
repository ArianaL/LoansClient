package cmacica.exam.ms_loans_api.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;

@Getter
@Setter
@Table("loans")
public class Loans {

    @Column("idaccount")
    private Short  idAccount;

    @Column("rate")
    private BigDecimal rate;

}
