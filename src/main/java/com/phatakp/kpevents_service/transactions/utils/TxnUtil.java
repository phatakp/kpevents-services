package com.phatakp.kpevents_service.transactions.utils;

import com.phatakp.kpevents_service.exceptions.APIException;
import com.phatakp.kpevents_service.transactions.dtos.TxnRequestDTO;
import com.phatakp.kpevents_service.transactions.models.Txn;
import com.phatakp.kpevents_service.transactions.models.TxnSubType;
import com.phatakp.kpevents_service.transactions.models.TxnType;
import com.phatakp.kpevents_service.users.models.Building;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class TxnUtil {
    private final static Map<Building,Short> FLOORS_PER_BUILDING = new HashMap<>();
    private static final Logger log = LoggerFactory.getLogger(TxnUtil.class);

    public TxnUtil() {
        FLOORS_PER_BUILDING.put(Building.A, (short) 12);
        FLOORS_PER_BUILDING.put(Building.B, (short) 12);
        FLOORS_PER_BUILDING.put(Building.C, (short) 11);
        FLOORS_PER_BUILDING.put(Building.D, (short) 11);
        FLOORS_PER_BUILDING.put(Building.E, (short) 12);
        FLOORS_PER_BUILDING.put(Building.F, (short) 12);
        FLOORS_PER_BUILDING.put(Building.G, (short) 12);
    }

    private static Boolean isValidFlat(Building building, Short flat) {

        var floors = FLOORS_PER_BUILDING.get(building);
        for (short i = 1; i <= floors ; i++) {
            for (short j = 0; j <= 4; j++) {
                short flatNum = (short) (i*100+j);
                if (flatNum == flat) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void validateAmount(Float amount){
        if(amount < 0){
            throw new APIException("Invalid amount", HttpStatus.BAD_REQUEST);
        }
    }

    public static void validateTxnType(TxnRequestDTO request, Txn txn){
        if(!request.getTxnType().equals(txn.getTxnType())){
            throw new APIException("Txn Type cannot be updated", HttpStatus.BAD_REQUEST);
        }


    }

    public static void validateCommittee(TxnRequestDTO request, Txn txn){
        if(!request.getCommittee().equals(txn.getCommittee())){
            throw new APIException("Committee cannot be updated", HttpStatus.BAD_REQUEST);
        }

    }

    public static void validateYear(TxnRequestDTO request, Txn txn){
        if(!request.getYear().equals(txn.getYear())){
            throw new APIException("Year cannot be updated", HttpStatus.BAD_REQUEST);
        }

    }

    public static void validateTxnSubType(TxnSubType txnSubType){
        if(txnSubType.equals(TxnSubType.ANNADAAN)||txnSubType.equals(TxnSubType.ITEMIZED)){
            throw new APIException("Invalid Txn Sub Type",HttpStatus.BAD_REQUEST);
        }
    }



    public static void validateDonation(TxnRequestDTO request){
        if(request.getTxnType().equals(TxnType.DONATION)){
            if (request.getToUserId() != null && !request.getToUserId().isEmpty()) {
                throw new APIException("To User should be blank",HttpStatus.BAD_REQUEST);
            }

            if (request.getTxnSubType() == null &&
                    (request.getDonorName() ==null || request.getDonorName().isEmpty())){
                throw new APIException("Donor name is required",HttpStatus.BAD_REQUEST);
            }

            if (request.getTxnSubType() == null &&
                    (request.getBuilding() ==null)){
                throw new APIException("Building is required",HttpStatus.BAD_REQUEST);
            }


            if (request.getTxnSubType() == null &&
                    (request.getFlat() ==null ||
                            !isValidFlat(request.getBuilding(),
                            request.getFlat()
                            )
                    )
            ){
                throw new APIException("Invalid Flat Number",HttpStatus.BAD_REQUEST);
            }

            if (request.getTxnSubType() != null &&
                    (request.getDescription() ==null || request.getDescription().isEmpty())
            ){
                throw new APIException("Description is required",HttpStatus.BAD_REQUEST);
            }
        }
    }

    public static void validateExpense(TxnRequestDTO request){
        if(request.getTxnType().equals(TxnType.EXPENSE)){
            if (request.getToUserId() != null && !request.getToUserId().isEmpty()) {
                throw new APIException("To User should be blank",HttpStatus.BAD_REQUEST);
            }

            if (request.getTxnSubType() != null) {
                throw new APIException("Invalid Txn Type",HttpStatus.BAD_REQUEST);
            }

            if (request.getDonorName() !=null && !request.getDonorName().isEmpty()){
                throw new APIException("Donor name should be blank",HttpStatus.BAD_REQUEST);
            }

            if (request.getBuilding() !=null ){
                throw new APIException("Building should be blank",HttpStatus.BAD_REQUEST);
            }


            if (request.getFlat() !=null){
                throw new APIException("Invalid Flat Number",HttpStatus.BAD_REQUEST);
            }

            if (request.getDescription() ==null || request.getDescription().isEmpty()){
                throw new APIException("Description is required",HttpStatus.BAD_REQUEST);
            }
        }
    }

    public static void validateTransfer(TxnRequestDTO request){
        if(request.getTxnType().equals(TxnType.TRANSFER)){
            if (request.getToUserId() == null || request.getToUserId().isEmpty()) {
                throw new APIException("To User is required",HttpStatus.BAD_REQUEST);
            }

            if (request.getTxnSubType() != null) {
                throw new APIException("Invalid Txn Type",HttpStatus.BAD_REQUEST);
            }

            if (request.getDonorName() !=null && !request.getDonorName().isEmpty()){
                throw new APIException("Donor name should be blank",HttpStatus.BAD_REQUEST);
            }

            if (request.getBuilding() !=null ){
                throw new APIException("Building should be blank",HttpStatus.BAD_REQUEST);
            }


            if (request.getFlat() !=null){
                throw new APIException("Invalid Flat Number",HttpStatus.BAD_REQUEST);
            }
        }
    }

}
