package com.example.accounts.query.projection;

import com.example.accounts.command.event.AccountCreatedEvent;
import com.example.accounts.command.event.AccountDeletedEvent;
import com.example.accounts.command.event.AccountUpdatedEvent;
import com.example.accounts.entity.Accounts;
import com.example.accounts.service.IAccountsService;
import com.example.common.event.AccntMobNumRollbackedEvent;
import com.example.common.event.AccntMobileNumUpdatedEvent;
import lombok.RequiredArgsConstructor;
import org.axonframework.config.ProcessingGroup;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@ProcessingGroup("account-group")
public class AccountProjection {

    private final IAccountsService iAccountsService;

    @EventHandler
    public void on(AccountCreatedEvent event) {
        Accounts accountEntity = new Accounts();
        BeanUtils.copyProperties(event, accountEntity);
        iAccountsService.createAccount(accountEntity);
    }

    @EventHandler
    public void on(AccountUpdatedEvent event) {
        iAccountsService.updateAccount(event);
    }

    @EventHandler
    public void on(AccountDeletedEvent event) {
        iAccountsService.deleteAccount(event.getAccountNumber());
    }

    @EventHandler
    public void on(AccntMobileNumUpdatedEvent accntMobileNumUpdatedEvent) {
        iAccountsService.updateMobileNumber(accntMobileNumUpdatedEvent.getMobileNumber(), accntMobileNumUpdatedEvent.getNewMobileNumber());
    }

    @EventHandler
    public void on(AccntMobNumRollbackedEvent accntMobNumRollbackedEvent) {
        iAccountsService.updateMobileNumber(accntMobNumRollbackedEvent.getNewMobileNumber(), accntMobNumRollbackedEvent.getMobileNumber());
    }

}