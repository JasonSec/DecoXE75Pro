package com.tplink.apps.feature.smart.onboarding.bean;

import com.google.gson.annotations.JsonAdapter;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.onboarding.model.DeviceIotTssBean;
import com.tplink.apps.network.kasa.bean.DeviceContextImpl;
import com.tplink.apps.network.kasa.bean.DeviceLocationInfo;
import com.tplink.apps.network.tapo.TPIoTDeviceContext;
import java.util.ArrayList;
import java.util.List;

public class IoTOnboardingCriteria {
    private a accessPointBean;
    @JsonAdapter(OnboardingDeviceListAdapter.class)
    private final List<IotClientBean> addedIoTDeviceIdList = new ArrayList();
    private DeviceContextImpl deviceContext;
    private DeviceLocationInfo deviceLocationInfo;
    private IoTOnboardingDeviceModel deviceModel;
    private final List<IotClientBean> foundDeviceIdList = new ArrayList();
    private String hueBridgeId;
    private boolean inherit;
    private String iotDeiceMac;
    @JsonAdapter(OnboardingTPIoTDeviceAdapter.class)
    private TPIoTDeviceContext iotDevice;
    private String iotDeviceSSid;
    private boolean isCoordinatorReset;
    private boolean isNeedGetInherit;
    private final b matterOnboardingBean = new b();
    private String networkType;
    private List<IotDeviceScanInfoBean> scanResults;
    private List<DeviceIotTssBean> tssIotDeviceList;

    public IoTOnboardingCriteria(IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        this.deviceModel = ioTOnboardingDeviceModel;
    }

    public IoTOnboardingCriteria(IoTOnboardingDeviceModel ioTOnboardingDeviceModel, String str) {
        this.deviceModel = ioTOnboardingDeviceModel;
        this.hueBridgeId = str;
    }

    public a getAccessPointBean() {
        return this.accessPointBean;
    }

    public String getAccessPointEncryptionMode() {
        a aVar = this.accessPointBean;
        if (aVar == null) {
            return null;
        }
        return aVar.a();
    }

    public String getAccessPointPassword() {
        a aVar = this.accessPointBean;
        if (aVar == null) {
            return null;
        }
        return aVar.b();
    }

    public String getAccessPointSSID() {
        a aVar = this.accessPointBean;
        if (aVar == null) {
            return null;
        }
        return aVar.c();
    }

    public List<IotClientBean> getAddedIoTDeviceIdList() {
        return this.addedIoTDeviceIdList;
    }

    public DeviceContextImpl getDeviceContext() {
        return this.deviceContext;
    }

    public DeviceLocationInfo getDeviceLocationInfo() {
        return this.deviceLocationInfo;
    }

    public IoTOnboardingDeviceModel getDeviceModel() {
        return this.deviceModel;
    }

    public List<IotClientBean> getFoundDeviceIdList() {
        return this.foundDeviceIdList;
    }

    public String getHueBridgeId() {
        return this.hueBridgeId;
    }

    public String getIotDeiceMac() {
        return this.iotDeiceMac;
    }

    public TPIoTDeviceContext getIotDevice() {
        return this.iotDevice;
    }

    public String getIotDeviceSSid() {
        return this.iotDeviceSSid;
    }

    public b getMatterOnboardingBean() {
        return this.matterOnboardingBean;
    }

    public String getNetworkType() {
        return this.networkType;
    }

    public List<IotDeviceScanInfoBean> getScanResults() {
        return this.scanResults;
    }

    public List<DeviceIotTssBean> getTssIotDeviceList() {
        return this.tssIotDeviceList;
    }

    public boolean isCoordinatorReset() {
        return this.isCoordinatorReset;
    }

    public Boolean isInherit() {
        return Boolean.valueOf(this.inherit);
    }

    public boolean isNeedGetInherit() {
        return this.isNeedGetInherit;
    }

    public void setAccessPointBean(a aVar) {
        this.accessPointBean = aVar;
    }

    public void setAddedIoTDeviceIdList(List<IotClientBean> list) {
        this.addedIoTDeviceIdList.clear();
        this.addedIoTDeviceIdList.addAll(list);
    }

    public void setCoordinatorReset(boolean z10) {
        this.isCoordinatorReset = z10;
    }

    public void setDeviceContext(DeviceContextImpl deviceContextImpl) {
        this.deviceContext = deviceContextImpl;
    }

    public void setDeviceLocationInfo(DeviceLocationInfo deviceLocationInfo2) {
        this.deviceLocationInfo = deviceLocationInfo2;
    }

    public void setDeviceModel(IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        this.deviceModel = ioTOnboardingDeviceModel;
    }

    public void setFoundDeviceIdList(List<IotClientBean> list) {
        this.foundDeviceIdList.clear();
        this.foundDeviceIdList.addAll(list);
    }

    public void setHueBridgeId(String str) {
        this.hueBridgeId = str;
    }

    public void setInherit(boolean z10) {
        this.inherit = z10;
    }

    public void setIotDeiceMac(String str) {
        this.iotDeiceMac = str;
    }

    public void setIotDevice(TPIoTDeviceContext tPIoTDeviceContext) {
        this.iotDevice = tPIoTDeviceContext;
    }

    public void setIotDeviceSSid(String str) {
        this.iotDeviceSSid = str;
    }

    public void setNeedGetInherit(boolean z10) {
        this.isNeedGetInherit = z10;
    }

    public void setNetworkType(String str) {
        this.networkType = str;
    }

    public void setScanResults(List<IotDeviceScanInfoBean> list) {
        this.scanResults = list;
    }

    public void setTssIotDeviceList(List<DeviceIotTssBean> list) {
        this.tssIotDeviceList = list;
    }
}
