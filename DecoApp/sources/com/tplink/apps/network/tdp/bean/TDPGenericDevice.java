package com.tplink.apps.network.tdp.bean;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.apps.extensions.json.Base64TypeAdapter;
import com.tplink.apps.extensions.tlv.ByteToBoolAdapter2;
import com.tplink.cloud.context.TCAccountBean;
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
import pe.h;
import pe.i;
import rd.b;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b&\u0018\u00002\u00020\u00012\u00020\u0002B§\u0001\b\u0007\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0003\u0012\b\b\u0002\u0010 \u001a\u00020\u0003\u0012\b\b\u0002\u0010\"\u001a\u00020\u0003\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010*\u001a\u00020\r\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010;\u001a\u0004\u0018\u00010:\u0012\n\b\u0002\u0010@\u001a\u0004\u0018\u00010?\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\bG\u0010HJ\n\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0005H\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0016J\n\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u000fH\u0016J\u0012\u0010\u0014\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016J\u0012\u0010\u0015\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016J\u0012\u0010\u0016\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016J\u0012\u0010\u0018\u001a\u00020\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\u0019\u001a\u00020\rH\u0016J\b\u0010\u001a\u001a\u00020\rH\u0016J\b\u0010\u001b\u001a\u00020\rH&R\u001a\u0010\u001c\u001a\u00020\u00038\u0006X\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020\u00038\u0006X\u0004¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\u001fR\"\u0010\"\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010%R\u001c\u0010&\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\f\n\u0004\b&\u0010\u001d\u001a\u0004\b'\u0010\u001fR\u001c\u0010(\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\f\n\u0004\b(\u0010\u001d\u001a\u0004\b)\u0010\u001fR\u001a\u0010*\u001a\u00020\r8\u0006X\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001c\u0010.\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\f\n\u0004\b.\u0010\u001d\u001a\u0004\b/\u0010\u001fR\u001c\u00100\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\f\n\u0004\b0\u0010\u001d\u001a\u0004\b1\u0010\u001fR\u001c\u00102\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\f\n\u0004\b2\u0010\u001d\u001a\u0004\b3\u0010\u001fR\u001c\u00104\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\f\n\u0004\b4\u0010\u001d\u001a\u0004\b5\u0010\u001fR\u001c\u00106\u001a\u0004\u0018\u00010\u000f8\u0006X\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001c\u0010;\u001a\u0004\u0018\u00010:8\u0006X\u0004¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R$\u0010@\u001a\u0004\u0018\u00010?8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u0016\u0010\u0007\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010F¨\u0006I"}, d2 = {"Lcom/tplink/apps/network/tdp/bean/TDPGenericDevice;", "Lpe/i;", "Ljava/io/Serializable;", "", "getContextId", "", "getTtl", "ttl", "Lkotlin/d1;", "setTtl", "toString", "getDeviceIdMd5", "getMasterDeviceIdMd5", "", "isFactoryDefault", "", "getSsh2BannerType", "getLocalAccessPort", "Lcom/tplink/cloud/context/TCAccountBean;", "accountInfo", "isLocalAccessEnable", "isSsh2AccessEnable", "isTlsAccessEnable", "accountKey", "isCloudAccountMatched", "isTtlRefresh", "isTtlValid", "isMaster", "ip", "Ljava/lang/String;", "getIp", "()Ljava/lang/String;", "mac", "getMac", "deviceId", "getDeviceId", "setDeviceId", "(Ljava/lang/String;)V", "deviceType", "getDeviceType", "deviceModel", "getDeviceModel", "factoryDefault", "Z", "getFactoryDefault", "()Z", "role", "getRole", "owner", "getOwner", "groupId", "getGroupId", "groupName", "getGroupName", "bannerType", "Ljava/lang/Integer;", "getBannerType", "()Ljava/lang/Integer;", "Lcom/tplink/apps/network/tdp/bean/LocalTransMetadata;", "trans", "Lcom/tplink/apps/network/tdp/bean/LocalTransMetadata;", "getTrans", "()Lcom/tplink/apps/network/tdp/bean/LocalTransMetadata;", "Lcom/tplink/apps/network/tdp/bean/TDPExtraIsp;", "extraIsp", "Lcom/tplink/apps/network/tdp/bean/TDPExtraIsp;", "getExtraIsp", "()Lcom/tplink/apps/network/tdp/bean/TDPExtraIsp;", "setExtraIsp", "(Lcom/tplink/apps/network/tdp/bean/TDPExtraIsp;)V", "J", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/tplink/apps/network/tdp/bean/LocalTransMetadata;Lcom/tplink/apps/network/tdp/bean/TDPExtraIsp;J)V", "tmp_release"}, k = 1, mv = {1, 7, 1})
public abstract class TDPGenericDevice implements i, Serializable {
    @SerializedName("banner_type")
    @Nullable
    @TLVType(20)
    private final Integer bannerType;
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
    @SerializedName("extra_isp")
    @Nullable
    @TLVType(4105)
    private TDPExtraIsp extraIsp;
    @SerializedName("factory_default")
    @TLVCustomAdapter(ByteToBoolAdapter2.class)
    @TLVType(4097)
    private final boolean factoryDefault;
    @SerializedName("group_id")
    @Nullable
    @TLVType(4104)
    private final String groupId;
    @JsonAdapter(Base64TypeAdapter.class)
    @Nullable
    @SerializedName("group_name")
    @TLVType(4103)
    private final String groupName;
    @NotNull
    @TLVCustomAdapter(IPAdapter.class)
    @TLVType(1)

    /* renamed from: ip  reason: collision with root package name */
    private final String f44892ip;
    @NotNull
    @TLVType(2)
    private final String mac;
    @Nullable
    @TLVType(4101)
    private final String owner;
    @Nullable
    @TLVType(4102)
    private final String role;
    @SerializedName("tpap")
    @Nullable
    @TLVType(26)
    private final LocalTransMetadata trans;
    private long ttl;

    @JvmOverloads
    public TDPGenericDevice() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, 0, 16383, (u) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPGenericDevice(@NotNull String str) {
        this(str, (String) null, (String) null, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, 0, 16382, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPGenericDevice(@NotNull String str, @NotNull String str2) {
        this(str, str2, (String) null, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, 0, 16380, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPGenericDevice(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        this(str, str2, str3, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, 0, 16376, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPGenericDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4) {
        this(str, str2, str3, str4, (String) null, false, (String) null, (String) null, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, 0, 16368, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPGenericDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5) {
        this(str, str2, str3, str4, str5, false, (String) null, (String) null, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, 0, 16352, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPGenericDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10) {
        this(str, str2, str3, str4, str5, z10, (String) null, (String) null, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, 0, 16320, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPGenericDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6) {
        this(str, str2, str3, str4, str5, z10, str6, (String) null, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, 0, 16256, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPGenericDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7) {
        this(str, str2, str3, str4, str5, z10, str6, str7, (String) null, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, 0, 16128, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPGenericDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        this(str, str2, str3, str4, str5, z10, str6, str7, str8, (String) null, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, 0, 15872, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPGenericDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9) {
        this(str, str2, str3, str4, str5, z10, str6, str7, str8, str9, (Integer) null, (LocalTransMetadata) null, (TDPExtraIsp) null, 0, 15360, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPGenericDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable Integer num) {
        this(str, str2, str3, str4, str5, z10, str6, str7, str8, str9, num, (LocalTransMetadata) null, (TDPExtraIsp) null, 0, 14336, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPGenericDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable Integer num, @Nullable LocalTransMetadata localTransMetadata) {
        this(str, str2, str3, str4, str5, z10, str6, str7, str8, str9, num, localTransMetadata, (TDPExtraIsp) null, 0, 12288, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TDPGenericDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable Integer num, @Nullable LocalTransMetadata localTransMetadata, @Nullable TDPExtraIsp tDPExtraIsp) {
        this(str, str2, str3, str4, str5, z10, str6, str7, str8, str9, num, localTransMetadata, tDPExtraIsp, 0, 8192, (u) null);
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
    }

    @JvmOverloads
    public TDPGenericDevice(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z10, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable Integer num, @Nullable LocalTransMetadata localTransMetadata, @Nullable TDPExtraIsp tDPExtraIsp, long j10) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "mac");
        f0.p(str3, "deviceId");
        this.f44892ip = str;
        this.mac = str2;
        this.deviceId = str3;
        this.deviceType = str4;
        this.deviceModel = str5;
        this.factoryDefault = z10;
        this.role = str6;
        this.owner = str7;
        this.groupId = str8;
        this.groupName = str9;
        this.bannerType = num;
        this.trans = localTransMetadata;
        this.extraIsp = tDPExtraIsp;
        this.ttl = j10;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ TDPGenericDevice(java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, boolean r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.lang.Integer r27, com.tplink.apps.network.tdp.bean.LocalTransMetadata r28, com.tplink.apps.network.tdp.bean.TDPExtraIsp r29, long r30, int r32, kotlin.jvm.internal.u r33) {
        /*
            r16 = this;
            r0 = r32
            r1 = r0 & 1
            java.lang.String r2 = ""
            if (r1 == 0) goto L_0x000a
            r1 = r2
            goto L_0x000c
        L_0x000a:
            r1 = r17
        L_0x000c:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0012
            r3 = r2
            goto L_0x0014
        L_0x0012:
            r3 = r18
        L_0x0014:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0019
            goto L_0x001b
        L_0x0019:
            r2 = r19
        L_0x001b:
            r4 = r0 & 8
            r5 = 0
            if (r4 == 0) goto L_0x0022
            r4 = r5
            goto L_0x0024
        L_0x0022:
            r4 = r20
        L_0x0024:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x002a
            r6 = r5
            goto L_0x002c
        L_0x002a:
            r6 = r21
        L_0x002c:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x0032
            r7 = 0
            goto L_0x0034
        L_0x0032:
            r7 = r22
        L_0x0034:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x003a
            r8 = r5
            goto L_0x003c
        L_0x003a:
            r8 = r23
        L_0x003c:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x0042
            r9 = r5
            goto L_0x0044
        L_0x0042:
            r9 = r24
        L_0x0044:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x004a
            r10 = r5
            goto L_0x004c
        L_0x004a:
            r10 = r25
        L_0x004c:
            r11 = r0 & 512(0x200, float:7.175E-43)
            if (r11 == 0) goto L_0x0052
            r11 = r5
            goto L_0x0054
        L_0x0052:
            r11 = r26
        L_0x0054:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x005a
            r12 = r5
            goto L_0x005c
        L_0x005a:
            r12 = r27
        L_0x005c:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L_0x0062
            r13 = r5
            goto L_0x0064
        L_0x0062:
            r13 = r28
        L_0x0064:
            r14 = r0 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L_0x0069
            goto L_0x006b
        L_0x0069:
            r5 = r29
        L_0x006b:
            r0 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r0 == 0) goto L_0x0074
            long r14 = java.lang.System.currentTimeMillis()
            goto L_0x0076
        L_0x0074:
            r14 = r30
        L_0x0076:
            r17 = r16
            r18 = r1
            r19 = r3
            r20 = r2
            r21 = r4
            r22 = r6
            r23 = r7
            r24 = r8
            r25 = r9
            r26 = r10
            r27 = r11
            r28 = r12
            r29 = r13
            r30 = r5
            r31 = r14
            r17.<init>(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPGenericDevice.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, com.tplink.apps.network.tdp.bean.LocalTransMetadata, com.tplink.apps.network.tdp.bean.TDPExtraIsp, long, int, kotlin.jvm.internal.u):void");
    }

    @Nullable
    public final Integer getBannerType() {
        return this.bannerType;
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

    @Nullable
    public final TDPExtraIsp getExtraIsp() {
        return this.extraIsp;
    }

    public final boolean getFactoryDefault() {
        return this.factoryDefault;
    }

    @Nullable
    public final String getGroupId() {
        return this.groupId;
    }

    @Nullable
    public final String getGroupName() {
        return this.groupName;
    }

    @NotNull
    public final String getIp() {
        return this.f44892ip;
    }

    public int getLocalAccessPort() {
        LocalTransMetadata localTransMetadata = this.trans;
        if (localTransMetadata != null) {
            return localTransMetadata.getPort();
        }
        return 22;
    }

    @NotNull
    public final String getMac() {
        return this.mac;
    }

    @Nullable
    public String getMasterDeviceIdMd5() {
        if (isMaster()) {
            return this.deviceId;
        }
        return null;
    }

    @Nullable
    public final String getOwner() {
        return this.owner;
    }

    @Nullable
    public final String getRole() {
        return this.role;
    }

    public int getSsh2BannerType() {
        Integer num = this.bannerType;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Nullable
    public final LocalTransMetadata getTrans() {
        return this.trans;
    }

    public long getTtl() {
        return this.ttl;
    }

    public boolean isCloudAccountMatched(@Nullable String str) {
        String str2 = this.owner;
        return (str2 != null ? str2.length() : 0) <= 1 || u.K1(this.owner, str, true);
    }

    public boolean isFactoryDefault() {
        return this.factoryDefault;
    }

    public boolean isLocalAccessEnable(@Nullable TCAccountBean tCAccountBean) {
        return true;
    }

    public abstract boolean isMaster();

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r1 = r0.trans;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isSsh2AccessEnable(@org.jetbrains.annotations.Nullable com.tplink.cloud.context.TCAccountBean r1) {
        /*
            r0 = this;
            boolean r1 = r0.isLocalAccessEnable(r1)
            if (r1 == 0) goto L_0x001a
            com.tplink.apps.network.tdp.bean.LocalTransMetadata r1 = r0.trans
            if (r1 == 0) goto L_0x0018
            boolean r1 = r1.isSpake2pSupport()
            if (r1 != 0) goto L_0x001a
            com.tplink.apps.network.tdp.bean.LocalTransMetadata r1 = r0.trans
            boolean r1 = r1.isNocSupport()
            if (r1 != 0) goto L_0x001a
        L_0x0018:
            r1 = 1
            goto L_0x001b
        L_0x001a:
            r1 = 0
        L_0x001b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.TDPGenericDevice.isSsh2AccessEnable(com.tplink.cloud.context.TCAccountBean):boolean");
    }

    public boolean isTlsAccessEnable(@Nullable TCAccountBean tCAccountBean) {
        if (!isLocalAccessEnable(tCAccountBean)) {
            return false;
        }
        LocalTransMetadata localTransMetadata = this.trans;
        if (!(localTransMetadata != null && localTransMetadata.isSpake2pSupport())) {
            LocalTransMetadata localTransMetadata2 = this.trans;
            if (!(localTransMetadata2 != null && localTransMetadata2.isNocSupport())) {
                return false;
            }
        }
        return true;
    }

    public boolean isTtlRefresh() {
        long abs = Math.abs(System.currentTimeMillis() - this.ttl);
        return h.V <= abs && abs < 120001;
    }

    public boolean isTtlValid() {
        return Math.abs((double) (System.currentTimeMillis() - this.ttl)) < 60000.0d;
    }

    public final void setDeviceId(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.deviceId = str;
    }

    public final void setExtraIsp(@Nullable TDPExtraIsp tDPExtraIsp) {
        this.extraIsp = tDPExtraIsp;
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
