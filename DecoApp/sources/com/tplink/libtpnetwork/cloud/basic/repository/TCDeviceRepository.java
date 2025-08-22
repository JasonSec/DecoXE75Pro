package com.tplink.libtpnetwork.cloud.basic.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.r0;
import com.google.gson.Gson;
import com.google.gson.i;
import com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice;
import com.tplink.apps.network.cloud.basic.model.device.mesh.TCMeshDeviceFeatureInfoBean;
import com.tplink.apps.network.cloud.basic.repo.device.TcDeviceIntegratedRepository;
import com.tplink.cloud.bean.device.result.DeviceFeatureResult;
import com.tplink.cloud.bean.device.result.DeviceInfoResult;
import com.tplink.libtpnetwork.cloud.CloudDataStore;
import com.tplink.libtpnetwork.cloud.basic.bean.DeviceFeatureBean;
import com.tplink.libtpnetwork.cloud.basic.device.TCDeviceOwnerInfoBean;
import com.tplink.libtpnetwork.cloud.basic.device.TCDeviceUserInfoBean;
import com.tplink.libtpnetwork.cloud.basic.device.TCMeshDeviceBean;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceNicknameType;
import gm.p;
import io.reactivex.q;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.text.Regex;
import mb.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 $2\u00020\u0001:\u0001%B\u001b\b\u0007\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\b\b\u0002\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014J\u0014\u0010\n\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014J\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u0016\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f2\u0006\u0010\u000e\u001a\u00020\bJ\u001c\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000b0\u000f2\u0006\u0010\u000e\u001a\u00020\bJ\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u000b0\u0014J\u0014\u0010\u0018\u001a\u00020\u00172\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u000bJ\u000e\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\bJ\u0014\u0010\u001b\u001a\u00020\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u000bJ\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u000b¨\u0006&"}, d2 = {"Lcom/tplink/libtpnetwork/cloud/basic/repository/TCDeviceRepository;", "Lcom/tplink/apps/network/cloud/basic/repo/device/TcDeviceIntegratedRepository;", "Lcom/tplink/apps/network/cloud/basic/model/device/TCGenericDevice;", "device", "Lcom/google/gson/i;", "jsonElement", "Lcom/tplink/apps/network/cloud/basic/model/device/a;", "H3", "", "nickname", "p4", "", "Lcom/tplink/libtpnetwork/cloud/basic/device/TCMeshDeviceBean;", "x4", "deviceId", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/libtpnetwork/cloud/basic/device/TCDeviceOwnerInfoBean;", "v4", "Lcom/tplink/libtpnetwork/cloud/basic/device/TCDeviceUserInfoBean;", "w4", "Lio/reactivex/z;", "y4", "cloudDeviceList", "Lkotlin/d1;", "D4", "A4", "deviceIds", "B4", "deviceIdListWithCloudData", "u4", "Lmb/d;", "accountContext", "Lcom/tplink/apps/network/cloud/basic/repo/a;", "dataStore", "<init>", "(Lmb/d;Lcom/tplink/apps/network/cloud/basic/repo/a;)V", "m", "a", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TCDeviceRepository extends TcDeviceIntegratedRepository {
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private static final a f56014m = new a((u) null);
    @NotNull
    @Deprecated

    /* renamed from: n  reason: collision with root package name */
    private static final String f56015n = "module_cloud_devices";
    @NotNull
    @Deprecated

    /* renamed from: o  reason: collision with root package name */
    private static final String f56016o = "device_list_info";
    @NotNull
    @Deprecated

    /* renamed from: p  reason: collision with root package name */
    private static final String f56017p = "device_feature";

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\t"}, d2 = {"Lcom/tplink/libtpnetwork/cloud/basic/repository/TCDeviceRepository$a;", "", "", "EXTRA_TAG_DEVICE_FEATURE_INFO", "Ljava/lang/String;", "EXTRA_TAG_DEVICE_LIST_INFO", "MODULE_TAG", "<init>", "()V", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1})
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\b\u0010\u0007\u001a\n \u0002*\u0004\u0018\u00018\u00018\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"X", "Y", "kotlin.jvm.PlatformType", "it", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;", "androidx/lifecycle/s0$a", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class b<I, O> implements m.a {
        public final TCDeviceOwnerInfoBean apply(com.tplink.apps.network.cloud.basic.model.device.TCDeviceOwnerInfoBean tCDeviceOwnerInfoBean) {
            com.tplink.apps.network.cloud.basic.model.device.TCDeviceOwnerInfoBean tCDeviceOwnerInfoBean2 = tCDeviceOwnerInfoBean;
            if (tCDeviceOwnerInfoBean2 != null) {
                return n.o(tCDeviceOwnerInfoBean2);
            }
            return null;
        }
    }

    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\b\u0010\u0007\u001a\n \u0002*\u0004\u0018\u00018\u00018\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"X", "Y", "kotlin.jvm.PlatformType", "it", "apply", "(Ljava/lang/Object;)Ljava/lang/Object;", "androidx/lifecycle/s0$a", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class c<I, O> implements m.a {
        public final List<? extends TCDeviceUserInfoBean> apply(List<? extends com.tplink.apps.network.cloud.basic.model.device.TCDeviceUserInfoBean> list) {
            List list2 = list;
            if (list2 == null) {
                return null;
            }
            Iterable<com.tplink.apps.network.cloud.basic.model.device.TCDeviceUserInfoBean> iterable = list2;
            ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
            for (com.tplink.apps.network.cloud.basic.model.device.TCDeviceUserInfoBean c10 : iterable) {
                arrayList.add(n.p(c10));
            }
            return arrayList;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TCDeviceRepository(@NotNull d dVar) {
        this(dVar, (com.tplink.apps.network.cloud.basic.repo.a) null, 2, (u) null);
        f0.p(dVar, "accountContext");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TCDeviceRepository(@NotNull d dVar, @NotNull com.tplink.apps.network.cloud.basic.repo.a aVar) {
        super(dVar, aVar);
        f0.p(dVar, "accountContext");
        f0.p(aVar, "dataStore");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TCDeviceRepository(d dVar, com.tplink.apps.network.cloud.basic.repo.a aVar, int i10, u uVar) {
        this(dVar, (i10 & 2) != 0 ? new CloudDataStore(dVar) : aVar);
    }

    /* access modifiers changed from: private */
    public static final d1 C4(p pVar, Object obj, Object obj2) {
        f0.p(pVar, "$tmp0");
        return (d1) pVar.invoke(obj, obj2);
    }

    /* access modifiers changed from: private */
    public static final List z4(p pVar, Object obj, Object obj2) {
        f0.p(pVar, "$tmp0");
        return (List) pVar.invoke(obj, obj2);
    }

    public final void A4(@NotNull String str) {
        f0.p(str, "deviceId");
        B4(u.l(str));
    }

    public final void B4(@NotNull List<String> list) {
        f0.p(list, "deviceIds");
        q.c2(n2(this.mAccountContext.d().getCloudUserName(), f56015n, f56016o, DeviceInfoResult.class), m2(this.mAccountContext.d().getCloudUserName(), f56015n, f56017p, DeviceFeatureResult.class), new l(new TCDeviceRepository$removeCloudDeviceCache$1(list, this))).t1(io.reactivex.schedulers.b.d()).o1();
    }

    public final void D4(@NotNull List<TCGenericDevice> list) {
        f0.p(list, "cloudDeviceList");
        ArrayList arrayList = new ArrayList();
        DeviceFeatureResult deviceFeatureResult = new DeviceFeatureResult();
        Gson a10 = rd.b.a();
        for (TCGenericDevice next : list) {
            arrayList.add(next.toDeviceInfo());
            if (next.getFeatureInfo() instanceof TCMeshDeviceFeatureInfoBean) {
                Map<String, i> featureInfo = deviceFeatureResult.getFeatureInfo();
                f0.o(featureInfo, "deviceFeatureResult.featureInfo");
                String deviceId = next.getDeviceId();
                com.tplink.apps.network.cloud.basic.model.device.a featureInfo2 = next.getFeatureInfo();
                f0.n(featureInfo2, "null cannot be cast to non-null type com.tplink.apps.network.cloud.basic.model.device.mesh.TCMeshDeviceFeatureInfoBean");
                featureInfo.put(deviceId, a10.G(((TCMeshDeviceFeatureInfoBean) featureInfo2).getDeviceFeature()));
            }
        }
        s2(this.mAccountContext.d().getCloudUserName(), f56015n, f56016o, arrayList);
        s2(this.mAccountContext.d().getCloudUserName(), f56015n, f56017p, deviceFeatureResult);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public com.tplink.apps.network.cloud.basic.model.device.a H3(@NotNull TCGenericDevice tCGenericDevice, @Nullable i iVar) {
        f0.p(tCGenericDevice, com.tplink.tpm5.component.quicksetup.view.common.c.N);
        DeviceFeatureBean deviceFeatureBean = (DeviceFeatureBean) rd.b.a().i(iVar, DeviceFeatureBean.class);
        tCGenericDevice.setDisplayName(p4(tCGenericDevice.getDeviceNickname()));
        f0.o(deviceFeatureBean, "deviceFeature");
        TCMeshDeviceFeatureInfoBean tCMeshDeviceFeatureInfoBean = new TCMeshDeviceFeatureInfoBean(n.e(deviceFeatureBean), tCGenericDevice);
        List<TCGenericDevice> list = tCMeshDeviceFeatureInfoBean.slaveDeviceList;
        if (list != null) {
            for (TCGenericDevice tCGenericDevice2 : list) {
                tCGenericDevice2.setDisplayName(p4(tCGenericDevice2.getDeviceNickname()));
            }
        }
        return tCMeshDeviceFeatureInfoBean;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public String p4(@Nullable String str) {
        String p42 = super.p4(str);
        if (!(str == null || str.length() == 0)) {
            EnumDeviceNicknameType fromString = EnumDeviceNicknameType.fromString(str);
            if (fromString != null) {
                p42 = EnumDeviceNicknameType.fromType(fromString);
            } else if (new Regex("^([A-Za-z0-9+/]{4})*([A-Za-z0-9+/]{4}|[A-Za-z0-9+/]{3}=|[A-Za-z0-9+/]{2}==)$").matches(str)) {
                p42 = xd.a.a(p42);
            }
        }
        return EnumDeviceNicknameType.getCustomNicknameWithoutMagic(p42);
    }

    @NotNull
    public final List<String> u4(@NotNull List<String> list) {
        f0.p(list, "deviceIdListWithCloudData");
        ArrayList arrayList = new ArrayList();
        for (TCMeshDeviceBean deviceId : x4()) {
            String deviceId2 = deviceId.getDeviceId();
            f0.o(deviceId2, "deviceBean.deviceId");
            arrayList.add(deviceId2);
        }
        arrayList.retainAll(list);
        return arrayList;
    }

    @NotNull
    public final LiveData<TCDeviceOwnerInfoBean> v4(@NotNull String str) {
        f0.p(str, "deviceId");
        LiveData<TCDeviceOwnerInfoBean> b10 = r0.b(Z3(str), new b());
        f0.o(b10, "crossinline transform: (…p(this) { transform(it) }");
        return b10;
    }

    @NotNull
    public final LiveData<List<TCDeviceUserInfoBean>> w4(@NotNull String str) {
        f0.p(str, "deviceId");
        LiveData<List<TCDeviceUserInfoBean>> b10 = r0.b(b4(str), new c());
        f0.o(b10, "crossinline transform: (…p(this) { transform(it) }");
        return b10;
    }

    @NotNull
    public final List<TCMeshDeviceBean> x4() {
        Iterable<TCGenericDevice> g42 = g4();
        ArrayList arrayList = new ArrayList(v.Z(g42, 10));
        for (TCGenericDevice d10 : g42) {
            arrayList.add(n.q(d10));
        }
        return arrayList;
    }

    @NotNull
    public final z<List<TCGenericDevice>> y4() {
        z<R> N1 = q.c2(n2(this.mAccountContext.d().getCloudUserName(), f56015n, f56016o, DeviceInfoResult.class), m2(this.mAccountContext.d().getCloudUserName(), f56015n, f56017p, DeviceFeatureResult.class), new m(new TCDeviceRepository$loadCloudDeviceListCache$1(this))).N1();
        f0.o(N1, "fun loadCloudDeviceListC…   }.toObservable()\n    }");
        return N1;
    }
}
