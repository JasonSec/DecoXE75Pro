package com.tplink.apps.feature.smart.onboarding.bean;

import android.text.TextUtils;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.tpm5.component.antivirus.avira.reposity.bo.AntivirusInfoType;

public enum IoTDeviceType {
    SMART_PLUG("SMART_PLUG") {
        public int getNoFindDeviceTipLayoutRes() {
            return c.f.mp_iot_layout_softap_no_find_tips_plug;
        }

        public String getOriginalDeviceType() {
            return "IOT.SMARTPLUGSWITCH";
        }

        public int getSoftApSSIDConnectImage() {
            return c.C0348c.mp_iot_svg_soft_ap_network;
        }

        public String getSoftApSSIDPrefix() {
            return "TP-LINK_Smart Plug";
        }
    },
    SMART_SWITCH("SMART_SWITCH", r0) {
        public int getNoFindDeviceTipLayoutRes() {
            return c.f.mp_iot_layout_soft_ap_no_find_tips_switch;
        }

        public int getSoftApSSIDConnectImage() {
            return c.C0348c.mp_iot_svg_soft_ap_network;
        }

        public String getSoftApSSIDPrefix() {
            return "TP-LINK_Smart Switch";
        }
    },
    SMART_BULB("SMART_BULB") {
        public int getNoFindDeviceTipLayoutRes() {
            return c.f.mp_iot_layout_softap_no_find_tips_bulb;
        }

        public String getOriginalDeviceType() {
            return "IOT.SMARTBULB";
        }

        public int getSoftApSSIDConnectImage() {
            return c.C0348c.mp_iot_svg_soft_ap_network;
        }

        public String getSoftApSSIDPrefix() {
            return "TP-LINK_Smart Bulb";
        }
    },
    SMART_LIGHT_STRIP("SMART_LIGHT_STRIP") {
        public int getNoFindDeviceTipLayoutRes() {
            return c.f.mp_iot_layout_softap_no_find_tips_bulb;
        }

        public String getOriginalDeviceType() {
            return "IOT.SMARTBULB";
        }

        public int getSoftApSSIDConnectImage() {
            return c.C0348c.mp_iot_svg_soft_ap_network;
        }

        public String getSoftApSSIDPrefix() {
            return "TP-LINK_Light Strip";
        }
    },
    SMART_PLUG_MINI("SMART_PLUG_MINI", (int) r0),
    SMART_DIMMER("SMART_DIMMER", r1) {
        public String getSoftApSSIDPrefix() {
            return "TP-LINK_Smart Dimmer";
        }
    },
    UNKNOWN(AntivirusInfoType.UNKNOWN),
    TAPO_SMART_BULB("TAPO_SMART_BULB") {
        public int getNoFindDeviceTipLayoutRes() {
            return c.f.mp_iot_layout_softap_no_find_tips_bulb;
        }

        public String getOriginalDeviceType() {
            return "SMART.TAPOBULB";
        }

        public int getSoftApSSIDConnectImage() {
            return c.h.mp_iot_ic_bulb_ssid_connect;
        }

        public String getSoftApSSIDPrefix() {
            return "Tapo_Bulb";
        }
    },
    TAPO_SMART_LIGHT_STRIP("TAPO_SMART_LIGHT_STRIP") {
        public int getNoFindDeviceTipLayoutRes() {
            return c.f.mp_iot_layout_softap_no_find_tips_bulb;
        }

        public String getOriginalDeviceType() {
            return "SMART.TAPOBULB";
        }

        public int getSoftApSSIDConnectImage() {
            return c.h.mp_iot_tapo_light_strip_ssid_connect;
        }

        public String getSoftApSSIDPrefix() {
            return "Tapo_Light Strip";
        }
    },
    TAPO_SMART_PLUG("TAPO_SMART_PLUG") {
        public int getNoFindDeviceTipLayoutRes() {
            return c.f.mp_iot_layout_softap_no_find_tips_plug;
        }

        public String getOriginalDeviceType() {
            return "SMART.TAPOPLUG";
        }

        public int getSoftApSSIDConnectImage() {
            return c.h.mp_iot_ic_plug_ssid_connect;
        }

        public String getSoftApSSIDPrefix() {
            return "Tapo_Plug";
        }
    },
    TAPO_SMART_SWITCH("TAPO_SMART_SWITCH") {
        public int getNoFindDeviceTipLayoutRes() {
            return c.f.mp_iot_layout_soft_ap_no_find_tips_switch;
        }

        public String getOriginalDeviceType() {
            return "SMART.TAPOSWITCH";
        }

        public int getSoftApSSIDConnectImage() {
            return c.h.mp_iot_ic_switch_ssid_connect;
        }

        public String getSoftApSSIDPrefix() {
            return "Tapo_Switch";
        }
    },
    KASA_SMART_PLUG("KASA_SMART_PLUG", r0) {
        public String getOriginalDeviceType() {
            return "SMART.KASAPLUG";
        }
    },
    KASA_SMART_SWITCH("KASA_SMART_SWITCH", r1) {
        public String getOriginalDeviceType() {
            return "SMART.KASASWITCH";
        }
    };
    
    private final IoTDeviceType resourceDelegate;
    private final String value;

    private IoTDeviceType(String str) {
        this(r2, r3, str, (IoTDeviceType) null);
    }

    private IoTDeviceType(String str, IoTDeviceType ioTDeviceType) {
        this.value = str;
        this.resourceDelegate = ioTDeviceType;
    }

    @NonNull
    public static IoTDeviceType fromValue(String str) {
        if (TextUtils.isEmpty(str)) {
            return UNKNOWN;
        }
        for (IoTDeviceType ioTDeviceType : values()) {
            if (ioTDeviceType.getValue().equalsIgnoreCase(str)) {
                return ioTDeviceType;
            }
        }
        return UNKNOWN;
    }

    @LayoutRes
    public int getNoFindDeviceTipLayoutRes() {
        IoTDeviceType ioTDeviceType = this.resourceDelegate;
        if (ioTDeviceType != null) {
            return ioTDeviceType.getNoFindDeviceTipLayoutRes();
        }
        return 0;
    }

    public String getOriginalDeviceType() {
        IoTDeviceType ioTDeviceType = this.resourceDelegate;
        return ioTDeviceType != null ? ioTDeviceType.getOriginalDeviceType() : "";
    }

    public int getSoftApSSIDConnectImage() {
        IoTDeviceType ioTDeviceType = this.resourceDelegate;
        if (ioTDeviceType != null) {
            return ioTDeviceType.getSoftApSSIDConnectImage();
        }
        return 0;
    }

    public String getSoftApSSIDPrefix() {
        IoTDeviceType ioTDeviceType = this.resourceDelegate;
        return ioTDeviceType != null ? ioTDeviceType.getSoftApSSIDPrefix() : getSoftApSSIDPrefix();
    }

    public String getValue() {
        return this.value;
    }
}
