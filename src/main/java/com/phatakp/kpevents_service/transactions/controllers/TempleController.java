package com.phatakp.kpevents_service.transactions.controllers;

import com.phatakp.kpevents_service.transactions.dtos.TxnResponseDTO;
import com.phatakp.kpevents_service.transactions.dtos.annadaan.AnnadaanBookingRequestDTO;
import com.phatakp.kpevents_service.transactions.dtos.annadaan.AnnadaanItemDTO;
import com.phatakp.kpevents_service.transactions.dtos.annadaan.AnnadaanItemRequestDTO;
import com.phatakp.kpevents_service.transactions.dtos.temple.TempleBookingRequestDTO;
import com.phatakp.kpevents_service.transactions.dtos.temple.TempleItemDTO;
import com.phatakp.kpevents_service.transactions.dtos.temple.TempleItemRequestDTO;
import com.phatakp.kpevents_service.transactions.services.annadaan.AnnadaanBookingService;
import com.phatakp.kpevents_service.transactions.services.annadaan.AnnadaanItemService;
import com.phatakp.kpevents_service.transactions.services.temple.TempleBookingService;
import com.phatakp.kpevents_service.transactions.services.temple.TempleItemService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Temple Module")
@RestController
@RequestMapping("/temple")
@RequiredArgsConstructor
@Slf4j
public class TempleController {

    private final TempleItemService templeItemService;
    private final TempleBookingService templeBookingService;

    @Operation(summary = "Get list of available temple items")
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = TempleItemDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Invalid data in input", content = @Content),
    })
    @GetMapping("/items")
    public ResponseEntity<List<TempleItemDTO>> getTempleItems() {
        return ResponseEntity.ok(templeItemService.getTempleItems());
    }


    @Operation(summary = "Get list of temple bookings")
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = TxnResponseDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Invalid data in input", content = @Content),
    })
    @GetMapping("/bookings")
    public ResponseEntity<List<TxnResponseDTO>> getTempleBookings() {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        assert authentication != null;
        return ResponseEntity.ok(templeBookingService.findTempleBookings(authentication.getName()));
    }


    @Operation(summary = "Confirm a temple booking")
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = @Content),
            @ApiResponse(responseCode = "404", description = "Booking not found", content = @Content),
            @ApiResponse(responseCode = "401", description = "Not Authenticated", content = @Content),
            @ApiResponse(responseCode = "403", description = "Not Authorized for operation", content = @Content),
    })
    @PutMapping("/confirm/{txnId}")
    public ResponseEntity<Void> confirmBooking(
            @Parameter(description = "Id of Transaction", required = true)
            @PathVariable String txnId) {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        assert authentication != null;
        templeBookingService.confirmTempleBooking(txnId, authentication.getName());
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }


    @Operation(summary = "Add new temple item")
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = TempleItemDTO.class))}),
            @ApiResponse(responseCode = "401", description = "Not Authenticated", content = @Content),
            @ApiResponse(responseCode = "403", description = "Not Authorized for operation", content = @Content),
    })
    @PostMapping("/items")
    public ResponseEntity<TempleItemDTO> addTempleItem(
            @Valid @RequestBody TempleItemRequestDTO request) {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        assert authentication != null;
        return ResponseEntity.ok(templeItemService.addNewTempleItem(request, authentication.getName()));
    }


    @Operation(summary = "Update temple item")
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = TempleItemDTO.class))}),
            @ApiResponse(responseCode = "404", description = "Item not found", content = @Content),
            @ApiResponse(responseCode = "401", description = "Not Authenticated", content = @Content),
            @ApiResponse(responseCode = "403", description = "Not Authorized for operation", content = @Content),
    })
    @PutMapping("/items/{itemId}")
    public ResponseEntity<TempleItemDTO> updateTempleItem(
            @Parameter(description = "Id of Temple Item", required = true)
            @PathVariable Long itemId,
            @Valid @RequestBody TempleItemRequestDTO request) {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        assert authentication != null;
        return ResponseEntity.ok(templeItemService.updateTempleItem(request,itemId, authentication.getName()));
    }


    @Operation(summary = "Delete temple item")
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = @Content),
            @ApiResponse(responseCode = "404", description = "Item not found", content = @Content),
            @ApiResponse(responseCode = "401", description = "Not Authenticated", content = @Content),
            @ApiResponse(responseCode = "403", description = "Not Authorized for operation", content = @Content),
    })
    @DeleteMapping("/items/{itemId}")
    public ResponseEntity<Void> deleteTempleItem(
            @Parameter(description = "Id of Temple Item", required = true)
            @PathVariable Long itemId) {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        assert authentication != null;
        templeItemService.deleteTempleItem(itemId, authentication.getName());
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }


    @Operation(summary = "Add new temple booking")
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = TxnResponseDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Invalid Input", content = @Content),
    })
    @PostMapping("/bookings")
    public ResponseEntity<TxnResponseDTO> addTempleBooking(
            @Valid @RequestBody TempleBookingRequestDTO request) {
        return ResponseEntity.ok(templeBookingService.addNewTempleBooking(request));
    }

}
