package com.tplink.tpm5.component.network.qos.repository.bo;

import com.tplink.lib.networktoolsbox.ui.monitor.viewModel.MonitorViewModel;

public enum EnumBandwidthMode {
    SPEED_TEST(MonitorViewModel.GA_SPEED_TEST),
    CUSTOM("custom");
    
    private String value;

    private EnumBandwidthMode(String str) {
        this.value = str;
    }

    public String getValue() {
        return this.value;
    }

    public void setValue(String str) {
        this.value = str;
    }
}
