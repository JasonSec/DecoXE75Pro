package com.tplink.apps.data.iot.client.model.base.matter;

import com.google.gson.i;
import com.google.gson.k;
import com.tplink.apps.data.iot.client.model.base.IotOccupancyTagBean;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import java.io.Serializable;
import y4.a;

public class MatterOccupancyTagBean extends IotOccupancyTagBean implements Serializable, a, Cloneable {
    private String fwVer = "";
    private String hwVer = "";

    /* renamed from: ip  reason: collision with root package name */
    private String f28395ip = "";
    private boolean isOn = false;
    private String mac = "";
    private String matterIotNodeId = "";
    private int productId = -1;
    private boolean supportPairingCode = false;
    private String vendor = "";
    private int vendorId = -1;

    public MatterOccupancyTagBean() {
    }

    public MatterOccupancyTagBean(i iVar) {
        super(iVar);
        if (iVar != null && iVar.K()) {
            k t10 = iVar.t();
            if (t10.d0("support_pairing_code")) {
                this.supportPairingCode = t10.Z("support_pairing_code").f();
            }
            if (t10.d0("is_on")) {
                this.isOn = t10.Z("is_on").f();
            }
            if (t10.d0("vendor")) {
                this.vendor = t10.Z("vendor").G();
            }
            if (t10.d0("vendor_id")) {
                this.vendorId = t10.Z("vendor_id").o();
            }
            if (t10.d0("product_id")) {
                this.vendorId = t10.Z("product_id").o();
            }
            if (t10.d0("matter_iot_node_id")) {
                this.matterIotNodeId = t10.Z("matter_iot_node_id").G();
            }
            if (t10.d0("fw_ver")) {
                this.fwVer = t10.Z("fw_ver").G();
            }
            if (t10.d0("hw_ver")) {
                this.hwVer = t10.Z("hw_ver").G();
            }
            if (t10.d0("mac")) {
                this.mac = t10.Z("mac").G();
            }
            if (t10.d0(ModuleType.MODULE_TYPE.IP_LOOK_UP)) {
                this.f28395ip = t10.Z(ModuleType.MODULE_TYPE.IP_LOOK_UP).G();
            }
        }
    }

    public MatterOccupancyTagBean clone() {
        return (MatterOccupancyTagBean) super.clone();
    }

    public String getFwVer() {
        return this.fwVer;
    }

    public String getHwVer() {
        return this.hwVer;
    }

    public String getIp() {
        return this.f28395ip;
    }

    public String getMac() {
        return this.mac;
    }

    public String getMatterIotNodeId() {
        return this.matterIotNodeId;
    }

    public int getProductId() {
        return this.productId;
    }

    public String getVendor() {
        return this.vendor;
    }

    public int getVendorId() {
        return this.vendorId;
    }

    public boolean isOn() {
        return this.isOn;
    }

    public boolean isSupportPairingCode() {
        return this.supportPairingCode;
    }

    public void setFwVer(String str) {
        this.fwVer = str;
    }

    public void setHwVer(String str) {
        this.hwVer = str;
    }

    public void setIp(String str) {
        this.f28395ip = str;
    }

    public void setMac(String str) {
        this.mac = str;
    }

    public void setMatterIotNodeId(String str) {
        this.matterIotNodeId = str;
    }

    public void setOn(boolean z10) {
        this.isOn = z10;
    }

    public void setProductId(int i10) {
        this.productId = i10;
    }

    public void setSupportPairingCode(boolean z10) {
        this.supportPairingCode = z10;
    }

    public void setVendor(String str) {
        this.vendor = str;
    }

    public void setVendorId(int i10) {
        this.vendorId = i10;
    }
}
