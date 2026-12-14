package com.example.profile.query.projection;

import com.example.common.event.AccountDataChangedEvent;
import com.example.common.event.CardDataChangedEvent;
import com.example.common.event.CustomerDataChangedEvent;
import com.example.common.event.LoanDataChangedEvent;
import com.example.profile.service.IProfileService;
import lombok.RequiredArgsConstructor;
import org.axonframework.config.ProcessingGroup;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@ProcessingGroup("customer-group")
public class ProfileProjection {

    private final IProfileService iProfileService;

    @EventHandler
    public void on(CustomerDataChangedEvent customerDataChangedEvent){
        iProfileService.handleCustomerDataChangedEvent(customerDataChangedEvent);
    }

    @EventHandler
    public void on(AccountDataChangedEvent accountDataChangedEvent){
        iProfileService.handleAccountDataChangedEvent(accountDataChangedEvent);
    }

    @EventHandler
    public void on(LoanDataChangedEvent loanDataChangedEvent){
        iProfileService.handleLoanDataChangedEvent(loanDataChangedEvent);
    }

    @EventHandler
    public void on(CardDataChangedEvent cardDataChangedEvent){
        iProfileService.handleCardDataChangedEvent(cardDataChangedEvent);
    }
}
