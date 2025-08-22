package com.tplink.apps.network.kasa.base.client;

import com.google.gson.annotations.SerializedName;
import com.tplink.apps.network.kasa.base.devices.system.System;
import com.tplink.apps.network.kasa.util.g;

public class TPDeviceCommand {
    public b context;
    @SerializedName("smartlife.iot.common.system")
    public System system;

    public TPDeviceCommand() {
    }

    public TPDeviceCommand(Module module) {
        if (module instanceof System) {
            this.system = (System) module;
        }
    }

    public TPDeviceCommand(System system2) {
        this.system = system2;
    }

    public System getSystem() {
        return this.system;
    }

    public void setContext(String str) {
        if (this.context == null) {
            this.context = new b();
        }
        this.context.f44092a = str;
    }

    public void setContext(String str, String str2) {
        b bVar = new b();
        bVar.f44092a = str;
        bVar.f44093b = str2;
        this.context = bVar;
    }

    public void setSystem(System system2) {
        this.system = system2;
    }

    public String toString() {
        return g.s0(this);
    }
}
