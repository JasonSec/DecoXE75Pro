package com.tplink.apps.network.cloud.nbu.repo.homecare;

import android.content.Context;
import androidx.lifecycle.f0;
import com.tplink.apps.network.cloud.nbu.model.homecare.DpiAppIconBean;
import com.tplink.apps.network.cloud.nbu.model.homecare.DpiAppIconInfo;
import com.tplink.apps.network.cloud.nbu.model.homecare.DpiAppIconParams;
import com.tplink.apps.network.cloud.nbu.model.homecare.DpiAppNameBean;
import com.tplink.apps.network.cloud.nbu.model.homecare.DpiAppNameInfo;
import com.tplink.apps.network.cloud.nbu.repo.AbstractNbuCloudStoreRepository;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.nbu.bean.homecare.AppInfoBean;
import com.tplink.nbu.bean.homecare.AppInfoListResult;
import com.tplink.nbu.bean.homecare.AppInfoPageParams;
import com.tplink.nbu.bean.homecare.AppInfoParams;
import com.tplink.nbu.bean.homecare.AppNameBean;
import com.tplink.nbu.bean.homecare.MessageConfigBean;
import com.tplink.nbu.bean.homecare.MessageConfigParams;
import com.tplink.nbu.bean.homecare.TransitionFirmwareParams;
import gm.l;
import io.reactivex.e0;
import io.reactivex.g;
import io.reactivex.q;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import kotlin.p;
import mb.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 \\2\u00020\u00012\u00020\u0002:\u0001]B\u0017\u0012\u0006\u0010W\u001a\u00020V\u0012\u0006\u0010Y\u001a\u00020X¢\u0006\u0004\bZ\u0010[J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0014\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002J\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002J7\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00150\u0018H\u0002J\u0010\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001aH\u0002J$\u0010\"\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u001d2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020 0\u001fH\u0002J\u0010\u0010$\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u0015H\u0002J\b\u0010%\u001a\u00020\u0003H\u0002J\u000e\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u0014H\u0002J\b\u0010(\u001a\u00020\u0003H\u0002J\b\u0010)\u001a\u00020\u0003H\u0014J\b\u0010+\u001a\u00020*H\u0016J\u000e\u0010,\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016J\u001c\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u00142\u0006\u0010-\u001a\u00020\u0007H\u0016J*\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u00142\u0006\u0010-\u001a\u00020\u00072\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016J\u0016\u00102\u001a\b\u0012\u0004\u0012\u0002010\u00142\u0006\u0010-\u001a\u00020\u0007H\u0016J\"\u00103\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\u001f0\u00142\u0006\u0010-\u001a\u00020\u0007H\u0016J\"\u00105\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u0002040\u001f0\u00142\u0006\u0010\u001b\u001a\u00020\u001aH\u0016J*\u0010:\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014\"\u0004\b\u0000\u001062\u0006\u00107\u001a\u00020\u00072\u000e\u00109\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u000108J#\u0010<\u001a\u00020\u0003\"\u0004\b\u0000\u001062\u0006\u00107\u001a\u00020\u00072\u0006\u0010;\u001a\u00028\u0000¢\u0006\u0004\b<\u0010=J\u0012\u0010?\u001a\u0004\u0018\u00010>2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016J\u0012\u0010A\u001a\u0004\u0018\u00010@2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016R\u001b\u0010F\u001a\u00020*8BX\u0002¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER0\u0010K\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n0Gj\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n`H8\u0002X\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u001a\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00070L8\u0002X\u0004¢\u0006\u0006\n\u0004\bM\u0010NR0\u0010P\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u0002040Gj\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u000204`H8\u0002X\u0004¢\u0006\u0006\n\u0004\b+\u0010JR\u0014\u0010S\u001a\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010U\u001a\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\bT\u0010R¨\u0006^"}, d2 = {"Lcom/tplink/apps/network/cloud/nbu/repo/homecare/NbuHomeCareIntegratedRepository;", "Lcom/tplink/apps/network/cloud/nbu/repo/AbstractNbuCloudStoreRepository;", "Lcom/tplink/apps/network/cloud/nbu/repo/homecare/a;", "Lkotlin/d1;", "w3", "Ljava/util/Locale;", "locale", "", "y3", "", "Lcom/tplink/nbu/bean/homecare/MessageConfigBean;", "messageConfigList", "C3", "", "version", "Lio/reactivex/a;", "h3", "from", "page", "pageSize", "Lio/reactivex/z;", "Lcom/tplink/nbu/bean/homecare/AppInfoListResult;", "k3", "(ILjava/lang/Integer;II)Lio/reactivex/z;", "Lio/reactivex/q;", "t3", "Landroid/content/Context;", "context", "s3", "Lcom/tplink/apps/network/cloud/nbu/model/homecare/DpiAppIconBean;", "iconBean", "", "Lcom/tplink/apps/network/cloud/nbu/model/homecare/DpiAppNameBean;", "appNameMap", "J3", "result", "z3", "g3", "", "u3", "A3", "onCleared", "Lae/g;", "h", "G0", "deviceId", "x1", "messageConfigs", "f0", "", "m", "M1", "Lcom/tplink/nbu/bean/homecare/AppInfoBean;", "I1", "R", "key", "Ljava/lang/Class;", "resultTypeClass", "v3", "data", "B3", "(Ljava/lang/String;Ljava/lang/Object;)V", "Lcom/tplink/apps/network/cloud/nbu/model/homecare/DpiAppIconInfo;", "n3", "Lcom/tplink/apps/network/cloud/nbu/model/homecare/DpiAppNameInfo;", "o3", "e", "Lkotlin/p;", "p3", "()Lae/g;", "mHomeCareApi", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "f", "Ljava/util/HashMap;", "mMessageConfigMap", "Landroidx/lifecycle/f0;", "g", "Landroidx/lifecycle/f0;", "mDeviceHomeCareUpgradeEvent", "mDpiAppInfoMap", "i", "Ljava/lang/String;", "mHomeCareNbuCloudUrl", "j", "mHomeCareTransitionCloudUrl", "Lmb/d;", "accountContext", "Lcom/tplink/apps/network/cloud/basic/repo/a;", "cloudCacheStore", "<init>", "(Lmb/d;Lcom/tplink/apps/network/cloud/basic/repo/a;)V", "k", "a", "cloud_release"}, k = 1, mv = {1, 7, 1})
public class NbuHomeCareIntegratedRepository extends AbstractNbuCloudStoreRepository implements a {
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public static final a f43959k = new a((u) null);
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public static final String f43960l = "nbu_home_care_cloud_url";
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public static final String f43961m = "nbu_home_care_transition_cloud_url";
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public static final String f43962n = "nbuHomeCareCloud";
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    public static final String f43963o = "messageConfigList";
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private static final String f43964p = "extraTagAppIcon";
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private static final String f43965q = "appIconUpdateTimestamp";
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private static final List<String> f43966r = CollectionsKt__CollectionsKt.M("AR", "BO", "CL", "CO", "CR", "DO", "EC", "SV", "GT", "HN", "MX", "NI", "PA", "PY", "PE", "PR", "UY", "VE", "US");
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final p f43967e = r.a(new NbuHomeCareIntegratedRepository$mHomeCareApi$2(this));
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final HashMap<Integer, MessageConfigBean> f43968f = new HashMap<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public final f0<String> f43969g = new f0<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public final HashMap<Integer, AppInfoBean> f43970h = new HashMap<>();
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final String f43971i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final String f43972j;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\u0004¨\u0006\u000f"}, d2 = {"Lcom/tplink/apps/network/cloud/nbu/repo/homecare/NbuHomeCareIntegratedRepository$a;", "", "", "EXTRA_TAG_DPI_APP_ICON", "Ljava/lang/String;", "EXTRA_TAG_DPI_APP_ICON_UPDATE_TIMESTAMP", "EXTRA_TAG_MESSAGE_CONFIG", "", "LATIN_AMERICA_LOCALE", "Ljava/util/List;", "MODULE_TAG", "NBU_HOME_CARE_CLOUD_URL", "NBU_HOME_CARE_TRANSITION_CLOUD_URL", "<init>", "()V", "cloud_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NbuHomeCareIntegratedRepository(@NotNull d dVar, @NotNull com.tplink.apps.network.cloud.basic.repo.a aVar) {
        super(dVar, aVar);
        kotlin.jvm.internal.f0.p(dVar, "accountContext");
        kotlin.jvm.internal.f0.p(aVar, "cloudCacheStore");
        Object obj = this.mAccountContext.i().i().get("nbu_home_care_cloud_url");
        String str = "";
        this.f43971i = (String) (obj == null ? str : obj);
        Object obj2 = this.mAccountContext.i().i().get(f43961m);
        this.f43972j = obj2 != null ? obj2 : str;
        w3();
    }

    private final void A3() {
        A2().e(f43965q, Long.valueOf(System.currentTimeMillis()));
    }

    /* access modifiers changed from: private */
    public final List<MessageConfigBean> C3(List<? extends MessageConfigBean> list) {
        String cloudUserName;
        for (MessageConfigBean messageConfigBean : list) {
            this.f43968f.put(Integer.valueOf(messageConfigBean.getMessageConfigType()), messageConfigBean);
        }
        TCAccountBean d10 = this.mAccountContext.d();
        if (!(d10 == null || (cloudUserName = d10.getCloudUserName()) == null)) {
            if (cloudUserName.length() > 0) {
                H2(cloudUserName + '_' + cloudUserName, f43962n, f43963o, new ArrayList(this.f43968f.values()));
            }
        }
        return list;
    }

    /* access modifiers changed from: private */
    public static final boolean D3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    /* access modifiers changed from: private */
    public static final Integer E3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (Integer) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final Integer F3(NbuHomeCareIntegratedRepository nbuHomeCareIntegratedRepository, Context context) {
        kotlin.jvm.internal.f0.p(nbuHomeCareIntegratedRepository, "this$0");
        kotlin.jvm.internal.f0.p(context, "$context");
        nbuHomeCareIntegratedRepository.s3(context);
        nbuHomeCareIntegratedRepository.g3();
        return 1;
    }

    /* access modifiers changed from: private */
    public static final g G3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (g) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final HashMap H3(NbuHomeCareIntegratedRepository nbuHomeCareIntegratedRepository) {
        kotlin.jvm.internal.f0.p(nbuHomeCareIntegratedRepository, "this$0");
        return nbuHomeCareIntegratedRepository.f43970h;
    }

    /* access modifiers changed from: private */
    public static final Map I3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (Map) lVar.invoke(obj);
    }

    private final void J3(DpiAppIconBean dpiAppIconBean, Map<Integer, DpiAppNameBean> map) {
        DpiAppIconParams appIcons = dpiAppIconBean.getAppIcons();
        AppInfoBean appInfoBean = new AppInfoBean(dpiAppIconBean.getAppId(), "", 1);
        if (appIcons.getAndroid() != null) {
            appInfoBean.setAppIconUrl(appIcons.getAndroid());
        }
        ArrayList arrayList = new ArrayList();
        DpiAppNameBean dpiAppNameBean = map.get(Integer.valueOf(dpiAppIconBean.getAppId()));
        if ((dpiAppNameBean != null ? dpiAppNameBean.getNameMap() : null) != null) {
            for (Map.Entry next : dpiAppNameBean.getNameMap().entrySet()) {
                arrayList.add(new AppNameBean((String) next.getKey(), (String) next.getValue()));
            }
        }
        appInfoBean.setLocalAppNames(arrayList);
        this.f43970h.put(Integer.valueOf(dpiAppIconBean.getAppId()), appInfoBean);
    }

    /* access modifiers changed from: private */
    public static final List K3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (List) lVar.invoke(obj);
    }

    private final void g3() {
        String cloudUserName;
        TCAccountBean d10 = this.mAccountContext.d();
        if (d10 != null && (cloudUserName = d10.getCloudUserName()) != null) {
            if (cloudUserName.length() > 0) {
                z2(cloudUserName + '_' + cloudUserName, f43962n, f43964p);
            }
        }
    }

    /* access modifiers changed from: private */
    public final io.reactivex.a h3(int i10) {
        io.reactivex.a s02 = u3().flatMap(new d(new NbuHomeCareIntegratedRepository$fetchAppIconRemote$1(this, i10))).doOnNext(new e(new NbuHomeCareIntegratedRepository$fetchAppIconRemote$2(this))).ignoreElements().s0();
        kotlin.jvm.internal.f0.o(s02, "private fun fetchAppIcon… .onErrorComplete()\n    }");
        return s02;
    }

    /* access modifiers changed from: private */
    public static final e0 i3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void j3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final z<AppInfoListResult> k3(int i10, Integer num, int i11, int i12) {
        z<R> subscribeOn = p3().u(this.f43971i, new AppInfoParams(i10, new AppInfoPageParams(i11, i12, num))).flatMap(new c(new NbuHomeCareIntegratedRepository$fetchAppIconRemoteByPage$1(this, i10, i12))).subscribeOn(b.d());
        kotlin.jvm.internal.f0.o(subscribeOn, "private fun fetchAppIcon…On(Schedulers.io())\n    }");
        return subscribeOn;
    }

    /* access modifiers changed from: private */
    public static final e0 l3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 m3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    private final ae.g p3() {
        Object value = this.f43967e.getValue();
        kotlin.jvm.internal.f0.o(value, "<get-mHomeCareApi>(...)");
        return (ae.g) value;
    }

    /* access modifiers changed from: private */
    public static final List q3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (List) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 r3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    private final void s3(Context context) {
        if (!(!this.f43970h.isEmpty())) {
            HashMap hashMap = new HashMap();
            DpiAppIconInfo n32 = n3(context);
            DpiAppNameInfo o32 = o3(context);
            List<DpiAppIconBean> list = null;
            if ((o32 != null ? o32.getDpiAppNameBeanList() : null) != null) {
                for (DpiAppNameBean next : o32.getDpiAppNameBeanList()) {
                    hashMap.put(Integer.valueOf(next.getAppId()), next);
                }
            }
            if (n32 != null) {
                list = n32.getIconList();
            }
            if (list != null) {
                for (DpiAppIconBean J3 : n32.getIconList()) {
                    J3(J3, hashMap);
                }
            }
        }
    }

    private final q<AppInfoListResult> t3() {
        String str;
        q<R> qVar;
        TCAccountBean d10 = this.mAccountContext.d();
        if (d10 == null) {
            q<AppInfoListResult> X = q.X();
            kotlin.jvm.internal.f0.o(X, "empty()");
            return X;
        }
        String cloudUserName = d10.getCloudUserName();
        if (cloudUserName != null) {
            if (!(cloudUserName.length() == 0)) {
                qVar = B2(cloudUserName + '_' + cloudUserName, f43962n, f43964p, AppInfoListResult.class).S0();
                str = "loadFromDatabase(\n      …      ).onErrorComplete()";
                kotlin.jvm.internal.f0.o(qVar, str);
                return qVar;
            }
        }
        qVar = q.X();
        str = "{\n            Maybe.empty()\n        }";
        kotlin.jvm.internal.f0.o(qVar, str);
        return qVar;
    }

    private final z<Long> u3() {
        return A2().f(f43965q, 0L);
    }

    private final void w3() {
        TCAccountBean d10;
        String cloudUserName;
        if (this.f43968f.isEmpty() && (d10 = this.mAccountContext.d()) != null && (cloudUserName = d10.getCloudUserName()) != null) {
            if (!(cloudUserName.length() == 0)) {
                this.f43968f.clear();
                C2(cloudUserName + '_' + cloudUserName, f43962n, f43963o, MessageConfigBean.class).V(new g(new NbuHomeCareIntegratedRepository$loadMessageConfigCache$1(this))).o1();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void x3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final String y3(Locale locale) {
        if (locale == null) {
            return null;
        }
        String language = locale.getLanguage();
        if (!u.K1("es", language, true)) {
            return u.K1("iw", language, true) ? "he" : u.K1("zh", language, true) ? "zh-Hant" : language;
        }
        String country = locale.getCountry();
        List<String> list = f43966r;
        kotlin.jvm.internal.f0.o(country, "formatCountry");
        Locale locale2 = Locale.getDefault();
        kotlin.jvm.internal.f0.o(locale2, "getDefault()");
        String upperCase = country.toUpperCase(locale2);
        kotlin.jvm.internal.f0.o(upperCase, "this as java.lang.String).toUpperCase(locale)");
        return list.contains(upperCase) ? "es-419" : language;
    }

    /* access modifiers changed from: private */
    public final void z3(AppInfoListResult appInfoListResult) {
        String cloudUserName;
        TCAccountBean d10 = this.mAccountContext.d();
        if (!(d10 == null || (cloudUserName = d10.getCloudUserName()) == null)) {
            if (cloudUserName.length() > 0) {
                H2(cloudUserName + '_' + cloudUserName, f43962n, f43964p, appInfoListResult);
            }
        }
        A3();
    }

    public final <R> void B3(@NotNull String str, R r10) {
        kotlin.jvm.internal.f0.p(str, "key");
        H2("", f43962n, str, r10);
    }

    @NotNull
    public List<MessageConfigBean> G0() {
        Collection<MessageConfigBean> values = this.f43968f.values();
        kotlin.jvm.internal.f0.o(values, "mMessageConfigMap.values");
        return CollectionsKt___CollectionsKt.Q5(values);
    }

    @NotNull
    public z<Map<Integer, AppInfoBean>> I1(@NotNull Context context) {
        kotlin.jvm.internal.f0.p(context, "context");
        z<Map<Integer, AppInfoBean>> subscribeOn = t3().a0(new i(NbuHomeCareIntegratedRepository$updateAppIconListIfNeed$1.f43974a)).x0(new j(new NbuHomeCareIntegratedRepository$updateAppIconListIfNeed$2(this))).v1(q.m0(new k(this, context))).e0(new l(new NbuHomeCareIntegratedRepository$updateAppIconListIfNeed$4(this))).o(z.fromCallable(new m(this))).map(new n(NbuHomeCareIntegratedRepository$updateAppIconListIfNeed$6.f43975a)).subscribeOn(b.d());
        kotlin.jvm.internal.f0.o(subscribeOn, "override fun updateAppIc…On(Schedulers.io())\n    }");
        return subscribeOn;
    }

    @NotNull
    public z<Map<String, Integer>> M1(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "deviceId");
        z<R> subscribeOn = p3().E(this.f43971i, str, y3(Locale.getDefault())).flatMap(new b(NbuHomeCareIntegratedRepository$getDeviceComponents$1.f43973a)).subscribeOn(b.d());
        kotlin.jvm.internal.f0.o(subscribeOn, "mHomeCareApi.getDeviceCo…scribeOn(Schedulers.io())");
        return subscribeOn;
    }

    @NotNull
    public z<List<MessageConfigBean>> f0(@NotNull String str, @NotNull List<? extends MessageConfigBean> list) {
        kotlin.jvm.internal.f0.p(str, "deviceId");
        kotlin.jvm.internal.f0.p(list, "messageConfigs");
        z<R> subscribeOn = p3().r(this.f43971i, new MessageConfigParams(list, str)).map(new f(new NbuHomeCareIntegratedRepository$updateMessageConfig$1(this))).subscribeOn(b.d());
        kotlin.jvm.internal.f0.o(subscribeOn, "override fun updateMessa…On(Schedulers.io())\n    }");
        return subscribeOn;
    }

    @NotNull
    public ae.g h() {
        return p3();
    }

    @NotNull
    public z<Boolean> m(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "deviceId");
        z<R> subscribeOn = p3().z(this.f43972j, new TransitionFirmwareParams(str)).flatMap(new o(new NbuHomeCareIntegratedRepository$getTransitionFirmwareInfo$1(this, str))).subscribeOn(b.d());
        kotlin.jvm.internal.f0.o(subscribeOn, "override fun getTransiti…On(Schedulers.io())\n    }");
        return subscribeOn;
    }

    @Nullable
    public DpiAppIconInfo n3(@NotNull Context context) {
        kotlin.jvm.internal.f0.p(context, "context");
        return null;
    }

    @Nullable
    public DpiAppNameInfo o3(@NotNull Context context) {
        kotlin.jvm.internal.f0.p(context, "context");
        return null;
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        this.f43968f.clear();
        super.onCleared();
    }

    @NotNull
    public final <R> z<R> v3(@NotNull String str, @Nullable Class<R> cls) {
        kotlin.jvm.internal.f0.p(str, "key");
        z<R> N1 = B2("", f43962n, str, cls).N1();
        kotlin.jvm.internal.f0.o(N1, "loadFromDatabase(\"\", MOD…TypeClass).toObservable()");
        return N1;
    }

    @NotNull
    public z<List<MessageConfigBean>> x1(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "deviceId");
        z<R> subscribeOn = p3().j(this.f43971i, str).map(new h(new NbuHomeCareIntegratedRepository$getMessageConfig$1(this))).subscribeOn(b.d());
        kotlin.jvm.internal.f0.o(subscribeOn, "override fun getMessageC…On(Schedulers.io())\n    }");
        return subscribeOn;
    }
}
