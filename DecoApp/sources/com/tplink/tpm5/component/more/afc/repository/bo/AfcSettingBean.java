package com.tplink.tpm5.component.more.afc.repository.bo;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

public class AfcSettingBean {
    @SerializedName("afc_devices")
    private List<AfcDeviceInfoBean> afcDevices;
    private Boolean enable;
    @SerializedName("has_set_afc")
    private Boolean hasSetAfc;
    @SerializedName("wireless_6g_sync_info")
    private AfcWirelessSyncBean syncInfo;

    public AfcSettingBean() {
    }

    public AfcSettingBean(Boolean bool) {
        this.enable = bool;
    }

    public List<String> getAfcDeviceIdList() {
        ArrayList arrayList = new ArrayList();
        List<AfcDeviceInfoBean> list = this.afcDevices;
        if (list == null) {
            return arrayList;
        }
        for (AfcDeviceInfoBean deviceId : list) {
            arrayList.add(deviceId.getDeviceId());
        }
        return arrayList;
    }

    public List<AfcDeviceInfoBean> getAfcDevices() {
        return this.afcDevices;
    }

    public List<String> getEffectAfcDeviceIdList() {
        ArrayList arrayList = new ArrayList();
        List<AfcDeviceInfoBean> list = this.afcDevices;
        if (list == null) {
            return arrayList;
        }
        for (AfcDeviceInfoBean next : list) {
            if (next.getAfcState() == 1000 || next.getAfcState() == 1008) {
                arrayList.add(next.getDeviceId());
            }
        }
        return arrayList;
    }

    public List<String> getFailureAfcDeviceIdList() {
        ArrayList arrayList = new ArrayList();
        List<AfcDeviceInfoBean> list = this.afcDevices;
        if (list == null) {
            return arrayList;
        }
        for (AfcDeviceInfoBean next : list) {
            if (!(next.getAfcState() == 1001 || next.getAfcState() == 1000 || next.getAfcState() == 1008)) {
                arrayList.add(next.getDeviceId());
            }
        }
        return arrayList;
    }

    public List<String> getNotEffectAfcDeviceIdList() {
        ArrayList arrayList = new ArrayList();
        List<AfcDeviceInfoBean> list = this.afcDevices;
        if (list == null) {
            return arrayList;
        }
        for (AfcDeviceInfoBean next : list) {
            if (!(next.getAfcState() == 1000 || next.getAfcState() == 1008)) {
                arrayList.add(next.getDeviceId());
            }
        }
        return arrayList;
    }

    public AfcWirelessSyncBean getSyncInfo() {
        return this.syncInfo;
    }

    public Boolean hasSetAfc() {
        return Boolean.valueOf(Boolean.TRUE.equals(this.hasSetAfc));
    }

    public boolean isAfcAllEffect() {
        List<AfcDeviceInfoBean> list = this.afcDevices;
        if (list == null) {
            return false;
        }
        for (AfcDeviceInfoBean next : list) {
            if (next.getAfcState() != 1000 && next.getAfcState() != 1008) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:6:0x0010  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isAfcAllFailure() {
        /*
            r5 = this;
            java.util.List<com.tplink.tpm5.component.more.afc.repository.bo.AfcDeviceInfoBean> r0 = r5.afcDevices
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            java.util.Iterator r0 = r0.iterator()
        L_0x000a:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x002f
            java.lang.Object r2 = r0.next()
            com.tplink.tpm5.component.more.afc.repository.bo.AfcDeviceInfoBean r2 = (com.tplink.tpm5.component.more.afc.repository.bo.AfcDeviceInfoBean) r2
            int r3 = r2.getAfcState()
            r4 = 1000(0x3e8, float:1.401E-42)
            if (r3 == r4) goto L_0x002e
            int r3 = r2.getAfcState()
            r4 = 1001(0x3e9, float:1.403E-42)
            if (r3 == r4) goto L_0x002e
            int r2 = r2.getAfcState()
            r3 = 1008(0x3f0, float:1.413E-42)
            if (r2 != r3) goto L_0x000a
        L_0x002e:
            return r1
        L_0x002f:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.afc.repository.bo.AfcSettingBean.isAfcAllFailure():boolean");
    }

    public boolean isAfcFailure() {
        return isAfcAllFailure() || isAfcPartialFailure();
    }

    public boolean isAfcLoading() {
        List<AfcDeviceInfoBean> list = this.afcDevices;
        if (list == null) {
            return false;
        }
        for (AfcDeviceInfoBean afcState : list) {
            if (afcState.getAfcState() != 1001) {
                return false;
            }
        }
        return true;
    }

    public boolean isAfcPartialFailure() {
        List<AfcDeviceInfoBean> list = this.afcDevices;
        if (list == null) {
            return false;
        }
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        for (AfcDeviceInfoBean next : list) {
            if (next.getAfcState() == 1001) {
                i12++;
            } else if (next.getAfcState() == 1000 || next.getAfcState() == 1008) {
                i11++;
            } else {
                i10++;
            }
        }
        if (i10 > 0) {
            return i11 > 0 || i12 > 0;
        }
        return false;
    }

    public boolean isAfcServerFailureError() {
        List<AfcDeviceInfoBean> list = this.afcDevices;
        if (list == null) {
            return false;
        }
        for (AfcDeviceInfoBean afcState : list) {
            if (afcState.getAfcState() == 1003) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:6:0x0010  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isCurrentLocationError() {
        /*
            r5 = this;
            java.util.List<com.tplink.tpm5.component.more.afc.repository.bo.AfcDeviceInfoBean> r0 = r5.afcDevices
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            java.util.Iterator r0 = r0.iterator()
        L_0x000a:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0028
            java.lang.Object r2 = r0.next()
            com.tplink.tpm5.component.more.afc.repository.bo.AfcDeviceInfoBean r2 = (com.tplink.tpm5.component.more.afc.repository.bo.AfcDeviceInfoBean) r2
            int r3 = r2.getAfcState()
            r4 = 1005(0x3ed, float:1.408E-42)
            if (r3 == r4) goto L_0x0026
            int r2 = r2.getAfcState()
            r3 = 1007(0x3ef, float:1.411E-42)
            if (r2 != r3) goto L_0x000a
        L_0x0026:
            r0 = 1
            return r0
        L_0x0028:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.afc.repository.bo.AfcSettingBean.isCurrentLocationError():boolean");
    }

    public boolean isEnable() {
        return Boolean.TRUE.equals(this.enable);
    }

    public boolean isWireless6gNotEffect() {
        AfcWirelessSyncBean afcWirelessSyncBean = this.syncInfo;
        if (afcWirelessSyncBean != null) {
            return !afcWirelessSyncBean.isNetworkEffect();
        }
        return false;
    }

    public boolean isWireless6gSyncAfc(String str) {
        AfcWirelessSyncBean afcWirelessSyncBean = this.syncInfo;
        if (afcWirelessSyncBean == null || afcWirelessSyncBean.getSyncStatus() == null) {
            return false;
        }
        return this.syncInfo.getSyncStatus().equals(str);
    }

    public void setAfcDevices(List<AfcDeviceInfoBean> list) {
        this.afcDevices = list;
    }

    public void setEnable(boolean z10) {
        this.enable = Boolean.valueOf(z10);
    }

    public void setHasSetAfc(boolean z10) {
        this.hasSetAfc = Boolean.valueOf(z10);
    }

    public void setSyncInfo(AfcWirelessSyncBean afcWirelessSyncBean) {
        this.syncInfo = afcWirelessSyncBean;
    }
}
