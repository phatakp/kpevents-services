package com.phatakp.kpevents_service.control;

import com.phatakp.kpevents_service.users.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ControlServiceImpl implements ControlService {
    private final ControlRepository controlRepository;
    private final UserService userService;

    /**
     * @return Control DTO
     */
    @Override
    public ControlDTO getControlRecord() {
        return controlRepository.findAll()
                .stream().map(c->
                        ControlDTO.builder()
                                .activeYear(c.getActiveYear())
                                .isAnnadaanActive(c.getIsAnnadaanActive())
                                .build())
                .toList().getFirst();
    }

    /**
     * @param controlDTO Details to add to control table
     * @return ControlDTO
     */
    @Override
    public ControlDTO addControlRecord(ControlDTO controlDTO,
                                       String loggedInUserID) {
        userService.assertIsAdmin(loggedInUserID,"add control record");
        var control = ControlEntity.builder()
                .activeYear(controlDTO.getActiveYear())
                .isAnnadaanActive(controlDTO.getIsAnnadaanActive())
                .build();
        controlRepository.save(control);
        return controlDTO;
    }

    /**
     * @param controlDTO Details to update in control table
     * @return ControlDTO
     */
    @Override
    public ControlDTO updateControlRecord(ControlDTO controlDTO,
                                          String loggedInUserID) {
        userService.assertIsAdmin(loggedInUserID,"update control record");
        var control = controlRepository.findAll().getFirst();
        control.setActiveYear(controlDTO.getActiveYear());
        control.setIsAnnadaanActive(controlDTO.getIsAnnadaanActive());
        controlRepository.save(control);
        return controlDTO;
    }
}
