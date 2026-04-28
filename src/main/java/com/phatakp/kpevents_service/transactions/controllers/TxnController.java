package com.phatakp.kpevents_service.transactions.controllers;

import com.phatakp.kpevents_service.members.models.Committee;
import com.phatakp.kpevents_service.transactions.dtos.*;
import com.phatakp.kpevents_service.transactions.models.TxnSubType;
import com.phatakp.kpevents_service.transactions.models.TxnType;
import com.phatakp.kpevents_service.transactions.services.TxnService;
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

@Tag(name = "Txn Module")
@RestController
@RequestMapping("/transactions")
@RequiredArgsConstructor
@Slf4j
public class TxnController {
    private final TxnService txnService;

    @Operation(summary = "Create new transaction entry")
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = TxnResponseDTO.class))}),
            @ApiResponse(responseCode = "401", description = "Not Authenticated", content = @Content),
            @ApiResponse(responseCode = "400", description = "Invalid data in input", content = @Content),
            @ApiResponse(responseCode = "403", description = "Not authorized for operation", content = @Content),
    })
    @PostMapping
    public ResponseEntity<List<TxnResponseDTO>> createTransaction(
            @Valid @RequestBody TxnRequestDTO request) {
        // Check User is Authenticated and Member of Committee
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        assert authentication != null;
        return ResponseEntity.ok(txnService.addTransaction(request,authentication.getName()));
    }


    @Operation(summary = "Update a transaction entry")
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = TxnResponseDTO.class))}),
            @ApiResponse(responseCode = "404", description = "Txn not found", content = @Content),
            @ApiResponse(responseCode = "401", description = "Not Authenticated", content = @Content),
            @ApiResponse(responseCode = "403", description = "Not Authorized for operation", content = @Content),
    })
    @PutMapping("/{txnId}")
    public ResponseEntity<List<TxnResponseDTO>> updateTransaction(
            @Parameter(description = "Id of Txn", required = true)
            @PathVariable String txnId,
            @Valid @RequestBody TxnRequestDTO request) {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        assert authentication != null;
        return ResponseEntity.ok(txnService.updateTransaction(txnId, request,authentication.getName()));
    }



    @Operation(summary = "Get list of transactions as per params")
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = TxnResponseDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Invalid data in input", content = @Content),
    })
    @GetMapping("/{committee}/{txnType}/{year}")
    public ResponseEntity<List<TxnResponseDTO>> getTxnsByCommittee(
            @Parameter(description = "Committee Name", required = true)
            @PathVariable Committee committee,

            @Parameter(description = "Txn Type", required = true)
            @PathVariable TxnType txnType,


            @Parameter(description = "Year", required = true)
            @PathVariable Short year,

            @RequestParam(name = "sub", required = false) TxnSubType txnSubType) {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        assert authentication != null;
        return ResponseEntity.ok(txnService.getTransactions(committee,txnType, year, txnSubType));
    }


    @Operation(summary = "Delete a transaction entry")
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = @Content),
            @ApiResponse(responseCode = "404", description = "Txn not found", content = @Content),
            @ApiResponse(responseCode = "401", description = "Not Authenticated", content = @Content),
            @ApiResponse(responseCode = "403", description = "Not Authorized for operation", content = @Content),
    })
    @DeleteMapping("/{txnId}")
    public ResponseEntity<Void> deleteTxn(
            @Parameter(description = "Id of Txn", required = true)
            @PathVariable String txnId) {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        assert authentication != null;
        txnService.deleteTxn(txnId, authentication.getName());
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }


    @Operation(summary = "Get total balance by committee")
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = CommitteeBalanceDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Invalid data in input", content = @Content),
    })
    @GetMapping("/balance/committee")
    public ResponseEntity<List<CommitteeBalanceDTO>> getCurrentBalanceByCommittee() {
        return ResponseEntity.ok(txnService.getCurrentBalanceByCommittee());
    }


    @Operation(summary = "Get total balance by users")
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = UserBalanceDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Invalid data in input", content = @Content),
    })
    @GetMapping("/balance/user")
    public ResponseEntity<List<UserBalanceDTO>> getCurrentBalanceByUser() {
        return ResponseEntity.ok(txnService.getCurrentBalanceByUser());
    }

    @Operation(summary = "Get building and year wise total donations")
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = {@Content(mediaType = "application/json",
                    schema = @Schema(implementation = DonationStatDTO.class))}),
            @ApiResponse(responseCode = "400", description = "Invalid data in input", content = @Content),
    })
    @GetMapping("/donation/stats")
    public ResponseEntity<List<DonationStatDTO>> getDonationStatsByCommitteeForYear() {
        return ResponseEntity.ok(txnService.getDonationsStatsByBuilding());
    }
}
