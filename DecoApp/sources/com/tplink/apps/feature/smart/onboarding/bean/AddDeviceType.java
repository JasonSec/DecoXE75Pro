package com.tplink.apps.feature.smart.onboarding.bean;

import com.tplink.apps.design.view.flow.b;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.base.OnboardingStep;
import com.tplink.apps.feature.smart.onboarding.view.flow.c;
import com.tplink.apps.feature.smart.onboarding.view.flow.d;
import com.tplink.apps.feature.smart.onboarding.view.flow.g;
import com.tplink.apps.feature.smart.onboarding.view.flow.h;
import com.tplink.apps.feature.smart.onboarding.view.flow.i;
import com.tplink.apps.feature.smart.onboarding.view.flow.j;
import com.tplink.apps.feature.smart.onboarding.view.flow.k;
import com.tplink.apps.feature.smart.onboarding.view.flow.l;
import com.tplink.apps.feature.smart.onboarding.view.flow.m;

public enum AddDeviceType {
    ADD_DEVICE_TAPO_SMART_BULB("ADD_DEVICE_TAPO_SMART_BULB", IoTDeviceType.TAPO_SMART_BULB) {
        public b<IoTOnboardingCriteria, OnboardingStep> getOnboardingFlow() {
            return new l();
        }
    },
    ADD_DEVICE_TAPO_SMART_LIGHT_STRIP("ADD_DEVICE_TAPO_SMART_LIGHT_STRIP", IoTDeviceType.TAPO_SMART_LIGHT_STRIP) {
        public b<IoTOnboardingCriteria, OnboardingStep> getOnboardingFlow() {
            return new c();
        }
    },
    ADD_DEVICE_TAPO_SMART_PLUG_WIFI("ADD_DEVICE_TAPO_SMART_PLUG_WIFI", r4) {
        public b<IoTOnboardingCriteria, OnboardingStep> getOnboardingFlow() {
            return new l();
        }
    },
    ADD_DEVICE_TAPO_SMART_PLUG_BLE("ADD_DEVICE_TAPO_SMART_PLUG_BLE", r4) {
        public b<IoTOnboardingCriteria, OnboardingStep> getOnboardingFlow() {
            return new i();
        }
    },
    ADD_DEVICE_TAPO_SMART_POWER_STRIP_BLE("ADD_DEVICE_TAPO_SMART_PLUG_BLE", r4) {
        public b<IoTOnboardingCriteria, OnboardingStep> getOnboardingFlow() {
            return new i();
        }
    },
    ADD_DEVICE_TAPO_SMART_SWITCH_WIFI("ADD_DEVICE_TAPO_SMART_SWITCH_WIFI", r8) {
        public b<IoTOnboardingCriteria, OnboardingStep> getOnboardingFlow() {
            return new l();
        }
    },
    ADD_DEVICE_TAPO_SMART_SWITCH_BLE("ADD_DEVICE_TAPO_SMART_SWITCH_BLE", r8) {
        public b<IoTOnboardingCriteria, OnboardingStep> getOnboardingFlow() {
            return new i();
        }
    },
    ADD_DEVICE_TAPO_SMART_SWITCH_DIMMER_WIFI("ADD_DEVICE_TAPO_SMART_SWITCH_DIMMER_WIFI", r8) {
        public b<IoTOnboardingCriteria, OnboardingStep> getOnboardingFlow() {
            return new l();
        }
    },
    ADD_DEVICE_TAPO_SMART_SWITCH_DIMMER_BLE("ADD_DEVICE_TAPO_SMART_SWITCH_DIMMER_BLE", r8) {
        public b<IoTOnboardingCriteria, OnboardingStep> getOnboardingFlow() {
            return new i();
        }
    },
    ADD_DEVICE_SMART_BULB("ADD_DEVICE_SMART_BULB", r13) {
        public b<IoTOnboardingCriteria, OnboardingStep> getOnboardingFlow() {
            return new l();
        }
    },
    ADD_DEVICE_SMART_LIGHT_STRIP("ADD_DEVICE_SMART_LIGHT_STRIP", IoTDeviceType.SMART_LIGHT_STRIP) {
        public b<IoTOnboardingCriteria, OnboardingStep> getOnboardingFlow() {
            return new k();
        }
    },
    ADD_DEVICE_SMART_BULB_LB100_SERIES("ADD_DEVICE_SMART_BULB_LB100_SERIES", r13) {
        public b<IoTOnboardingCriteria, OnboardingStep> getOnboardingFlow() {
            return new l();
        }
    },
    ADD_DEVICE_SMART_BULB_FILAMENT_SERIES("ADD_DEVICE_SMART_BULB_FILAMENT_SERIES", r13) {
        public b<IoTOnboardingCriteria, OnboardingStep> getOnboardingFlow() {
            return new l();
        }
    },
    ADD_DEVICE_SMART_BULB_LB200_SERIES("ADD_DEVICE_SMART_BULB_200_SERIES", r13) {
        public b<IoTOnboardingCriteria, OnboardingStep> getOnboardingFlow() {
            return new l();
        }
    },
    ADD_DEVICE_SMART_PLUG("ADD_DEVICE_SMART_PLUG", r7) {
        public b<IoTOnboardingCriteria, OnboardingStep> getOnboardingFlow() {
            return new l();
        }
    },
    ADD_DEVICE_SMART_PLUG_MINI("ADD_DEVICE_SMART_PLUG_MINI", IoTDeviceType.SMART_PLUG_MINI) {
        public b<IoTOnboardingCriteria, OnboardingStep> getOnboardingFlow() {
            return new l();
        }
    },
    ADD_DEVICE_SMART_PLUG_MINI_REMODEL_BLE("ADD_DEVICE_SMART_PLUG_MINI_REMODEL_BLE", IoTDeviceType.KASA_SMART_PLUG) {
        public b<IoTOnboardingCriteria, OnboardingStep> getOnboardingFlow() {
            return new i();
        }
    },
    ADD_DEVICE_SMART_PLUG_TWO_OUTLET("ADD_DEVICE_SMART_PLUG_TWO_OUTLET", r7) {
        public b<IoTOnboardingCriteria, OnboardingStep> getOnboardingFlow() {
            return new l();
        }

        public boolean isClassADevice() {
            return true;
        }
    },
    ADD_DEVICE_SMART_INDOOR_POWER_OUTLET("ADD_DEVICE_SMART_INDOOR_POWER_OUTLET", r7) {
        public b<IoTOnboardingCriteria, OnboardingStep> getOnboardingFlow() {
            return new l();
        }

        public boolean isClassADevice() {
            return true;
        }
    },
    ADD_DEVICE_SMART_POWER_STRIP("ADD_DEVICE_SMART_POWER_STRIP", r7) {
        public b<IoTOnboardingCriteria, OnboardingStep> getOnboardingFlow() {
            return new l();
        }

        public boolean isClassADevice() {
            return true;
        }
    },
    ADD_DEVICE_SMART_PLUG_OUTDOOR("ADD_DEVICE_OUTDOOR_SMART_PLUG", r7) {
        public int getFifthTutorialImage() {
            return c.C0348c.mp_iot_svg_outdoor_oneoutlet_physical_security;
        }

        public int getFirstTutorialImage() {
            return c.C0348c.mp_iot_svg_outdoor_oneoutlet_avoid_direct_sunlight;
        }

        public int getFourthTutorialImage() {
            return c.C0348c.mp_iot_svg_outdoor_weatherproof_your_power;
        }

        public b<IoTOnboardingCriteria, OnboardingStep> getOnboardingFlow() {
            return new l();
        }

        public int getSecondTutorialImage() {
            return c.C0348c.mp_iot_svg_outdoor_oneoutlet_be_mindful_of_wi_fi_strength;
        }

        public String getThirdAnimationFilePath() {
            return "lottie/installguide/outdoor/ospps_1.json";
        }
    },
    ADD_DEVICE_SMART_PLUG_OUTDOOR_TWO_OUTLET("ADD_DEVICE_SMART_PLUG_OUTDOOR_TWO_OUTLET", r7, r9, (IoTDeviceType) null) {
        public int getFifthTutorialImage() {
            return c.C0348c.mp_iot_svg_outdoor_twooutlet_physical_security;
        }

        public int getFirstTutorialImage() {
            return c.C0348c.mp_iot_svg_outdoor_twooutlet_avoid_direct_sunlight;
        }

        public b<IoTOnboardingCriteria, OnboardingStep> getOnboardingFlow() {
            return new l();
        }

        public int getSecondTutorialImage() {
            return c.C0348c.mp_iot_svg_outdoor_twooutlet_be_mindful_of_wi_fi_strength;
        }

        public String getThirdAnimationFilePath() {
            return "lottie/installguide/outdoor/ospps_2.json";
        }

        public boolean isClassADevice() {
            return true;
        }
    },
    ADD_DEVICE_SMART_SWITCH_KS200("ADD_DEVICE_SMART_SWITCH_KS200", r12) {
        public b<IoTOnboardingCriteria, OnboardingStep> getOnboardingFlow() {
            return new i();
        }
    },
    ADD_DEVICE_SMART_SWITCH("ADD_DEVICE_SMART_SWITCH", r12) {
        public b<IoTOnboardingCriteria, OnboardingStep> getOnboardingFlow() {
            return new l();
        }
    },
    ADD_DEVICE_SMART_SWITCH_210_SERIES("ADD_DEVICE_SMART_SWITCH_210_SERIES", r12) {
        public b<IoTOnboardingCriteria, OnboardingStep> getOnboardingFlow() {
            return new j();
        }
    },
    ADD_DEVICE_SMART_DIMMER_HS220("ADD_DEVICE_SMART_DIMMER_HS220", r9) {
        public b<IoTOnboardingCriteria, OnboardingStep> getOnboardingFlow() {
            return new l();
        }
    },
    ADD_DEVICE_SMART_DIMMER_KS220("ADD_DEVICE_SMART_DIMMER_KS220", r9) {
        public b<IoTOnboardingCriteria, OnboardingStep> getOnboardingFlow() {
            return new i();
        }
    },
    ADD_DEVICE_SMART_DIMMER_KS230("ADD_DEVICE_SMART_DIMMER_KS230", r9) {
        public b<IoTOnboardingCriteria, OnboardingStep> getOnboardingFlow() {
            return new l();
        }
    },
    ADD_DEVICE_OTHER_SMART_BULB("ADD_DEVICE_OTHER_SMART_BULB", (int) null),
    ADD_DEVICE_OTHER_SMART_SWITCH("ADD_DEVICE_OTHER_SMART_SWITCH", (int) null),
    ADD_DEVICE_OTHER_SMART_SENSOR("ADD_DEVICE_OTHER_SMART_SENSOR", (int) null),
    ADD_DEVICE_OTHER_SMART_PLUG("ADD_DEVICE_OTHER_SMART_PLUG", (int) null),
    ADD_DEVICE_OTHER_SMART_LOCK("ADD_DEVICE_OTHER_SMART_LOCK", (int) null),
    ADD_DEVICE_OTHER_SMART_OCCUPANCY_TAG("ADD_DEVICE_OTHER_SMART_OCCUPANCY_TAG", (int) null),
    ADD_DEVICE_PHILIPS_BRIDGE("ADD_DEVICE_PHILIPS_BRIDGE", (int) null) {
        public b<IoTOnboardingCriteria, OnboardingStep> getOnboardingFlow() {
            return new h();
        }
    },
    ADD_DEVICE_PHILIPS_LIGHT("ADD_DEVICE_PHILIPS_LIGHT", (int) null) {
        public b<IoTOnboardingCriteria, OnboardingStep> getOnboardingFlow() {
            return new g();
        }
    },
    ADD_TP_LINK_DEVICE_LOCAL("ADD_TP_LINK_DEVICE_LOCAL", (int) null) {
        public b<IoTOnboardingCriteria, OnboardingStep> getOnboardingFlow() {
            return new com.tplink.apps.feature.smart.onboarding.view.flow.b();
        }
    },
    ADD_TP_LINK_DEVICE_OLD_FIRMWARE("ADD_TP_LINK_DEVICE_OLD_FIRMWARE", (int) null) {
        public b<IoTOnboardingCriteria, OnboardingStep> getOnboardingFlow() {
            return new d();
        }
    },
    ADD_MATTER_DEVICE("ADD_MATTER_DEVICE", (int) null) {
        public b<IoTOnboardingCriteria, OnboardingStep> getOnboardingFlow() {
            return new m();
        }
    };
    
    private final AddDeviceType flowDelegate;
    private final IoTDeviceType ioTDeviceType;
    private final AddDeviceType resourceDelegate;
    private final String value;

    private AddDeviceType(String str, IoTDeviceType ioTDeviceType2) {
        this(r8, r9, str, ioTDeviceType2, (AddDeviceType) null, (AddDeviceType) null);
    }

    private AddDeviceType(String str, IoTDeviceType ioTDeviceType2, AddDeviceType addDeviceType, AddDeviceType addDeviceType2) {
        this.value = str;
        this.ioTDeviceType = ioTDeviceType2;
        this.resourceDelegate = addDeviceType;
        this.flowDelegate = addDeviceType2;
    }

    public int getFifthTutorialImage() {
        AddDeviceType addDeviceType = this.resourceDelegate;
        if (addDeviceType != null) {
            return addDeviceType.getFifthTutorialImage();
        }
        return -1;
    }

    public int getFirstTutorialImage() {
        AddDeviceType addDeviceType = this.resourceDelegate;
        if (addDeviceType != null) {
            return addDeviceType.getFirstTutorialImage();
        }
        return -1;
    }

    public int getFourthTutorialImage() {
        AddDeviceType addDeviceType = this.resourceDelegate;
        if (addDeviceType != null) {
            return addDeviceType.getFourthTutorialImage();
        }
        return -1;
    }

    public IoTDeviceType getIoTDeviceType() {
        return this.ioTDeviceType;
    }

    public b<IoTOnboardingCriteria, OnboardingStep> getOnboardingFlow() {
        AddDeviceType addDeviceType = this.flowDelegate;
        return addDeviceType != null ? addDeviceType.getOnboardingFlow() : new com.tplink.apps.feature.smart.onboarding.view.flow.b();
    }

    public int getSecondTutorialImage() {
        AddDeviceType addDeviceType = this.resourceDelegate;
        if (addDeviceType != null) {
            return addDeviceType.getSecondTutorialImage();
        }
        return -1;
    }

    public String getThirdAnimationFilePath() {
        AddDeviceType addDeviceType = this.resourceDelegate;
        return addDeviceType != null ? addDeviceType.getThirdAnimationFilePath() : "";
    }

    public String getValue() {
        return this.value;
    }

    public boolean isClassADevice() {
        return false;
    }
}
