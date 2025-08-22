package com.tplink.libtpnetwork.mesh.repository.bo;

import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceTopologyBean;
import com.tplink.tpm5.component.analysis.bean.OnBoardingAnalysisBean;
import com.tplink.tpm5.component.more.wireless.repository.MeshWirelessRepository;
import java.util.Objects;

public enum EnumConnectionType {
    BAND2_4(MeshWirelessRepository.f70962i),
    BAND5("band5"),
    BAND6("band6"),
    BAND6_2(MeshWirelessRepository.f70967n),
    WIRED("wired"),
    ZIGBEE("zigbee"),
    BLUETOOTH(OnBoardingAnalysisBean.APEntry.BLUETOOTH),
    BAND5_1(MeshWirelessRepository.f70963j),
    BAND5_2(MeshWirelessRepository.f70964k),
    PLC(DeviceTopologyBean.BackhaulMode.PLC),
    BAND2_BAND5("band2+band5"),
    BAND2_BAND6("band2+band6"),
    BAND5_BAND6("band5+band6"),
    BAND2_BAND5_BAND6("band2+band5+band6");
    
    private String connectionType;

    private EnumConnectionType(String str) {
        this.connectionType = str;
    }

    public static EnumConnectionType getConnectionTypeByString(String str) {
        for (EnumConnectionType enumConnectionType : values()) {
            if (Objects.equals(enumConnectionType.getConnectionType(), str)) {
                return enumConnectionType;
            }
        }
        return null;
    }

    public String getConnectionType() {
        return this.connectionType;
    }
}
