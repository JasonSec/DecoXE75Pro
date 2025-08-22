package com.tplink.apps.network.kasa.base.response;

import java.util.HashMap;
import java.util.Map;

public enum IOTResponseStatus {
    SUCCESS(0),
    ERROR(1),
    PROGRESS(2),
    FAILED(3),
    CANCELLED(4),
    UNAUTHORIZED(5),
    FORBIDDEN(6),
    TIMEOUT(7);
    
    private static Map<Integer, IOTResponseStatus> code2ValueMap;
    private int code;

    static {
        IOTResponseStatus iOTResponseStatus;
        IOTResponseStatus iOTResponseStatus2;
        IOTResponseStatus iOTResponseStatus3;
        IOTResponseStatus iOTResponseStatus4;
        IOTResponseStatus iOTResponseStatus5;
        IOTResponseStatus iOTResponseStatus6;
        IOTResponseStatus iOTResponseStatus7;
        IOTResponseStatus iOTResponseStatus8;
        HashMap hashMap = new HashMap();
        code2ValueMap = hashMap;
        hashMap.put(0, iOTResponseStatus);
        code2ValueMap.put(1, iOTResponseStatus2);
        code2ValueMap.put(2, iOTResponseStatus3);
        code2ValueMap.put(3, iOTResponseStatus4);
        code2ValueMap.put(4, iOTResponseStatus5);
        code2ValueMap.put(5, iOTResponseStatus6);
        code2ValueMap.put(6, iOTResponseStatus7);
        code2ValueMap.put(7, iOTResponseStatus8);
    }

    private IOTResponseStatus(int i10) {
        this.code = i10;
    }

    public static IOTResponseStatus valueOf(int i10) {
        return code2ValueMap.get(Integer.valueOf(i10));
    }

    public int getCode() {
        return this.code;
    }
}
