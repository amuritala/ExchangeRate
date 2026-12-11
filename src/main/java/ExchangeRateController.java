import com.techstackng.corebanking.ExchangeRateService;
import com.techstackng.corebanking.dto.QueryCurrencyExchangeRequest;
import com.techstackng.corebanking.stub.QUERYCYDRATEEIOFSRES;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ExchangeRateController {
    @Autowired
    private ExchangeRateService exchangeservice ;


    @PostMapping("/api/v1/exchangerate")
    public QUERYCYDRATEEIOFSRES queryexchange (@Valid @RequestBody QueryCurrencyExchangeRequest request) {
        QUERYCYDRATEEIOFSRES responseMsg =  exchangeservice.queryExchangeRate(request);
        return responseMsg;

    }




}
