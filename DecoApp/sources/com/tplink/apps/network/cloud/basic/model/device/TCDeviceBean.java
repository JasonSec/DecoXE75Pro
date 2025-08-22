package com.tplink.apps.network.cloud.basic.model.device;

import com.tplink.cloud.bean.device.result.DeviceInfoResult;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xd.a;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010L\u001a\u00020\u0006H\u0016J\n\u0010M\u001a\u0004\u0018\u00010\u0006H\u0016J\u0014\u0010N\u001a\u0004\u0018\u00010\u00062\b\u0010O\u001a\u0004\u0018\u00010\u0006H\u0004J\u0006\u0010P\u001a\u00020\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR\u001a\u0010\u0011\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\nR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\b\"\u0004\b\u0019\u0010\nR\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\b\"\u0004\b\u001c\u0010\nR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\b\"\u0004\b\u001f\u0010\nR\u001c\u0010 \u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\b\"\u0004\b\"\u0010\nR\u001c\u0010#\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\b\"\u0004\b%\u0010\nR\u001c\u0010&\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\b\"\u0004\b(\u0010\nR\u0011\u0010)\u001a\u00020*¢\u0006\b\n\u0000\u001a\u0004\b)\u0010+R\u0011\u0010,\u001a\u00020*¢\u0006\b\n\u0000\u001a\u0004\b,\u0010+R\u001a\u0010-\u001a\u00020*X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010+\"\u0004\b.\u0010/R\u001a\u00100\u001a\u000201X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001c\u00106\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\b\"\u0004\b8\u0010\nR\u001c\u00109\u001a\u0004\u0018\u00010:X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001a\u0010?\u001a\u000201X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u00103\"\u0004\bA\u00105R\u001a\u0010B\u001a\u000201X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u00103\"\u0004\bD\u00105R \u0010E\u001a\b\u0012\u0004\u0012\u00020G0FX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010K¨\u0006Q"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/model/device/TCDeviceBean;", "Ljava/io/Serializable;", "deviceInfo", "Lcom/tplink/cloud/bean/device/result/DeviceInfoResult;", "(Lcom/tplink/cloud/bean/device/result/DeviceInfoResult;)V", "alias", "", "getAlias", "()Ljava/lang/String;", "setAlias", "(Ljava/lang/String;)V", "appServerUrl", "getAppServerUrl", "setAppServerUrl", "deviceHwVer", "getDeviceHwVer", "setDeviceHwVer", "deviceId", "getDeviceId", "setDeviceId", "deviceMac", "getDeviceMac", "setDeviceMac", "deviceModel", "getDeviceModel", "setDeviceModel", "deviceName", "getDeviceName", "setDeviceName", "deviceType", "getDeviceType", "setDeviceType", "fwId", "getFwId", "setFwId", "fwVer", "getFwVer", "setFwVer", "hwId", "getHwId", "setHwId", "isOnline", "", "()Z", "isOwner", "isSameRegion", "setSameRegion", "(Z)V", "margin", "", "getMargin", "()I", "setMargin", "(I)V", "oemId", "getOemId", "setOemId", "ownerInfo", "Lcom/tplink/apps/network/cloud/basic/model/device/TCDeviceOwnerInfoBean;", "getOwnerInfo", "()Lcom/tplink/apps/network/cloud/basic/model/device/TCDeviceOwnerInfoBean;", "setOwnerInfo", "(Lcom/tplink/apps/network/cloud/basic/model/device/TCDeviceOwnerInfoBean;)V", "role", "getRole", "setRole", "status", "getStatus", "setStatus", "userInfo", "", "Lcom/tplink/apps/network/cloud/basic/model/device/TCDeviceUserInfoBean;", "getUserInfo", "()Ljava/util/List;", "setUserInfo", "(Ljava/util/List;)V", "getDeviceIdMd5", "getDeviceNickname", "swapMacAddress", "mac", "toDeviceInfo", "cloud_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class TCDeviceBean implements Serializable {
    @Nullable
    private String alias;
    @Nullable
    private String appServerUrl;
    @Nullable
    private String deviceHwVer;
    @NotNull
    private String deviceId;
    @Nullable
    private String deviceMac;
    @Nullable
    private String deviceModel;
    @Nullable
    private String deviceName;
    @Nullable
    private String deviceType;
    @Nullable
    private String fwId;
    @Nullable
    private String fwVer;
    @Nullable
    private String hwId;
    private final boolean isOnline;
    private final boolean isOwner;
    private boolean isSameRegion;
    private int margin;
    @Nullable
    private String oemId;
    @Nullable
    private TCDeviceOwnerInfoBean ownerInfo;
    private int role;
    private int status;
    @NotNull
    private List<TCDeviceUserInfoBean> userInfo = new ArrayList();

    public TCDeviceBean(@NotNull DeviceInfoResult deviceInfoResult) {
        f0.p(deviceInfoResult, "deviceInfo");
        String deviceId2 = deviceInfoResult.getDeviceId();
        f0.o(deviceId2, "deviceInfo.deviceId");
        this.deviceId = deviceId2;
        this.status = deviceInfoResult.getStatus();
        this.deviceName = deviceInfoResult.getDeviceName();
        this.deviceType = deviceInfoResult.getDeviceType();
        this.alias = deviceInfoResult.getAlias();
        this.deviceMac = swapMacAddress(deviceInfoResult.getDeviceMac());
        this.hwId = deviceInfoResult.getHwId();
        this.deviceModel = deviceInfoResult.getDeviceModel();
        this.deviceHwVer = deviceInfoResult.getDeviceHwVer();
        this.fwId = deviceInfoResult.getFwId();
        this.oemId = deviceInfoResult.getOemId();
        this.fwVer = deviceInfoResult.getFwVer();
        this.appServerUrl = deviceInfoResult.getAppServerUrl();
        this.isSameRegion = deviceInfoResult.isSameRegion();
        this.role = deviceInfoResult.getRole();
        this.userInfo = new ArrayList();
        boolean z10 = false;
        this.isOnline = deviceInfoResult.getStatus() == 1;
        this.isOwner = deviceInfoResult.getRole() == 0 ? true : z10;
    }

    @Nullable
    public final String getAlias() {
        return this.alias;
    }

    @Nullable
    public final String getAppServerUrl() {
        return this.appServerUrl;
    }

    @Nullable
    public final String getDeviceHwVer() {
        return this.deviceHwVer;
    }

    @NotNull
    public final String getDeviceId() {
        return this.deviceId;
    }

    @NotNull
    public String getDeviceIdMd5() {
        String r10 = a.r(this.deviceId);
        f0.o(r10, "getMD5String(deviceId)");
        return r10;
    }

    @Nullable
    public final String getDeviceMac() {
        return this.deviceMac;
    }

    @Nullable
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    @Nullable
    public final String getDeviceName() {
        return this.deviceName;
    }

    @Nullable
    public String getDeviceNickname() {
        return this.alias;
    }

    @Nullable
    public final String getDeviceType() {
        return this.deviceType;
    }

    @Nullable
    public final String getFwId() {
        return this.fwId;
    }

    @Nullable
    public final String getFwVer() {
        return this.fwVer;
    }

    @Nullable
    public final String getHwId() {
        return this.hwId;
    }

    public final int getMargin() {
        return this.margin;
    }

    @Nullable
    public final String getOemId() {
        return this.oemId;
    }

    @Nullable
    public final TCDeviceOwnerInfoBean getOwnerInfo() {
        return this.ownerInfo;
    }

    public final int getRole() {
        return this.role;
    }

    public final int getStatus() {
        return this.status;
    }

    @NotNull
    public final List<TCDeviceUserInfoBean> getUserInfo() {
        return this.userInfo;
    }

    public final boolean isOnline() {
        return this.isOnline;
    }

    public final boolean isOwner() {
        return this.isOwner;
    }

    public final boolean isSameRegion() {
        return this.isSameRegion;
    }

    public final void setAlias(@Nullable String str) {
        this.alias = str;
    }

    public final void setAppServerUrl(@Nullable String str) {
        this.appServerUrl = str;
    }

    public final void setDeviceHwVer(@Nullable String str) {
        this.deviceHwVer = str;
    }

    public final void setDeviceId(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.deviceId = str;
    }

    public final void setDeviceMac(@Nullable String str) {
        this.deviceMac = str;
    }

    public final void setDeviceModel(@Nullable String str) {
        this.deviceModel = str;
    }

    public final void setDeviceName(@Nullable String str) {
        this.deviceName = str;
    }

    public final void setDeviceType(@Nullable String str) {
        this.deviceType = str;
    }

    public final void setFwId(@Nullable String str) {
        this.fwId = str;
    }

    public final void setFwVer(@Nullable String str) {
        this.fwVer = str;
    }

    public final void setHwId(@Nullable String str) {
        this.hwId = str;
    }

    public final void setMargin(int i10) {
        this.margin = i10;
    }

    public final void setOemId(@Nullable String str) {
        this.oemId = str;
    }

    public final void setOwnerInfo(@Nullable TCDeviceOwnerInfoBean tCDeviceOwnerInfoBean) {
        this.ownerInfo = tCDeviceOwnerInfoBean;
    }

    public final void setRole(int i10) {
        this.role = i10;
    }

    public final void setSameRegion(boolean z10) {
        this.isSameRegion = z10;
    }

    public final void setStatus(int i10) {
        this.status = i10;
    }

    public final void setUserInfo(@NotNull List<TCDeviceUserInfoBean> list) {
        f0.p(list, "<set-?>");
        this.userInfo = list;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final String swapMacAddress(@Nullable String str) {
        if ((str == null || str.length() == 0) || str.length() != 12) {
            return str;
        }
        Locale locale = Locale.getDefault();
        f0.o(locale, "getDefault()");
        String upperCase = str.toUpperCase(locale);
        f0.o(upperCase, "this as java.lang.String).toUpperCase(locale)");
        s0 s0Var = s0.f92571a;
        String substring = upperCase.substring(0, 2);
        f0.o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        String substring2 = upperCase.substring(2, 4);
        f0.o(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
        String substring3 = upperCase.substring(4, 6);
        f0.o(substring3, "this as java.lang.String…ing(startIndex, endIndex)");
        String substring4 = upperCase.substring(6, 8);
        f0.o(substring4, "this as java.lang.String…ing(startIndex, endIndex)");
        String substring5 = upperCase.substring(8, 10);
        f0.o(substring5, "this as java.lang.String…ing(startIndex, endIndex)");
        String substring6 = upperCase.substring(10, 12);
        f0.o(substring6, "this as java.lang.String…ing(startIndex, endIndex)");
        String format = String.format("%s-%s-%s-%s-%s-%s", Arrays.copyOf(new Object[]{substring, substring2, substring3, substring4, substring5, substring6}, 6));
        f0.o(format, "format(format, *args)");
        return format;
    }

    @NotNull
    public final DeviceInfoResult toDeviceInfo() {
        DeviceInfoResult deviceInfoResult = new DeviceInfoResult();
        deviceInfoResult.setDeviceId(this.deviceId);
        deviceInfoResult.setStatus(this.status);
        deviceInfoResult.setDeviceName(this.deviceName);
        deviceInfoResult.setDeviceType(this.deviceType);
        deviceInfoResult.setAlias(this.alias);
        String str = this.deviceMac;
        deviceInfoResult.setDeviceMac(str != null ? u.k2(str, "-", "", false, 4, (Object) null) : null);
        deviceInfoResult.setHwId(this.hwId);
        deviceInfoResult.setDeviceModel(this.deviceModel);
        deviceInfoResult.setDeviceHwVer(this.deviceHwVer);
        deviceInfoResult.setFwId(this.fwId);
        deviceInfoResult.setOemId(this.oemId);
        deviceInfoResult.setFwVer(this.fwVer);
        deviceInfoResult.setAppServerUrl(this.appServerUrl);
        deviceInfoResult.setSameRegion(this.isSameRegion);
        deviceInfoResult.setRole(this.role);
        return deviceInfoResult;
    }
}
