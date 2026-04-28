package com.phatakp.kpevents_service.transactions.services.annadaan;

import com.phatakp.kpevents_service.transactions.dtos.annadaan.AnnadaanItemRequestDTO;
import com.phatakp.kpevents_service.transactions.dtos.annadaan.AnnadaanItemDTO;
import com.phatakp.kpevents_service.transactions.models.annadaan.AnnadaanItem;
import jakarta.validation.Valid;

import java.util.List;

public interface AnnadaanItemService {
    AnnadaanItem getItemById(long id);

    List<AnnadaanItemDTO> getAnnadaanItemsForYear(Short year);

    AnnadaanItemDTO addNewAnnadaanItem(@Valid AnnadaanItemRequestDTO request, String loggedInUserID);

    AnnadaanItemDTO updateAnnadaanItem(@Valid AnnadaanItemRequestDTO request, Long itemId, String loggedInUserID);

    void deleteAnnadaanItem(Long itemId, String loggedInUserID);
}
