package com.phatakp.kpevents_service.transactions.services.temple;

import com.phatakp.kpevents_service.transactions.dtos.annadaan.AnnadaanItemDTO;
import com.phatakp.kpevents_service.transactions.dtos.annadaan.AnnadaanItemRequestDTO;
import com.phatakp.kpevents_service.transactions.dtos.temple.TempleItemDTO;
import com.phatakp.kpevents_service.transactions.dtos.temple.TempleItemRequestDTO;
import com.phatakp.kpevents_service.transactions.models.annadaan.AnnadaanItem;
import com.phatakp.kpevents_service.transactions.models.temple.TempleItem;
import jakarta.validation.Valid;

import java.util.List;

public interface TempleItemService {
    TempleItem getItemById(long id);

    List<TempleItemDTO> getTempleItems();

    TempleItemDTO addNewTempleItem(@Valid TempleItemRequestDTO request, String loggedInUserID);

    TempleItemDTO updateTempleItem(@Valid TempleItemRequestDTO request, Long itemId, String loggedInUserID);

    void deleteTempleItem(Long itemId, String loggedInUserID);
}
