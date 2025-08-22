package com.tplink.apps.network.kasa.base.devices;

import kotlin.Metadata;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B=\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u0001\u0007\u0013\u0014\u0015\u0016\u0017\u0018\u0019¨\u0006\u001a"}, d2 = {"Lcom/tplink/apps/network/kasa/base/devices/Device;", "", "name", "", "model", "deviceType", "implementation", "id", "useTerminalID", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getDeviceType", "()Ljava/lang/String;", "getId", "getImplementation", "getModel", "getName", "getUseTerminalID", "()Z", "Lcom/tplink/apps/network/kasa/base/devices/BleDimmableSmartSwitch;", "Lcom/tplink/apps/network/kasa/base/devices/BleSmartPlug;", "Lcom/tplink/apps/network/kasa/base/devices/WifiClassASmartPlug;", "Lcom/tplink/apps/network/kasa/base/devices/WifiDimmableSmartSwitch;", "Lcom/tplink/apps/network/kasa/base/devices/WifiSmartBulb;", "Lcom/tplink/apps/network/kasa/base/devices/WifiSmartLightStrip;", "Lcom/tplink/apps/network/kasa/base/devices/WifiSmartPlug;", "kasa_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class Device {
    @NotNull
    private final String deviceType;
    @Nullable

    /* renamed from: id  reason: collision with root package name */
    private final String f44169id;
    @NotNull
    private final String implementation;
    @NotNull
    private final String model;
    @NotNull
    private final String name;
    private final boolean useTerminalID;

    private Device(String str, String str2, String str3, String str4, String str5, boolean z10) {
        this.name = str;
        this.model = str2;
        this.deviceType = str3;
        this.implementation = str4;
        this.f44169id = str5;
        this.useTerminalID = z10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Device(String str, String str2, String str3, String str4, String str5, boolean z10, int i10, u uVar) {
        this(str, str2, str3, str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? false : z10, (u) null);
    }

    public /* synthetic */ Device(String str, String str2, String str3, String str4, String str5, boolean z10, u uVar) {
        this(str, str2, str3, str4, str5, z10);
    }

    @NotNull
    public final String getDeviceType() {
        return this.deviceType;
    }

    @Nullable
    public final String getId() {
        return this.f44169id;
    }

    @NotNull
    public final String getImplementation() {
        return this.implementation;
    }

    @NotNull
    public final String getModel() {
        return this.model;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final boolean getUseTerminalID() {
        return this.useTerminalID;
    }
}
