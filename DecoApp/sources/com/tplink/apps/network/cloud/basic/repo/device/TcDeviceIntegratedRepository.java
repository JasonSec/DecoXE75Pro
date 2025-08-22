package com.tplink.apps.network.cloud.basic.repo.device;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.google.gson.i;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.cloud.basic.model.device.TCDeviceOwnerInfoBean;
import com.tplink.apps.network.cloud.basic.model.device.TCDeviceUserInfoBean;
import com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice;
import com.tplink.apps.network.cloud.basic.model.device.b;
import com.tplink.apps.network.cloud.basic.repo.AbstractCloudStoreRepository;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.device.params.DeviceAliasParams;
import com.tplink.cloud.bean.device.params.DeviceFeatureParams;
import com.tplink.cloud.bean.device.params.DeviceInfoParams;
import com.tplink.cloud.bean.device.params.DeviceListPageParams;
import com.tplink.cloud.bean.device.params.DeviceUnbindParams;
import com.tplink.cloud.bean.device.params.DeviceUserBatchParams;
import com.tplink.cloud.bean.device.params.DeviceUserParams;
import com.tplink.cloud.bean.device.params.DeviceUsersParams;
import com.tplink.cloud.bean.device.params.DeviceWebTokenParams;
import com.tplink.cloud.bean.device.result.DeviceFeatureResult;
import com.tplink.cloud.bean.device.result.DeviceInfoResult;
import com.tplink.cloud.bean.device.result.DeviceListPageResult;
import com.tplink.cloud.bean.device.result.DeviceOwnerInfoResult;
import com.tplink.cloud.bean.device.result.DeviceUnbindFeatureResult;
import com.tplink.cloud.bean.device.result.DeviceUserInfoResult;
import com.tplink.cloud.bean.device.result.DeviceUserListResult;
import gm.l;
import io.reactivex.e0;
import io.reactivex.g;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.u;
import lb.f;
import mb.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000 2\u00020\u00012\u00020\u0002:\u0002\u0001B\u0017\u0012\u0006\u0010z\u001a\u00020y\u0012\u0006\u0010|\u001a\u00020{¢\u0006\u0004\b}\u0010~J\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0002J,\u0010\u000e\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005H\u0002J,\u0010\u0011\u001a\u00020\r2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\tH\u0002J\u001c\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00150\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J(\u0010\u0019\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\u00180\u00170\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J,\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00150\u00142\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0002J(\u0010\u001f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0015\u0012\u0004\u0012\u00020\u001a0\u001e0\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002JZ\u0010&\u001a \u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001a0\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00150\u00182\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u00052$\u0010%\u001a \u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001a0\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00150$H\u0002J8\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00150\u00142\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u00052\u0006\u0010'\u001a\u00020\t2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00030\u0015H\u0002J$\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00030\u00152\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00030\u00152\u0006\u0010+\u001a\u00020*H\u0002J\u001c\u00100\u001a\u00020/2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010.\u001a\u0004\u0018\u00010-H\u0002J\"\u00101\u001a\u00020/2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\tH\u0002J\u001e\u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00050\u00142\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J\u0018\u00103\u001a\b\u0012\u0004\u0012\u00020\t0\u00052\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J\u0018\u00104\u001a\u00020/2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005H\u0002J\u0018\u00107\u001a\u00020/2\u0006\u0010\n\u001a\u00020\t2\u0006\u00106\u001a\u000205H\u0002J\"\u00109\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00050\u00142\f\u00108\u001a\b\u0012\u0004\u0012\u00020\t0\u0005H\u0016J.\u0010:\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\u00180\u00170\u00142\f\u00108\u001a\b\u0012\u0004\u0012\u00020\t0\u0005H\u0016J\u001e\u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002050;0\u00142\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u0018\u0010=\u001a\b\u0012\u0004\u0012\u00020 0\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016J(\u0010>\u001a\b\u0012\u0004\u0012\u00020*0\u00142\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00052\b\u0010'\u001a\u0004\u0018\u00010\tH\u0016J\u0018\u0010?\u001a\u00020\r2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005H\u0016J\u001e\u0010A\u001a\b\u0012\u0004\u0012\u00020@0\u00142\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005H\u0016J\u0018\u0010B\u001a\b\u0012\u0004\u0012\u00020-0\u00142\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\"\u0010C\u001a\u00020\r2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\tH\u0016J\"\u0010D\u001a\u00020\r2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\tH\u0016J\u001c\u0010F\u001a\u00020\r2\b\u0010E\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u001a\u0010H\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010G\u001a\u00020\tH\u0016J\u001c\u0010J\u001a\u0006\u0012\u0002\b\u00030\u00142\u0006\u0010\n\u001a\u00020\t2\u0006\u0010I\u001a\u00020\u0007H\u0016J\u0016\u0010L\u001a\b\u0012\u0004\u0012\u00020\t0\u00052\u0006\u0010K\u001a\u00020\u0007H\u0016J\"\u0010N\u001a\b\u0012\u0004\u0012\u00020\"0\u00142\b\u0010E\u001a\u0004\u0018\u00010\t2\b\u0010M\u001a\u0004\u0018\u00010\tH\u0016J&\u0010O\u001a\u00020\r2\b\u0010M\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\tH\u0016J&\u0010P\u001a\u00020\r2\b\u0010M\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\tH\u0016J\u001c\u0010R\u001a\u00020\r2\b\u0010M\u001a\u0004\u0018\u00010\t2\b\u0010Q\u001a\u0004\u0018\u00010\tH\u0016J\u0018\u0010T\u001a\b\u0012\u0004\u0012\u00020\t0\u00142\b\u0010S\u001a\u0004\u0018\u00010\tH\u0016J\u0018\u0010W\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010V0U2\u0006\u0010\n\u001a\u00020\tH\u0004J\u001e\u0010Y\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020X\u0018\u00010\u00050U2\u0006\u0010\n\u001a\u00020\tH\u0004J\u001c\u0010^\u001a\u0004\u0018\u00010]2\u0006\u0010Z\u001a\u00020\u00032\b\u0010\\\u001a\u0004\u0018\u00010[H$J\u0014\u0010`\u001a\u0004\u0018\u00010\t2\b\u0010_\u001a\u0004\u0018\u00010\tH\u0014J&\u0010c\u001a\u00020\r2\b\u0010a\u001a\u0004\u0018\u00010\t2\b\u0010M\u001a\u0004\u0018\u00010\t2\b\u0010b\u001a\u0004\u0018\u00010\tH\u0016R\u0014\u0010g\u001a\u00020d8\u0002X\u0004¢\u0006\u0006\n\u0004\be\u0010fR \u0010j\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020V0$8\u0002X\u0004¢\u0006\u0006\n\u0004\bh\u0010iR&\u0010l\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020X0\u00050$8\u0002X\u0004¢\u0006\u0006\n\u0004\bk\u0010iR&\u0010o\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020V0m0$8\u0002X\u0004¢\u0006\u0006\n\u0004\bn\u0010iR,\u0010q\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020X0\u00050m0$8\u0002X\u0004¢\u0006\u0006\n\u0004\bp\u0010iR \u0010v\u001a\b\u0012\u0004\u0012\u00020\u00030\u00158\u0004X\u0004¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bt\u0010uR\u0016\u0010x\u001a\u00020\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bw\u0010<¨\u0006\u0001"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/repo/device/TcDeviceIntegratedRepository;", "Lcom/tplink/apps/network/cloud/basic/repo/AbstractCloudStoreRepository;", "Lcom/tplink/apps/network/cloud/basic/repo/device/h0;", "Lcom/tplink/apps/network/cloud/basic/model/device/TCGenericDevice;", "tcMeshDeviceBean", "", "meshDeviceBeans", "", "i4", "", "deviceId", "ownerAccount", "userAccountList", "Lio/reactivex/a;", "q3", "deviceIdList", "userAccount", "s3", "Lcom/tplink/cloud/bean/device/params/DeviceListPageParams;", "params", "Lio/reactivex/z;", "", "w3", "Lcom/tplink/apps/extensions/resource/k;", "", "A3", "", "pageSize", "totalNum", "N3", "Lkotlin/Pair;", "M3", "Lcom/tplink/cloud/bean/device/result/DeviceListPageResult;", "R3", "Lcom/tplink/cloud/bean/device/result/DeviceInfoResult;", "deviceInfoList", "", "urlDeviceMap", "v3", "cloudUserName", "deviceList", "I3", "Lcom/tplink/cloud/bean/device/result/DeviceFeatureResult;", "featureResult", "j4", "Lcom/tplink/cloud/bean/device/result/DeviceOwnerInfoResult;", "deviceOwnerInfo", "Lkotlin/d1;", "l4", "n4", "c4", "h4", "o4", "Lcom/tplink/cloud/bean/device/result/DeviceUserListResult;", "result", "m4", "supportDeviceTypes", "y0", "c1", "Lcom/tplink/cloud/bean/common/CloudResult;", "I", "h1", "s1", "o", "Lcom/tplink/cloud/bean/device/result/DeviceUnbindFeatureResult;", "t0", "X1", "b0", "o0", "url", "U", "dstDeviceId", "A", "isDeviceOwner", "l0", "isFirmwareUpgrade", "G1", "deviceID", "W", "R1", "z0", "cloudUsername", "e2", "token", "j1", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/apps/network/cloud/basic/model/device/TCDeviceOwnerInfoBean;", "Z3", "Lcom/tplink/apps/network/cloud/basic/model/device/TCDeviceUserInfoBean;", "b4", "device", "Lcom/google/gson/i;", "jsonElement", "Lcom/tplink/apps/network/cloud/basic/model/device/a;", "H3", "nickname", "p4", "deviceUrl", "alias", "v1", "Llb/f;", "b", "Llb/f;", "mDeviceApi", "c", "Ljava/util/Map;", "mDeviceOwnerInfoDist", "d", "mDeviceUserInfoDist", "Landroidx/lifecycle/f0;", "e", "mDeviceOwnerInfoDataMap", "f", "mDeviceUserInfoDataMap", "g", "Ljava/util/List;", "g4", "()Ljava/util/List;", "mCloudDevices", "h", "mCloudDevicesTotalNum", "Lmb/d;", "accountContext", "Lcom/tplink/apps/network/cloud/basic/repo/a;", "cloudStore", "<init>", "(Lmb/d;Lcom/tplink/apps/network/cloud/basic/repo/a;)V", "i", "a", "cloud_release"}, k = 1, mv = {1, 7, 1})
public abstract class TcDeviceIntegratedRepository extends AbstractCloudStoreRepository implements h0 {
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final a f43743i = new a((u) null);
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public static final int f43744j = 300;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public static final int f43745k = 500;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public static final int f43746l = 100;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final f f43747b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, TCDeviceOwnerInfoBean> f43748c = new HashMap();
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Map<String, List<TCDeviceUserInfoBean>> f43749d = new HashMap();
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final Map<String, f0<TCDeviceOwnerInfoBean>> f43750e = new HashMap();
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final Map<String, f0<List<TCDeviceUserInfoBean>>> f43751f = new HashMap();
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final List<TCGenericDevice> f43752g = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public int f43753h = -1;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\bR \u0010\u0003\u001a\u00020\u00028\u0006XD¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R \u0010\t\u001a\u00020\u00028\u0006XD¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u0012\u0004\b\u000b\u0010\b\u001a\u0004\b\n\u0010\u0006R \u0010\f\u001a\u00020\u00028\u0006XD¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u0012\u0004\b\u000e\u0010\b\u001a\u0004\b\r\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/repo/device/TcDeviceIntegratedRepository$a;", "", "", "DEVICE_LIST_PAGE_MAX_COUNT", "I", "c", "()I", "getDEVICE_LIST_PAGE_MAX_COUNT$annotations", "()V", "DEVICE_LIST_SHOULD_SELECT_MAX_COUNT", "e", "getDEVICE_LIST_SHOULD_SELECT_MAX_COUNT$annotations", "DEVICE_FEATURE_INFO_PAGE_MAX_COUNT", "a", "getDEVICE_FEATURE_INFO_PAGE_MAX_COUNT$annotations", "<init>", "cloud_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        public static /* synthetic */ void b() {
        }

        @JvmStatic
        public static /* synthetic */ void d() {
        }

        @JvmStatic
        public static /* synthetic */ void f() {
        }

        public final int a() {
            return TcDeviceIntegratedRepository.f43746l;
        }

        public final int c() {
            return TcDeviceIntegratedRepository.f43744j;
        }

        public final int e() {
            return TcDeviceIntegratedRepository.f43745k;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TcDeviceIntegratedRepository(@NotNull d dVar, @NotNull com.tplink.apps.network.cloud.basic.repo.a aVar) {
        super(dVar, aVar);
        kotlin.jvm.internal.f0.p(dVar, "accountContext");
        kotlin.jvm.internal.f0.p(aVar, "cloudStore");
        Object m10 = dVar.h().m(f.class);
        kotlin.jvm.internal.f0.o(m10, "accountContext.cloudClie…(DeviceV2Api::class.java)");
        this.f43747b = (f) m10;
    }

    private final z<k<Map<String, TCGenericDevice>>> A3(DeviceListPageParams deviceListPageParams) {
        z<R> flatMap = M3(deviceListPageParams).flatMap(new w(new TcDeviceIntegratedRepository$getAllDeviceListAndFeatureInfoByPage$1(this, deviceListPageParams)));
        kotlin.jvm.internal.f0.o(flatMap, "private fun getAllDevice…        }\n        }\n    }");
        return flatMap;
    }

    /* access modifiers changed from: private */
    public static final e0 B3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    public static final int C3() {
        return f43743i.a();
    }

    public static final int D3() {
        return f43743i.c();
    }

    public static final int E3() {
        return f43743i.e();
    }

    /* access modifiers changed from: private */
    public static final boolean F3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    /* access modifiers changed from: private */
    public static final e0 G3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final z<List<TCGenericDevice>> I3(List<String> list, String str, List<TCGenericDevice> list2) {
        z<R> map = s1(list, str).map(new e(new TcDeviceIntegratedRepository$getDeviceFeatureInfo$2(this, list2)));
        kotlin.jvm.internal.f0.o(map, "private fun getDeviceFea…o(deviceList, it) }\n    }");
        return map;
    }

    /* access modifiers changed from: private */
    public static final List J3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (List) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final DeviceFeatureResult K3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (DeviceFeatureResult) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final DeviceInfoResult L3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (DeviceInfoResult) lVar.invoke(obj);
    }

    private final z<Pair<List<TCGenericDevice>, Integer>> M3(DeviceListPageParams deviceListPageParams) {
        z<R> flatMap = R3(deviceListPageParams).flatMap(new k(new TcDeviceIntegratedRepository$getDeviceListAndFeatureInfoByPage$3(this)));
        kotlin.jvm.internal.f0.o(flatMap, "private fun getDeviceLis…talNum) }\n        }\n    }");
        return flatMap;
    }

    /* access modifiers changed from: private */
    public final z<List<TCGenericDevice>> N3(DeviceListPageParams deviceListPageParams, int i10, int i11) {
        ArrayList arrayList = new ArrayList();
        int i12 = (i11 / i10) + 1;
        for (int i13 = 1; i13 < i12; i13++) {
            arrayList.add(M3(new DeviceListPageParams((String) null, deviceListPageParams.getIndex() + (i13 * i10), f43744j, deviceListPageParams.getDeviceTypeList())).map(new u(TcDeviceIntegratedRepository$getDeviceListAndFeatureInfoByPage$1.f43759a)));
        }
        z<List<TCGenericDevice>> defaultIfEmpty = z.mergeDelayError(arrayList, 2).reduce(new v()).N1().defaultIfEmpty(new ArrayList());
        kotlin.jvm.internal.f0.o(defaultIfEmpty, "mergeDelayError(observab…ultIfEmpty(arrayListOf())");
        return defaultIfEmpty;
    }

    /* access modifiers changed from: private */
    public static final List O3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (List) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final List P3(List list, List list2) {
        kotlin.jvm.internal.f0.p(list, "before");
        kotlin.jvm.internal.f0.p(list2, "current");
        list2.addAll(list);
        return list2;
    }

    /* access modifiers changed from: private */
    public static final e0 Q3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    private final z<DeviceListPageResult> R3(DeviceListPageParams deviceListPageParams) {
        z<DeviceListPageResult> map = z.fromCallable(new x(this)).flatMap(new y(new TcDeviceIntegratedRepository$getDeviceListByPage$2(this, deviceListPageParams))).map(new z(TcDeviceIntegratedRepository$getDeviceListByPage$3.f43760a));
        kotlin.jvm.internal.f0.o(map, "private fun getDeviceLis… .map { it.result }\n    }");
        return map;
    }

    /* access modifiers changed from: private */
    public static final String S3(TcDeviceIntegratedRepository tcDeviceIntegratedRepository) {
        kotlin.jvm.internal.f0.p(tcDeviceIntegratedRepository, "this$0");
        return tcDeviceIntegratedRepository.mAccountContext.g();
    }

    /* access modifiers changed from: private */
    public static final e0 T3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final DeviceListPageResult U3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (DeviceListPageResult) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final String V3(TcDeviceIntegratedRepository tcDeviceIntegratedRepository) {
        kotlin.jvm.internal.f0.p(tcDeviceIntegratedRepository, "this$0");
        return tcDeviceIntegratedRepository.mAccountContext.g();
    }

    /* access modifiers changed from: private */
    public static final e0 W3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final g X2(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (g) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final DeviceListPageResult X3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (DeviceListPageResult) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final DeviceOwnerInfoResult Y3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (DeviceOwnerInfoResult) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void a4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final z<List<String>> c4(String str) {
        z<R> map = I(str).map(new g(new TcDeviceIntegratedRepository$getDeviceUserNameList$1(str))).onErrorReturnItem(str).map(new h(new TcDeviceIntegratedRepository$getDeviceUserNameList$2(this)));
        kotlin.jvm.internal.f0.o(map, "private fun getDeviceUse…erAccountInfo(it) }\n    }");
        return map;
    }

    /* access modifiers changed from: private */
    public static final String d4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (String) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final List e4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (List) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final String f4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (String) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final List<String> h4(String str) {
        List<TCDeviceUserInfoBean> list;
        ArrayList arrayList = new ArrayList();
        if (!(str == null || str.length() == 0) && (list = this.f43749d.get(str)) != null) {
            for (TCDeviceUserInfoBean tCDeviceUserInfoBean : list) {
                if (tCDeviceUserInfoBean.getCloudUserName() != null) {
                    String cloudUserName = tCDeviceUserInfoBean.getCloudUserName();
                    kotlin.jvm.internal.f0.m(cloudUserName);
                    arrayList.add(cloudUserName);
                }
            }
        }
        return arrayList;
    }

    private final boolean i4(TCGenericDevice tCGenericDevice, List<TCGenericDevice> list) {
        if (tCGenericDevice.isMaster()) {
            return false;
        }
        for (TCGenericDevice next : list) {
            String deviceId = next.getDeviceId();
            com.tplink.apps.network.cloud.basic.model.device.a featureInfo = tCGenericDevice.getFeatureInfo();
            if (kotlin.jvm.internal.f0.g(deviceId, featureInfo != null ? featureInfo.getMasterDeviceId() : null) && !kotlin.jvm.internal.f0.g(next.getOemId(), tCGenericDevice.getOemId())) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public final List<TCGenericDevice> j4(List<TCGenericDevice> list, DeviceFeatureResult deviceFeatureResult) {
        for (TCGenericDevice tCGenericDevice : list) {
            tCGenericDevice.setFeatureInfo(H3(tCGenericDevice, deviceFeatureResult.getFeatureInfo().get(tCGenericDevice.getDeviceId())));
        }
        return list;
    }

    /* access modifiers changed from: private */
    public static final DeviceUnbindFeatureResult k4(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (DeviceUnbindFeatureResult) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void l4(String str, DeviceOwnerInfoResult deviceOwnerInfoResult) {
        if (str != null && deviceOwnerInfoResult != null) {
            TCDeviceOwnerInfoBean tCDeviceOwnerInfoBean = new TCDeviceOwnerInfoBean(deviceOwnerInfoResult);
            ArrayList<TCGenericDevice> arrayList = new ArrayList<>();
            for (Object next : this.f43752g) {
                TCGenericDevice tCGenericDevice = (TCGenericDevice) next;
                boolean z10 = true;
                if (!(tCGenericDevice.getDeviceId().length() > 0) || !kotlin.jvm.internal.f0.g(tCGenericDevice.getDeviceId(), str)) {
                    z10 = false;
                }
                if (z10) {
                    arrayList.add(next);
                }
            }
            for (TCGenericDevice ownerInfo : arrayList) {
                ownerInfo.setOwnerInfo(tCDeviceOwnerInfoBean);
                this.f43748c.put(str, tCDeviceOwnerInfoBean);
                if (this.f43750e.get(str) == null) {
                    this.f43750e.put(str, new f0());
                }
                f0 f0Var = this.f43750e.get(str);
                if (f0Var != null) {
                    f0Var.n(tCDeviceOwnerInfoBean);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public final void m4(String str, DeviceUserListResult deviceUserListResult) {
        ArrayList arrayList = new ArrayList();
        for (DeviceUserInfoResult next : deviceUserListResult.getUserList()) {
            kotlin.jvm.internal.f0.o(next, "deviceUserInfo");
            arrayList.add(new TCDeviceUserInfoBean(next));
        }
        ArrayList<TCGenericDevice> arrayList2 = new ArrayList<>();
        for (Object next2 : this.f43752g) {
            if (kotlin.jvm.internal.f0.g(((TCGenericDevice) next2).getDeviceId(), str)) {
                arrayList2.add(next2);
            }
        }
        for (TCGenericDevice tCGenericDevice : arrayList2) {
            tCGenericDevice.getUserInfo().clear();
            tCGenericDevice.getUserInfo().addAll(arrayList);
            tCGenericDevice.setMargin(deviceUserListResult.getMargin());
            this.f43749d.put(str, arrayList);
            if (this.f43751f.get(str) == null) {
                this.f43751f.put(str, new f0());
            }
            f0 f0Var = this.f43751f.get(str);
            if (f0Var != null) {
                f0Var.n(arrayList);
            }
        }
    }

    /* access modifiers changed from: private */
    public final void n4(List<String> list, String str) {
        if (list != null) {
            ArrayList<TCGenericDevice> arrayList = new ArrayList<>();
            for (Object next : this.f43752g) {
                if (list.contains(((TCGenericDevice) next).getDeviceId())) {
                    arrayList.add(next);
                }
            }
            for (TCGenericDevice tCGenericDevice : arrayList) {
                ArrayList arrayList2 = new ArrayList(tCGenericDevice.getUserInfo());
                boolean unused = z.I0(arrayList2, new TcDeviceIntegratedRepository$updateDeviceUserInfo$2$1(str));
                this.f43749d.put(tCGenericDevice.getDeviceId(), arrayList2);
                if (this.f43751f.get(tCGenericDevice.getDeviceId()) == null) {
                    this.f43751f.put(tCGenericDevice.getDeviceId(), new f0());
                }
                f0 f0Var = this.f43751f.get(tCGenericDevice.getDeviceId());
                if (f0Var != null) {
                    f0Var.n(arrayList2);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public final void o4(List<String> list) {
        if (list != null) {
            for (String next : list) {
                this.f43748c.remove(next);
                this.f43750e.remove(next);
            }
        }
    }

    /* access modifiers changed from: private */
    public final io.reactivex.a q3(String str, String str2, List<String> list) {
        io.reactivex.a ignoreElements = this.f43747b.x(this.mAccountContext.g(), new DeviceUsersParams(str, str2, list)).ignoreElements();
        kotlin.jvm.internal.f0.o(ignoreElements, "mDeviceApi.addDeviceUser…       ).ignoreElements()");
        return ignoreElements;
    }

    /* access modifiers changed from: private */
    public static final g r3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (g) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final io.reactivex.a s3(List<String> list, String str, String str2) {
        io.reactivex.a ignoreElements = this.f43747b.t(this.mAccountContext.g(), new DeviceUserBatchParams(list, str, str2)).ignoreElements();
        kotlin.jvm.internal.f0.o(ignoreElements, "mDeviceApi.batchAddDevic…       ).ignoreElements()");
        return ignoreElements;
    }

    /* access modifiers changed from: private */
    public static final g t3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (g) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final g u3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (g) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final Map<Pair<String, Integer>, List<String>> v3(List<? extends DeviceInfoResult> list, Map<Pair<String, Integer>, List<TCGenericDevice>> map) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        for (DeviceInfoResult tCGenericDevice : list) {
            TCGenericDevice tCGenericDevice2 = new TCGenericDevice(tCGenericDevice, (com.tplink.apps.network.cloud.basic.model.device.a) null, (b) null, 4, (u) null);
            Integer num = (Integer) hashMap.get(tCGenericDevice2.getAppServerUrl());
            String str = "";
            if (num == null) {
                num = 0;
                String appServerUrl = tCGenericDevice2.getAppServerUrl();
                if (appServerUrl == null) {
                    appServerUrl = str;
                }
                hashMap.put(appServerUrl, num);
            }
            String appServerUrl2 = tCGenericDevice2.getAppServerUrl();
            if (appServerUrl2 == null) {
                appServerUrl2 = str;
            }
            Pair pair = new Pair(appServerUrl2, num);
            List list2 = map.get(pair);
            if (list2 != null && list2.size() >= f43746l) {
                Integer valueOf = Integer.valueOf(num.intValue() + 1);
                String appServerUrl3 = tCGenericDevice2.getAppServerUrl();
                if (appServerUrl3 == null) {
                    appServerUrl3 = str;
                }
                hashMap.put(appServerUrl3, valueOf);
                String appServerUrl4 = tCGenericDevice2.getAppServerUrl();
                if (appServerUrl4 != null) {
                    str = appServerUrl4;
                }
                pair = new Pair(str, valueOf);
            }
            List list3 = map.get(pair);
            List list4 = (List) hashMap2.get(pair);
            if (list3 == null) {
                list3 = new ArrayList();
                map.put(pair, list3);
            }
            if (list4 == null) {
                list4 = new ArrayList();
                hashMap2.put(pair, list4);
            }
            list3.add(tCGenericDevice2);
            list4.add(tCGenericDevice2.getDeviceId());
        }
        return hashMap2;
    }

    private final z<List<TCGenericDevice>> w3(DeviceListPageParams deviceListPageParams) {
        z<R> N1 = A3(deviceListPageParams).map(new i(TcDeviceIntegratedRepository$getAllDeviceListAndFeatureInfo$2.f43755a)).reduce(new j()).N1();
        kotlin.jvm.internal.f0.o(N1, "getAllDeviceListAndFeatu…          .toObservable()");
        return N1;
    }

    /* access modifiers changed from: private */
    public static final List x3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (List) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final List y3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (List) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final List z3(List list, List list2) {
        kotlin.jvm.internal.f0.p(list, "before");
        kotlin.jvm.internal.f0.p(list2, "current");
        list2.addAll(list);
        return list2;
    }

    @NotNull
    public io.reactivex.a A(@Nullable String str, @NotNull String str2) {
        kotlin.jvm.internal.f0.p(str2, "dstDeviceId");
        io.reactivex.a flatMapCompletable = c4(str).flatMapCompletable(new m(new TcDeviceIntegratedRepository$addDeviceUsersToTargetDevice$1(this, str2)));
        kotlin.jvm.internal.f0.o(flatMapCompletable, "override fun addDeviceUs…    )\n            }\n    }");
        return flatMapCompletable;
    }

    @NotNull
    public List<String> G1(boolean z10) {
        ArrayList arrayList = new ArrayList();
        List<TCGenericDevice> list = this.f43752g;
        for (TCGenericDevice next : list) {
            if (!z10 || next.isMaster() || i4(next, list)) {
                arrayList.add(next.getDeviceId());
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public abstract com.tplink.apps.network.cloud.basic.model.device.a H3(@NotNull TCGenericDevice tCGenericDevice, @Nullable i iVar);

    @NotNull
    public z<CloudResult<DeviceUserListResult>> I(@Nullable String str) {
        z<CloudResult<DeviceUserListResult>> subscribeOn = this.f43747b.c(this.mAccountContext.g(), new DeviceInfoParams(str)).doOnNext(new c(new TcDeviceIntegratedRepository$getDeviceUserInfo$1(str, this))).subscribeOn(io.reactivex.schedulers.b.d());
        kotlin.jvm.internal.f0.o(subscribeOn, "override fun getDeviceUs…On(Schedulers.io())\n    }");
        return subscribeOn;
    }

    @NotNull
    public io.reactivex.a R1(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        io.reactivex.a ignoreElements = this.f43747b.n(this.mAccountContext.g(), new DeviceUserParams(str, str2, str3)).subscribeOn(io.reactivex.schedulers.b.d()).ignoreElements();
        kotlin.jvm.internal.f0.o(ignoreElements, "mDeviceApi.addDeviceUser…        .ignoreElements()");
        return ignoreElements;
    }

    @NotNull
    public io.reactivex.a U(@Nullable String str, @Nullable String str2) {
        f fVar = this.f43747b;
        if (str == null) {
            str = this.mAccountContext.g();
        }
        io.reactivex.a ignoreElements = fVar.p(str, new DeviceUnbindParams(str2, this.mAccountContext.d().getCloudUserName())).ignoreElements();
        kotlin.jvm.internal.f0.o(ignoreElements, "mDeviceApi.unbindDeviceW…       ).ignoreElements()");
        return ignoreElements;
    }

    @NotNull
    public z<DeviceInfoResult> W(@Nullable String str, @Nullable String str2) {
        z<R> map = this.f43747b.s(str, new DeviceInfoParams(str2)).map(new r(TcDeviceIntegratedRepository$getDeviceInfo$1.f43758a));
        kotlin.jvm.internal.f0.o(map, "mDeviceApi.getDeviceInfo…oResult?> -> obj.result }");
        return map;
    }

    @NotNull
    public z<DeviceOwnerInfoResult> X1(@Nullable String str) {
        z<R> map = this.f43747b.r(this.mAccountContext.g(), new DeviceInfoParams(str)).map(new s(new TcDeviceIntegratedRepository$getDeviceOwnerInfo$1(this, str)));
        kotlin.jvm.internal.f0.o(map, "override fun getDeviceOw…esult\n            }\n    }");
        return map;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final LiveData<TCDeviceOwnerInfoBean> Z3(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "deviceId");
        if (this.f43750e.get(str) == null) {
            this.f43750e.put(str, new f0());
        }
        f0 f0Var = this.f43750e.get(str);
        return f0Var != null ? f0Var : new f0();
    }

    @NotNull
    public io.reactivex.a b0(@Nullable List<String> list, @Nullable String str) {
        io.reactivex.a flatMapCompletable = z.just(this.mAccountContext.d().getCloudUserName()).flatMapCompletable(new f(new TcDeviceIntegratedRepository$batchAddDeviceUser$1(this, list, str)));
        kotlin.jvm.internal.f0.o(flatMapCompletable, "override fun batchAddDev…ccount!!)\n        }\n    }");
        return flatMapCompletable;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final LiveData<List<TCDeviceUserInfoBean>> b4(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "deviceId");
        if (this.f43751f.get(str) == null) {
            this.f43751f.put(str, new f0());
        }
        f0 f0Var = this.f43751f.get(str);
        return f0Var != null ? f0Var : new f0();
    }

    @NotNull
    public z<k<Map<String, TCGenericDevice>>> c1(@NotNull List<String> list) {
        kotlin.jvm.internal.f0.p(list, "supportDeviceTypes");
        return A3(new DeviceListPageParams((String) null, 0, f43744j, list));
    }

    @NotNull
    public io.reactivex.a e2(@Nullable String str, @Nullable String str2) {
        io.reactivex.a ignoreElements = this.f43747b.o(this.mAccountContext.g(), new DeviceUnbindParams(str, str2)).subscribeOn(io.reactivex.schedulers.b.d()).ignoreElements();
        kotlin.jvm.internal.f0.o(ignoreElements, "mDeviceApi.unbindDevice(…        .ignoreElements()");
        return ignoreElements;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final List<TCGenericDevice> g4() {
        return this.f43752g;
    }

    @NotNull
    public z<DeviceListPageResult> h1(@Nullable DeviceListPageParams deviceListPageParams) {
        z<DeviceListPageResult> map = z.fromCallable(new n(this)).flatMap(new o(new TcDeviceIntegratedRepository$getDeviceListByPageWithGzip$2(this, deviceListPageParams))).map(new p(TcDeviceIntegratedRepository$getDeviceListByPageWithGzip$3.f43761a));
        kotlin.jvm.internal.f0.o(map, "override fun getDeviceLi… .map { it.result }\n    }");
        return map;
    }

    @NotNull
    public z<String> j1(@Nullable String str) {
        z<R> map = this.f43747b.y(this.mAccountContext.g(), new DeviceWebTokenParams(str)).subscribeOn(io.reactivex.schedulers.b.d()).map(new a(TcDeviceIntegratedRepository$getDeviceWebToken$1.f43762a));
        kotlin.jvm.internal.f0.o(map, "mDeviceApi.getWebToken(m…lt.webToken\n            }");
        return map;
    }

    @NotNull
    public z<?> l0(@NotNull String str, boolean z10) {
        kotlin.jvm.internal.f0.p(str, "deviceId");
        z<?> flatMap = z.just(str).filter(new b0(new TcDeviceIntegratedRepository$getDeviceAccountInfoLazily$1(this))).flatMap(new b(new TcDeviceIntegratedRepository$getDeviceAccountInfoLazily$2(z10, this)));
        kotlin.jvm.internal.f0.o(flatMap, "override fun getDeviceAc…    }\n            }\n    }");
        return flatMap;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0015, code lost:
        if ((r0.length() == 0) != false) goto L_0x0017;
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public io.reactivex.a o(@org.jetbrains.annotations.Nullable java.util.List<java.lang.String> r5) {
        /*
            r4 = this;
            mb.d r0 = r4.mAccountContext
            com.tplink.cloud.context.TCAccountBean r0 = r0.d()
            java.lang.String r0 = r0.getEmail()
            if (r0 == 0) goto L_0x0017
            int r1 = r0.length()
            if (r1 != 0) goto L_0x0014
            r1 = 1
            goto L_0x0015
        L_0x0014:
            r1 = 0
        L_0x0015:
            if (r1 == 0) goto L_0x0021
        L_0x0017:
            mb.d r0 = r4.mAccountContext
            com.tplink.cloud.context.TCAccountBean r0 = r0.d()
            java.lang.String r0 = r0.getCloudUserName()
        L_0x0021:
            lb.f r1 = r4.f43747b
            mb.d r2 = r4.mAccountContext
            java.lang.String r2 = r2.g()
            com.tplink.cloud.bean.device.params.DeviceUserRoleParams r3 = new com.tplink.cloud.bean.device.params.DeviceUserRoleParams
            r3.<init>(r5, r0)
            io.reactivex.z r0 = r1.v(r2, r3)
            com.tplink.apps.network.cloud.basic.repo.device.TcDeviceIntegratedRepository$abandonDeviceUserRole$1 r1 = new com.tplink.apps.network.cloud.basic.repo.device.TcDeviceIntegratedRepository$abandonDeviceUserRole$1
            r1.<init>(r4, r5)
            com.tplink.apps.network.cloud.basic.repo.device.a0 r5 = new com.tplink.apps.network.cloud.basic.repo.device.a0
            r5.<init>(r1)
            io.reactivex.a r5 = r0.flatMapCompletable(r5)
            io.reactivex.h0 r0 = io.reactivex.schedulers.b.d()
            io.reactivex.a r5 = r5.N0(r0)
            java.lang.String r0 = "override fun abandonDevi…On(Schedulers.io())\n    }"
            kotlin.jvm.internal.f0.o(r5, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.cloud.basic.repo.device.TcDeviceIntegratedRepository.o(java.util.List):io.reactivex.a");
    }

    @NotNull
    public io.reactivex.a o0(@Nullable List<String> list, @Nullable String str) {
        io.reactivex.a flatMapCompletable = this.f43747b.l(this.mAccountContext.g(), new DeviceUserBatchParams(list, this.mAccountContext.d().getCloudUserName(), str)).flatMapCompletable(new q(new TcDeviceIntegratedRepository$batchRemoveDeviceUser$1(this, list, str)));
        kotlin.jvm.internal.f0.o(flatMapCompletable, "override fun batchRemove…omplete()\n        }\n    }");
        return flatMapCompletable;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public String p4(@Nullable String str) {
        return str;
    }

    @NotNull
    public z<DeviceFeatureResult> s1(@Nullable List<String> list, @Nullable String str) {
        z<R> map = this.f43747b.C(this.mAccountContext.g(), new DeviceFeatureParams(str, list)).map(new t(TcDeviceIntegratedRepository$getDeviceFeatureInfo$1.f43757a));
        kotlin.jvm.internal.f0.o(map, "mDeviceApi.getDeviceFeat…      ).map { it.result }");
        return map;
    }

    @NotNull
    public z<DeviceUnbindFeatureResult> t0(@Nullable List<String> list) {
        z<R> subscribeOn = this.f43747b.a(this.mAccountContext.g(), new DeviceFeatureParams(this.mAccountContext.d().getCloudUserName(), list)).map(new l(TcDeviceIntegratedRepository$unbindDeviceListWithFeatureInfo$1.f43763a)).subscribeOn(io.reactivex.schedulers.b.d());
        kotlin.jvm.internal.f0.o(subscribeOn, "mDeviceApi.unbindDeviceL…scribeOn(Schedulers.io())");
        return subscribeOn;
    }

    @NotNull
    public io.reactivex.a v1(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        io.reactivex.a ignoreElements = this.f43747b.f(str, new DeviceAliasParams(str2, str3)).ignoreElements();
        kotlin.jvm.internal.f0.o(ignoreElements, "mDeviceApi.setAlias(devi…        .ignoreElements()");
        return ignoreElements;
    }

    @NotNull
    public z<List<TCGenericDevice>> y0(@NotNull List<String> list) {
        kotlin.jvm.internal.f0.p(list, "supportDeviceTypes");
        z<R> map = w3(new DeviceListPageParams((String) null, 0, f43744j, list)).map(new d(TcDeviceIntegratedRepository$getAllDeviceListAndFeatureInfo$1.f43754a));
        kotlin.jvm.internal.f0.o(map, "getAllDeviceListAndFeatu…    ).map { it.toList() }");
        return map;
    }

    @NotNull
    public io.reactivex.a z0(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        io.reactivex.a ignoreElements = this.f43747b.A(this.mAccountContext.g(), new DeviceUserParams(str, str2, str3)).subscribeOn(io.reactivex.schedulers.b.d()).ignoreElements();
        kotlin.jvm.internal.f0.o(ignoreElements, "mDeviceApi.removeDeviceU…        .ignoreElements()");
        return ignoreElements;
    }
}
