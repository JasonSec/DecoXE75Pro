package com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

public enum ClientType {
    PC,
    PHONE,
    LAPTOP,
    TABLET,
    ENTERTAINMENT,
    PRINTER,
    IOT_DEVICE,
    OTHER;
    
    private static Map<ClientType, String> enumToString;
    private static Map<String, ClientType> stringToEnum;

    static {
        ClientType clientType;
        ClientType clientType2;
        ClientType clientType3;
        ClientType clientType4;
        ClientType clientType5;
        ClientType clientType6;
        ClientType clientType7;
        ClientType clientType8;
        enumToString = new HashMap();
        HashMap hashMap = new HashMap();
        stringToEnum = hashMap;
        hashMap.put("pc", clientType);
        stringToEnum.put("phone", clientType2);
        stringToEnum.put("laptop", clientType3);
        stringToEnum.put("tablet", clientType4);
        stringToEnum.put("entertainment", clientType5);
        stringToEnum.put("printer", clientType6);
        stringToEnum.put("iot_device", clientType7);
        stringToEnum.put("other", clientType8);
        enumToString.put(clientType, "pc");
        enumToString.put(clientType2, "phone");
        enumToString.put(clientType3, "laptop");
        enumToString.put(clientType4, "tablet");
        enumToString.put(clientType5, "entertainment");
        enumToString.put(clientType6, "printer");
        enumToString.put(clientType7, "iot_device");
        enumToString.put(clientType8, "other");
    }

    public static ClientType fromString(String str) {
        return TextUtils.isEmpty(str) ? OTHER : stringToEnum.get(str) == null ? OTHER : stringToEnum.get(str);
    }

    public String toString() {
        return enumToString.get(this) == null ? "other" : enumToString.get(this);
    }
}
