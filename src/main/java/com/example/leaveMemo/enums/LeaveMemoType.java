package com.example.leaveMemo.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum LeaveMemoType {
    LEAVE_REQUEST("leave_request"),
    ENCASHMENT("encashment");

    private final String type;

    LeaveMemoType(String type){
        this.type = type;
    }

    public String getType(){
        return type;
    }

    @Override
    public  String toString(){
        return type;
    }

    @JsonCreator
    public static LeaveMemoType formType(String value){
        for(LeaveMemoType memoType : LeaveMemoType.values()){
            if(memoType.getType().equalsIgnoreCase(value)){
                return memoType;
            }
        }
        return null;
    }
}
