package com.phatakp.kpevents_service.control;

public interface ControlService {
    ControlDTO getControlRecord();
    ControlDTO addControlRecord(ControlDTO controlDTO,String loggedInUserID);
    ControlDTO updateControlRecord(ControlDTO controlDTO,String loggedInUserID);
}
