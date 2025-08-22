package com.tplink.apps.feature.security.norton.viewmodel;

import android.content.Context;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.security.norton.model.c;
import com.tplink.apps.data.security.norton.repository.b;
import com.tplink.apps.feature.security.norton.bean.ListType;
import dagger.hilt.android.lifecycle.HiltViewModel;
import gm.l;
import java.util.ArrayList;
import java.util.Iterator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.t0;
import org.jetbrains.annotations.NotNull;
import p8.a;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010!\u001a\u00020\u001e¢\u0006\u0004\b.\u0010/J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0014\u0010\f\u001a\u00020\u000b*\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0002J\u0016\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0013\u001a\u00020\u0012J\u000e\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\rJ\u0006\u0010\u0016\u001a\u00020\u0004J\u0006\u0010\u0017\u001a\u00020\u0004J\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0018J.\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\u001aj\b\u0012\u0004\u0012\u00020\u000b`\u001b2\u0016\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u001aj\b\u0012\u0004\u0012\u00020\u0002`\u001bR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00020\u00188\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020\r0\u00188\u0006¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b(\u0010%R\u001c\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b*\u0010#¨\u00060"}, d2 = {"Lcom/tplink/apps/feature/security/norton/viewmodel/MacAddressLookupViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "Lcom/tplink/apps/data/security/norton/model/c;", "macVendorBean", "Lkotlin/d1;", "m", "Lcom/tplink/apps/data/security/norton/model/b;", "history", "A", "Lcom/tplink/apps/feature/security/norton/bean/ListType;", "positon", "Lp8/a;", "o", "", "mac", "Landroid/content/Context;", "context", "x", "", "w", "oui", "q", "n", "t", "Landroidx/lifecycle/f0;", "s", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "publicIpLookupResults", "p", "Lcom/tplink/apps/data/security/norton/repository/b;", "c", "Lcom/tplink/apps/data/security/norton/repository/b;", "macAddressLookupRepository", "d", "Landroidx/lifecycle/f0;", "getMacVendorData", "()Landroidx/lifecycle/f0;", "macVendorData", "e", "r", "errorCode", "f", "historyData", "Landroidx/lifecycle/m0;", "stateHandle", "<init>", "(Landroidx/lifecycle/m0;Lcom/tplink/apps/data/security/norton/repository/b;)V", "norton_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class MacAddressLookupViewModel extends BaseSavedStateViewModel {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final b f39906c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final f0<c> f39907d = new f0<>();
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final f0<String> f39908e = new f0<>();
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final f0<com.tplink.apps.data.security.norton.model.b> f39909f = new f0<>();

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public MacAddressLookupViewModel(@NotNull m0 m0Var, @NotNull b bVar) {
        super(m0Var);
        kotlin.jvm.internal.f0.p(m0Var, "stateHandle");
        kotlin.jvm.internal.f0.p(bVar, "macAddressLookupRepository");
        this.f39906c = bVar;
    }

    private final void A(com.tplink.apps.data.security.norton.model.b bVar) {
        this.f39906c.e(bVar).N0(io.reactivex.schedulers.b.d()).K0(new a(this, bVar));
    }

    /* access modifiers changed from: private */
    public static final void B(MacAddressLookupViewModel macAddressLookupViewModel, com.tplink.apps.data.security.norton.model.b bVar) {
        kotlin.jvm.internal.f0.p(macAddressLookupViewModel, "this$0");
        kotlin.jvm.internal.f0.p(bVar, "$history");
        macAddressLookupViewModel.s().n(bVar);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0093  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void m(com.tplink.apps.data.security.norton.model.c r7) {
        /*
            r6 = this;
            androidx.lifecycle.f0 r0 = r6.s()
            java.lang.Object r0 = r0.f()
            com.tplink.apps.data.security.norton.model.b r0 = (com.tplink.apps.data.security.norton.model.b) r0
            if (r0 == 0) goto L_0x0012
            java.util.ArrayList r0 = r0.d()
            if (r0 != 0) goto L_0x0017
        L_0x0012:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L_0x0017:
            boolean r1 = r0.isEmpty()
            r2 = 0
            if (r1 == 0) goto L_0x0020
        L_0x001e:
            r1 = r2
            goto L_0x003f
        L_0x0020:
            java.util.Iterator r1 = r0.iterator()
        L_0x0024:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x001e
            java.lang.Object r3 = r1.next()
            com.tplink.apps.data.security.norton.model.c r3 = (com.tplink.apps.data.security.norton.model.c) r3
            java.lang.String r3 = r3.f()
            java.lang.String r4 = r7.f()
            boolean r3 = kotlin.jvm.internal.f0.g(r3, r4)
            if (r3 == 0) goto L_0x0024
            r1 = 1
        L_0x003f:
            if (r1 == 0) goto L_0x006b
            java.util.Iterator r1 = r0.iterator()
        L_0x0045:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x0061
            java.lang.Object r3 = r1.next()
            r4 = r3
            com.tplink.apps.data.security.norton.model.c r4 = (com.tplink.apps.data.security.norton.model.c) r4
            java.lang.String r4 = r4.f()
            java.lang.String r5 = r7.f()
            boolean r4 = kotlin.jvm.internal.f0.g(r4, r5)
            if (r4 == 0) goto L_0x0045
            goto L_0x0062
        L_0x0061:
            r3 = 0
        L_0x0062:
            com.tplink.apps.data.security.norton.model.c r3 = (com.tplink.apps.data.security.norton.model.c) r3
            java.util.Collection r1 = kotlin.jvm.internal.t0.a(r0)
            r1.remove(r3)
        L_0x006b:
            r0.add(r2, r7)
            int r7 = r0.size()
            int r1 = r6.w()
            if (r7 <= r1) goto L_0x0093
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            int r1 = r6.w()
            java.util.List r0 = r0.subList(r2, r1)
            java.util.Collection r0 = (java.util.Collection) r0
            r7.addAll(r0)
            com.tplink.apps.data.security.norton.model.b r0 = new com.tplink.apps.data.security.norton.model.b
            r0.<init>(r7)
            r6.A(r0)
            goto L_0x009b
        L_0x0093:
            com.tplink.apps.data.security.norton.model.b r7 = new com.tplink.apps.data.security.norton.model.b
            r7.<init>(r0)
            r6.A(r7)
        L_0x009b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.security.norton.viewmodel.MacAddressLookupViewModel.m(com.tplink.apps.data.security.norton.model.c):void");
    }

    private final a o(c cVar, ListType listType) {
        return new a(cVar.f(), cVar.g(), cVar.h(), listType);
    }

    /* access modifiers changed from: private */
    public static final void u(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void v(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void y(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void z(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    @NotNull
    public final f0<c> getMacVendorData() {
        return this.f39907d;
    }

    public final void n() {
        A(new com.tplink.apps.data.security.norton.model.b(new ArrayList()));
    }

    @NotNull
    public final ArrayList<a> p(@NotNull ArrayList<c> arrayList) {
        c cVar;
        ListType listType;
        kotlin.jvm.internal.f0.p(arrayList, "publicIpLookupResults");
        ArrayList<a> arrayList2 = new ArrayList<>();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (arrayList.size() == 1) {
                c cVar2 = arrayList.get(i10);
                kotlin.jvm.internal.f0.o(cVar2, "publicIpLookupResults[i]");
                cVar = cVar2;
                listType = ListType.ONLY;
            } else if (i10 == 0) {
                c cVar3 = arrayList.get(i10);
                kotlin.jvm.internal.f0.o(cVar3, "publicIpLookupResults[i]");
                cVar = cVar3;
                listType = ListType.TOP;
            } else if (i10 == arrayList.size() - 1) {
                c cVar4 = arrayList.get(i10);
                kotlin.jvm.internal.f0.o(cVar4, "publicIpLookupResults[i]");
                cVar = cVar4;
                listType = ListType.BOTTOM;
            } else {
                c cVar5 = arrayList.get(i10);
                kotlin.jvm.internal.f0.o(cVar5, "publicIpLookupResults[i]");
                cVar = cVar5;
                listType = ListType.MIDDLE;
            }
            arrayList2.add(o(cVar, listType));
        }
        return arrayList2;
    }

    public final void q(@NotNull String str) {
        ArrayList<c> arrayList;
        T t10;
        kotlin.jvm.internal.f0.p(str, "oui");
        com.tplink.apps.data.security.norton.model.b f10 = s().f();
        if (f10 == null || (arrayList = f10.d()) == null) {
            arrayList = new ArrayList<>();
        }
        Iterator<T> it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                t10 = null;
                break;
            }
            t10 = it2.next();
            if (kotlin.jvm.internal.f0.g(((c) t10).f(), str)) {
                break;
            }
        }
        t0.a(arrayList).remove((c) t10);
        A(new com.tplink.apps.data.security.norton.model.b(arrayList));
    }

    @NotNull
    public final f0<String> r() {
        return this.f39908e;
    }

    @NotNull
    public final f0<com.tplink.apps.data.security.norton.model.b> s() {
        return this.f39909f;
    }

    public final void t() {
        this.f39906c.c().subscribeOn(io.reactivex.schedulers.b.d()).subscribe(new d(new MacAddressLookupViewModel$getMacUpHistoryList$1(this)), new e(new MacAddressLookupViewModel$getMacUpHistoryList$2(this)));
    }

    public final int w() {
        return this.f39906c.a();
    }

    public final void x(@NotNull String str, @NotNull Context context) {
        kotlin.jvm.internal.f0.p(str, "mac");
        kotlin.jvm.internal.f0.p(context, "context");
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        this.f39906c.d(arrayList).subscribe(new b(new MacAddressLookupViewModel$lookupMacInfo$1(this)), new c(new MacAddressLookupViewModel$lookupMacInfo$2(this, context, str)));
    }
}
