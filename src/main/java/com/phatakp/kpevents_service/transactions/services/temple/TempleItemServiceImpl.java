package com.phatakp.kpevents_service.transactions.services.temple;

import com.phatakp.kpevents_service.exceptions.APIException;
import com.phatakp.kpevents_service.transactions.dtos.temple.TempleItemDTO;
import com.phatakp.kpevents_service.transactions.dtos.temple.TempleItemRequestDTO;
import com.phatakp.kpevents_service.transactions.models.temple.TempleItem;
import com.phatakp.kpevents_service.transactions.repositories.temple.TempleItemRepository;
import com.phatakp.kpevents_service.transactions.utils.TempleMapper;
import com.phatakp.kpevents_service.users.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TempleItemServiceImpl implements TempleItemService {
    private final TempleItemRepository templeItemRepository;
    private final UserService userService;

    /**
     * @param id id of Temple Item
     * @return TempleItem
     */
    @Override
    public TempleItem getItemById(long id) {
        return templeItemRepository.findTempleItemById(id).orElseThrow(()->
                new APIException("Item not found with id " + id, HttpStatus.NOT_FOUND));
    }

    /**
     * @return TempleItemResp
     */
    @Override
    public List<TempleItemDTO> getTempleItems() {
        return templeItemRepository.getTempleItems()
                .stream()
                .map(TempleMapper::mapToItemRespDTO)
                .toList();
    }

    /**
     * @param request details for Temple Item
     * @return Temple item
     */
    @Override
    public TempleItemDTO addNewTempleItem(TempleItemRequestDTO request, String loggedInUserID) {
        userService.assertIsAdmin(loggedInUserID,"add temple item");
        var item = templeItemRepository.findTempleItemByItemName(request.getItemName()).orElse(null);
        if (item != null) {
            throw new APIException("Temple item already exists with name: " + request.getItemName(),
                    HttpStatus.BAD_REQUEST);
        }
        var savedItem = templeItemRepository.save(TempleMapper.mapToEntity(request));
        return TempleMapper.mapToItemRespDTO(savedItem);
    }

    /**
     * @param request details for Temple Item
     * @param itemId ID of Temple Item
     * @return Temple Item updated
     */
    @Override
    public TempleItemDTO updateTempleItem(TempleItemRequestDTO request, Long itemId, String loggedInUserID) {
        userService.assertIsAdmin(loggedInUserID,"update temple item");
        var item = templeItemRepository.findTempleItemById(itemId).orElse(null);
        if (item == null) {
            throw new APIException("Temple item not found wit id: " + itemId,HttpStatus.NOT_FOUND);
        }
        var updatedItem = TempleMapper.updateEntity(request, item);
        var savedItem = templeItemRepository.save(updatedItem);
        return TempleMapper.mapToItemRespDTO(savedItem);
    }

    /**
     * @param itemId Item ID to be deleted
     */
    @Override
    public void deleteTempleItem(Long itemId, String loggedInUserID) {
        userService.assertIsAdmin(loggedInUserID,"delete temple item");
        var item = templeItemRepository.findTempleItemById(itemId).orElse(null);
        if (item == null) {
            throw new APIException("Temple item not found wit id: " + itemId,HttpStatus.NOT_FOUND);
        }
        templeItemRepository.delete(item);
    }
}
