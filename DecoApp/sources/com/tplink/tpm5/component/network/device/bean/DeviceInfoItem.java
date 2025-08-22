package com.tplink.tpm5.component.network.device.bean;

import android.graphics.drawable.LayerDrawable;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumInetConnectionType;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceSignalBean;
import com.tplink.tpm5.R;
import java.io.Serializable;
import java.util.List;
import ld.b;

public class DeviceInfoItem implements Comparable<DeviceInfoItem>, Serializable {
    private boolean backupConnectionLine;
    private float bottom;
    private int clientNum;
    private GenericDevice device;
    private int downloadSpeed;
    private float end;
    private Boolean isDeviceOnline;
    private transient LayerDrawable mLayerDrawable;
    private String masterDeviceId;
    private EnumOperationMode masterDeviceOperationMode;
    private List<DeviceInfoItem> moreDeviceItemList;
    private float start;
    private float top;
    private int uploadSpeed;

    public DeviceInfoItem() {
        this.clientNum = -1;
        this.downloadSpeed = -1;
        this.uploadSpeed = -1;
        this.top = -1.0f;
        this.bottom = -1.0f;
        this.start = -1.0f;
        this.end = -1.0f;
        this.moreDeviceItemList = null;
        this.mLayerDrawable = null;
        this.masterDeviceOperationMode = null;
        this.masterDeviceId = "";
        this.isDeviceOnline = null;
    }

    public DeviceInfoItem(GenericDevice genericDevice) {
        this.clientNum = -1;
        this.downloadSpeed = -1;
        this.uploadSpeed = -1;
        this.top = -1.0f;
        this.bottom = -1.0f;
        this.start = -1.0f;
        this.end = -1.0f;
        this.moreDeviceItemList = null;
        this.mLayerDrawable = null;
        this.masterDeviceOperationMode = null;
        this.masterDeviceId = "";
        this.isDeviceOnline = null;
        this.device = genericDevice;
    }

    public DeviceInfoItem(GenericDevice genericDevice, String str) {
        this.clientNum = -1;
        this.downloadSpeed = -1;
        this.uploadSpeed = -1;
        this.top = -1.0f;
        this.bottom = -1.0f;
        this.start = -1.0f;
        this.end = -1.0f;
        this.moreDeviceItemList = null;
        this.mLayerDrawable = null;
        this.masterDeviceOperationMode = null;
        this.isDeviceOnline = null;
        this.device = genericDevice;
        this.masterDeviceId = str;
    }

    private int getSignalWirelessLevel(DeviceSignalBean deviceSignalBean) {
        return Math.max(stringToInt(deviceSignalBean.getBand6G2()), Math.max(stringToInt(deviceSignalBean.getBand6G()), Math.max(stringToInt(deviceSignalBean.getBand5G2()), Math.max(stringToInt(deviceSignalBean.getBand5G1()), Math.max(stringToInt(deviceSignalBean.getBand5G()), stringToInt(deviceSignalBean.getBand2G4()))))));
    }

    private int stringToInt(String str) {
        if (str == null) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    public int compareTo(DeviceInfoItem deviceInfoItem) {
        if (isGatewayDevice()) {
            return -1;
        }
        if (deviceInfoItem.isGatewayDevice()) {
            return 1;
        }
        if (isInetAvailable() && !deviceInfoItem.isInetAvailable()) {
            return -1;
        }
        if (deviceInfoItem.getDisplayNickname() == null) {
            return 1;
        }
        return getDisplayNickname().compareToIgnoreCase(deviceInfoItem.getDisplayNickname());
    }

    public float getBottom() {
        return this.bottom;
    }

    public int getClientNum() {
        return this.clientNum;
    }

    public int getConnectionTypeResId() {
        List<EnumConnectionType> c10 = b.c(this.device);
        if (c10.isEmpty()) {
            return -1;
        }
        EnumConnectionType enumConnectionType = EnumConnectionType.PLC;
        return (!c10.contains(enumConnectionType) || !com.tplink.tpm5.util.extensions.b.N(c10)) ? c10.contains(EnumConnectionType.WIRED) ? R.string.common_ethernet : c10.contains(enumConnectionType) ? R.string.common_plc : c10.contains(EnumConnectionType.ZIGBEE) ? R.string.sub_page_iot_detail_connect_type_zigbee : c10.contains(EnumConnectionType.BLUETOOTH) ? R.string.sub_page_iot_detail_connect_type_bluetooth : R.string.m6_setting_setting_wifi : R.string.connection_plc_wifi;
    }

    public GenericDevice getDevice() {
        return this.device;
    }

    public String getDeviceColor() {
        return b.d(this.device);
    }

    public String getDeviceId() {
        GenericDevice genericDevice = this.device;
        return genericDevice == null ? "" : genericDevice.getDeviceId();
    }

    public String getDeviceIp() {
        GenericDevice genericDevice = this.device;
        return genericDevice == null ? "" : genericDevice.getDeviceIp();
    }

    public String getDeviceMac() {
        GenericDevice genericDevice = this.device;
        return genericDevice == null ? "" : genericDevice.getDeviceMac();
    }

    public String getDeviceModel() {
        return this.device.getDeviceModel();
    }

    public String getDeviceModelWithCloudData() {
        return this.device.getDeviceModel();
    }

    public String getDisplayNickname() {
        return this.device.getDeviceNickname() == null ? "" : this.device.getDeviceNickname();
    }

    public int getDownloadSpeed() {
        return this.downloadSpeed;
    }

    public float getEnd() {
        return this.end;
    }

    public EnumDeviceInternetErrorType getInternetErrorType() {
        return b.t(this.device);
    }

    public LayerDrawable getLayerDrawable() {
        return this.mLayerDrawable;
    }

    public String getMasterDeviceId() {
        return this.masterDeviceId;
    }

    public EnumOperationMode getMasterDeviceOperationMode() {
        return this.masterDeviceOperationMode;
    }

    public List<DeviceInfoItem> getMoreDeviceItemList() {
        return this.moreDeviceItemList;
    }

    public int getNetworkDeviceSignalResource() {
        List<EnumConnectionType> c10 = b.c(this.device);
        if (!c10.isEmpty()) {
            EnumConnectionType enumConnectionType = EnumConnectionType.PLC;
            if (c10.contains(enumConnectionType) && com.tplink.tpm5.util.extensions.b.N(c10)) {
                return getPlcWirelessSignalLevelIcon(b.L(this.device));
            }
            if (c10.contains(EnumConnectionType.WIRED)) {
                return R.drawable.svg_cable;
            }
            if (c10.contains(enumConnectionType)) {
                return R.drawable.svg_connection_plc;
            }
            if (c10.contains(EnumConnectionType.ZIGBEE)) {
                return R.drawable.svg_zigbee;
            }
            if (com.tplink.tpm5.util.extensions.b.N(c10)) {
                return getWirelessSignalLevelIcon(b.L(this.device));
            }
        }
        return -1;
    }

    public String getParentDeviceId() {
        return b.F(this.device);
    }

    public int getPlcWirelessSignalLevelIcon(DeviceSignalBean deviceSignalBean) {
        return deviceSignalBean == null ? R.drawable.svg_connection_plc_wifi_strong : com.tplink.tpm5.util.extensions.b.D(getSignalWirelessLevel(deviceSignalBean));
    }

    public DeviceSignalBean getSignalLevel() {
        return b.L(this.device);
    }

    public float getStart() {
        return this.start;
    }

    public float getTop() {
        return this.top;
    }

    public int getUploadSpeed() {
        return this.uploadSpeed;
    }

    public int getWirelessSignalLevelIcon(DeviceSignalBean deviceSignalBean) {
        return deviceSignalBean == null ? R.drawable.svg_network_wifi_strong : com.tplink.tpm5.util.extensions.b.E(getSignalWirelessLevel(deviceSignalBean));
    }

    public boolean isAgentDevice() {
        return this.device.isAgentDevice();
    }

    public boolean isBackupConnectionLine() {
        return this.backupConnectionLine;
    }

    public boolean isBackupDevice() {
        return b.b0(this.device);
    }

    public boolean isBackupStatus() {
        return isInetBackupOnline() || isInetReBackupOnline() || isHotspotBackup();
    }

    public boolean isDeviceDisconnected() {
        return b.c0(this.device);
    }

    public boolean isGatewayDevice() {
        return xd.b.i(this.masterDeviceId) ? this.device.isMasterDevice() : this.masterDeviceId.equals(this.device.getDeviceId());
    }

    public boolean isGatewayDeviceAndNotEasyMeshAgent() {
        return b.l0(this.device);
    }

    public boolean isGroupConnected() {
        return b.q0(this.device);
    }

    public boolean isGroupOffline() {
        return !b.q0(this.device);
    }

    public boolean isHotspotBackup() {
        return EnumInetConnectionType.HOTSPOT_BACKUP == b.s(this.device);
    }

    public boolean isInetAvailable() {
        Boolean bool = this.isDeviceOnline;
        return bool != null ? bool.booleanValue() : b.s0(this.device);
    }

    public boolean isInetBackupOnline() {
        return b.t0(this.device);
    }

    public boolean isInetReBackupOnline() {
        return b.r0(this.device);
    }

    public boolean isMasterDevice() {
        return this.device.isMasterDevice();
    }

    public boolean isReBackup() {
        if (this.device.isMasterDevice()) {
            return false;
        }
        return isBackupDevice() || isInetReBackupOnline();
    }

    public boolean isSimCardWorkingMode() {
        EnumOperationMode enumOperationMode = this.masterDeviceOperationMode;
        if (enumOperationMode == null) {
            enumOperationMode = b.C(this.device);
        }
        return EnumOperationMode.MODE_MOBILE_BRIDGE.equals(enumOperationMode) || EnumOperationMode.MODE_MOBILE_5G.equals(enumOperationMode) || EnumOperationMode.MODE_LTE.equals(enumOperationMode);
    }

    public boolean isWanIPErrorWithISP() {
        return b.F0(this.device);
    }

    public void setBackupConnectionLine(boolean z10) {
        this.backupConnectionLine = z10;
    }

    public void setBottom(float f10) {
        this.bottom = f10;
    }

    public void setClientNum(int i10) {
        this.clientNum = i10;
    }

    public void setDevice(GenericDevice genericDevice) {
        this.device = genericDevice;
    }

    public void setDownloadSpeed(int i10) {
        this.downloadSpeed = i10;
    }

    public void setEnd(float f10) {
        this.end = f10;
    }

    public void setInetAvailable(boolean z10) {
        this.isDeviceOnline = Boolean.valueOf(z10);
    }

    public void setLayerDrawable(LayerDrawable layerDrawable) {
        this.mLayerDrawable = layerDrawable;
    }

    public void setMasterDeviceId(String str) {
        this.masterDeviceId = str;
    }

    public void setMasterDeviceOperationMode(EnumOperationMode enumOperationMode) {
        this.masterDeviceOperationMode = enumOperationMode;
    }

    public void setMoreDeviceItemList(List<DeviceInfoItem> list) {
        this.moreDeviceItemList = list;
    }

    public void setPosition(float f10, float f11, float f12, float f13) {
        this.start = f10;
        this.top = f11;
        this.end = f12;
        this.bottom = f13;
    }

    public void setStart(float f10) {
        this.start = f10;
    }

    public void setTop(float f10) {
        this.top = f10;
    }

    public void setUploadSpeed(int i10) {
        this.uploadSpeed = i10;
    }
}
