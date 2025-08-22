package com.tplink.apps.data.tss.model;

import gm.l;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b6\n\u0002\u0010\u0000\n\u0002\b\u0005\b\b\u0018\u00002\u00020\u0001B£\u0001\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0011\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0015\u0012\b\b\u0002\u0010\u0016\u001a\u00020\n¢\u0006\u0002\u0010\u0017J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0011HÆ\u0003J\t\u0010=\u001a\u00020\u0011HÆ\u0003J\t\u0010>\u001a\u00020\u0011HÆ\u0003J\u000f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00030\u0015HÆ\u0003J\t\u0010@\u001a\u00020\nHÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\nHÆ\u0003J\t\u0010G\u001a\u00020\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J¹\u0001\u0010I\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u00152\b\b\u0002\u0010\u0016\u001a\u00020\nHÆ\u0001J\u0013\u0010J\u001a\u00020\u00112\b\u0010K\u001a\u0004\u0018\u00010LHÖ\u0003J\u0006\u0010M\u001a\u00020\u0003J\u0006\u0010N\u001a\u00020\u0003J\t\u0010O\u001a\u00020\nHÖ\u0001J\t\u0010P\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u000e\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0019\"\u0004\b\u001b\u0010\u001cR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019R\u001a\u0010\u0013\u001a\u00020\u0011X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010\u0012\u001a\u00020\u0011X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010(\"\u0004\b,\u0010*R\u001a\u0010\u0010\u001a\u00020\u0011X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010(\"\u0004\b.\u0010*R\u001a\u0010\u0016\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010#\"\u0004\b0\u00101R\u001a\u0010\u000f\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0019\"\u0004\b3\u0010\u001cR \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0015X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u0006Q"}, d2 = {"Lcom/tplink/apps/data/tss/model/TssDeviceBean;", "Ljava/io/Serializable;", "brandType", "", "deviceId", "deviceMac", "deviceType", "deviceHwVer", "deviceModel", "deviceImageRes", "", "deviceGroupId", "defaultSsid", "defaultPassword", "countryCode", "shellColor", "localDevice", "", "foundByTssV1", "foundByGatewayDevice", "supportSystemModeList", "", "replacementVersion", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLjava/util/List;I)V", "getBrandType", "()Ljava/lang/String;", "getCountryCode", "setCountryCode", "(Ljava/lang/String;)V", "getDefaultPassword", "getDefaultSsid", "getDeviceGroupId", "getDeviceHwVer", "getDeviceId", "getDeviceImageRes", "()I", "getDeviceMac", "getDeviceModel", "getDeviceType", "getFoundByGatewayDevice", "()Z", "setFoundByGatewayDevice", "(Z)V", "getFoundByTssV1", "setFoundByTssV1", "getLocalDevice", "setLocalDevice", "getReplacementVersion", "setReplacementVersion", "(I)V", "getShellColor", "setShellColor", "getSupportSystemModeList", "()Ljava/util/List;", "setSupportSystemModeList", "(Ljava/util/List;)V", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "", "getDeviceDisplayMacAddress", "getDeviceDisplayName", "hashCode", "toString", "tss_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TssDeviceBean implements Serializable {
    @NotNull
    private final String brandType;
    @NotNull
    private String countryCode;
    @NotNull
    private final String defaultPassword;
    @NotNull
    private final String defaultSsid;
    @NotNull
    private final String deviceGroupId;
    @NotNull
    private final String deviceHwVer;
    @NotNull
    private final String deviceId;
    private final int deviceImageRes;
    @NotNull
    private final String deviceMac;
    @NotNull
    private final String deviceModel;
    @NotNull
    private final String deviceType;
    private boolean foundByGatewayDevice;
    private boolean foundByTssV1;
    private boolean localDevice;
    private int replacementVersion;
    @NotNull
    private String shellColor;
    @NotNull
    private List<String> supportSystemModeList;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TssDeviceBean(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, int i10, @NotNull String str7, @NotNull String str8, @NotNull String str9) {
        this(str, str2, str3, str4, str5, str6, i10, str7, str8, str9, (String) null, (String) null, false, false, false, (List) null, 0, 130048, (u) null);
        f0.p(str, "brandType");
        f0.p(str2, "deviceId");
        f0.p(str3, "deviceMac");
        f0.p(str4, "deviceType");
        f0.p(str5, "deviceHwVer");
        f0.p(str6, "deviceModel");
        f0.p(str7, "deviceGroupId");
        f0.p(str8, "defaultSsid");
        f0.p(str9, "defaultPassword");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TssDeviceBean(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, int i10, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10) {
        this(str, str2, str3, str4, str5, str6, i10, str7, str8, str9, str10, (String) null, false, false, false, (List) null, 0, 129024, (u) null);
        f0.p(str, "brandType");
        f0.p(str2, "deviceId");
        f0.p(str3, "deviceMac");
        f0.p(str4, "deviceType");
        f0.p(str5, "deviceHwVer");
        f0.p(str6, "deviceModel");
        f0.p(str7, "deviceGroupId");
        f0.p(str8, "defaultSsid");
        f0.p(str9, "defaultPassword");
        f0.p(str10, "countryCode");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TssDeviceBean(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, int i10, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull String str11) {
        this(str, str2, str3, str4, str5, str6, i10, str7, str8, str9, str10, str11, false, false, false, (List) null, 0, 126976, (u) null);
        f0.p(str, "brandType");
        f0.p(str2, "deviceId");
        f0.p(str3, "deviceMac");
        f0.p(str4, "deviceType");
        f0.p(str5, "deviceHwVer");
        f0.p(str6, "deviceModel");
        f0.p(str7, "deviceGroupId");
        f0.p(str8, "defaultSsid");
        f0.p(str9, "defaultPassword");
        f0.p(str10, "countryCode");
        f0.p(str11, "shellColor");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TssDeviceBean(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, int i10, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull String str11, boolean z10) {
        this(str, str2, str3, str4, str5, str6, i10, str7, str8, str9, str10, str11, z10, false, false, (List) null, 0, 122880, (u) null);
        f0.p(str, "brandType");
        f0.p(str2, "deviceId");
        f0.p(str3, "deviceMac");
        f0.p(str4, "deviceType");
        f0.p(str5, "deviceHwVer");
        f0.p(str6, "deviceModel");
        f0.p(str7, "deviceGroupId");
        f0.p(str8, "defaultSsid");
        f0.p(str9, "defaultPassword");
        f0.p(str10, "countryCode");
        f0.p(str11, "shellColor");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TssDeviceBean(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, int i10, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull String str11, boolean z10, boolean z11) {
        this(str, str2, str3, str4, str5, str6, i10, str7, str8, str9, str10, str11, z10, z11, false, (List) null, 0, 114688, (u) null);
        f0.p(str, "brandType");
        f0.p(str2, "deviceId");
        f0.p(str3, "deviceMac");
        f0.p(str4, "deviceType");
        f0.p(str5, "deviceHwVer");
        f0.p(str6, "deviceModel");
        f0.p(str7, "deviceGroupId");
        f0.p(str8, "defaultSsid");
        f0.p(str9, "defaultPassword");
        f0.p(str10, "countryCode");
        f0.p(str11, "shellColor");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TssDeviceBean(@org.jetbrains.annotations.NotNull java.lang.String r23, @org.jetbrains.annotations.NotNull java.lang.String r24, @org.jetbrains.annotations.NotNull java.lang.String r25, @org.jetbrains.annotations.NotNull java.lang.String r26, @org.jetbrains.annotations.NotNull java.lang.String r27, @org.jetbrains.annotations.NotNull java.lang.String r28, int r29, @org.jetbrains.annotations.NotNull java.lang.String r30, @org.jetbrains.annotations.NotNull java.lang.String r31, @org.jetbrains.annotations.NotNull java.lang.String r32, @org.jetbrains.annotations.NotNull java.lang.String r33, @org.jetbrains.annotations.NotNull java.lang.String r34, boolean r35, boolean r36, boolean r37) {
        /*
            r22 = this;
            r0 = r22
            r1 = r23
            r2 = r24
            r3 = r25
            r4 = r26
            r5 = r27
            r6 = r28
            r7 = r29
            r8 = r30
            r9 = r31
            r10 = r32
            r11 = r33
            r12 = r34
            r13 = r35
            r14 = r36
            r15 = r37
            r20 = r0
            java.lang.String r0 = "brandType"
            r21 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceId"
            r1 = r24
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceMac"
            r1 = r25
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceType"
            r1 = r26
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceHwVer"
            r1 = r27
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r28
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceGroupId"
            r1 = r30
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "defaultSsid"
            r1 = r31
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "defaultPassword"
            r1 = r32
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "countryCode"
            r1 = r33
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "shellColor"
            r1 = r34
            kotlin.jvm.internal.f0.p(r1, r0)
            r16 = 0
            r17 = 0
            r18 = 98304(0x18000, float:1.37753E-40)
            r19 = 0
            r0 = r20
            r1 = r21
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.tss.model.TssDeviceBean.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TssDeviceBean(@org.jetbrains.annotations.NotNull java.lang.String r23, @org.jetbrains.annotations.NotNull java.lang.String r24, @org.jetbrains.annotations.NotNull java.lang.String r25, @org.jetbrains.annotations.NotNull java.lang.String r26, @org.jetbrains.annotations.NotNull java.lang.String r27, @org.jetbrains.annotations.NotNull java.lang.String r28, int r29, @org.jetbrains.annotations.NotNull java.lang.String r30, @org.jetbrains.annotations.NotNull java.lang.String r31, @org.jetbrains.annotations.NotNull java.lang.String r32, @org.jetbrains.annotations.NotNull java.lang.String r33, @org.jetbrains.annotations.NotNull java.lang.String r34, boolean r35, boolean r36, boolean r37, @org.jetbrains.annotations.NotNull java.util.List<java.lang.String> r38) {
        /*
            r22 = this;
            r0 = r22
            r1 = r23
            r2 = r24
            r3 = r25
            r4 = r26
            r5 = r27
            r6 = r28
            r7 = r29
            r8 = r30
            r9 = r31
            r10 = r32
            r11 = r33
            r12 = r34
            r13 = r35
            r14 = r36
            r15 = r37
            r16 = r38
            r20 = r0
            java.lang.String r0 = "brandType"
            r21 = r1
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceId"
            r1 = r24
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceMac"
            r1 = r25
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceType"
            r1 = r26
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceHwVer"
            r1 = r27
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceModel"
            r1 = r28
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "deviceGroupId"
            r1 = r30
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "defaultSsid"
            r1 = r31
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "defaultPassword"
            r1 = r32
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "countryCode"
            r1 = r33
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "shellColor"
            r1 = r34
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "supportSystemModeList"
            r1 = r38
            kotlin.jvm.internal.f0.p(r1, r0)
            r17 = 0
            r18 = 65536(0x10000, float:9.18355E-41)
            r19 = 0
            r0 = r20
            r1 = r21
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.tss.model.TssDeviceBean.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.util.List):void");
    }

    @JvmOverloads
    public TssDeviceBean(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, int i10, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull String str11, boolean z10, boolean z11, boolean z12, @NotNull List<String> list, int i11) {
        String str12 = str2;
        String str13 = str3;
        String str14 = str4;
        String str15 = str5;
        String str16 = str6;
        String str17 = str7;
        String str18 = str8;
        String str19 = str9;
        String str20 = str10;
        String str21 = str11;
        List<String> list2 = list;
        f0.p(str, "brandType");
        f0.p(str12, "deviceId");
        f0.p(str13, "deviceMac");
        f0.p(str14, "deviceType");
        f0.p(str15, "deviceHwVer");
        f0.p(str16, "deviceModel");
        f0.p(str17, "deviceGroupId");
        f0.p(str18, "defaultSsid");
        f0.p(str19, "defaultPassword");
        f0.p(str20, "countryCode");
        f0.p(str21, "shellColor");
        f0.p(list2, "supportSystemModeList");
        this.brandType = str;
        this.deviceId = str12;
        this.deviceMac = str13;
        this.deviceType = str14;
        this.deviceHwVer = str15;
        this.deviceModel = str16;
        this.deviceImageRes = i10;
        this.deviceGroupId = str17;
        this.defaultSsid = str18;
        this.defaultPassword = str19;
        this.countryCode = str20;
        this.shellColor = str21;
        this.localDevice = z10;
        this.foundByTssV1 = z11;
        this.foundByGatewayDevice = z12;
        this.supportSystemModeList = list2;
        this.replacementVersion = i11;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ TssDeviceBean(java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, int r28, java.lang.String r29, java.lang.String r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, boolean r34, boolean r35, boolean r36, java.util.List r37, int r38, int r39, kotlin.jvm.internal.u r40) {
        /*
            r21 = this;
            r0 = r39
            r1 = r0 & 1024(0x400, float:1.435E-42)
            java.lang.String r2 = ""
            if (r1 == 0) goto L_0x000a
            r14 = r2
            goto L_0x000c
        L_0x000a:
            r14 = r32
        L_0x000c:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L_0x0012
            r15 = r2
            goto L_0x0014
        L_0x0012:
            r15 = r33
        L_0x0014:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            r2 = 0
            if (r1 == 0) goto L_0x001c
            r16 = r2
            goto L_0x001e
        L_0x001c:
            r16 = r34
        L_0x001e:
            r1 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r1 == 0) goto L_0x0025
            r17 = r2
            goto L_0x0027
        L_0x0025:
            r17 = r35
        L_0x0027:
            r1 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L_0x002e
            r18 = r2
            goto L_0x0030
        L_0x002e:
            r18 = r36
        L_0x0030:
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x003e
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r19 = r1
            goto L_0x0040
        L_0x003e:
            r19 = r37
        L_0x0040:
            r1 = 65536(0x10000, float:9.18355E-41)
            r0 = r0 & r1
            if (r0 == 0) goto L_0x0048
            r20 = r2
            goto L_0x004a
        L_0x0048:
            r20 = r38
        L_0x004a:
            r3 = r21
            r4 = r22
            r5 = r23
            r6 = r24
            r7 = r25
            r8 = r26
            r9 = r27
            r10 = r28
            r11 = r29
            r12 = r30
            r13 = r31
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.tss.model.TssDeviceBean.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, java.util.List, int, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ TssDeviceBean copy$default(TssDeviceBean tssDeviceBean, String str, String str2, String str3, String str4, String str5, String str6, int i10, String str7, String str8, String str9, String str10, String str11, boolean z10, boolean z11, boolean z12, List list, int i11, int i12, Object obj) {
        TssDeviceBean tssDeviceBean2 = tssDeviceBean;
        int i13 = i12;
        return tssDeviceBean.copy((i13 & 1) != 0 ? tssDeviceBean2.brandType : str, (i13 & 2) != 0 ? tssDeviceBean2.deviceId : str2, (i13 & 4) != 0 ? tssDeviceBean2.deviceMac : str3, (i13 & 8) != 0 ? tssDeviceBean2.deviceType : str4, (i13 & 16) != 0 ? tssDeviceBean2.deviceHwVer : str5, (i13 & 32) != 0 ? tssDeviceBean2.deviceModel : str6, (i13 & 64) != 0 ? tssDeviceBean2.deviceImageRes : i10, (i13 & 128) != 0 ? tssDeviceBean2.deviceGroupId : str7, (i13 & 256) != 0 ? tssDeviceBean2.defaultSsid : str8, (i13 & 512) != 0 ? tssDeviceBean2.defaultPassword : str9, (i13 & 1024) != 0 ? tssDeviceBean2.countryCode : str10, (i13 & 2048) != 0 ? tssDeviceBean2.shellColor : str11, (i13 & 4096) != 0 ? tssDeviceBean2.localDevice : z10, (i13 & 8192) != 0 ? tssDeviceBean2.foundByTssV1 : z11, (i13 & 16384) != 0 ? tssDeviceBean2.foundByGatewayDevice : z12, (i13 & 32768) != 0 ? tssDeviceBean2.supportSystemModeList : list, (i13 & 65536) != 0 ? tssDeviceBean2.replacementVersion : i11);
    }

    @NotNull
    public final String component1() {
        return this.brandType;
    }

    @NotNull
    public final String component10() {
        return this.defaultPassword;
    }

    @NotNull
    public final String component11() {
        return this.countryCode;
    }

    @NotNull
    public final String component12() {
        return this.shellColor;
    }

    public final boolean component13() {
        return this.localDevice;
    }

    public final boolean component14() {
        return this.foundByTssV1;
    }

    public final boolean component15() {
        return this.foundByGatewayDevice;
    }

    @NotNull
    public final List<String> component16() {
        return this.supportSystemModeList;
    }

    public final int component17() {
        return this.replacementVersion;
    }

    @NotNull
    public final String component2() {
        return this.deviceId;
    }

    @NotNull
    public final String component3() {
        return this.deviceMac;
    }

    @NotNull
    public final String component4() {
        return this.deviceType;
    }

    @NotNull
    public final String component5() {
        return this.deviceHwVer;
    }

    @NotNull
    public final String component6() {
        return this.deviceModel;
    }

    public final int component7() {
        return this.deviceImageRes;
    }

    @NotNull
    public final String component8() {
        return this.deviceGroupId;
    }

    @NotNull
    public final String component9() {
        return this.defaultSsid;
    }

    @NotNull
    public final TssDeviceBean copy(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, int i10, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull String str11, boolean z10, boolean z11, boolean z12, @NotNull List<String> list, int i11) {
        String str12 = str;
        f0.p(str12, "brandType");
        f0.p(str2, "deviceId");
        f0.p(str3, "deviceMac");
        f0.p(str4, "deviceType");
        f0.p(str5, "deviceHwVer");
        f0.p(str6, "deviceModel");
        f0.p(str7, "deviceGroupId");
        f0.p(str8, "defaultSsid");
        f0.p(str9, "defaultPassword");
        f0.p(str10, "countryCode");
        f0.p(str11, "shellColor");
        f0.p(list, "supportSystemModeList");
        return new TssDeviceBean(str12, str2, str3, str4, str5, str6, i10, str7, str8, str9, str10, str11, z10, z11, z12, list, i11);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TssDeviceBean)) {
            return false;
        }
        TssDeviceBean tssDeviceBean = (TssDeviceBean) obj;
        return f0.g(this.brandType, tssDeviceBean.brandType) && f0.g(this.deviceId, tssDeviceBean.deviceId) && f0.g(this.deviceMac, tssDeviceBean.deviceMac) && f0.g(this.deviceType, tssDeviceBean.deviceType) && f0.g(this.deviceHwVer, tssDeviceBean.deviceHwVer) && f0.g(this.deviceModel, tssDeviceBean.deviceModel) && this.deviceImageRes == tssDeviceBean.deviceImageRes && f0.g(this.deviceGroupId, tssDeviceBean.deviceGroupId) && f0.g(this.defaultSsid, tssDeviceBean.defaultSsid) && f0.g(this.defaultPassword, tssDeviceBean.defaultPassword) && f0.g(this.countryCode, tssDeviceBean.countryCode) && f0.g(this.shellColor, tssDeviceBean.shellColor) && this.localDevice == tssDeviceBean.localDevice && this.foundByTssV1 == tssDeviceBean.foundByTssV1 && this.foundByGatewayDevice == tssDeviceBean.foundByGatewayDevice && f0.g(this.supportSystemModeList, tssDeviceBean.supportSystemModeList) && this.replacementVersion == tssDeviceBean.replacementVersion;
    }

    @NotNull
    public final String getBrandType() {
        return this.brandType;
    }

    @NotNull
    public final String getCountryCode() {
        return this.countryCode;
    }

    @NotNull
    public final String getDefaultPassword() {
        return this.defaultPassword;
    }

    @NotNull
    public final String getDefaultSsid() {
        return this.defaultSsid;
    }

    @NotNull
    public final String getDeviceDisplayMacAddress() {
        return this.deviceMac.length() == 0 ? "" : this.deviceMac.length() == 12 ? CollectionsKt___CollectionsKt.h3(StringsKt___StringsKt.t6(this.deviceMac, 2), "-", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (l) null, 62, (Object) null) : this.deviceMac;
    }

    @NotNull
    public final String getDeviceDisplayName() {
        if ((this.brandType.length() == 0) || f0.g(TssDeviceType.RANGE_EXTENDER.getDeviceType(), this.deviceType)) {
            return this.deviceModel;
        }
        return this.brandType + ' ' + this.deviceModel;
    }

    @NotNull
    public final String getDeviceGroupId() {
        return this.deviceGroupId;
    }

    @NotNull
    public final String getDeviceHwVer() {
        return this.deviceHwVer;
    }

    @NotNull
    public final String getDeviceId() {
        return this.deviceId;
    }

    public final int getDeviceImageRes() {
        return this.deviceImageRes;
    }

    @NotNull
    public final String getDeviceMac() {
        return this.deviceMac;
    }

    @NotNull
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    @NotNull
    public final String getDeviceType() {
        return this.deviceType;
    }

    public final boolean getFoundByGatewayDevice() {
        return this.foundByGatewayDevice;
    }

    public final boolean getFoundByTssV1() {
        return this.foundByTssV1;
    }

    public final boolean getLocalDevice() {
        return this.localDevice;
    }

    public final int getReplacementVersion() {
        return this.replacementVersion;
    }

    @NotNull
    public final String getShellColor() {
        return this.shellColor;
    }

    @NotNull
    public final List<String> getSupportSystemModeList() {
        return this.supportSystemModeList;
    }

    public int hashCode() {
        int hashCode = ((((((((((((((((((((((this.brandType.hashCode() * 31) + this.deviceId.hashCode()) * 31) + this.deviceMac.hashCode()) * 31) + this.deviceType.hashCode()) * 31) + this.deviceHwVer.hashCode()) * 31) + this.deviceModel.hashCode()) * 31) + Integer.hashCode(this.deviceImageRes)) * 31) + this.deviceGroupId.hashCode()) * 31) + this.defaultSsid.hashCode()) * 31) + this.defaultPassword.hashCode()) * 31) + this.countryCode.hashCode()) * 31) + this.shellColor.hashCode()) * 31;
        boolean z10 = this.localDevice;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int i10 = (hashCode + (z10 ? 1 : 0)) * 31;
        boolean z12 = this.foundByTssV1;
        if (z12) {
            z12 = true;
        }
        int i11 = (i10 + (z12 ? 1 : 0)) * 31;
        boolean z13 = this.foundByGatewayDevice;
        if (!z13) {
            z11 = z13;
        }
        return ((((i11 + (z11 ? 1 : 0)) * 31) + this.supportSystemModeList.hashCode()) * 31) + Integer.hashCode(this.replacementVersion);
    }

    public final void setCountryCode(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.countryCode = str;
    }

    public final void setFoundByGatewayDevice(boolean z10) {
        this.foundByGatewayDevice = z10;
    }

    public final void setFoundByTssV1(boolean z10) {
        this.foundByTssV1 = z10;
    }

    public final void setLocalDevice(boolean z10) {
        this.localDevice = z10;
    }

    public final void setReplacementVersion(int i10) {
        this.replacementVersion = i10;
    }

    public final void setShellColor(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.shellColor = str;
    }

    public final void setSupportSystemModeList(@NotNull List<String> list) {
        f0.p(list, "<set-?>");
        this.supportSystemModeList = list;
    }

    @NotNull
    public String toString() {
        return "TssDeviceBean(brandType=" + this.brandType + ", deviceId=" + this.deviceId + ", deviceMac=" + this.deviceMac + ", deviceType=" + this.deviceType + ", deviceHwVer=" + this.deviceHwVer + ", deviceModel=" + this.deviceModel + ", deviceImageRes=" + this.deviceImageRes + ", deviceGroupId=" + this.deviceGroupId + ", defaultSsid=" + this.defaultSsid + ", defaultPassword=" + this.defaultPassword + ", countryCode=" + this.countryCode + ", shellColor=" + this.shellColor + ", localDevice=" + this.localDevice + ", foundByTssV1=" + this.foundByTssV1 + ", foundByGatewayDevice=" + this.foundByGatewayDevice + ", supportSystemModeList=" + this.supportSystemModeList + ", replacementVersion=" + this.replacementVersion + ')';
    }
}
