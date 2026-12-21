package com.example.accounts.service;

import com.example.accounts.command.event.AccountUpdatedEvent;
import com.example.accounts.dto.AccountsDto;
import com.example.accounts.entity.Accounts;

public interface IAccountsService {

    /**
     *
     * @param account - Accounts Object
     */
    void createAccount(Accounts account);

    /**
     *
     * @param mobileNumber - Input Mobile Number
     * @return Accounts Details based on a given mobileNumber
     */
    AccountsDto fetchAccount(String mobileNumber);

    /**
     *
     * @param event - AccountUpdatedEvent Object
     * @return boolean indicating if the update of Account details is successful or not
     */
    boolean updateAccount(AccountUpdatedEvent event);

    /**
     *
     * @param accountNumber - Input Account Number
     * @return boolean indicating if the delete of Account details is successful or not
     */
    boolean deleteAccount(Long accountNumber);

    /**
     * @param oldMobileNumber - Old mobile number of Customer
     * @param newMobileNumber - New mobile number of Customer
     * @return boolean indicating if the update of Customer details is successful or not
     */
    boolean updateMobileNumber(String oldMobileNumber, String newMobileNumber);
}