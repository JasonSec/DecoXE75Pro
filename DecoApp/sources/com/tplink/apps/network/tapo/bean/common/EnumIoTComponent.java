package com.tplink.apps.network.tapo.bean.common;

import com.tplink.apps.network.kasa.base.devices.smartplug.TPSmartPlugCommand;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.quicksetup.view.common.c;

public enum EnumIoTComponent {
    UNKNOWN("unknown"),
    ACCOUNT(a.c.Y3),
    ANTITHEFT("antitheft"),
    COMPONENT("component"),
    COUNT_DOWN(TPSmartPlugCommand.Module.COUNT_DOWN),
    DEVICE(c.N),
    FIRMWARE("firmware"),
    QUICK_SETUP(c.f77932j),
    SCHEDULE("schedule"),
    SYNCHRONIZE("synchronize"),
    TIME("time"),
    WIRELESS("wireless");
    
    private String componentName;

    private EnumIoTComponent(String str) {
        this.componentName = str;
    }

    public static EnumIoTComponent fromComponentName(String str) {
        for (EnumIoTComponent enumIoTComponent : values()) {
            if (enumIoTComponent.getComponentName().equals(str)) {
                return enumIoTComponent;
            }
        }
        return UNKNOWN;
    }

    public String getComponentName() {
        return this.componentName;
    }
}
