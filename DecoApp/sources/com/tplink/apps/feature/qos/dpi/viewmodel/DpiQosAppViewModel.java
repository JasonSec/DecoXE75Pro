package com.tplink.apps.feature.qos.dpi.viewmodel;

import android.content.Context;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import androidx.lifecycle.m0;
import com.tplink.apps.data.qos.dpi.model.SceneAppMetadata;
import com.tplink.apps.data.qos.dpi.model.c;
import com.tplink.apps.feature.qos.dpi.bean.CategoryAndAppBean;
import com.tplink.apps.feature.qos.dpi.bean.b;
import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import dagger.hilt.android.lifecycle.HiltViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import k6.a;
import kotlin.Metadata;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010Z\u001a\u00020Y\u0012\u0006\u0010\\\u001a\u00020[¢\u0006\u0004\b]\u0010^J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\t\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006H\u0002J\u0012\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0002J\b\u0010\r\u001a\u00020\bH\u0014J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\u0002J:\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0014\u001a\u00020\u0013J\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\n\u001a\u00020\u0002J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002J6\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00062\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006JB\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u001d\u001a\u00020\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0014\u001a\u00020\u0013J\u0006\u0010 \u001a\u00020\u001fJ\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006J\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006J\u0006\u0010#\u001a\u00020\u0002J,\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006J.\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006J\u0010\u0010(\u001a\u00020\u001f2\b\u0010'\u001a\u0004\u0018\u00010&J&\u0010)\u001a\u00020\u001f2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006R3\u00100\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e0*j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e`+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R-\u00107\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e02018FX\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R&\u0010:\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e02018\u0002X\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00040;8\u0002X\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\"\u0010B\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00060?8\u0002X\u0004¢\u0006\u0006\n\u0004\b@\u0010AR \u0010D\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00060?8\u0002X\u0004¢\u0006\u0006\n\u0004\bC\u0010AR6\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00020;2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00020;8\u0006@FX\u000e¢\u0006\u0012\n\u0004\bF\u0010=\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JRJ\u0010T\u001a\u0012\u0012\u0004\u0012\u00020\u00020Lj\b\u0012\u0004\u0012\u00020\u0002`M2\u0016\u0010E\u001a\u0012\u0012\u0004\u0012\u00020\u00020Lj\b\u0012\u0004\u0012\u00020\u0002`M8\u0006@FX\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SRJ\u0010X\u001a\u0012\u0012\u0004\u0012\u00020\u00020Lj\b\u0012\u0004\u0012\u00020\u0002`M2\u0016\u0010E\u001a\u0012\u0012\u0004\u0012\u00020\u00020Lj\b\u0012\u0004\u0012\u00020\u0002`M8\u0006@FX\u000e¢\u0006\u0012\n\u0004\bU\u0010O\u001a\u0004\bV\u0010Q\"\u0004\bW\u0010S¨\u0006_"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosAppViewModel;", "Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosBaseViewModel;", "", "appId", "Lcom/tplink/apps/data/qos/dpi/model/SceneAppMetadata;", "G", "", "appBlockListBeans", "Lkotlin/d1;", "Y", "categoryId", "", "T", "onCleared", "Lcom/tplink/apps/feature/qos/dpi/bean/CategoryAndAppBean;", "K", "categoryList", "appList", "searchText", "Landroid/content/Context;", "context", "A", "J", "mode", "F", "selectedCategories", "selectedApps", "categoryAndAppBeanList", "C", "sceneId", "B", "", "R", "S", "L", "I", "H", "U", "Lcom/tplink/apps/data/qos/dpi/model/c;", "bean", "E", "D", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "f", "Ljava/util/LinkedHashMap;", "M", "()Ljava/util/LinkedHashMap;", "mDpiAppListMap", "Landroidx/lifecycle/f0;", "", "g", "Lkotlin/p;", "N", "()Landroidx/lifecycle/f0;", "mDpiBlockListMapData", "h", "Landroidx/lifecycle/f0;", "_mDpiBlockListMapData", "", "i", "Ljava/util/List;", "mDpiAppBlockList", "Landroidx/lifecycle/g0;", "j", "Landroidx/lifecycle/g0;", "dpiAppBlockListDataObserver", "k", "dpiFrequentlyAppDataObserver", "value", "l", "O", "()Ljava/util/List;", "V", "(Ljava/util/List;)V", "mFrequentlyAppList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "m", "Ljava/util/ArrayList;", "Q", "()Ljava/util/ArrayList;", "X", "(Ljava/util/ArrayList;)V", "mSelectCategoryList", "n", "P", "W", "mSelectAppList", "Landroidx/lifecycle/m0;", "stateHandle", "Lk6/a;", "mDpiQosRepository", "<init>", "(Landroidx/lifecycle/m0;Lk6/a;)V", "dpi_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class DpiQosAppViewModel extends DpiQosBaseViewModel {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final LinkedHashMap<String, CategoryAndAppBean> f38682f = new LinkedHashMap<>();
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final p f38683g = r.a(new DpiQosAppViewModel$mDpiBlockListMapData$2(this));
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public final f0<Map<String, CategoryAndAppBean>> f38684h = new d0();
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final List<SceneAppMetadata> f38685i = new ArrayList();
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final g0<List<SceneAppMetadata>> f38686j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final g0<List<String>> f38687k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private List<String> f38688l;
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private ArrayList<String> f38689m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private ArrayList<String> f38690n;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public DpiQosAppViewModel(@NotNull m0 m0Var, @NotNull a aVar) {
        super(m0Var, aVar);
        kotlin.jvm.internal.f0.p(m0Var, "stateHandle");
        kotlin.jvm.internal.f0.p(aVar, "mDpiQosRepository");
        a aVar2 = new a(this);
        this.f38686j = aVar2;
        b bVar = new b(this);
        this.f38687k = bVar;
        this.f38688l = new ArrayList();
        this.f38689m = new ArrayList<>();
        this.f38690n = new ArrayList<>();
        aVar.e().k(aVar2);
        aVar.a().k(bVar);
    }

    private final SceneAppMetadata G(String str) {
        for (SceneAppMetadata next : this.f38685i) {
            if (kotlin.jvm.internal.f0.g(next.getAppId(), str)) {
                return next;
            }
        }
        return null;
    }

    private final boolean T(String str) {
        return kotlin.jvm.internal.f0.g("0", str) || kotlin.jvm.internal.f0.g(TerminalMeta.ANDROID, str);
    }

    private final void Y(List<SceneAppMetadata> list) {
        if (list != null) {
            this.f38685i.clear();
            List<SceneAppMetadata> list2 = this.f38685i;
            ArrayList arrayList = new ArrayList();
            for (Object next : list) {
                if (!T(((SceneAppMetadata) next).getCategoryId())) {
                    arrayList.add(next);
                }
            }
            list2.addAll(arrayList);
            y.k0(this.f38685i);
            this.f38682f.clear();
            for (SceneAppMetadata next2 : list) {
                if (!T(next2.getCategoryId())) {
                    CategoryAndAppBean categoryAndAppBean = this.f38682f.get(next2.getCategoryId());
                    if (categoryAndAppBean == null) {
                        categoryAndAppBean = new CategoryAndAppBean(next2.getCategoryId(), Integer.valueOf(next2.getCategoryName()));
                    }
                    List<SceneAppMetadata> appList = categoryAndAppBean.getAppList();
                    kotlin.jvm.internal.f0.n(appList, "null cannot be cast to non-null type java.util.ArrayList<com.tplink.apps.data.qos.dpi.model.SceneAppMetadata>");
                    ((ArrayList) appList).add(next2);
                    List<String> appIdList = categoryAndAppBean.getAppIdList();
                    kotlin.jvm.internal.f0.n(appIdList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>");
                    ((ArrayList) appIdList).add(next2.getAppId());
                    LinkedHashMap<String, CategoryAndAppBean> linkedHashMap = this.f38682f;
                    String categoryId = categoryAndAppBean.getCategoryId();
                    if (categoryId == null) {
                        categoryId = "";
                    }
                    linkedHashMap.put(categoryId, categoryAndAppBean);
                }
            }
            this.f38684h.n(this.f38682f);
        }
    }

    /* access modifiers changed from: private */
    public static final void y(DpiQosAppViewModel dpiQosAppViewModel, List list) {
        kotlin.jvm.internal.f0.p(dpiQosAppViewModel, "this$0");
        dpiQosAppViewModel.Y(list);
    }

    /* access modifiers changed from: private */
    public static final void z(DpiQosAppViewModel dpiQosAppViewModel, List list) {
        kotlin.jvm.internal.f0.p(dpiQosAppViewModel, "this$0");
        dpiQosAppViewModel.f38688l.clear();
        List<String> list2 = dpiQosAppViewModel.f38688l;
        kotlin.jvm.internal.f0.o(list, "apps");
        list2.addAll(list);
        dpiQosAppViewModel.W((ArrayList) list);
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0030 A[SYNTHETIC] */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<com.tplink.apps.data.qos.dpi.model.SceneAppMetadata> A(@org.jetbrains.annotations.NotNull java.util.List<java.lang.String> r17, @org.jetbrains.annotations.NotNull java.util.List<java.lang.String> r18, @org.jetbrains.annotations.Nullable java.lang.String r19, @org.jetbrains.annotations.NotNull android.content.Context r20) {
        /*
            r16 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r20
            java.lang.String r4 = "categoryList"
            kotlin.jvm.internal.f0.p(r0, r4)
            java.lang.String r4 = "appList"
            kotlin.jvm.internal.f0.p(r1, r4)
            java.lang.String r4 = "context"
            kotlin.jvm.internal.f0.p(r3, r4)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.ArrayList r6 = new java.util.ArrayList
            r7 = r16
            java.util.List<com.tplink.apps.data.qos.dpi.model.SceneAppMetadata> r8 = r7.f38685i
            java.util.Collection r8 = (java.util.Collection) r8
            r6.<init>(r8)
            java.util.Iterator r6 = r6.iterator()
        L_0x0030:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L_0x00bb
            java.lang.Object r8 = r6.next()
            com.tplink.apps.data.qos.dpi.model.SceneAppMetadata r8 = (com.tplink.apps.data.qos.dpi.model.SceneAppMetadata) r8
            if (r2 == 0) goto L_0x00a6
            java.lang.String r9 = r8.getLocalizeAppName()
            r10 = 0
            r11 = 2
            java.lang.String r13 = "this as java.lang.String).toLowerCase(locale)"
            java.lang.String r14 = "getDefault()"
            r15 = 0
            if (r9 == 0) goto L_0x0072
            java.util.Locale r12 = java.util.Locale.getDefault()
            kotlin.jvm.internal.f0.o(r12, r14)
            java.lang.String r9 = r9.toLowerCase(r12)
            kotlin.jvm.internal.f0.o(r9, r13)
            if (r9 == 0) goto L_0x0072
            java.util.Locale r12 = java.util.Locale.getDefault()
            kotlin.jvm.internal.f0.o(r12, r14)
            java.lang.String r12 = r2.toLowerCase(r12)
            kotlin.jvm.internal.f0.o(r12, r13)
            boolean r9 = kotlin.text.StringsKt__StringsKt.V2(r9, r12, r15, r11, r10)
            r12 = 1
            if (r9 != r12) goto L_0x0072
            r12 = 1
            goto L_0x0073
        L_0x0072:
            r12 = r15
        L_0x0073:
            if (r12 != 0) goto L_0x00a6
            java.lang.String r9 = r8.getCategoryName(r3)
            if (r9 == 0) goto L_0x00a2
            java.util.Locale r12 = java.util.Locale.getDefault()
            kotlin.jvm.internal.f0.o(r12, r14)
            java.lang.String r9 = r9.toLowerCase(r12)
            kotlin.jvm.internal.f0.o(r9, r13)
            if (r9 == 0) goto L_0x00a2
            java.util.Locale r12 = java.util.Locale.getDefault()
            kotlin.jvm.internal.f0.o(r12, r14)
            java.lang.String r12 = r2.toLowerCase(r12)
            kotlin.jvm.internal.f0.o(r12, r13)
            boolean r9 = kotlin.text.StringsKt__StringsKt.V2(r9, r12, r15, r11, r10)
            r10 = 1
            if (r9 != r10) goto L_0x00a2
            r12 = r10
            goto L_0x00a3
        L_0x00a2:
            r12 = r15
        L_0x00a3:
            if (r12 != 0) goto L_0x00a6
            goto L_0x0030
        L_0x00a6:
            boolean r9 = r8.isAppSelect(r0, r1)
            java.lang.String r10 = "bean"
            kotlin.jvm.internal.f0.o(r8, r10)
            if (r9 == 0) goto L_0x00b6
            r4.add(r8)
            goto L_0x0030
        L_0x00b6:
            r5.add(r8)
            goto L_0x0030
        L_0x00bb:
            r4.addAll(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosAppViewModel.A(java.util.List, java.util.List, java.lang.String, android.content.Context):java.util.List");
    }

    @NotNull
    public final List<SceneAppMetadata> B(@NotNull String str, @NotNull List<String> list, @NotNull List<String> list2, @Nullable String str2, @NotNull Context context) {
        List<String> list3;
        List<String> list4;
        kotlin.jvm.internal.f0.p(str, "sceneId");
        kotlin.jvm.internal.f0.p(list, "categoryList");
        kotlin.jvm.internal.f0.p(list2, "appList");
        kotlin.jvm.internal.f0.p(context, "context");
        List<SceneAppMetadata> A = A(list, list2, str2, context);
        c k10 = k(str);
        if (k10 == null || (list3 = k10.v()) == null) {
            list3 = CollectionsKt__CollectionsKt.F();
        }
        if (k10 == null || (list4 = k10.u()) == null) {
            list4 = CollectionsKt__CollectionsKt.F();
        }
        ArrayList arrayList = new ArrayList();
        for (SceneAppMetadata next : A) {
            if (!list3.contains(next.getCategoryId()) && !list4.contains(next.getAppId())) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<CategoryAndAppBean> C(@NotNull List<String> list, @NotNull List<String> list2, @NotNull List<CategoryAndAppBean> list3) {
        kotlin.jvm.internal.f0.p(list, "selectedCategories");
        kotlin.jvm.internal.f0.p(list2, "selectedApps");
        kotlin.jvm.internal.f0.p(list3, "categoryAndAppBeanList");
        ArrayList arrayList = new ArrayList();
        for (CategoryAndAppBean next : list3) {
            CategoryAndAppBean categoryAndAppBean = new CategoryAndAppBean(next);
            if (!CollectionsKt___CollectionsKt.R1(list, next.getCategoryId())) {
                ArrayList arrayList2 = new ArrayList();
                for (String G : CollectionsKt___CollectionsKt.Q5(CollectionsKt___CollectionsKt.q5(next.getAppIdList(), CollectionsKt___CollectionsKt.V5(list2)))) {
                    SceneAppMetadata G2 = G(G);
                    if (G2 != null) {
                        arrayList2.add(G2);
                    }
                }
                categoryAndAppBean.setAppList(CollectionsKt___CollectionsKt.l5(arrayList2));
                arrayList.add(categoryAndAppBean);
            }
        }
        return arrayList;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x001f, code lost:
        r2 = r2.getAppIdList();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int D(@org.jetbrains.annotations.Nullable java.util.List<java.lang.String> r4, @org.jetbrains.annotations.Nullable java.util.List<java.lang.String> r5) {
        /*
            r3 = this;
            if (r4 != 0) goto L_0x0007
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
        L_0x0007:
            java.util.Iterator r4 = r4.iterator()
            r0 = 0
            r1 = r0
        L_0x000d:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L_0x002d
            java.lang.Object r2 = r4.next()
            java.lang.String r2 = (java.lang.String) r2
            com.tplink.apps.feature.qos.dpi.bean.CategoryAndAppBean r2 = r3.K(r2)
            if (r2 == 0) goto L_0x002a
            java.util.List r2 = r2.getAppIdList()
            if (r2 == 0) goto L_0x002a
            int r2 = r2.size()
            goto L_0x002b
        L_0x002a:
            r2 = r0
        L_0x002b:
            int r1 = r1 + r2
            goto L_0x000d
        L_0x002d:
            if (r5 == 0) goto L_0x0033
            int r0 = r5.size()
        L_0x0033:
            int r1 = r1 + r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosAppViewModel.D(java.util.List, java.util.List):int");
    }

    public final int E(@Nullable c cVar) {
        List<String> list = null;
        List<String> v10 = cVar != null ? cVar.v() : null;
        if (cVar != null) {
            list = cVar.u();
        }
        return D(v10, list);
    }

    @NotNull
    public final List<String> F(@Nullable String str) {
        List<String> e10;
        List<String> appIdList;
        List<String> list = null;
        b a10 = str != null ? com.tplink.apps.feature.qos.dpi.bean.a.a(str) : null;
        ArrayList arrayList = new ArrayList();
        if (a10 != null) {
            list = a10.f();
        }
        if (list == null) {
            list = CollectionsKt__CollectionsKt.F();
        }
        for (String K : list) {
            CategoryAndAppBean K2 = K(K);
            if (!(K2 == null || (appIdList = K2.getAppIdList()) == null)) {
                arrayList.addAll(appIdList);
            }
        }
        if (!(a10 == null || (e10 = a10.e()) == null)) {
            arrayList.addAll(e10);
        }
        return arrayList;
    }

    @NotNull
    public final List<SceneAppMetadata> H(@Nullable List<String> list, @Nullable List<String> list2) {
        List<String> appIdList;
        Collection collection = list2;
        ArrayList arrayList = collection == null || collection.isEmpty() ? new ArrayList() : new ArrayList(collection);
        ArrayList arrayList2 = new ArrayList();
        if (list == null) {
            list = new ArrayList<>();
        }
        for (String str : list) {
            CategoryAndAppBean categoryAndAppBean = this.f38682f.get(str);
            if (!(categoryAndAppBean == null || (appIdList = categoryAndAppBean.getAppIdList()) == null)) {
                arrayList.addAll(appIdList);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            kotlin.jvm.internal.f0.o(str2, "appId");
            SceneAppMetadata G = G(str2);
            if (G != null) {
                arrayList2.add(G);
            }
        }
        return arrayList2;
    }

    @NotNull
    public final String I() {
        return p().d();
    }

    @NotNull
    public final List<String> J(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "categoryId");
        CategoryAndAppBean categoryAndAppBean = this.f38682f.get(str);
        List<String> appIdList = categoryAndAppBean != null ? categoryAndAppBean.getAppIdList() : null;
        return appIdList == null ? CollectionsKt__CollectionsKt.F() : appIdList;
    }

    @Nullable
    public final CategoryAndAppBean K(@Nullable String str) {
        return this.f38682f.get(str);
    }

    @NotNull
    public final List<SceneAppMetadata> L() {
        return H((List<String>) null, this.f38688l);
    }

    @NotNull
    public final LinkedHashMap<String, CategoryAndAppBean> M() {
        return this.f38682f;
    }

    @NotNull
    public final f0<Map<String, CategoryAndAppBean>> N() {
        return (f0) this.f38683g.getValue();
    }

    @NotNull
    public final List<String> O() {
        return this.f38688l;
    }

    @NotNull
    public final ArrayList<String> P() {
        return this.f38690n;
    }

    @NotNull
    public final ArrayList<String> Q() {
        return this.f38689m;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x001e, code lost:
        r2 = r2.getAppIdList();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int R() {
        /*
            r3 = this;
            java.util.ArrayList<java.lang.String> r0 = r3.f38690n
            int r0 = r0.size()
            java.util.ArrayList<java.lang.String> r1 = r3.f38689m
            java.util.Iterator r1 = r1.iterator()
        L_0x000c:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x002c
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            com.tplink.apps.feature.qos.dpi.bean.CategoryAndAppBean r2 = r3.K(r2)
            if (r2 == 0) goto L_0x0029
            java.util.List r2 = r2.getAppIdList()
            if (r2 == 0) goto L_0x0029
            int r2 = r2.size()
            goto L_0x002a
        L_0x0029:
            r2 = 0
        L_0x002a:
            int r0 = r0 + r2
            goto L_0x000c
        L_0x002c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosAppViewModel.R():int");
    }

    @NotNull
    public final List<SceneAppMetadata> S() {
        return H(this.f38689m, this.f38690n);
    }

    @Nullable
    public final List<String> U(@Nullable List<String> list, @Nullable List<String> list2) {
        List<String> appIdList;
        Collection collection = list2;
        if (collection == null || collection.isEmpty()) {
            return list2;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (list == null) {
            list = new ArrayList<>();
        }
        for (String str : list) {
            CategoryAndAppBean categoryAndAppBean = this.f38682f.get(str);
            if (!(categoryAndAppBean == null || (appIdList = categoryAndAppBean.getAppIdList()) == null)) {
                arrayList2.addAll(appIdList);
            }
        }
        for (String next : list2) {
            if (!arrayList2.contains(next)) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public final void V(@NotNull List<String> list) {
        kotlin.jvm.internal.f0.p(list, "value");
        this.f38688l.clear();
        this.f38688l.addAll(list);
    }

    public final void W(@NotNull ArrayList<String> arrayList) {
        kotlin.jvm.internal.f0.p(arrayList, "value");
        this.f38690n.clear();
        this.f38690n.addAll(arrayList);
    }

    public final void X(@NotNull ArrayList<String> arrayList) {
        kotlin.jvm.internal.f0.p(arrayList, "value");
        this.f38689m.clear();
        this.f38689m.addAll(arrayList);
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        p().e().o(this.f38686j);
        p().a().o(this.f38687k);
    }
}
