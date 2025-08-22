package com.tplink.apps.network.kasa.base.client.klap;

import java.util.Map;

public enum KLAPSessionManager {
    INSTANCE;
    
    private Map<String, q> sessionInfoMap;

    public void clearSessionInfos() {
        this.sessionInfoMap.clear();
    }

    public q getSessionInfoByDeviceIdMD5(String str) {
        if (str == null) {
            return null;
        }
        for (String next : this.sessionInfoMap.keySet()) {
            if (str.equals(next)) {
                return this.sessionInfoMap.get(next);
            }
        }
        return null;
    }

    public void removeSessionInfoByDeviceId(String str) {
        if (this.sessionInfoMap.size() != 0 && str != null) {
            for (String next : this.sessionInfoMap.keySet()) {
                if (str.equals(next)) {
                    this.sessionInfoMap.remove(next);
                    return;
                }
            }
        }
    }

    public void saveSessionInfo(String str, q qVar) {
        if (str != null && qVar != null) {
            q sessionInfoByDeviceIdMD5 = getSessionInfoByDeviceIdMD5(str);
            if (sessionInfoByDeviceIdMD5 == null) {
                this.sessionInfoMap.put(str, qVar);
                return;
            }
            sessionInfoByDeviceIdMD5.f(qVar.a());
            sessionInfoByDeviceIdMD5.h(qVar.c());
            sessionInfoByDeviceIdMD5.i(qVar.d());
            sessionInfoByDeviceIdMD5.g(qVar.b());
            sessionInfoByDeviceIdMD5.j(qVar.e());
        }
    }
}
