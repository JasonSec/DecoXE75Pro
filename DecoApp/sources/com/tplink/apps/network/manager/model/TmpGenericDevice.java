package com.tplink.apps.network.manager.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xd.a;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u00012\u00020\u0002Bý\u0001\u0012\u0006\u0010\u0019\u001a\u00020\u0003\u0012\u0006\u0010\u001b\u001a\u00020\u0003\u0012\u0006\u0010\u001c\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010&\u001a\u00020\u000f\u0012\b\b\u0002\u0010(\u001a\u00020\u000f\u0012\b\b\u0002\u0010)\u001a\u00020\u000f\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u00010.\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u00010.\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u000103¢\u0006\u0004\b6\u00107B\u0011\b\u0016\u0012\u0006\u00109\u001a\u000208¢\u0006\u0004\b6\u0010:J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\u0003H\u0016J\n\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016J\n\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u0016J\n\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016J\n\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0016J\n\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u000fH\u0016J\b\u0010\u0012\u001a\u00020\u000fH\u0016J\b\u0010\u0013\u001a\u00020\u000fH\u0016J\b\u0010\u0014\u001a\u00020\u000fH\u0016J\b\u0010\u0015\u001a\u00020\u000fH\u0016J\b\u0010\u0016\u001a\u00020\u000fH\u0016J\b\u0010\u0017\u001a\u00020\u000fH\u0016J\b\u0010\u0018\u001a\u00020\u000fH\u0016R\u0014\u0010\u0019\u001a\u00020\u00038\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00038\u0006X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00038\u0006X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001aR\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001aR\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001aR\u0016\u0010 \u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\u0006\n\u0004\b \u0010\u001aR\u0016\u0010!\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001aR\u0016\u0010\"\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001aR\u0016\u0010#\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001aR\u0016\u0010$\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\u0006\n\u0004\b$\u0010\u001aR\u0016\u0010%\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\u0006\n\u0004\b%\u0010\u001aR\u0014\u0010&\u001a\u00020\u000f8\u0006X\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020\u000f8\u0006X\u0004¢\u0006\u0006\n\u0004\b(\u0010'R\u0014\u0010)\u001a\u00020\u000f8\u0006X\u0004¢\u0006\u0006\n\u0004\b)\u0010'R\u0016\u0010*\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\u0006\n\u0004\b*\u0010\u001aR\u0016\u0010+\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\u0006\n\u0004\b+\u0010\u001aR\u0016\u0010,\u001a\u0004\u0018\u00010\u000f8\u0006X\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010/\u001a\u0004\u0018\u00010.8\u0006X\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00101\u001a\u0004\u0018\u00010.8\u0006X\u0004¢\u0006\u0006\n\u0004\b1\u00100R\u0016\u00102\u001a\u0004\u0018\u00010.8\u0006X\u0004¢\u0006\u0006\n\u0004\b2\u00100R\u0016\u00104\u001a\u0004\u0018\u0001038\u0006X\u0004¢\u0006\u0006\n\u0004\b4\u00105¨\u0006;"}, d2 = {"Lcom/tplink/apps/network/manager/model/TmpGenericDevice;", "Lcom/tplink/apps/network/manager/model/e;", "Ljava/io/Serializable;", "", "getDeviceId", "getDeviceIdMd5", "getDeviceType", "getDeviceModel", "getDeviceMac", "getDeviceIp", "getDeviceNickName", "getDeviceHwId", "getDeviceOemId", "getDeviceHardwareVer", "getDeviceSoftwareVer", "", "isMaster", "isGroupConnected", "isInetAvailable", "isAgent", "isThirdParty", "isRebootSupport", "isResetSupport", "isEasyMeshController", "isEasyMeshAgent", "deviceId", "Ljava/lang/String;", "deviceType", "deviceModel", "mac", "ip", "nickName", "hwId", "oemId", "hardwareVer", "softwareVer", "masterDeviceId", "parentDeviceId", "easyMeshSupport", "Z", "gatewayFeature", "gatewaySupport", "defaultSsid", "defaultPassword", "resourceSupport", "Ljava/lang/Boolean;", "", "resourceInterval", "Ljava/lang/Integer;", "runtime", "onlineTime", "", "lastOnlineTimestamp", "Ljava/lang/Long;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;)V", "Lcom/tplink/apps/network/cloud/basic/model/device/TCGenericDevice;", "tcDeviceBean", "(Lcom/tplink/apps/network/cloud/basic/model/device/TCGenericDevice;)V", "manager_release"}, k = 1, mv = {1, 7, 1})
public abstract class TmpGenericDevice implements e, Serializable {
    @Nullable
    @JvmField
    public final String defaultPassword;
    @Nullable
    @JvmField
    public final String defaultSsid;
    @NotNull
    @JvmField
    public final String deviceId;
    @NotNull
    @JvmField
    public final String deviceModel;
    @NotNull
    @JvmField
    public final String deviceType;
    @JvmField
    public final boolean easyMeshSupport;
    @JvmField
    public final boolean gatewayFeature;
    @JvmField
    public final boolean gatewaySupport;
    @Nullable
    @JvmField
    public final String hardwareVer;
    @Nullable
    @JvmField
    public final String hwId;
    @Nullable
    @JvmField

    /* renamed from: ip  reason: collision with root package name */
    public final String f44397ip;
    @Nullable
    @JvmField
    public final Long lastOnlineTimestamp;
    @Nullable
    @JvmField
    public final String mac;
    @Nullable
    @JvmField
    public final String masterDeviceId;
    @Nullable
    @JvmField
    public final String nickName;
    @Nullable
    @JvmField
    public final String oemId;
    @Nullable
    @JvmField
    public final Integer onlineTime;
    @Nullable
    @JvmField
    public final String parentDeviceId;
    @Nullable
    @JvmField
    public final Integer resourceInterval;
    @Nullable
    @JvmField
    public final Boolean resourceSupport;
    @Nullable
    @JvmField
    public final Integer runtime;
    @Nullable
    @JvmField
    public final String softwareVer;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TmpGenericDevice(@org.jetbrains.annotations.NotNull com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice r26) {
        /*
            r25 = this;
            r0 = r25
            java.lang.String r1 = "tcDeviceBean"
            r11 = r26
            kotlin.jvm.internal.f0.p(r11, r1)
            java.lang.String r1 = r26.getDeviceId()
            java.lang.String r3 = r26.getDeviceType()
            r2 = r3
            kotlin.jvm.internal.f0.m(r3)
            java.lang.String r4 = r26.getDeviceModel()
            r3 = r4
            kotlin.jvm.internal.f0.m(r4)
            java.lang.String r4 = r26.getDeviceMac()
            r5 = 0
            java.lang.String r6 = r26.getDeviceNickname()
            java.lang.String r7 = r26.getHwId()
            java.lang.String r8 = r26.getOemId()
            java.lang.String r9 = r26.getDeviceHwVer()
            java.lang.String r10 = r26.getFwVer()
            java.lang.String r11 = r26.getMasterDeviceId()
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 4192272(0x3ff810, float:5.874624E-39)
            r24 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.manager.model.TmpGenericDevice.<init>(com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice):void");
    }

    public TmpGenericDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, boolean z10, boolean z11, boolean z12, @Nullable String str13, @Nullable String str14, @Nullable Boolean bool, @Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @Nullable Long l10) {
        f0.p(str, "deviceId");
        f0.p(str2, "deviceType");
        f0.p(str3, "deviceModel");
        this.deviceId = str;
        this.deviceType = str2;
        this.deviceModel = str3;
        this.mac = str4;
        this.f44397ip = str5;
        this.nickName = str6;
        this.hwId = str7;
        this.oemId = str8;
        this.hardwareVer = str9;
        this.softwareVer = str10;
        this.masterDeviceId = str11;
        this.parentDeviceId = str12;
        this.easyMeshSupport = z10;
        this.gatewayFeature = z11;
        this.gatewaySupport = z12;
        this.defaultSsid = str13;
        this.defaultPassword = str14;
        this.resourceSupport = bool;
        this.resourceInterval = num;
        this.runtime = num2;
        this.onlineTime = num3;
        this.lastOnlineTimestamp = l10;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ TmpGenericDevice(java.lang.String r27, java.lang.String r28, java.lang.String r29, java.lang.String r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, java.lang.String r34, java.lang.String r35, java.lang.String r36, java.lang.String r37, java.lang.String r38, boolean r39, boolean r40, boolean r41, java.lang.String r42, java.lang.String r43, java.lang.Boolean r44, java.lang.Integer r45, java.lang.Integer r46, java.lang.Integer r47, java.lang.Long r48, int r49, kotlin.jvm.internal.u r50) {
        /*
            r26 = this;
            r0 = r49
            r1 = r0 & 8
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r7 = r2
            goto L_0x000b
        L_0x0009:
            r7 = r30
        L_0x000b:
            r1 = r0 & 16
            if (r1 == 0) goto L_0x0011
            r8 = r2
            goto L_0x0013
        L_0x0011:
            r8 = r31
        L_0x0013:
            r1 = r0 & 32
            if (r1 == 0) goto L_0x0019
            r9 = r2
            goto L_0x001b
        L_0x0019:
            r9 = r32
        L_0x001b:
            r1 = r0 & 64
            if (r1 == 0) goto L_0x0021
            r10 = r2
            goto L_0x0023
        L_0x0021:
            r10 = r33
        L_0x0023:
            r1 = r0 & 128(0x80, float:1.794E-43)
            if (r1 == 0) goto L_0x0029
            r11 = r2
            goto L_0x002b
        L_0x0029:
            r11 = r34
        L_0x002b:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L_0x0031
            r12 = r2
            goto L_0x0033
        L_0x0031:
            r12 = r35
        L_0x0033:
            r1 = r0 & 512(0x200, float:7.175E-43)
            if (r1 == 0) goto L_0x0039
            r13 = r2
            goto L_0x003b
        L_0x0039:
            r13 = r36
        L_0x003b:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L_0x0041
            r14 = r2
            goto L_0x0043
        L_0x0041:
            r14 = r37
        L_0x0043:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L_0x0049
            r15 = r2
            goto L_0x004b
        L_0x0049:
            r15 = r38
        L_0x004b:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L_0x0053
            r1 = 0
            r16 = r1
            goto L_0x0055
        L_0x0053:
            r16 = r39
        L_0x0055:
            r1 = r0 & 8192(0x2000, float:1.14794E-41)
            r3 = 1
            if (r1 == 0) goto L_0x005d
            r17 = r3
            goto L_0x005f
        L_0x005d:
            r17 = r40
        L_0x005f:
            r1 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L_0x0066
            r18 = r3
            goto L_0x0068
        L_0x0066:
            r18 = r41
        L_0x0068:
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x0071
            r19 = r2
            goto L_0x0073
        L_0x0071:
            r19 = r42
        L_0x0073:
            r1 = 65536(0x10000, float:9.18355E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x007b
            r20 = r2
            goto L_0x007d
        L_0x007b:
            r20 = r43
        L_0x007d:
            r1 = 131072(0x20000, float:1.83671E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x0085
            r21 = r2
            goto L_0x0087
        L_0x0085:
            r21 = r44
        L_0x0087:
            r1 = 262144(0x40000, float:3.67342E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x008f
            r22 = r2
            goto L_0x0091
        L_0x008f:
            r22 = r45
        L_0x0091:
            r1 = 524288(0x80000, float:7.34684E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x0099
            r23 = r2
            goto L_0x009b
        L_0x0099:
            r23 = r46
        L_0x009b:
            r1 = 1048576(0x100000, float:1.469368E-39)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x00a3
            r24 = r2
            goto L_0x00a5
        L_0x00a3:
            r24 = r47
        L_0x00a5:
            r1 = 2097152(0x200000, float:2.938736E-39)
            r0 = r0 & r1
            if (r0 == 0) goto L_0x00ad
            r25 = r2
            goto L_0x00af
        L_0x00ad:
            r25 = r48
        L_0x00af:
            r3 = r26
            r4 = r27
            r5 = r28
            r6 = r29
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.manager.model.TmpGenericDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.lang.String, java.lang.String, java.lang.Boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, int, kotlin.jvm.internal.u):void");
    }

    @Nullable
    public String getDeviceHardwareVer() {
        return this.hardwareVer;
    }

    @Nullable
    public String getDeviceHwId() {
        return this.hwId;
    }

    @NotNull
    public String getDeviceId() {
        return this.deviceId;
    }

    @NotNull
    public String getDeviceIdMd5() {
        String r10 = a.r(this.deviceId);
        return r10 == null ? "" : r10;
    }

    @Nullable
    public String getDeviceIp() {
        return this.f44397ip;
    }

    @Nullable
    public String getDeviceMac() {
        return this.mac;
    }

    @NotNull
    public String getDeviceModel() {
        return this.deviceModel;
    }

    @Nullable
    public String getDeviceNickName() {
        return this.nickName;
    }

    @Nullable
    public String getDeviceOemId() {
        return this.oemId;
    }

    @Nullable
    public String getDeviceSoftwareVer() {
        return this.softwareVer;
    }

    @NotNull
    public String getDeviceType() {
        return this.deviceType;
    }

    public boolean isAgent() {
        return false;
    }

    public boolean isEasyMeshAgent() {
        return false;
    }

    public boolean isEasyMeshController() {
        return false;
    }

    public boolean isGroupConnected() {
        return true;
    }

    public boolean isInetAvailable() {
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r0 = r2.masterDeviceId;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isMaster() {
        /*
            r2 = this;
            boolean r0 = r2.isAgent()
            if (r0 != 0) goto L_0x0014
            java.lang.String r0 = r2.masterDeviceId
            if (r0 == 0) goto L_0x0012
            java.lang.String r1 = r2.deviceId
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            if (r0 == 0) goto L_0x0014
        L_0x0012:
            r0 = 1
            goto L_0x0015
        L_0x0014:
            r0 = 0
        L_0x0015:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.manager.model.TmpGenericDevice.isMaster():boolean");
    }

    public boolean isRebootSupport() {
        return true;
    }

    public boolean isResetSupport() {
        return true;
    }

    public boolean isThirdParty() {
        return false;
    }
}
