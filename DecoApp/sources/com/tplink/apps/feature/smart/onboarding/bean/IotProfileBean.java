package com.tplink.apps.feature.smart.onboarding.bean;

import android.text.TextUtils;
import com.tplink.apps.data.iot.client.model.EnumIotModuleType;
import com.tplink.apps.data.iot.client.model.base.IotBrandVendor;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class IotProfileBean implements Serializable {
    private int badgeNumber;
    private IotBrandVendor iotBrandVendor;
    private IotClientBean iotClientBean;
    private String model;
    private List<String> modelNameList = new ArrayList();
    private String name;
    private List<EnumIotModuleType> targetModuleList = new ArrayList();

    public IotProfileBean() {
    }

    public IotProfileBean(IotClientBean iotClientBean2, int i10) {
        this.iotClientBean = iotClientBean2;
        this.badgeNumber = i10;
    }

    public IotProfileBean(IotClientBean iotClientBean2, IotBrandVendor iotBrandVendor2, int i10) {
        this.iotClientBean = iotClientBean2;
        this.iotBrandVendor = iotBrandVendor2;
        this.badgeNumber = i10;
    }

    public IotProfileBean(IotClientBean iotClientBean2, IotBrandVendor iotBrandVendor2, String str, String str2) {
        this.iotClientBean = iotClientBean2;
        this.iotBrandVendor = iotBrandVendor2;
        this.name = str;
        this.model = str2;
    }

    public void clearModuleList() {
        this.targetModuleList.clear();
    }

    public int getBadgeNumber() {
        return this.badgeNumber;
    }

    public IotBrandVendor getIotBrandVendor() {
        return this.iotBrandVendor;
    }

    public IotClientBean getIotDeviceBean() {
        return this.iotClientBean;
    }

    public String getModel() {
        return this.model;
    }

    public String getName() {
        return this.name;
    }

    public List<EnumIotModuleType> getTargetModuleList() {
        return this.targetModuleList;
    }

    public boolean isModelNameContain(String str) {
        if (TextUtils.isEmpty(str) || this.modelNameList.size() <= 0) {
            return false;
        }
        return this.modelNameList.contains(str);
    }

    public boolean isModuleContain(EnumIotModuleType enumIotModuleType) {
        if (enumIotModuleType != null) {
            return this.targetModuleList.contains(enumIotModuleType);
        }
        return false;
    }

    public void putModelName(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.modelNameList.add(str);
        }
    }

    public void putNewModule(EnumIotModuleType enumIotModuleType) {
        if (enumIotModuleType != null) {
            this.targetModuleList.add(enumIotModuleType);
        }
    }

    public void setBadgeNumber(int i10) {
        this.badgeNumber = i10;
    }

    public void setIotBrandVendor(IotBrandVendor iotBrandVendor2) {
        this.iotBrandVendor = iotBrandVendor2;
    }

    public void setIotDeviceBean(IotClientBean iotClientBean2) {
        this.iotClientBean = iotClientBean2;
    }

    public void setModel(String str) {
        this.model = str;
    }

    public void setName(String str) {
        this.name = str;
    }
}
