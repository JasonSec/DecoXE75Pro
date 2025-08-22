package com.tplink.libtpnetwork.cloud.basic.device;

import android.text.TextUtils;
import com.tplink.cloud.bean.device.result.DeviceInfoResult;
import com.tplink.libtpnetwork.cloud.basic.bean.DeviceFeatureReDataBean;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumComponent;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceNicknameType;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceRole;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceStatus;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumUserRole;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.NegotiationComponentBean;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.ProviderExtraBean;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
import xd.a;

public class TCMeshDeviceBean extends TCDeviceBean implements Serializable {
    private TCDeviceFeatureInfoBean featureInfo;
    private boolean isGatewaySupport = true;

    public TCMeshDeviceBean() {
        setUserInfo(new ArrayList());
    }

    public TCMeshDeviceBean(DeviceInfoResult deviceInfoResult) {
        super(deviceInfoResult);
    }

    public TCMeshDeviceBean(TCMeshDeviceBean tCMeshDeviceBean, DeviceFeatureReDataBean deviceFeatureReDataBean) {
        setDeviceId(deviceFeatureReDataBean.getDeviceId());
        setDeviceModel(deviceFeatureReDataBean.getDeviceModel());
        setDeviceMac(swapMacAddress(deviceFeatureReDataBean.getMac()));
        setAlias((deviceFeatureReDataBean.getNickname() == null || deviceFeatureReDataBean.getNickname() == EnumDeviceNicknameType.CUSTOM) ? deviceFeatureReDataBean.getCustomNickname() : deviceFeatureReDataBean.getNickname().getName());
        this.isGatewaySupport = deviceFeatureReDataBean.isGatewaySupport();
        setStatus(tCMeshDeviceBean.getStatus());
        setDeviceType(tCMeshDeviceBean.getDeviceType());
        setAppServerUrl(tCMeshDeviceBean.getAppServerUrl());
        setRole(tCMeshDeviceBean.getRole());
        setSameRegion(tCMeshDeviceBean.isSameRegion());
        setDeviceColor(deviceFeatureReDataBean.getExtraInfo() == null ? null : deviceFeatureReDataBean.getExtraInfo().getDeviceColor());
    }

    public TCMeshDeviceBean(String str, EnumDeviceStatus enumDeviceStatus, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, boolean z10, EnumUserRole enumUserRole, List<TCDeviceUserInfoBean> list, int i10, TCDeviceFeatureInfoBean tCDeviceFeatureInfoBean, TCDeviceOwnerInfoBean tCDeviceOwnerInfoBean) {
        super(str, enumDeviceStatus, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, z10, enumUserRole, list, i10, tCDeviceOwnerInfoBean);
        this.featureInfo = tCDeviceFeatureInfoBean;
    }

    public String getDeviceColor() {
        TCDeviceFeatureInfoBean tCDeviceFeatureInfoBean = this.featureInfo;
        if (tCDeviceFeatureInfoBean != null) {
            return tCDeviceFeatureInfoBean.getDeviceColor();
        }
        return null;
    }

    public String getDeviceIdMd5() {
        return a.r(getDeviceId());
    }

    public String getDisplayName() {
        String location = getLocation();
        if (TextUtils.isEmpty(location)) {
            location = getAlias();
        }
        if (TextUtils.isEmpty(location)) {
            return location;
        }
        EnumDeviceNicknameType fromString = EnumDeviceNicknameType.fromString(location);
        if (fromString == null) {
            if (!location.matches("^([A-Za-z0-9+/]{4})*([A-Za-z0-9+/]{4}|[A-Za-z0-9+/]{3}=|[A-Za-z0-9+/]{2}==)$")) {
                return location;
            }
            String a10 = a.a(location);
            fromString = EnumDeviceNicknameType.fromString(a10);
            if (fromString == null) {
                return a10;
            }
        }
        return EnumDeviceNicknameType.fromType(fromString);
    }

    public ProviderExtraBean getExtraISP() {
        TCDeviceFeatureInfoBean tCDeviceFeatureInfoBean = this.featureInfo;
        if (tCDeviceFeatureInfoBean != null) {
            return tCDeviceFeatureInfoBean.getExtraISP();
        }
        return null;
    }

    public TCDeviceFeatureInfoBean getFeatureInfo() {
        return this.featureInfo;
    }

    public String getGroupId() {
        TCDeviceFeatureInfoBean tCDeviceFeatureInfoBean = this.featureInfo;
        return (tCDeviceFeatureInfoBean == null || tCDeviceFeatureInfoBean.getGroupId() == null) ? "" : this.featureInfo.getGroupId();
    }

    public JSONObject getGroupInfo() {
        TCDeviceFeatureInfoBean tCDeviceFeatureInfoBean = this.featureInfo;
        if (tCDeviceFeatureInfoBean != null) {
            return tCDeviceFeatureInfoBean.getGroupInfo();
        }
        return null;
    }

    public String getGroupName() {
        TCDeviceFeatureInfoBean tCDeviceFeatureInfoBean = this.featureInfo;
        return tCDeviceFeatureInfoBean != null ? tCDeviceFeatureInfoBean.getGroupName() : "";
    }

    public String getLocation() {
        TCDeviceFeatureInfoBean tCDeviceFeatureInfoBean = this.featureInfo;
        return tCDeviceFeatureInfoBean != null ? tCDeviceFeatureInfoBean.getLocation() : "";
    }

    public String getMasterDeviceId() {
        TCDeviceFeatureInfoBean tCDeviceFeatureInfoBean = this.featureInfo;
        return tCDeviceFeatureInfoBean != null ? tCDeviceFeatureInfoBean.getMasterDeviceId() : "";
    }

    public EnumOperationMode getOperationMode() {
        TCDeviceFeatureInfoBean tCDeviceFeatureInfoBean = this.featureInfo;
        if (tCDeviceFeatureInfoBean != null) {
            return tCDeviceFeatureInfoBean.getOperationMode();
        }
        return null;
    }

    public List<TCMeshDeviceBean> getSlaveDeviceList() {
        TCDeviceFeatureInfoBean tCDeviceFeatureInfoBean = this.featureInfo;
        return tCDeviceFeatureInfoBean != null ? tCDeviceFeatureInfoBean.getSlaveDeviceList() : new ArrayList();
    }

    public List<NegotiationComponentBean> getTargetComponentSupportList(EnumComponent enumComponent) {
        TCDeviceFeatureInfoBean tCDeviceFeatureInfoBean = this.featureInfo;
        return tCDeviceFeatureInfoBean == null ? new ArrayList() : tCDeviceFeatureInfoBean.getTargetComponentSupportList(getRole(), enumComponent);
    }

    public List<Integer> getTargetComponentSupportVersion(EnumComponent enumComponent) {
        TCDeviceFeatureInfoBean tCDeviceFeatureInfoBean = this.featureInfo;
        return tCDeviceFeatureInfoBean == null ? new ArrayList() : tCDeviceFeatureInfoBean.getTargetComponentSupportVersion(getRole(), enumComponent);
    }

    public boolean isComponentEmpty() {
        TCDeviceFeatureInfoBean tCDeviceFeatureInfoBean = this.featureInfo;
        return tCDeviceFeatureInfoBean == null || tCDeviceFeatureInfoBean.isComponentListEmpty(getRole());
    }

    public boolean isFeatureInfoEmpty() {
        TCDeviceFeatureInfoBean tCDeviceFeatureInfoBean = this.featureInfo;
        return tCDeviceFeatureInfoBean == null || tCDeviceFeatureInfoBean.isFeatureInfoEmpty();
    }

    public boolean isGatewaySupport() {
        return this.isGatewaySupport;
    }

    public boolean isMaster() {
        TCDeviceFeatureInfoBean tCDeviceFeatureInfoBean = this.featureInfo;
        return tCDeviceFeatureInfoBean != null && EnumDeviceRole.ROLE_MASTER == tCDeviceFeatureInfoBean.getRole();
    }

    public boolean isTargetComponentSupport(EnumComponent enumComponent) {
        TCDeviceFeatureInfoBean tCDeviceFeatureInfoBean = this.featureInfo;
        return tCDeviceFeatureInfoBean != null && tCDeviceFeatureInfoBean.isTargetComponentSupport(getRole(), enumComponent);
    }

    public boolean isTopologyLimit() {
        TCDeviceFeatureInfoBean tCDeviceFeatureInfoBean = this.featureInfo;
        return (tCDeviceFeatureInfoBean == null || tCDeviceFeatureInfoBean.getTopologyLimit() == null || !this.featureInfo.getTopologyLimit().booleanValue()) ? false : true;
    }

    public boolean isZigbeeMaster() {
        TCDeviceFeatureInfoBean tCDeviceFeatureInfoBean = this.featureInfo;
        return tCDeviceFeatureInfoBean != null && tCDeviceFeatureInfoBean.isZigbeeMaster();
    }

    public void mergeFromDevice(TCMeshDeviceBean tCMeshDeviceBean) {
        setDeviceId(tCMeshDeviceBean.getDeviceId());
        setDeviceModel(tCMeshDeviceBean.getDeviceModel());
        setDeviceMac(tCMeshDeviceBean.getDeviceMac());
        if (tCMeshDeviceBean.getAlias() != null) {
            setAlias(tCMeshDeviceBean.getAlias());
        }
        this.isGatewaySupport = tCMeshDeviceBean.isGatewaySupport();
        TCDeviceFeatureInfoBean tCDeviceFeatureInfoBean = this.featureInfo;
        if (tCDeviceFeatureInfoBean == null || (tCDeviceFeatureInfoBean.getGroupId() == null && tCMeshDeviceBean.getFeatureInfo() != null)) {
            this.featureInfo = tCMeshDeviceBean.getFeatureInfo();
        } else {
            setDeviceColor(tCMeshDeviceBean.getDeviceColor());
        }
    }

    public void setDeviceColor(String str) {
        TCDeviceFeatureInfoBean tCDeviceFeatureInfoBean = this.featureInfo;
        if (tCDeviceFeatureInfoBean != null) {
            tCDeviceFeatureInfoBean.setDeviceColor(str);
        }
    }

    public void setFeatureInfo(TCDeviceFeatureInfoBean tCDeviceFeatureInfoBean) {
        this.featureInfo = tCDeviceFeatureInfoBean;
    }

    public void setGatewaySupport(boolean z10) {
        this.isGatewaySupport = z10;
    }

    public void setLocation(String str) {
        TCDeviceFeatureInfoBean tCDeviceFeatureInfoBean = this.featureInfo;
        if (tCDeviceFeatureInfoBean != null) {
            tCDeviceFeatureInfoBean.setLocation(str);
        }
    }
}
