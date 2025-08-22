package com.tplink.tpm5.component.smart.client.repository.bo.params;

import com.tplink.tpm5.component.smart.client.repository.bo.devicescan.IotDeviceScanParams;
import java.util.ArrayList;
import java.util.List;

public class ScanIotDeviceParams {
    private List<IotDeviceScanParams> scan_list = new ArrayList();

    public List<IotDeviceScanParams> getScan_list() {
        return this.scan_list;
    }

    public void setScan_list(List<IotDeviceScanParams> list) {
        this.scan_list = list;
    }
}
