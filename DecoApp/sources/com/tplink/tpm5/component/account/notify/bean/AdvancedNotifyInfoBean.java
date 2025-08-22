package com.tplink.tpm5.component.account.notify.bean;

import com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

public class AdvancedNotifyInfoBean implements Serializable {
    private boolean cacheNotifySubscribe;
    private List<String> cacheSelectDeviceId;
    private boolean isNotifyShowDetail;
    private boolean isNotifySubscribe;
    private String notifyContent;
    private String notifyTitle;
    private List<String> selectDeviceId;
    private EnumMsgSubscribeType subscribeMsgType;

    public AdvancedNotifyInfoBean() {
        this.cacheSelectDeviceId = new ArrayList();
        this.selectDeviceId = new ArrayList();
        this.isNotifyShowDetail = false;
        this.isNotifySubscribe = false;
        this.cacheNotifySubscribe = false;
    }

    public AdvancedNotifyInfoBean(String str, String str2) {
        this.cacheSelectDeviceId = new ArrayList();
        this.selectDeviceId = new ArrayList();
        this.notifyTitle = str;
        this.notifyContent = str2;
        this.isNotifyShowDetail = false;
        this.isNotifySubscribe = false;
        this.cacheNotifySubscribe = false;
    }

    public AdvancedNotifyInfoBean(String str, String str2, EnumMsgSubscribeType enumMsgSubscribeType) {
        this.cacheSelectDeviceId = new ArrayList();
        this.selectDeviceId = new ArrayList();
        this.notifyTitle = str;
        this.notifyContent = str2;
        this.subscribeMsgType = enumMsgSubscribeType;
    }

    private boolean isDeviceIdListChange() {
        if (this.cacheSelectDeviceId.isEmpty() && this.selectDeviceId.isEmpty()) {
            return false;
        }
        if (this.cacheSelectDeviceId.size() != this.selectDeviceId.size()) {
            return true;
        }
        for (String contains : this.cacheSelectDeviceId) {
            if (!this.selectDeviceId.contains(contains)) {
                return true;
            }
        }
        return false;
    }

    public void addAllDevice(List<String> list) {
        this.selectDeviceId.clear();
        this.selectDeviceId.addAll(list);
    }

    public void addDevice(String str) {
        this.selectDeviceId.add(str);
    }

    public String getNotifyContent() {
        return this.notifyContent;
    }

    public String getNotifyTitle() {
        return this.notifyTitle;
    }

    public List<String> getSelectDeviceId() {
        return this.selectDeviceId;
    }

    public EnumMsgSubscribeType getSubscribeMsgType() {
        return this.subscribeMsgType;
    }

    public void initializeSubscribe(boolean z10) {
        this.isNotifySubscribe = z10;
        this.cacheNotifySubscribe = z10;
    }

    public boolean isModifySubscribeStatus() {
        return this.isNotifySubscribe != this.cacheNotifySubscribe || isDeviceIdListChange();
    }

    public boolean isNotifyShowDetail() {
        return this.isNotifyShowDetail;
    }

    public boolean isNotifySubscribe() {
        return this.isNotifySubscribe;
    }

    public void removeDevice(String str) {
        Iterator<String> it2 = this.selectDeviceId.iterator();
        while (it2.hasNext()) {
            if (Objects.equals(it2.next(), str)) {
                it2.remove();
                return;
            }
        }
    }

    public void setNotifyContent(String str) {
        this.notifyContent = str;
    }

    public void setNotifyShowDetail(boolean z10) {
        this.isNotifyShowDetail = z10;
    }

    public void setNotifySubscribe(boolean z10) {
        this.isNotifySubscribe = z10;
    }

    public void setNotifyTitle(String str) {
        this.notifyTitle = str;
    }

    public void setSelectDeviceIdList(List<String> list) {
        this.cacheSelectDeviceId = list;
        this.selectDeviceId.clear();
        this.selectDeviceId.addAll(list);
    }

    public void setSubscribeMsgType(EnumMsgSubscribeType enumMsgSubscribeType) {
        this.subscribeMsgType = enumMsgSubscribeType;
    }
}
