package com.tplink.tpm5.component.smart.iotonboarding.bean;

import com.amazon.identity.auth.device.authorization.n;
import com.tplink.tpm5.component.account.login.bean.RegionCode;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public enum IoTOnboardingDeviceSpecs {
    EU_SPEC(n.f17575c),
    FR_SPEC("FR") {
        public List<RegionCode> getRegionList() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(RegionCode.FR);
            arrayList.add(RegionCode.PL);
            arrayList.add(RegionCode.CZ);
            arrayList.add(RegionCode.SK);
            return arrayList;
        }
    },
    JP_SPEC("JP") {
        public List<RegionCode> getRegionList() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(RegionCode.JP);
            return arrayList;
        }
    },
    UK_SPEC("UK") {
        public List<RegionCode> getRegionList() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(RegionCode.GB);
            arrayList.add(RegionCode.HK);
            arrayList.add(RegionCode.SG);
            arrayList.add(RegionCode.MY);
            return arrayList;
        }
    },
    US_SPEC("US") {
        public List<RegionCode> getRegionList() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(RegionCode.US);
            arrayList.add(RegionCode.CA);
            arrayList.add(RegionCode.MX);
            arrayList.add(RegionCode.TW);
            arrayList.add(RegionCode.TH);
            arrayList.add(RegionCode.PH);
            return arrayList;
        }
    },
    AU_SPEC("AU") {
        public List<RegionCode> getRegionList() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(RegionCode.AU);
            arrayList.add(RegionCode.NZ);
            return arrayList;
        }
    };
    
    private String name;

    private IoTOnboardingDeviceSpecs(String str) {
        this.name = str;
    }

    public static IoTOnboardingDeviceSpecs getDeviceSpec() {
        RegionCode fromSymbol = RegionCode.fromSymbol(Locale.getDefault().getCountry());
        if (fromSymbol == null) {
            return EU_SPEC;
        }
        for (IoTOnboardingDeviceSpecs ioTOnboardingDeviceSpecs : values()) {
            if (ioTOnboardingDeviceSpecs.getRegionList().contains(fromSymbol)) {
                return ioTOnboardingDeviceSpecs;
            }
        }
        return EU_SPEC;
    }

    public String getName() {
        return this.name;
    }

    public List<RegionCode> getRegionList() {
        return new ArrayList();
    }
}
