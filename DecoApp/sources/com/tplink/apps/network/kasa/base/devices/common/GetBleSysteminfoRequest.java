package com.tplink.apps.network.kasa.base.devices.common;

public class GetBleSysteminfoRequest {
    public Context context;
    public System system;

    public static class Context {
        public String source;

        public Context(String str) {
            this.source = str;
        }
    }

    public static class System {
        public GetSysInfo get_sysinfo;

        public static class GetSysInfo {
        }

        public System(GetSysInfo getSysInfo) {
            this.get_sysinfo = getSysInfo;
        }
    }

    public GetBleSysteminfoRequest(System system2, Context context2) {
        this.system = system2;
        this.context = context2;
    }

    public Context getContext() {
        return this.context;
    }

    public System getSystem() {
        return this.system;
    }

    public void setContext(Context context2) {
        this.context = context2;
    }

    public void setSystem(System system2) {
        this.system = system2;
    }
}
