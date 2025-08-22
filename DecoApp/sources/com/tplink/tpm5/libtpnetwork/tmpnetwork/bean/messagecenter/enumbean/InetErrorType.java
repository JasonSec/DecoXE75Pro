package com.tplink.tpm5.libtpnetwork.tmpnetwork.bean.messagecenter.enumbean;

import android.text.TextUtils;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceTopologyBean;
import java.util.HashMap;
import java.util.Map;

public enum InetErrorType {
    WEAK,
    PLC,
    UNKNOWN,
    STRONG,
    ISOLATED,
    UNPLUGGED,
    PPPOE,
    ISP;
    
    private static Map<String, InetErrorType> stringToEnum;

    static {
        InetErrorType inetErrorType;
        InetErrorType inetErrorType2;
        InetErrorType inetErrorType3;
        InetErrorType inetErrorType4;
        InetErrorType inetErrorType5;
        InetErrorType inetErrorType6;
        InetErrorType inetErrorType7;
        InetErrorType inetErrorType8;
        HashMap hashMap = new HashMap();
        stringToEnum = hashMap;
        hashMap.put(DeviceTopologyBean.PlcSignal.WEAK, inetErrorType);
        stringToEnum.put(DeviceTopologyBean.BackhaulMode.PLC, inetErrorType2);
        stringToEnum.put("unknown", inetErrorType3);
        stringToEnum.put(DeviceTopologyBean.PlcSignal.STRONG, inetErrorType4);
        stringToEnum.put("isolated", inetErrorType5);
        stringToEnum.put("unplugged", inetErrorType6);
        stringToEnum.put("pppoe", inetErrorType7);
        stringToEnum.put("isp", inetErrorType8);
    }

    public static InetErrorType fromString(String str) {
        if (!TextUtils.isEmpty(str) && stringToEnum.get(str) != null) {
            return stringToEnum.get(str);
        }
        return null;
    }
}
