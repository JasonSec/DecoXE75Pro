package com.tplink.base.util.wireless.tdp.bean;

import com.google.gson.annotations.SerializedName;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import com.tplink.libtputility.tlv.adapter.IPAdapter;
import com.tplink.libtputility.tlv.annotation.TLVCustomAdapter;
import com.tplink.libtputility.tlv.annotation.TLVType;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pe.i;
import rd.b;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\b\b&\u0018\u00002\u00020\u00012\u00020\u0002BS\b\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001a\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b \u0010!J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0005H\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0016R\u001a\u0010\f\u001a\u00020\u00038\u0006X\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u00038\u0006X\u0004¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\"\u0010\u0012\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\f\n\u0004\b\u0016\u0010\r\u001a\u0004\b\u0017\u0010\u000fR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\f\n\u0004\b\u0018\u0010\r\u001a\u0004\b\u0019\u0010\u000fR\u001a\u0010\u001b\u001a\u00020\u001a8\u0006X\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0007\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u001f¨\u0006\""}, d2 = {"Lcom/tplink/base/util/wireless/tdp/bean/TDPGenericDevice;", "Lpe/i;", "Ljava/io/Serializable;", "", "getContextId", "", "getTtl", "ttl", "Lkotlin/d1;", "setTtl", "toString", "getDeviceIdMd5", "ip", "Ljava/lang/String;", "getIp", "()Ljava/lang/String;", "mac", "getMac", "deviceId", "getDeviceId", "setDeviceId", "(Ljava/lang/String;)V", "deviceType", "getDeviceType", "deviceModel", "getDeviceModel", "", "factoryDefault", "Z", "getFactoryDefault", "()Z", "J", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJ)V", "libNTC_release"}, k = 1, mv = {1, 7, 1})
public abstract class TDPGenericDevice implements i, Serializable {
    @SerializedName("device_id")
    @NotNull
    @TLVType(16)
    private String deviceId;
    @SerializedName("device_model")
    @Nullable
    @TLVType(4096)
    private final String deviceModel;
    @SerializedName("device_type")
    @Nullable
    @TLVType(9)
    private final String deviceType;
    @SerializedName("factory_default")
    @TLVCustomAdapter(ByteToBoolAdapter2.class)
    @TLVType(4097)
    private final boolean factoryDefault;
    @NotNull
    @TLVCustomAdapter(IPAdapter.class)
    @TLVType(1)

    /* renamed from: ip  reason: collision with root package name */
    private final String f45850ip;
    @NotNull
    @TLVType(2)
    private final String mac;
    private long ttl;

    @JvmOverloads
    public TDPGenericDevice() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, false, 0, 127, (u) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPGenericDevice(@NotNull String str) {
        this(str, (String) null, (String) null, (String) null, (String) null, false, 0, 126, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPGenericDevice(@NotNull String str, @NotNull String str2) {
        this(str, str2, (String) null, (String) null, (String) null, false, 0, 124, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPGenericDevice(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        this(str, str2, str3, (String) null, (String) null, false, 0, 120, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPGenericDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4) {
        this(str, str2, str3, str4, (String) null, false, 0, 112, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPGenericDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5) {
        this(str, str2, str3, str4, str5, false, 0, 96, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPGenericDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10) {
        this(str, str2, str3, str4, str5, z10, 0, 64, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    @JvmOverloads
    public TDPGenericDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, long j10) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
        this.f45850ip = str;
        this.mac = str2;
        this.deviceId = str3;
        this.deviceType = str4;
        this.deviceModel = str5;
        this.factoryDefault = z10;
        this.ttl = j10;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ TDPGenericDevice(java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, boolean r11, long r12, int r14, kotlin.jvm.internal.u r15) {
        /*
            r5 = this;
            r15 = r14 & 1
            java.lang.String r0 = ""
            if (r15 == 0) goto L_0x0008
            r15 = r0
            goto L_0x0009
        L_0x0008:
            r15 = r6
        L_0x0009:
            r6 = r14 & 2
            if (r6 == 0) goto L_0x000f
            r1 = r0
            goto L_0x0010
        L_0x000f:
            r1 = r7
        L_0x0010:
            r6 = r14 & 4
            if (r6 == 0) goto L_0x0015
            goto L_0x0016
        L_0x0015:
            r0 = r8
        L_0x0016:
            r6 = r14 & 8
            r7 = 0
            if (r6 == 0) goto L_0x001d
            r2 = r7
            goto L_0x001e
        L_0x001d:
            r2 = r9
        L_0x001e:
            r6 = r14 & 16
            if (r6 == 0) goto L_0x0024
            r3 = r7
            goto L_0x0025
        L_0x0024:
            r3 = r10
        L_0x0025:
            r6 = r14 & 32
            if (r6 == 0) goto L_0x002a
            r11 = 0
        L_0x002a:
            r4 = r11
            r6 = r14 & 64
            if (r6 == 0) goto L_0x0033
            long r12 = java.lang.System.currentTimeMillis()
        L_0x0033:
            r13 = r12
            r6 = r5
            r7 = r15
            r8 = r1
            r9 = r0
            r10 = r2
            r11 = r3
            r12 = r4
            r6.<init>(r7, r8, r9, r10, r11, r12, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.base.util.wireless.tdp.bean.TDPGenericDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, long, int, kotlin.jvm.internal.u):void");
    }

    @Nullable
    public String getContextId() {
        return this.mac;
    }

    @NotNull
    public final String getDeviceId() {
        return this.deviceId;
    }

    @NotNull
    public String getDeviceIdMd5() {
        return this.deviceId;
    }

    @Nullable
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    @Nullable
    public final String getDeviceType() {
        return this.deviceType;
    }

    public final boolean getFactoryDefault() {
        return this.factoryDefault;
    }

    @NotNull
    public final String getIp() {
        return this.f45850ip;
    }

    @NotNull
    public final String getMac() {
        return this.mac;
    }

    public long getTtl() {
        return this.ttl;
    }

    public final void setDeviceId(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.deviceId = str;
    }

    public void setTtl(long j10) {
        this.ttl = j10;
    }

    @NotNull
    public String toString() {
        String z10 = b.a().z(this);
        f0.o(z10, "getUnifiedGson().toJson(this)");
        return z10;
    }
}
