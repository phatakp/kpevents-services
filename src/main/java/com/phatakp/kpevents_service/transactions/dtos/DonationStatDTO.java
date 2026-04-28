package com.phatakp.kpevents_service.transactions.dtos;

import com.phatakp.kpevents_service.members.models.Committee;
import com.phatakp.kpevents_service.users.models.Building;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;


public interface DonationStatDTO {
    String getCommittee();
    Short getYear();
    String getBuilding();
    Float getAmount();
}
