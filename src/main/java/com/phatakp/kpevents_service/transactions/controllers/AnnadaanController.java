package com.phatakp.kpevents_service.transactions.controllers;

import com.phatakp.kpevents_service.transactions.dtos.TxnResponseDTO;
import com.phatakp.kpevents_service.transactions.dtos.annadaan.AnnadaanBookingRequestDTO;
import com.phatakp.kpevents_service.transactions.dtos.annadaan.AnnadaanItemRequestDTO;
import com.phatakp.kpevents_service.transactions.dtos.annadaan.AnnadaanItemDTO;
import com.phatakp.kpevents_service.transactions.services.annadaan.AnnadaanBookingService;
import com.phatakp.kpevents_service.transactions.services.annadaan.AnnadaanItemService;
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

@Tag(name = "Annadaan Module")
@RestController
@RequestMapping("/annadaan")
@RequiredArgsConstructor
@Slf4j
public class AnnadaanController {

    private final AnnadaanItemService annadaanItemService;
    private final AnnadaanBookingService annadaanBookingService;

    @Operation(summary = "Get list of available annadaan items for a given year")
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = AnnadaanItemDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Invalid data in input", content = @Content),
    })
    @GetMapping("/items/{year}")
    public ResponseEntity<List<AnnadaanItemDTO>> getAnnadaanItemsForYear(
            @Parameter(description = "Year of Annadaan", required = true)
            @PathVariable Short year) {
        return ResponseEntity.ok(annadaanItemService.getAnnadaanItemsForYear(year));
    }


    @Operation(summary = "Get list of annadaan bookings for a given year")
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = TxnResponseDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Invalid data in input", content = @Content),
    })
    @GetMapping("/bookings/{year}")
    public ResponseEntity<List<TxnResponseDTO>> getAnnadaanBookingsByYear(
            @Parameter(description = "Year of Annadaan", required = true)
            @PathVariable Short year) {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        assert authentication != null;
        return ResponseEntity.ok(annadaanBookingService.findAnnadaanBookingsByYear(year, authentication.getName()));
    }


    @Operation(summary = "Confirm a annadaan booking")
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
        annadaanBookingService.confirmAnnadaanBooking(txnId, authentication.getName());
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }


    @Operation(summary = "Add new annadaan item")
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = AnnadaanItemDTO.class))}),
            @ApiResponse(responseCode = "401", description = "Not Authenticated", content = @Content),
            @ApiResponse(responseCode = "403", description = "Not Authorized for operation", content = @Content),
    })
    @PostMapping("/items")
    public ResponseEntity<AnnadaanItemDTO> addAnnadaanItem(
            @Valid @RequestBody AnnadaanItemRequestDTO request) {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        assert authentication != null;
        return ResponseEntity.ok(annadaanItemService.addNewAnnadaanItem(request, authentication.getName()));
    }


    @Operation(summary = "Update annadaan item")
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = AnnadaanItemDTO.class))}),
            @ApiResponse(responseCode = "404", description = "Item not found", content = @Content),
            @ApiResponse(responseCode = "401", description = "Not Authenticated", content = @Content),
            @ApiResponse(responseCode = "403", description = "Not Authorized for operation", content = @Content),
    })
    @PutMapping("/items/{itemId}")
    public ResponseEntity<AnnadaanItemDTO> updateAnnadaanItem(
            @Parameter(description = "Id of Annadaan Item", required = true)
            @PathVariable Long itemId,
            @Valid @RequestBody AnnadaanItemRequestDTO request) {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        assert authentication != null;
        return ResponseEntity.ok(annadaanItemService.updateAnnadaanItem(request,itemId, authentication.getName()));
    }


    @Operation(summary = "Delete annadaan item")
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = @Content),
            @ApiResponse(responseCode = "404", description = "Item not found", content = @Content),
            @ApiResponse(responseCode = "401", description = "Not Authenticated", content = @Content),
            @ApiResponse(responseCode = "403", description = "Not Authorized for operation", content = @Content),
    })
    @DeleteMapping("/items/{itemId}")
    public ResponseEntity<Void> deleteAnnadaanItem(
            @Parameter(description = "Id of Annadaan Item", required = true)
            @PathVariable Long itemId) {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        assert authentication != null;
        annadaanItemService.deleteAnnadaanItem(itemId, authentication.getName());
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }


    @Operation(summary = "Add new annadaan booking")
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = TxnResponseDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Invalid Input", content = @Content),
    })
    @PostMapping("/bookings")
    public ResponseEntity<TxnResponseDTO> addAnnadaanBooking(
            @Valid @RequestBody AnnadaanBookingRequestDTO request) {
        return ResponseEntity.ok(annadaanBookingService.addNewAnnadaanBooking(request));
    }

}
