package com.example.common.event;

import lombok.Data;

@Data
public class LoanDataChangedEvent {

    private String mobileNumber;
    private long loanNumber;
}
