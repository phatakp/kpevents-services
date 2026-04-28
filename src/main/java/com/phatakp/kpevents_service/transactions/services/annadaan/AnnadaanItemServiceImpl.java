package com.phatakp.kpevents_service.transactions.services.annadaan;

import com.phatakp.kpevents_service.control.ControlService;
import com.phatakp.kpevents_service.exceptions.APIException;
import com.phatakp.kpevents_service.transactions.dtos.annadaan.AnnadaanItemRequestDTO;
import com.phatakp.kpevents_service.transactions.dtos.annadaan.AnnadaanItemDTO;
import com.phatakp.kpevents_service.transactions.models.annadaan.AnnadaanItem;
import com.phatakp.kpevents_service.transactions.repositories.annadaan.AnnadaanItemRepository;
import com.phatakp.kpevents_service.transactions.utils.AnnadaanMapper;
import com.phatakp.kpevents_service.users.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AnnadaanItemServiceImpl implements AnnadaanItemService {
    private final AnnadaanItemRepository annadaanItemRepository;
    private final UserService userService;
    private final ControlService controlService;

    /**
     * @param id id of Annadaan Item
     * @return AnnadaanItem
     */
    @Override
    public AnnadaanItem getItemById(long id) {
        return annadaanItemRepository.findAnnadaanItemById(id).orElseThrow(()->
                new APIException("Item not found with id " + id, HttpStatus.NOT_FOUND));
    }

    /**
     * @param year Year for which items are required
     * @return AnnadaanItemResp
     */
    @Override
    public List<AnnadaanItemDTO> getAnnadaanItemsForYear(Short year) {
        return annadaanItemRepository.getAnnadaanItems()
                .stream()
                .map(item->AnnadaanMapper.mapToItemRespDTO(item,year))
                .toList();
    }

    /**
     * @param request details for Annadaan Item
     * @return Annadaan item
     */
    @Override
    public AnnadaanItemDTO addNewAnnadaanItem(AnnadaanItemRequestDTO request, String loggedInUserID) {
        userService.assertIsAdmin(loggedInUserID,"add annadaan item");
        var control = controlService.getControlRecord();
        var item = annadaanItemRepository.findAnnadaanItemByItemName(request.getItemName()).orElse(null);
        if (item != null) {
            throw new APIException("Annadaan item already exists with name: " + request.getItemName(),
                    HttpStatus.BAD_REQUEST);
        }
        var savedItem = annadaanItemRepository.save(AnnadaanMapper.mapToEntity(request));
        return AnnadaanMapper.mapToItemRespDTO(savedItem, control.getActiveYear());
    }

    /**
     * @param request details for Annadaan Item
     * @param itemId ID of Annadaan Item
     * @return Annadaan Item updated
     */
    @Override
    public AnnadaanItemDTO updateAnnadaanItem(AnnadaanItemRequestDTO request, Long itemId, String loggedInUserID) {
        userService.assertIsAdmin(loggedInUserID,"update annadaan item");
        var control = controlService.getControlRecord();
        var item = annadaanItemRepository.findAnnadaanItemById(itemId).orElse(null);
        if (item == null) {
            throw new APIException("Annadaan item not found wit id: " + itemId, HttpStatus.NOT_FOUND);
        }
        var updatedItem = AnnadaanMapper.updateEntity(request, item);
        var savedItem = annadaanItemRepository.save(updatedItem);
        return AnnadaanMapper.mapToItemRespDTO(savedItem, control.getActiveYear());
    }

    /**
     * @param itemId Item ID to be deleted
     */
    @Override
    public void deleteAnnadaanItem(Long itemId, String loggedInUserID) {
        userService.assertIsAdmin(loggedInUserID,"delete annadaan item");
        var item = annadaanItemRepository.findAnnadaanItemById(itemId).orElse(null);
        if (item == null) {
            throw new APIException("Annadaan item not found wit id: " + itemId,HttpStatus.NOT_FOUND);
        }
        annadaanItemRepository.delete(item);
    }
}
