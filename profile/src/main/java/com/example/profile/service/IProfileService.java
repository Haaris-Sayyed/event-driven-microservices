package com.example.profile.service;

import com.example.common.event.AccountDataChangedEvent;
import com.example.common.event.CardDataChangedEvent;
import com.example.common.event.CustomerDataChangedEvent;
import com.example.common.event.LoanDataChangedEvent;
import com.example.profile.dto.ProfileDto;

public interface IProfileService {

    /**
     * @param accountDataChangedEvent - AccountDataChangedEvent Object
     */
    void handleAccountDataChangedEvent(AccountDataChangedEvent accountDataChangedEvent);

    /**
     * @param loanDataChangedEvent - LoanDataChangedEvent Object
     */
    void handleLoanDataChangedEvent(LoanDataChangedEvent loanDataChangedEvent);

    /**
     * @param cardDataChangedEvent - CardDataChangedEvent Object
     */
    void handleCardDataChangedEvent(CardDataChangedEvent cardDataChangedEvent);

    /**
     * @param customerDataChangedEvent - CustomerDataChangedEvent Object
     */
    void handleCustomerDataChangedEvent(CustomerDataChangedEvent customerDataChangedEvent);

    /**
     * @param mobileNumber - Input Mobile Number
     * @return Profile Details based on a given mobileNumber
     */
    ProfileDto fetchProfile(String mobileNumber);

}
