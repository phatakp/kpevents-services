package com.phatakp.kpevents_service.transactions.dtos;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserBalanceDTO  {
        private String clerkId;
        private String firstName;
        private String lastName;
        private String imageUrl;
        private String flatNumber;
        private String committee;
        private String txnType;
        private String txnSubType;
        private Float amount;
}
