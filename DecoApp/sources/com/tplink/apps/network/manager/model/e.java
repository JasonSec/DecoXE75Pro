package com.tplink.apps.network.manager.model;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0004\u001a\u00020\u0002H&J\b\u0010\u0005\u001a\u00020\u0002H&J\b\u0010\u0006\u001a\u00020\u0002H&J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0002H&J\n\u0010\b\u001a\u0004\u0018\u00010\u0002H&J\n\u0010\t\u001a\u0004\u0018\u00010\u0002H&J\n\u0010\n\u001a\u0004\u0018\u00010\u0002H&J\n\u0010\u000b\u001a\u0004\u0018\u00010\u0002H&J\n\u0010\f\u001a\u0004\u0018\u00010\u0002H&J\n\u0010\r\u001a\u0004\u0018\u00010\u0002H&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/tplink/apps/network/manager/model/e;", "", "", "getDeviceId", "getDeviceIdMd5", "getDeviceType", "getDeviceModel", "getDeviceMac", "getDeviceIp", "getDeviceNickName", "getDeviceHwId", "getDeviceOemId", "getDeviceHardwareVer", "getDeviceSoftwareVer", "manager_release"}, k = 1, mv = {1, 7, 1})
public interface e {
    @Nullable
    String getDeviceHardwareVer();

    @Nullable
    String getDeviceHwId();

    @NotNull
    String getDeviceId();

    @NotNull
    String getDeviceIdMd5();

    @Nullable
    String getDeviceIp();

    @Nullable
    String getDeviceMac();

    @NotNull
    String getDeviceModel();

    @Nullable
    String getDeviceNickName();

    @Nullable
    String getDeviceOemId();

    @Nullable
    String getDeviceSoftwareVer();

    @NotNull
    String getDeviceType();
}
