package com.tplink.apps.feature.nat.ipmacbinding.viewmodel;

import androidx.core.app.FrameMetricsAggregator;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.nat.ipmacbinding.model.IpMacBindingClient;
import com.tplink.apps.data.nat.ipmacbinding.model.IpMacBindingItem;
import com.tplink.apps.data.nat.ipmacbinding.model.IpMacBindingListInfo;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.feature.nat.ipmacbinding.bean.IpMacBindingCategoryBean;
import dagger.hilt.android.lifecycle.HiltViewModel;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 ^2\u00020\u0001:\u0001_B\u0019\b\u0007\u0012\u0006\u0010[\u001a\u00020Z\u0012\u0006\u0010;\u001a\u000208¢\u0006\u0004\b\\\u0010]J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0002J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006H\u0002J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0006\u0010\u0011\u001a\u00020\u0004J\u000e\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u000fJ\u0006\u0010\u0014\u001a\u00020\u0004J\u0014\u0010\u0015\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006J\u0014\u0010\u0016\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006J\u000e\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\rJ\u001a\u0010\u001b\u001a\u00020\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0007J\u0018\u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00060\u001d0\u001cJ\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\u0006J\u0006\u0010!\u001a\u00020 J\u0006\u0010\"\u001a\u00020\u000fJ\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u001cJ\u0006\u0010%\u001a\u00020#J\u001c\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\u000e\b\u0002\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006J\u000e\u0010)\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u000fJ\u000e\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u001cJ\u0010\u0010,\u001a\u00020\u000f2\b\u0010+\u001a\u0004\u0018\u00010\rJ\u0010\u0010-\u001a\u00020\u000f2\b\u0010+\u001a\u0004\u0018\u00010\rJ\u0010\u0010.\u001a\u00020\u000f2\b\u0010+\u001a\u0004\u0018\u00010\rJ\u000e\u0010/\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rJ\u0006\u00101\u001a\u000200J&\u00103\u001a\u00020\u000f2\b\u0010+\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u00102\u001a\u0004\u0018\u00010\rJ\u001a\u00106\u001a\u00020\u000f2\b\u00104\u001a\u0004\u0018\u00010\u00072\b\u00105\u001a\u0004\u0018\u00010\u0007J\u0006\u00107\u001a\u00020 R\u0014\u0010;\u001a\u0002088\u0002X\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010?\u001a\u00020<8\u0002X\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u001b\u0010E\u001a\u00020@8BX\u0002¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0016\u0010G\u001a\u00020 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bF\u00107R\u0016\u0010I\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bH\u0010)R\u0016\u0010K\u001a\u00020\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u0010)R\u0016\u0010N\u001a\u0002008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u001e\u0010R\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0O8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010U\u001a\u00020#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u001a\u0010Y\u001a\b\u0012\u0004\u0012\u00020#0V8\u0002X\u0004¢\u0006\u0006\n\u0004\bW\u0010X¨\u0006`"}, d2 = {"Lcom/tplink/apps/feature/nat/ipmacbinding/viewmodel/IpMacBindingViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "Lio/reactivex/a;", "completable", "Lkotlin/d1;", "a0", "", "Lcom/tplink/apps/data/nat/ipmacbinding/model/IpMacBindingItem;", "list", "Lcom/tplink/apps/feature/nat/ipmacbinding/bean/IpMacBindingCategoryBean;", "e0", "Lcom/tplink/apps/data/nat/ipmacbinding/model/IpMacBindingClient;", "x", "", "mac", "", "L", "V", "enable", "Y", "B", "u", "v", "key", "U", "oldItem", "newItem", "f0", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/apps/extensions/resource/k;", "C", "w", "", "G", "T", "Lb8/a;", "E", "D", "clientList", "z", "isCustom", "Z", "H", "ip", "O", "N", "M", "P", "Ls5/b;", "F", "originIp", "R", "originParams", "newParams", "Q", "I", "Lz5/a;", "c", "Lz5/a;", "ipMacBindingRepository", "Lkotlin/text/Regex;", "d", "Lkotlin/text/Regex;", "macRegex", "Lio/reactivex/disposables/a;", "e", "Lkotlin/p;", "y", "()Lio/reactivex/disposables/a;", "compositeDisposable", "f", "maxRules", "g", "isClientSubtitleExpand", "h", "isCustomSubtitleExpand", "i", "Ls5/b;", "ipRange", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent2;", "j", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent2;", "modifyIpMacBindingItemEvent", "k", "Lb8/a;", "ipMacBindingDisplayBean", "Landroidx/lifecycle/d0;", "l", "Landroidx/lifecycle/d0;", "ipMacBindingDisplayInfoLiveData", "Landroidx/lifecycle/m0;", "stateHandle", "<init>", "(Landroidx/lifecycle/m0;Lz5/a;)V", "m", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class IpMacBindingViewModel extends BaseSavedStateViewModel {
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public static final a f32666m = new a((u) null);

    /* renamed from: n  reason: collision with root package name */
    private static final int f32667n = 17;

    /* renamed from: o  reason: collision with root package name */
    private static final int f32668o = 16;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private static final String f32669p = "00-00-00-00-00-00";
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private static final String f32670q = "FF-FF-FF-FF-FF-FF";

    /* renamed from: r  reason: collision with root package name */
    private static final int f32671r = 128;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final z5.a f32672c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Regex f32673d = new Regex("^([\\da-fA-F]{2}-){5}([\\da-fA-F]{2}$)");
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final p f32674e = r.a(IpMacBindingViewModel$compositeDisposable$2.f32682a);
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public int f32675f = 128;

    /* renamed from: g  reason: collision with root package name */
    private boolean f32676g = true;

    /* renamed from: h  reason: collision with root package name */
    private boolean f32677h = true;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public s5.b f32678i = new s5.b((String) null, (String) null, 3, (u) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public SingleLiveEvent2<Boolean> f32679j = new SingleLiveEvent2<>((Object) null, 1, (u) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public b8.a f32680k = new b8.a(false, false, false, (Integer) null, (List) null, 31, (u) null);
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final d0<b8.a> f32681l;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004¨\u0006\r"}, d2 = {"Lcom/tplink/apps/feature/nat/ipmacbinding/viewmodel/IpMacBindingViewModel$a;", "", "", "DEFAULT_MAX_RULES_COUNT", "I", "HEX_NUM", "", "INVALID_MAC_F", "Ljava/lang/String;", "INVALID_MAC_ZERO", "STANDARD_MAC_LENGTH", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u0010\b\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/b$b", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class b<T> implements Comparator {
        public final int compare(T t10, T t11) {
            return b.g(((IpMacBindingItem) t10).getName(), ((IpMacBindingItem) t11).getName());
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u0010\b\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/b$b", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class c<T> implements Comparator {
        public final int compare(T t10, T t11) {
            return b.g(((IpMacBindingItem) t10).getMac(), ((IpMacBindingItem) t11).getMac());
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public IpMacBindingViewModel(@NotNull m0 m0Var, @NotNull z5.a aVar) {
        super(m0Var);
        f0.p(m0Var, "stateHandle");
        f0.p(aVar, "ipMacBindingRepository");
        this.f32672c = aVar;
        d0<b8.a> d0Var = new d0<>();
        d0Var.r(aVar.d(), new f(new IpMacBindingViewModel$ipMacBindingDisplayInfoLiveData$1$1(this, d0Var)));
        d0Var.r(aVar.a(), new g(new IpMacBindingViewModel$ipMacBindingDisplayInfoLiveData$1$2(this, d0Var)));
        this.f32681l = d0Var;
    }

    public static /* synthetic */ List A(IpMacBindingViewModel ipMacBindingViewModel, List<IpMacBindingClient> list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = ipMacBindingViewModel.x();
        }
        return ipMacBindingViewModel.z(list);
    }

    /* access modifiers changed from: private */
    public static final void J(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void K(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final boolean L(String str) {
        return Integer.parseInt((String) StringsKt__StringsKt.T4(str, new String[]{"-"}, false, 0, 6, (Object) null).get(0), 16) % 2 != 0;
    }

    public static /* synthetic */ boolean S(IpMacBindingViewModel ipMacBindingViewModel, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str3 = null;
        }
        return ipMacBindingViewModel.R(str, str2, str3);
    }

    /* access modifiers changed from: private */
    public static final e0 W(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void X(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void a0(io.reactivex.a aVar) {
        y().b(aVar.R(new a(new IpMacBindingViewModel$subscribeCommonModifyObservable$1(this))).M(new b(this)).O(new c(new IpMacBindingViewModel$subscribeCommonModifyObservable$3(this))).N0(io.reactivex.schedulers.b.d()).J0());
    }

    /* access modifiers changed from: private */
    public static final void b0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void c0(IpMacBindingViewModel ipMacBindingViewModel) {
        f0.p(ipMacBindingViewModel, "this$0");
        ipMacBindingViewModel.f32679j.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public static final void d0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final List<IpMacBindingCategoryBean> e0(List<IpMacBindingItem> list) {
        ArrayList arrayList = new ArrayList();
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            arrayList.add(new IpMacBindingCategoryBean(true, false, false, false, false, false, false, false, 0, (IpMacBindingItem) null, 1022, (u) null));
        } else {
            arrayList.add(new IpMacBindingCategoryBean(false, true, false, false, false, false, false, false, list.size(), (IpMacBindingItem) null, 765, (u) null));
            Iterable iterable = list;
            ArrayList arrayList2 = new ArrayList();
            for (Object next : iterable) {
                String name = ((IpMacBindingItem) next).getName();
                if (!(name == null || name.length() == 0)) {
                    arrayList2.add(next);
                }
            }
            List<IpMacBindingItem> p52 = CollectionsKt___CollectionsKt.p5(arrayList2, new b());
            ArrayList arrayList3 = new ArrayList();
            for (Object next2 : iterable) {
                String name2 = ((IpMacBindingItem) next2).getName();
                if (name2 == null || name2.length() == 0) {
                    arrayList3.add(next2);
                }
            }
            List<IpMacBindingItem> p53 = CollectionsKt___CollectionsKt.p5(arrayList3, new c());
            arrayList.add(new IpMacBindingCategoryBean(false, false, true, false, this.f32676g, true, false, false, p52.size(), (IpMacBindingItem) null, 715, (u) null));
            if (this.f32676g) {
                for (IpMacBindingItem copy$default : p52) {
                    arrayList.add(new IpMacBindingCategoryBean(false, false, false, false, false, false, false, false, 0, IpMacBindingItem.copy$default(copy$default, (Boolean) null, (String) null, (String) null, (String) null, (String) null, 31, (Object) null), FrameMetricsAggregator.f8108u, (u) null));
                }
            }
            arrayList.add(new IpMacBindingCategoryBean(false, false, true, true, this.f32677h, false, false, false, p53.size(), (IpMacBindingItem) null, 739, (u) null));
            if (this.f32677h) {
                for (IpMacBindingItem copy$default2 : p53) {
                    arrayList.add(new IpMacBindingCategoryBean(false, false, false, true, false, false, false, false, 0, IpMacBindingItem.copy$default(copy$default2, (Boolean) null, (String) null, (String) null, (String) null, (String) null, 31, (Object) null), 503, (u) null));
                }
            }
            IpMacBindingCategoryBean ipMacBindingCategoryBean = (IpMacBindingCategoryBean) CollectionsKt___CollectionsKt.q3(arrayList);
            if (ipMacBindingCategoryBean != null) {
                ipMacBindingCategoryBean.setLast(true);
            }
        }
        if (this.f32672c.c()) {
            arrayList.add(new IpMacBindingCategoryBean(false, false, false, false, false, false, false, true, 0, (IpMacBindingItem) null, 895, (u) null));
        }
        return arrayList;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000e, code lost:
        r0 = (java.util.List) r0.c();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.util.List<com.tplink.apps.data.nat.ipmacbinding.model.IpMacBindingClient> x() {
        /*
            r1 = this;
            z5.a r0 = r1.f32672c
            androidx.lifecycle.LiveData r0 = r0.g()
            java.lang.Object r0 = r0.f()
            com.tplink.apps.extensions.resource.k r0 = (com.tplink.apps.extensions.resource.k) r0
            if (r0 == 0) goto L_0x0016
            java.lang.Object r0 = r0.c()
            java.util.List r0 = (java.util.List) r0
            if (r0 != 0) goto L_0x001a
        L_0x0016:
            java.util.List r0 = kotlin.collections.CollectionsKt__CollectionsKt.F()
        L_0x001a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.nat.ipmacbinding.viewmodel.IpMacBindingViewModel.x():java.util.List");
    }

    private final io.reactivex.disposables.a y() {
        return (io.reactivex.disposables.a) this.f32674e.getValue();
    }

    public final void B() {
        y().b(this.f32672c.h().subscribeOn(io.reactivex.schedulers.b.d()).subscribe());
    }

    @NotNull
    public final LiveData<k<List<IpMacBindingClient>>> C() {
        return this.f32672c.g();
    }

    @NotNull
    public final b8.a D() {
        return this.f32680k;
    }

    @NotNull
    public final LiveData<b8.a> E() {
        return this.f32681l;
    }

    @NotNull
    public final s5.b F() {
        return this.f32678i;
    }

    public final int G() {
        return this.f32675f;
    }

    @NotNull
    public final LiveData<Boolean> H() {
        return this.f32679j;
    }

    public final int I() {
        List<IpMacBindingItem> list;
        IpMacBindingListInfo ipMacBindingListInfo;
        k f10 = this.f32672c.a().f();
        if (f10 == null || (ipMacBindingListInfo = (IpMacBindingListInfo) f10.c()) == null || (list = ipMacBindingListInfo.getList()) == null) {
            list = CollectionsKt__CollectionsKt.F();
        }
        return this.f32675f - list.size();
    }

    public final boolean M(@Nullable String str) {
        IpMacBindingListInfo ipMacBindingListInfo;
        List<IpMacBindingItem> list;
        k f10 = this.f32672c.a().f();
        if (f10 == null || (ipMacBindingListInfo = (IpMacBindingListInfo) f10.c()) == null || (list = ipMacBindingListInfo.getList()) == null) {
            return false;
        }
        Iterable<IpMacBindingItem> iterable = list;
        ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
        for (IpMacBindingItem ipAddress : iterable) {
            arrayList.add(ipAddress.getIpAddress());
        }
        return arrayList.contains(str);
    }

    public final boolean N(@Nullable String str) {
        String f10 = this.f32678i.f();
        String e10 = this.f32678i.e();
        if (!(str == null || str.length() == 0)) {
            if (!(f10.length() == 0)) {
                if (!(e10.length() == 0)) {
                    int a10 = vd.b.a(f10);
                    int a11 = vd.b.a(e10);
                    int a12 = vd.b.a(str);
                    return a12 >= a10 && a12 <= a11;
                }
            }
        }
        return false;
    }

    public final boolean O(@Nullable String str) {
        return vd.b.j(str);
    }

    public final boolean P(@NotNull String str) {
        f0.p(str, "mac");
        return this.f32673d.matches(str) && str.length() == 17 && !u.K1(str, f32669p, true) && !u.K1(str, f32670q, true) && !L(str);
    }

    public final boolean Q(@Nullable IpMacBindingItem ipMacBindingItem, @Nullable IpMacBindingItem ipMacBindingItem2) {
        String str = null;
        if (f0.g(ipMacBindingItem != null ? ipMacBindingItem.getMac() : null, ipMacBindingItem2 != null ? ipMacBindingItem2.getMac() : null)) {
            String ipAddress = ipMacBindingItem != null ? ipMacBindingItem.getIpAddress() : null;
            if (ipMacBindingItem2 != null) {
                str = ipMacBindingItem2.getIpAddress();
            }
            return !f0.g(ipAddress, str);
        }
    }

    public final boolean R(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        if (str == null || str.length() == 0) {
            return false;
        }
        if (str2 == null || str2.length() == 0) {
            return false;
        }
        if (!f0.g(str3, str)) {
            if (!O(str) || !N(str) || M(str) || !P(str2)) {
                return false;
            }
        } else if (!O(str) || !N(str) || !P(str2)) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0017, code lost:
        r0 = (r0 = (com.tplink.apps.data.nat.ipmacbinding.model.IpMacBindingListInfo) r0.c()).getList();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean T() {
        /*
            r3 = this;
            z5.a r0 = r3.f32672c
            androidx.lifecycle.LiveData r0 = r0.a()
            java.lang.Object r0 = r0.f()
            com.tplink.apps.extensions.resource.k r0 = (com.tplink.apps.extensions.resource.k) r0
            r1 = 0
            if (r0 == 0) goto L_0x0022
            java.lang.Object r0 = r0.c()
            com.tplink.apps.data.nat.ipmacbinding.model.IpMacBindingListInfo r0 = (com.tplink.apps.data.nat.ipmacbinding.model.IpMacBindingListInfo) r0
            if (r0 == 0) goto L_0x0022
            java.util.List r0 = r0.getList()
            if (r0 == 0) goto L_0x0022
            int r0 = r0.size()
            goto L_0x0023
        L_0x0022:
            r0 = r1
        L_0x0023:
            int r2 = r3.f32675f
            if (r0 < r2) goto L_0x0028
            r1 = 1
        L_0x0028:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.nat.ipmacbinding.viewmodel.IpMacBindingViewModel.T():boolean");
    }

    public final void U(@NotNull String str) {
        f0.p(str, "key");
        a0(this.f32672c.e(str));
    }

    public final void V() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f32672c.k().flatMap(new d(new IpMacBindingViewModel$requestIpMacBindingData$1(this))));
        arrayList.add(this.f32672c.b().doOnNext(new e(new IpMacBindingViewModel$requestIpMacBindingData$2(this))));
        y().b(z.mergeDelayError(arrayList).subscribeOn(io.reactivex.schedulers.b.d()).subscribe());
    }

    public final void Y(boolean z10) {
        z<IpMacBindingListInfo> zVar;
        io.reactivex.disposables.a y10 = y();
        io.reactivex.a f10 = this.f32672c.f(z10);
        if (z10) {
            zVar = this.f32672c.j();
        } else {
            zVar = z.just(new IpMacBindingListInfo((Integer) null, (List) null, 3, (u) null));
            f0.o(zVar, "{\n                    Ob…Info())\n                }");
        }
        y10.b(f10.o(zVar).subscribeOn(io.reactivex.schedulers.b.d()).subscribe());
    }

    public final void Z(boolean z10) {
        if (z10) {
            this.f32677h = !this.f32677h;
        } else {
            this.f32676g = !this.f32676g;
        }
    }

    public final void f0(@Nullable IpMacBindingItem ipMacBindingItem, @Nullable IpMacBindingItem ipMacBindingItem2) {
        if (ipMacBindingItem != null && ipMacBindingItem2 != null) {
            a0(this.f32672c.l(ipMacBindingItem, ipMacBindingItem2));
        }
    }

    public final void u(@NotNull List<IpMacBindingClient> list) {
        f0.p(list, "list");
        Iterable<IpMacBindingClient> iterable = list;
        ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
        for (IpMacBindingClient ipMacBindingItem : iterable) {
            arrayList.add(new IpMacBindingItem(ipMacBindingItem));
        }
        v(arrayList);
    }

    public final void v(@NotNull List<IpMacBindingItem> list) {
        f0.p(list, "list");
        a0(this.f32672c.m(list));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000e, code lost:
        r0 = (com.tplink.apps.data.nat.ipmacbinding.model.IpMacBindingListInfo) r0.c();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<com.tplink.apps.feature.nat.ipmacbinding.bean.IpMacBindingCategoryBean> w() {
        /*
            r1 = this;
            z5.a r0 = r1.f32672c
            androidx.lifecycle.LiveData r0 = r0.a()
            java.lang.Object r0 = r0.f()
            com.tplink.apps.extensions.resource.k r0 = (com.tplink.apps.extensions.resource.k) r0
            if (r0 == 0) goto L_0x001b
            java.lang.Object r0 = r0.c()
            com.tplink.apps.data.nat.ipmacbinding.model.IpMacBindingListInfo r0 = (com.tplink.apps.data.nat.ipmacbinding.model.IpMacBindingListInfo) r0
            if (r0 == 0) goto L_0x001b
            java.util.List r0 = r0.getList()
            goto L_0x001c
        L_0x001b:
            r0 = 0
        L_0x001c:
            java.util.List r0 = r1.e0(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.nat.ipmacbinding.viewmodel.IpMacBindingViewModel.w():java.util.List");
    }

    @NotNull
    public final List<IpMacBindingClient> z(@NotNull List<IpMacBindingClient> list) {
        List<IpMacBindingItem> list2;
        IpMacBindingListInfo ipMacBindingListInfo;
        f0.p(list, v6.a.f35153u);
        ArrayList arrayList = new ArrayList();
        k f10 = this.f32672c.a().f();
        if (f10 == null || (ipMacBindingListInfo = (IpMacBindingListInfo) f10.c()) == null || (list2 = ipMacBindingListInfo.getList()) == null) {
            list2 = CollectionsKt__CollectionsKt.F();
        }
        ArrayList<IpMacBindingClient> arrayList2 = new ArrayList<>();
        for (Object next : list) {
            String ipAddress = ((IpMacBindingClient) next).getIpAddress();
            boolean z10 = false;
            if (ipAddress != null && ipAddress.equals("0.0.0.0")) {
                z10 = true;
            }
            if (!z10) {
                arrayList2.add(next);
            }
        }
        for (IpMacBindingClient ipMacBindingClient : arrayList2) {
            ArrayList arrayList3 = new ArrayList();
            for (IpMacBindingItem mac : list2) {
                String mac2 = mac.getMac();
                if (mac2 != null) {
                    arrayList3.add(mac2);
                }
            }
            if (!CollectionsKt___CollectionsKt.R1(arrayList3, ipMacBindingClient.getMac())) {
                arrayList.add(ipMacBindingClient);
            }
        }
        return arrayList;
    }
}
