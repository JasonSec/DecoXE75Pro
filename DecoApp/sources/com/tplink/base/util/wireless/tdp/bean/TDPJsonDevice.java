package com.tplink.base.util.wireless.tdp.bean;

import com.google.gson.annotations.SerializedName;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0016\u0018\u00002\u00020\u0001B\u0001\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0011R \u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013¨\u0006\u001c"}, d2 = {"Lcom/tplink/base/util/wireless/tdp/bean/TDPJsonDevice;", "Lcom/tplink/base/util/wireless/tdp/bean/TDPGenericDevice;", "ip", "", "mac", "deviceId", "deviceType", "deviceModel", "factoryDefault", "", "deviceName", "encryptScheme", "Lcom/tplink/base/util/wireless/tdp/bean/EncryptScheme;", "encryptedInfo", "Lcom/tplink/base/util/wireless/tdp/bean/EncryptedInfo;", "hardwareVer", "firmwareVer", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcom/tplink/base/util/wireless/tdp/bean/EncryptScheme;Lcom/tplink/base/util/wireless/tdp/bean/EncryptedInfo;Ljava/lang/String;Ljava/lang/String;)V", "getDeviceName", "()Ljava/lang/String;", "setDeviceName", "(Ljava/lang/String;)V", "getEncryptScheme", "()Lcom/tplink/base/util/wireless/tdp/bean/EncryptScheme;", "getEncryptedInfo", "()Lcom/tplink/base/util/wireless/tdp/bean/EncryptedInfo;", "getFirmwareVer", "getHardwareVer", "libNTC_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class TDPJsonDevice extends TDPGenericDevice {
    @SerializedName("device_name")
    @Nullable
    private String deviceName;
    @SerializedName("mgt_encrypt_schm")
    @Nullable
    private final EncryptScheme encryptScheme;
    @SerializedName("encrypted_info")
    @Nullable
    private final EncryptedInfo encryptedInfo;
    @SerializedName(alternate = {"firmware_version"}, value = "firmware_ver")
    @Nullable
    private final String firmwareVer;
    @SerializedName("hardware_version")
    @Nullable
    private final String hardwareVer;

    @JvmOverloads
    public TDPJsonDevice() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (EncryptScheme) null, (EncryptedInfo) null, (String) null, (String) null, 2047, (u) null);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPJsonDevice(@org.jetbrains.annotations.NotNull java.lang.String r16) {
        /*
            r15 = this;
            java.lang.String r0 = "ip"
            r2 = r16
            kotlin.jvm.internal.f0.p(r2, r0)
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 2046(0x7fe, float:2.867E-42)
            r14 = 0
            r1 = r15
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.util.wireless.tdp.bean.TDPJsonDevice.<init>(java.lang.String):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPJsonDevice(@org.jetbrains.annotations.NotNull java.lang.String r16, @org.jetbrains.annotations.NotNull java.lang.String r17) {
        /*
            r15 = this;
            java.lang.String r0 = "ip"
            r2 = r16
            kotlin.jvm.internal.f0.p(r2, r0)
            java.lang.String r0 = "mac"
            r3 = r17
            kotlin.jvm.internal.f0.p(r3, r0)
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 2044(0x7fc, float:2.864E-42)
            r14 = 0
            r1 = r15
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.util.wireless.tdp.bean.TDPJsonDevice.<init>(java.lang.String, java.lang.String):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPJsonDevice(@org.jetbrains.annotations.NotNull java.lang.String r16, @org.jetbrains.annotations.NotNull java.lang.String r17, @org.jetbrains.annotations.NotNull java.lang.String r18) {
        /*
            r15 = this;
            java.lang.String r0 = "ip"
            r2 = r16
            kotlin.jvm.internal.f0.p(r2, r0)
            java.lang.String r0 = "mac"
            r3 = r17
            kotlin.jvm.internal.f0.p(r3, r0)
            java.lang.String r0 = "deviceId"
            r4 = r18
            kotlin.jvm.internal.f0.p(r4, r0)
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 2040(0x7f8, float:2.859E-42)
            r14 = 0
            r1 = r15
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.util.wireless.tdp.bean.TDPJsonDevice.<init>(java.lang.String, java.lang.String, java.lang.String):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPJsonDevice(@org.jetbrains.annotations.NotNull java.lang.String r16, @org.jetbrains.annotations.NotNull java.lang.String r17, @org.jetbrains.annotations.NotNull java.lang.String r18, @org.jetbrains.annotations.Nullable java.lang.String r19) {
        /*
            r15 = this;
            java.lang.String r0 = "ip"
            r2 = r16
            kotlin.jvm.internal.f0.p(r2, r0)
            java.lang.String r0 = "mac"
            r3 = r17
            kotlin.jvm.internal.f0.p(r3, r0)
            java.lang.String r0 = "deviceId"
            r4 = r18
            kotlin.jvm.internal.f0.p(r4, r0)
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 2032(0x7f0, float:2.847E-42)
            r14 = 0
            r1 = r15
            r5 = r19
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.util.wireless.tdp.bean.TDPJsonDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPJsonDevice(@org.jetbrains.annotations.NotNull java.lang.String r16, @org.jetbrains.annotations.NotNull java.lang.String r17, @org.jetbrains.annotations.NotNull java.lang.String r18, @org.jetbrains.annotations.Nullable java.lang.String r19, @org.jetbrains.annotations.Nullable java.lang.String r20) {
        /*
            r15 = this;
            java.lang.String r0 = "ip"
            r2 = r16
            kotlin.jvm.internal.f0.p(r2, r0)
            java.lang.String r0 = "mac"
            r3 = r17
            kotlin.jvm.internal.f0.p(r3, r0)
            java.lang.String r0 = "deviceId"
            r4 = r18
            kotlin.jvm.internal.f0.p(r4, r0)
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 2016(0x7e0, float:2.825E-42)
            r14 = 0
            r1 = r15
            r5 = r19
            r6 = r20
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.util.wireless.tdp.bean.TDPJsonDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPJsonDevice(@org.jetbrains.annotations.NotNull java.lang.String r16, @org.jetbrains.annotations.NotNull java.lang.String r17, @org.jetbrains.annotations.NotNull java.lang.String r18, @org.jetbrains.annotations.Nullable java.lang.String r19, @org.jetbrains.annotations.Nullable java.lang.String r20, boolean r21) {
        /*
            r15 = this;
            java.lang.String r0 = "ip"
            r2 = r16
            kotlin.jvm.internal.f0.p(r2, r0)
            java.lang.String r0 = "mac"
            r3 = r17
            kotlin.jvm.internal.f0.p(r3, r0)
            java.lang.String r0 = "deviceId"
            r4 = r18
            kotlin.jvm.internal.f0.p(r4, r0)
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 1984(0x7c0, float:2.78E-42)
            r14 = 0
            r1 = r15
            r5 = r19
            r6 = r20
            r7 = r21
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.util.wireless.tdp.bean.TDPJsonDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPJsonDevice(@org.jetbrains.annotations.NotNull java.lang.String r16, @org.jetbrains.annotations.NotNull java.lang.String r17, @org.jetbrains.annotations.NotNull java.lang.String r18, @org.jetbrains.annotations.Nullable java.lang.String r19, @org.jetbrains.annotations.Nullable java.lang.String r20, boolean r21, @org.jetbrains.annotations.Nullable java.lang.String r22) {
        /*
            r15 = this;
            java.lang.String r0 = "ip"
            r2 = r16
            kotlin.jvm.internal.f0.p(r2, r0)
            java.lang.String r0 = "mac"
            r3 = r17
            kotlin.jvm.internal.f0.p(r3, r0)
            java.lang.String r0 = "deviceId"
            r4 = r18
            kotlin.jvm.internal.f0.p(r4, r0)
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 1920(0x780, float:2.69E-42)
            r14 = 0
            r1 = r15
            r5 = r19
            r6 = r20
            r7 = r21
            r8 = r22
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.util.wireless.tdp.bean.TDPJsonDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPJsonDevice(@org.jetbrains.annotations.NotNull java.lang.String r16, @org.jetbrains.annotations.NotNull java.lang.String r17, @org.jetbrains.annotations.NotNull java.lang.String r18, @org.jetbrains.annotations.Nullable java.lang.String r19, @org.jetbrains.annotations.Nullable java.lang.String r20, boolean r21, @org.jetbrains.annotations.Nullable java.lang.String r22, @org.jetbrains.annotations.Nullable com.tplink.base.util.wireless.tdp.bean.EncryptScheme r23) {
        /*
            r15 = this;
            java.lang.String r0 = "ip"
            r2 = r16
            kotlin.jvm.internal.f0.p(r2, r0)
            java.lang.String r0 = "mac"
            r3 = r17
            kotlin.jvm.internal.f0.p(r3, r0)
            java.lang.String r0 = "deviceId"
            r4 = r18
            kotlin.jvm.internal.f0.p(r4, r0)
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 1792(0x700, float:2.511E-42)
            r14 = 0
            r1 = r15
            r5 = r19
            r6 = r20
            r7 = r21
            r8 = r22
            r9 = r23
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.util.wireless.tdp.bean.TDPJsonDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, com.tplink.base.util.wireless.tdp.bean.EncryptScheme):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPJsonDevice(@org.jetbrains.annotations.NotNull java.lang.String r16, @org.jetbrains.annotations.NotNull java.lang.String r17, @org.jetbrains.annotations.NotNull java.lang.String r18, @org.jetbrains.annotations.Nullable java.lang.String r19, @org.jetbrains.annotations.Nullable java.lang.String r20, boolean r21, @org.jetbrains.annotations.Nullable java.lang.String r22, @org.jetbrains.annotations.Nullable com.tplink.base.util.wireless.tdp.bean.EncryptScheme r23, @org.jetbrains.annotations.Nullable com.tplink.base.util.wireless.tdp.bean.EncryptedInfo r24) {
        /*
            r15 = this;
            java.lang.String r0 = "ip"
            r2 = r16
            kotlin.jvm.internal.f0.p(r2, r0)
            java.lang.String r0 = "mac"
            r3 = r17
            kotlin.jvm.internal.f0.p(r3, r0)
            java.lang.String r0 = "deviceId"
            r4 = r18
            kotlin.jvm.internal.f0.p(r4, r0)
            r11 = 0
            r12 = 0
            r13 = 1536(0x600, float:2.152E-42)
            r14 = 0
            r1 = r15
            r5 = r19
            r6 = r20
            r7 = r21
            r8 = r22
            r9 = r23
            r10 = r24
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.util.wireless.tdp.bean.TDPJsonDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, com.tplink.base.util.wireless.tdp.bean.EncryptScheme, com.tplink.base.util.wireless.tdp.bean.EncryptedInfo):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TDPJsonDevice(@org.jetbrains.annotations.NotNull java.lang.String r16, @org.jetbrains.annotations.NotNull java.lang.String r17, @org.jetbrains.annotations.NotNull java.lang.String r18, @org.jetbrains.annotations.Nullable java.lang.String r19, @org.jetbrains.annotations.Nullable java.lang.String r20, boolean r21, @org.jetbrains.annotations.Nullable java.lang.String r22, @org.jetbrains.annotations.Nullable com.tplink.base.util.wireless.tdp.bean.EncryptScheme r23, @org.jetbrains.annotations.Nullable com.tplink.base.util.wireless.tdp.bean.EncryptedInfo r24, @org.jetbrains.annotations.Nullable java.lang.String r25) {
        /*
            r15 = this;
            java.lang.String r0 = "ip"
            r2 = r16
            kotlin.jvm.internal.f0.p(r2, r0)
            java.lang.String r0 = "mac"
            r3 = r17
            kotlin.jvm.internal.f0.p(r3, r0)
            java.lang.String r0 = "deviceId"
            r4 = r18
            kotlin.jvm.internal.f0.p(r4, r0)
            r12 = 0
            r13 = 1024(0x400, float:1.435E-42)
            r14 = 0
            r1 = r15
            r5 = r19
            r6 = r20
            r7 = r21
            r8 = r22
            r9 = r23
            r10 = r24
            r11 = r25
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.util.wireless.tdp.bean.TDPJsonDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, com.tplink.base.util.wireless.tdp.bean.EncryptScheme, com.tplink.base.util.wireless.tdp.bean.EncryptedInfo, java.lang.String):void");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPJsonDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable EncryptScheme encryptScheme2, @Nullable EncryptedInfo encryptedInfo2, @Nullable String str7, @Nullable String str8) {
        super(str, str2, str3, str4, str5, z10, 0, 64, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
        this.deviceName = str6;
        this.encryptScheme = encryptScheme2;
        this.encryptedInfo = encryptedInfo2;
        this.hardwareVer = str7;
        this.firmwareVer = str8;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ TDPJsonDevice(java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, boolean r18, java.lang.String r19, com.tplink.base.util.wireless.tdp.bean.EncryptScheme r20, com.tplink.base.util.wireless.tdp.bean.EncryptedInfo r21, java.lang.String r22, java.lang.String r23, int r24, kotlin.jvm.internal.u r25) {
        /*
            r12 = this;
            r0 = r24
            r1 = r0 & 1
            java.lang.String r2 = ""
            if (r1 == 0) goto L_0x000a
            r1 = r2
            goto L_0x000b
        L_0x000a:
            r1 = r13
        L_0x000b:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0011
            r3 = r2
            goto L_0x0012
        L_0x0011:
            r3 = r14
        L_0x0012:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            goto L_0x0018
        L_0x0017:
            r2 = r15
        L_0x0018:
            r4 = r0 & 8
            r5 = 0
            if (r4 == 0) goto L_0x001f
            r4 = r5
            goto L_0x0021
        L_0x001f:
            r4 = r16
        L_0x0021:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0027
            r6 = r5
            goto L_0x0029
        L_0x0027:
            r6 = r17
        L_0x0029:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002f
            r7 = 0
            goto L_0x0031
        L_0x002f:
            r7 = r18
        L_0x0031:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0037
            r8 = r5
            goto L_0x0039
        L_0x0037:
            r8 = r19
        L_0x0039:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x003f
            r9 = r5
            goto L_0x0041
        L_0x003f:
            r9 = r20
        L_0x0041:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0047
            r10 = r5
            goto L_0x0049
        L_0x0047:
            r10 = r21
        L_0x0049:
            r11 = r0 & 512(0x200, float:7.175E-43)
            if (r11 == 0) goto L_0x004f
            r11 = r5
            goto L_0x0051
        L_0x004f:
            r11 = r22
        L_0x0051:
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L_0x0056
            goto L_0x0058
        L_0x0056:
            r5 = r23
        L_0x0058:
            r13 = r12
            r14 = r1
            r15 = r3
            r16 = r2
            r17 = r4
            r18 = r6
            r19 = r7
            r20 = r8
            r21 = r9
            r22 = r10
            r23 = r11
            r24 = r5
            r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.util.wireless.tdp.bean.TDPJsonDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, com.tplink.base.util.wireless.tdp.bean.EncryptScheme, com.tplink.base.util.wireless.tdp.bean.EncryptedInfo, java.lang.String, java.lang.String, int, kotlin.jvm.internal.u):void");
    }

    @Nullable
    public final String getDeviceName() {
        return this.deviceName;
    }

    @Nullable
    public final EncryptScheme getEncryptScheme() {
        return this.encryptScheme;
    }

    @Nullable
    public final EncryptedInfo getEncryptedInfo() {
        return this.encryptedInfo;
    }

    @Nullable
    public final String getFirmwareVer() {
        return this.firmwareVer;
    }

    @Nullable
    public final String getHardwareVer() {
        return this.hardwareVer;
    }

    public final void setDeviceName(@Nullable String str) {
        this.deviceName = str;
    }
}
