package com.phatakp.kpevents_service.control;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/control")
@RequiredArgsConstructor
public class ControlController {
    private final ControlService controlService;

    @GetMapping
    public ResponseEntity<ControlDTO> getControlRecord() {
        return ResponseEntity.ok(controlService.getControlRecord());
    }


    @PostMapping
    public ResponseEntity<ControlDTO> addControlRecord(
            @Valid @RequestBody ControlDTO request
    ) {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        assert authentication != null;
        return ResponseEntity.ok(controlService.addControlRecord(request,authentication.getName()));
    }

    @PutMapping
    public ResponseEntity<ControlDTO> updateControlRecord(
            @Valid @RequestBody ControlDTO request
    ) {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        assert authentication != null;
        return ResponseEntity.ok(controlService.updateControlRecord(request,authentication.getName()));
    }
}
