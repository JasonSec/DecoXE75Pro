package com.tplink.apps.network.cloud.nbu.repo.isp;

import ae.m;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.network.cloud.basic.model.account.AccountCacheInfo;
import com.tplink.apps.network.cloud.basic.repo.account.TcAccountIntegratedRepository;
import com.tplink.apps.network.cloud.nbu.repo.AbstractNbuCloudStoreRepository;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.cloud.define.EnumAccountStatus;
import com.tplink.nbu.bean.provider.DeviceBindBean;
import com.tplink.nbu.bean.provider.DeviceBindParams;
import com.tplink.nbu.bean.provider.DeviceBindResult;
import com.tplink.nbu.bean.provider.DeviceBindStatusParams;
import com.tplink.nbu.bean.provider.DeviceBindStatusResult;
import com.tplink.nbu.bean.provider.IspContactInfoResult;
import com.tplink.nbu.bean.provider.IspPpTouFaqUrlResult;
import com.tplink.nbu.bean.provider.IspSpeedTestConfigResult;
import com.tplink.nbu.bean.provider.LoginResult;
import com.tplink.nbu.bean.provider.SpeedTestConfigParams;
import com.tplink.nbu.exception.NbuCloudException;
import ga.b;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import kotlin.p;
import mb.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 g2\u00020\u00012\u00020\u0002:\u0001,B\u0017\u0012\u0006\u0010b\u001a\u00020a\u0012\u0006\u0010d\u001a\u00020c¢\u0006\u0004\be\u0010fJ\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J \u0010\f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002J\b\u0010\r\u001a\u00020\u0003H\u0002J \u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J0\u0010\u0019\u001a\u00020\u00182\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00140\u00132\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00140\u0016H\u0002J0\u0010\u001b\u001a\u00020\u001a2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00140\u00132\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00140\u0016H\u0002J<\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00140\u00162\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00140\u00162\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0016H\u0002J\b\u0010\u001f\u001a\u00020\u000bH\u0002J\b\u0010 \u001a\u00020\u000bH\u0002J\b\u0010!\u001a\u00020\u000bH\u0002J\u0010\u0010$\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\"H\u0002J\u001e\u0010&\u001a\u00020\u000b2\u0014\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0016H\u0002J\u001c\u0010'\u001a\u00020\u000b2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00140\u0016H\u0002J\u001c\u0010(\u001a\u00020\u000b2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00140\u0016H\u0002J\u001c\u0010)\u001a\u00020\u000b2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00140\u0016H\u0002J\b\u0010*\u001a\u00020\u000bH\u0014J\b\u0010+\u001a\u00020\u001aH\u0016J\b\u0010,\u001a\u00020\u001aH\u0016J\u001a\u0010.\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00160-H\u0016J\u0012\u0010/\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0012\u00101\u001a\u00020\u000b2\b\u00100\u001a\u0004\u0018\u00010\"H\u0016J\u000e\u00102\u001a\b\u0012\u0004\u0012\u00020\u00100\u0005H\u0016J\"\u00104\u001a\b\u0012\u0004\u0012\u0002030\u00052\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00140\u0016H\u0016J\u001c\u00108\u001a\b\u0012\u0004\u0012\u0002070\u00052\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u000305H\u0016J6\u00109\u001a\b\u0012\u0004\u0012\u0002030\u00052\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00140\u00162\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00140\u0016H\u0016J\u0018\u0010<\u001a\u00020;2\u0006\u0010:\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0016\u0010>\u001a\b\u0012\u0004\u0012\u00020=0\u00052\u0006\u0010:\u001a\u00020\u0003H\u0016J\u0016\u0010@\u001a\b\u0012\u0004\u0012\u00020?0\u00052\u0006\u0010:\u001a\u00020\u0003H\u0016J\u0016\u0010B\u001a\b\u0012\u0004\u0012\u00020A0\u00052\u0006\u0010:\u001a\u00020\u0003H\u0016R&\u0010F\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00160C8\u0002X\u0004¢\u0006\u0006\n\u0004\bD\u0010ER0\u0010K\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030Gj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`H8\u0002X\u0004¢\u0006\u0006\n\u0004\bI\u0010JR0\u0010M\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060Gj\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006`H8\u0002X\u0004¢\u0006\u0006\n\u0004\bL\u0010JR\u001c\u0010Q\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100N8\u0002X\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010S\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u0010RR\u001b\u0010Y\u001a\u00020T8BX\u0002¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u0014\u0010]\u001a\u00020Z8\u0002X\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010`\u001a\u00020\u00038\u0002X\u0004¢\u0006\u0006\n\u0004\b^\u0010_¨\u0006h"}, d2 = {"Lcom/tplink/apps/network/cloud/nbu/repo/isp/NbuProviderIntegratedRepository;", "Lcom/tplink/apps/network/cloud/nbu/repo/AbstractNbuCloudStoreRepository;", "Lcom/tplink/apps/network/cloud/nbu/repo/isp/o;", "", "networkId", "Lio/reactivex/z;", "Lga/a;", "D3", "ispLogoUrl", "Lokhttp3/u;", "headers", "Lkotlin/d1;", "N3", "A3", "cloudUserName", "cloudPassword", "Lcom/tplink/nbu/bean/provider/LoginResult;", "loginResult", "L3", "", "Lcom/tplink/nbu/bean/provider/DeviceBindBean;", "bindDeviceMap", "", "allDeviceMap", "Lcom/tplink/nbu/bean/provider/DeviceBindParams;", "p3", "", "C3", "deviceBindMap", "deviceBindStatusMap", "o3", "F3", "r3", "q3", "", "t", "B3", "statusResult", "M3", "J3", "K3", "I3", "onCleared", "d2", "a", "Landroidx/lifecycle/LiveData;", "C", "w1", "throwable", "a2", "Q", "Lcom/tplink/nbu/bean/provider/DeviceBindResult;", "i", "", "deviceIdList", "Lcom/tplink/nbu/bean/provider/DeviceBindStatusResult;", "c2", "k0", "deviceId", "Lio/reactivex/a;", "U1", "Lcom/tplink/nbu/bean/provider/IspContactInfoResult;", "O", "Lcom/tplink/nbu/bean/provider/IspPpTouFaqUrlResult;", "n", "Lcom/tplink/nbu/bean/provider/IspSpeedTestConfigResult;", "s0", "Landroidx/lifecycle/f0;", "e", "Landroidx/lifecycle/f0;", "mDeviceBindStatusData", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "f", "Ljava/util/HashMap;", "mDeviceBindStatusMap", "g", "mIspLogoMap", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent2;", "h", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent2;", "mLoginResultEvent", "Lcom/tplink/nbu/bean/provider/LoginResult;", "mProviderAccountInfo", "Lae/m;", "j", "Lkotlin/p;", "y3", "()Lae/m;", "mProviderApi", "Ljava/util/concurrent/atomic/AtomicBoolean;", "k", "Ljava/util/concurrent/atomic/AtomicBoolean;", "mQuickBinding", "l", "Ljava/lang/String;", "mProviderCloudUrl", "Lmb/d;", "accountContext", "Lcom/tplink/apps/network/cloud/basic/repo/a;", "cloudCacheStore", "<init>", "(Lmb/d;Lcom/tplink/apps/network/cloud/basic/repo/a;)V", "m", "cloud_release"}, k = 1, mv = {1, 7, 1})
public class NbuProviderIntegratedRepository extends AbstractNbuCloudStoreRepository implements o {
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public static final a f43991m = new a((u) null);
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public static final String f43992n = "nbu_provider_cloud_url";
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private static final String f43993o = "'New network_'MM/dd_HH:mm";
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private static final String f43994p = "ispLogoInfo";
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private static final String f43995q = "ispLogoInfoBean";
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private static final String f43996r = "login_account_isp_role";
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final f0<Map<String, String>> f43997e = new f0<>();
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final HashMap<String, String> f43998f = new HashMap<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public final HashMap<String, ga.a> f43999g = new HashMap<>();
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final SingleLiveEvent2<LoginResult> f44000h = new SingleLiveEvent2<>((Object) null, 1, (u) null);
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private LoginResult f44001i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final p f44002j = r.a(new NbuProviderIntegratedRepository$mProviderApi$2(this));
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final AtomicBoolean f44003k = new AtomicBoolean(false);
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final String f44004l;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004¨\u0006\u000b"}, d2 = {"Lcom/tplink/apps/network/cloud/nbu/repo/isp/NbuProviderIntegratedRepository$a;", "", "", "EXTRA_TAG_ISP_LOGO", "Ljava/lang/String;", "LOGIN_ACCOUNT_ISP_ROLE", "MODULE_TAG", "NBU_PROVIDER_CLOUD_URL", "NEW_NETWORK_NAME_FORMAT", "<init>", "()V", "cloud_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NbuProviderIntegratedRepository(@NotNull d dVar, @NotNull com.tplink.apps.network.cloud.basic.repo.a aVar) {
        super(dVar, aVar);
        kotlin.jvm.internal.f0.p(dVar, "accountContext");
        kotlin.jvm.internal.f0.p(aVar, "cloudCacheStore");
        String str = this.mAccountContext.i().i().get(f43992n);
        this.f44004l = (String) (str == null ? "" : str);
    }

    /* access modifiers changed from: private */
    public final String A3() {
        LoginResult loginResult = this.f44001i;
        String regionUrl = loginResult != null ? loginResult.getRegionUrl() : null;
        return regionUrl == null ? this.f44004l : regionUrl;
    }

    /* access modifiers changed from: private */
    public final void B3(Throwable th2) {
        if ((th2 instanceof NbuCloudException) && ((NbuCloudException) th2).getStatus() == 401) {
            F3();
        }
    }

    private final boolean C3(Map<String, DeviceBindBean> map, Map<String, ? extends DeviceBindBean> map2) {
        boolean z10 = true;
        for (Map.Entry next : map2.entrySet()) {
            String str = (String) next.getKey();
            DeviceBindBean deviceBindBean = (DeviceBindBean) next.getValue();
            String str2 = this.f43998f.get(str);
            if (kotlin.jvm.internal.f0.g(DeviceBindStatusResult.DeviceBindStatus.OCCUPIED, str2)) {
                map.remove(str);
            } else {
                if (kotlin.jvm.internal.f0.g(DeviceBindStatusResult.DeviceBindStatus.BIND, str2)) {
                    if (z10) {
                        z10 = false;
                    }
                    if (map.containsKey(str)) {
                    }
                } else {
                    if (!kotlin.jvm.internal.f0.g(DeviceBindStatusResult.DeviceBindStatus.BINDING, str2)) {
                        if (str2 != null) {
                        }
                    }
                    if (map.containsKey(str)) {
                    }
                }
                map.put(str, deviceBindBean);
            }
        }
        return z10;
    }

    private final z<ga.a> D3(String str) {
        z<ga.a> flatMap = z.just(str).flatMap(new a(new NbuProviderIntegratedRepository$loadIspLogoCache$1(this, str)));
        kotlin.jvm.internal.f0.o(flatMap, "private fun loadIspLogoC…    }\n            }\n    }");
        return flatMap;
    }

    /* access modifiers changed from: private */
    public static final e0 E3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    private final void F3() {
        TCAccountBean d10 = this.mAccountContext.d();
        d10.setPassword((String) null);
        d10.setToken((String) null);
        this.mAccountContext.k(d10);
        q3();
        r3();
    }

    /* access modifiers changed from: private */
    public static final e0 G3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void H3(NbuProviderIntegratedRepository nbuProviderIntegratedRepository) {
        kotlin.jvm.internal.f0.p(nbuProviderIntegratedRepository, "this$0");
        nbuProviderIntegratedRepository.f44003k.compareAndSet(true, false);
    }

    /* access modifiers changed from: private */
    public final void I3(Map<String, ? extends DeviceBindBean> map) {
        for (String next : map.keySet()) {
            if (kotlin.jvm.internal.f0.g(DeviceBindStatusResult.DeviceBindStatus.BINDING, this.f43998f.get(next))) {
                this.f43998f.remove(next);
            }
        }
        this.f43997e.n(this.f43998f);
    }

    /* access modifiers changed from: private */
    public final void J3(Map<String, ? extends DeviceBindBean> map) {
        for (String next : map.keySet()) {
            String str = this.f43998f.get(next);
            if (str == null || kotlin.jvm.internal.f0.g(str, DeviceBindStatusResult.DeviceBindStatus.NOT_BIND)) {
                this.f43998f.put(next, DeviceBindStatusResult.DeviceBindStatus.BINDING);
            }
        }
        this.f43997e.n(this.f43998f);
    }

    /* access modifiers changed from: private */
    public final void K3(Map<String, ? extends DeviceBindBean> map) {
        for (String next : map.keySet()) {
            String str = this.f43998f.get(next);
            if (str == null || kotlin.jvm.internal.f0.g(str, DeviceBindStatusResult.DeviceBindStatus.BINDING)) {
                this.f43998f.put(next, DeviceBindStatusResult.DeviceBindStatus.BIND);
            }
        }
        this.f43997e.n(this.f43998f);
    }

    /* access modifiers changed from: private */
    public final void L3(String str, String str2, LoginResult loginResult) {
        this.f44001i = loginResult;
        TCAccountBean d10 = this.mAccountContext.d();
        LoginResult.UserInfo info = loginResult.getInfo();
        String str3 = null;
        d10.setEmail(info != null ? info.getEmail() : null);
        if (u.K1(str, info != null ? info.getEmail() : null, true)) {
            if (info != null) {
                str3 = info.getEmail();
            }
            d10.setCloudUserName(str3);
        } else {
            d10.setCloudUserName(str);
        }
        d10.setPassword(str2);
        d10.setAccountStatus(EnumAccountStatus.ACCOUNT_STATUS_NORMAL);
        this.mAccountContext.k(d10);
        A2().e(f43996r, Integer.valueOf(loginResult.getIspRole()));
        this.f44000h.n(loginResult);
    }

    /* access modifiers changed from: private */
    public final void M3(Map<String, String> map) {
        if (map != null) {
            this.f43998f.putAll(map);
        }
        this.f43997e.n(this.f43998f);
    }

    /* access modifiers changed from: private */
    public final void N3(String str, String str2, okhttp3.u uVar) {
        String cloudUserName;
        ga.a aVar = this.f43999g.get(str);
        if (aVar == null) {
            aVar = new ga.a((String) null, (String) null, (String) null, 0, 15, (u) null);
        }
        aVar.l(str2);
        aVar.k(uVar.d("ETag"));
        aVar.m(uVar.d("Last-Modified"));
        aVar.n(System.currentTimeMillis() / ((long) 1000));
        this.f43999g.put(str, aVar);
        TCAccountBean d10 = this.mAccountContext.d();
        if (d10 != null && (cloudUserName = d10.getCloudUserName()) != null) {
            if (!(cloudUserName.length() == 0)) {
                b bVar = new b((HashMap) null, 1, (u) null);
                bVar.d().clear();
                bVar.d().putAll(this.f43999g);
                H2(cloudUserName + '_' + cloudUserName, f43994p, f43995q, bVar);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void l3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void m3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void n3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final Map<String, DeviceBindBean> o3(Map<String, ? extends DeviceBindBean> map, Map<String, String> map2) {
        HashMap hashMap = new HashMap();
        for (Map.Entry next : map.entrySet()) {
            String str = (String) next.getKey();
            DeviceBindBean deviceBindBean = (DeviceBindBean) next.getValue();
            String str2 = map2.get(str);
            if (str2 == null || kotlin.jvm.internal.f0.g(str2, DeviceBindStatusResult.DeviceBindStatus.NOT_BIND)) {
                hashMap.put(str, deviceBindBean);
            }
        }
        return hashMap;
    }

    private final DeviceBindParams p3(Map<String, DeviceBindBean> map, Map<String, ? extends DeviceBindBean> map2) {
        return C3(map, map2) ? new DeviceBindParams(new ArrayList(map.values()), pd.a.f(f43993o)) : new DeviceBindParams(new ArrayList(map.values()));
    }

    private final void q3() {
        this.f44001i = null;
        A2().e(f43996r, -1);
        this.f43998f.clear();
    }

    private final void r3() {
        TcAccountIntegratedRepository.a aVar = TcAccountIntegratedRepository.f43623e;
        String str = (String) F2(aVar.c(), "");
        if (!xd.b.i(str)) {
            AccountCacheInfo accountCacheInfo = (AccountCacheInfo) rd.b.a().n(str, AccountCacheInfo.class);
            accountCacheInfo.setCloudPassword("");
            accountCacheInfo.setToken("");
            accountCacheInfo.setRefreshToken("");
            accountCacheInfo.setAppServerUrl("");
            accountCacheInfo.setRiskDetected(0);
            accountCacheInfo.getAppServerMap().clear();
            J2(aVar.c(), rd.b.a().z(accountCacheInfo));
        }
    }

    /* access modifiers changed from: private */
    public static final io.reactivex.a s3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (io.reactivex.a) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final boolean t3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    /* access modifiers changed from: private */
    public static final e0 u3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void v3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final LoginResult w3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (LoginResult) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void x3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final m y3() {
        Object value = this.f44002j.getValue();
        kotlin.jvm.internal.f0.o(value, "<get-mProviderApi>(...)");
        return (m) value;
    }

    /* access modifiers changed from: private */
    public static final IspSpeedTestConfigResult z3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (IspSpeedTestConfigResult) lVar.invoke(obj);
    }

    @NotNull
    public LiveData<Map<String, String>> C() {
        return this.f43997e;
    }

    @NotNull
    public z<IspContactInfoResult> O(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "deviceId");
        z<IspContactInfoResult> subscribeOn = y3().d(A3(), str).subscribeOn(io.reactivex.schedulers.b.d());
        kotlin.jvm.internal.f0.o(subscribeOn, "mProviderApi.getIspConta…scribeOn(Schedulers.io())");
        return subscribeOn;
    }

    @NotNull
    public z<LoginResult> Q() {
        z<R> doOnNext = y3().g(this.f44004l).subscribeOn(io.reactivex.schedulers.b.d()).map(new c(NbuProviderIntegratedRepository$getIspUserInfo$1.f44006a)).doOnNext(new d(new NbuProviderIntegratedRepository$getIspUserInfo$2(this)));
        kotlin.jvm.internal.f0.o(doOnNext, "override fun getIspUserI…    )\n            }\n    }");
        return doOnNext;
    }

    @NotNull
    public io.reactivex.a U1(@NotNull String str, @NotNull String str2) {
        kotlin.jvm.internal.f0.p(str, "deviceId");
        kotlin.jvm.internal.f0.p(str2, "networkId");
        io.reactivex.a ignoreElements = D3(str2).filter(new l(NbuProviderIntegratedRepository$downloadIspLogo$1.f44005a)).flatMap(new m(new NbuProviderIntegratedRepository$downloadIspLogo$2(this, str))).subscribeOn(io.reactivex.schedulers.b.d()).map(new b(new NbuProviderIntegratedRepository$downloadIspLogo$3(this, str2))).ignoreElements();
        kotlin.jvm.internal.f0.o(ignoreElements, "override fun downloadIsp… }.ignoreElements()\n    }");
        return ignoreElements;
    }

    public boolean a() {
        LoginResult loginResult = this.f44001i;
        if (loginResult == null) {
            return false;
        }
        kotlin.jvm.internal.f0.m(loginResult);
        if (loginResult.getIspRole() != 0) {
            LoginResult loginResult2 = this.f44001i;
            kotlin.jvm.internal.f0.m(loginResult2);
            if (1 != loginResult2.getIspRole()) {
                return false;
            }
        }
        return true;
    }

    public void a2(@Nullable Throwable th2) {
        q3();
        this.f44000h.n(null);
    }

    @NotNull
    public z<DeviceBindStatusResult> c2(@NotNull List<String> list) {
        kotlin.jvm.internal.f0.p(list, "deviceIdList");
        z<DeviceBindStatusResult> doOnNext = y3().c(A3(), new DeviceBindStatusParams(list)).doOnNext(new i(new NbuProviderIntegratedRepository$getDeviceBindStatus$1(this)));
        kotlin.jvm.internal.f0.o(doOnNext, "override fun getDeviceBi…t.report)\n        }\n    }");
        return doOnNext;
    }

    public boolean d2() {
        return this.f44001i != null;
    }

    @NotNull
    public z<DeviceBindResult> i(@NotNull Map<String, ? extends DeviceBindBean> map) {
        z<R> zVar;
        String str;
        kotlin.jvm.internal.f0.p(map, "allDeviceMap");
        if (!a() || !this.f44003k.compareAndSet(false, true)) {
            zVar = z.empty();
            str = "empty()";
        } else {
            zVar = c2(new ArrayList(map.keySet())).flatMap(new j(new NbuProviderIntegratedRepository$quickBindDevices$1(this, map))).doFinally(new k(this));
            str = "override fun quickBindDe… Observable.empty()\n    }";
        }
        kotlin.jvm.internal.f0.o(zVar, str);
        return zVar;
    }

    @NotNull
    public z<DeviceBindResult> k0(@NotNull Map<String, ? extends DeviceBindBean> map, @NotNull Map<String, ? extends DeviceBindBean> map2) {
        kotlin.jvm.internal.f0.p(map, "bindDeviceMap");
        kotlin.jvm.internal.f0.p(map2, "allDeviceMap");
        z<DeviceBindResult> doOnError = y3().b(A3(), p3(u0.J0(map), map2)).doOnSubscribe(new f(new NbuProviderIntegratedRepository$bindDevices$1(this, map))).doOnNext(new g(new NbuProviderIntegratedRepository$bindDevices$2(this, map))).doOnError(new h(new NbuProviderIntegratedRepository$bindDevices$3(this, map)));
        kotlin.jvm.internal.f0.o(doOnError, "override fun bindDevices…hrowable)\n        }\n    }");
        return doOnError;
    }

    @NotNull
    public z<IspPpTouFaqUrlResult> n(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "deviceId");
        z<IspPpTouFaqUrlResult> subscribeOn = y3().e(A3(), str).subscribeOn(io.reactivex.schedulers.b.d());
        kotlin.jvm.internal.f0.o(subscribeOn, "mProviderApi.getPpTouFaq…scribeOn(Schedulers.io())");
        return subscribeOn;
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        this.f43998f.clear();
    }

    @NotNull
    public z<IspSpeedTestConfigResult> s0(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "deviceId");
        z<R> map = y3().i(this.f44004l, new SpeedTestConfigParams(str)).subscribeOn(io.reactivex.schedulers.b.d()).map(new e(NbuProviderIntegratedRepository$getSpeedTestConfig$1.f44007a));
        kotlin.jvm.internal.f0.o(map, "mProviderApi.getSpeedTes…     result\n            }");
        return map;
    }

    @Nullable
    public String w1(@NotNull String str) {
        ga.a aVar;
        kotlin.jvm.internal.f0.p(str, "networkId");
        if (!a() && (aVar = this.f43999g.get(str)) != null) {
            return aVar.h();
        }
        return null;
    }
}
