package com.tplink.tpm5.component.more.vlan.bean;

import android.content.Context;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceComboBean;
import com.tplink.tpm5.component.more.vlan.repository.bo.IPTVPortBean;
import com.tplink.tpm5.component.network.device.view.x4;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import ld.b;

public class DevicePortItem implements Serializable, Comparable<DevicePortItem> {
    private GenericDevice device;
    private int mIndex;
    private IPTVPortBean.Port port;
    private List<Integer> portIds;

    public DevicePortItem() {
    }

    public DevicePortItem(int i10) {
        this.mIndex = i10;
    }

    public DevicePortItem(int i10, GenericDevice genericDevice) {
        this.device = genericDevice;
        IPTVPortBean.Port port2 = new IPTVPortBean.Port();
        this.port = port2;
        if (genericDevice != null) {
            port2.setDeviceId(genericDevice.getDeviceId());
        }
        this.port.setPortId(i10);
    }

    public DevicePortItem(GenericDevice genericDevice, IPTVPortBean.Port port2) {
        this.device = genericDevice;
        this.port = port2;
    }

    public DevicePortItem(GenericDevice genericDevice, List<Integer> list) {
        this.device = genericDevice;
        this.portIds = list;
    }

    public DevicePortItem(GenericDevice genericDevice, Integer... numArr) {
        this.device = genericDevice;
        this.portIds = Arrays.asList(numArr);
    }

    public int compareTo(DevicePortItem devicePortItem) {
        return this.device.compareTo(devicePortItem.getDevice());
    }

    public boolean containPortId(int i10) {
        List<Integer> list = this.portIds;
        return list != null && list.contains(Integer.valueOf(i10));
    }

    public GenericDevice getDevice() {
        return this.device;
    }

    public DeviceComboBean getDeviceComboBean() {
        return b.e(this.device);
    }

    public String getDeviceMultiPortString(Context context) {
        GenericDevice genericDevice = this.device;
        String deviceModel = genericDevice != null ? genericDevice.getDeviceModel() : null;
        IPTVPortBean.Port port2 = this.port;
        return context.getString(x4.d(deviceModel), new Object[]{Integer.valueOf((port2 != null ? port2.getPortId() : 0) + 1)});
    }

    public String getDeviceName() {
        GenericDevice genericDevice = this.device;
        return genericDevice != null ? genericDevice.getDeviceNickname() : "";
    }

    public List<Integer> getEthernetBackhaulPorts() {
        return b.n(this.device);
    }

    public int getIndex() {
        IPTVPortBean.Port port2 = this.port;
        return port2 != null ? port2.getIndex() : this.mIndex;
    }

    public IPTVPortBean.Port getPort() {
        return this.port;
    }

    public Integer getPortCount() {
        return Integer.valueOf(b.G(this.device));
    }

    public List<Integer> getPortIds() {
        return this.portIds;
    }

    public boolean isEmpty() {
        return getPortIds() == null && (getPort() == null || getPort().getPortId() == -1);
    }

    public void setDevice(GenericDevice genericDevice) {
        this.device = genericDevice;
    }

    public void setIndex(int i10) {
        this.mIndex = i10;
    }

    public void setPort(IPTVPortBean.Port port2) {
        this.port = port2;
    }

    public void setPortIds(List<Integer> list) {
        this.portIds = list;
    }
}
