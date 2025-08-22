package com.tplink.tpm5.component.more.usb.repository.bo.result;

import com.google.gson.annotations.SerializedName;
import com.tplink.tpm5.component.more.usb.repository.bo.TimeMachineBean;
import com.tplink.tpm5.component.more.usb.repository.bo.params.TimeMachineParams;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class TimeMachineListResult {
    private boolean enable;
    @SerializedName("time_machine_list")
    private List<TimeMachineBean> timeMachineList = new ArrayList();

    public List<TimeMachineBean> getTimeMachineList() {
        return this.timeMachineList;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void merge(TimeMachineParams timeMachineParams) {
        if (timeMachineParams != null) {
            this.enable = timeMachineParams.isEnable();
            HashMap hashMap = new HashMap(this.timeMachineList.size());
            for (TimeMachineBean next : this.timeMachineList) {
                hashMap.put(next.getDeviceId(), next);
            }
            for (TimeMachineParams.TimeMachinePartitionBean next2 : timeMachineParams.getTimeMachineList()) {
                TimeMachineBean timeMachineBean = (TimeMachineBean) hashMap.get(next2.getDeviceId());
                if (timeMachineBean != null) {
                    timeMachineBean.setEnable(next2.isEnable());
                    timeMachineBean.setStorageLimit(next2.getStorageLimit());
                    if (next2.getUuid() != null) {
                        timeMachineBean.setUuid(next2.getUuid());
                    }
                }
            }
        }
    }

    public void merge(TimeMachineListResult timeMachineListResult) {
        if (timeMachineListResult != null) {
            this.enable = timeMachineListResult.isEnable();
            HashMap hashMap = new HashMap(this.timeMachineList.size());
            for (TimeMachineBean next : this.timeMachineList) {
                hashMap.put(next.getDeviceId(), next);
            }
            for (TimeMachineBean next2 : timeMachineListResult.getTimeMachineList()) {
                TimeMachineBean timeMachineBean = (TimeMachineBean) hashMap.get(next2.getDeviceId());
                if (timeMachineBean != null) {
                    timeMachineBean.merge(next2);
                }
            }
        }
    }

    public void setEnable(boolean z10) {
        this.enable = z10;
    }

    public void setTimeMachineList(List<TimeMachineBean> list) {
        this.timeMachineList = list;
    }
}
