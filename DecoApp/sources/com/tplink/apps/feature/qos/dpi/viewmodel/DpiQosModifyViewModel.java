package com.tplink.apps.feature.qos.dpi.viewmodel;

import android.content.Context;
import androidx.lifecycle.m0;
import com.tplink.apps.data.qos.dpi.model.c;
import com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo;
import dagger.hilt.android.lifecycle.HiltViewModel;
import javax.inject.Inject;
import k6.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bR$\u0010\u0012\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006 "}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosModifyViewModel;", "Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosBaseViewModel;", "Lcom/tplink/apps/feature/qos/dpi/bean/SceneModeAdapterInfo;", "scene", "Lkotlin/d1;", "z", "Lcom/tplink/apps/data/qos/dpi/model/c;", "y", "Landroid/content/Context;", "context", "", "x", "f", "Lcom/tplink/apps/data/qos/dpi/model/c;", "w", "()Lcom/tplink/apps/data/qos/dpi/model/c;", "B", "(Lcom/tplink/apps/data/qos/dpi/model/c;)V", "mQosSceneModifyInfo", "g", "Lcom/tplink/apps/feature/qos/dpi/bean/SceneModeAdapterInfo;", "v", "()Lcom/tplink/apps/feature/qos/dpi/bean/SceneModeAdapterInfo;", "A", "(Lcom/tplink/apps/feature/qos/dpi/bean/SceneModeAdapterInfo;)V", "mDpiQosSceneInfo", "Landroidx/lifecycle/m0;", "stateHandle", "Lk6/a;", "mDpiQosRepository", "<init>", "(Landroidx/lifecycle/m0;Lk6/a;)V", "dpi_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class DpiQosModifyViewModel extends DpiQosBaseViewModel {
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private c f38715f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private SceneModeAdapterInfo f38716g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public DpiQosModifyViewModel(@NotNull m0 m0Var, @NotNull a aVar) {
        super(m0Var, aVar);
        f0.p(m0Var, "stateHandle");
        f0.p(aVar, "mDpiQosRepository");
    }

    public final void A(@Nullable SceneModeAdapterInfo sceneModeAdapterInfo) {
        this.f38716g = sceneModeAdapterInfo;
    }

    public final void B(@Nullable c cVar) {
        this.f38715f = cVar;
    }

    @Nullable
    public final SceneModeAdapterInfo v() {
        return this.f38716g;
    }

    @Nullable
    public final c w() {
        return this.f38715f;
    }

    @Nullable
    public final String x(@NotNull Context context) {
        String str;
        String name;
        f0.p(context, "context");
        c cVar = this.f38715f;
        String str2 = "";
        if (cVar == null || (str = cVar.y()) == null) {
            c cVar2 = this.f38715f;
            String x10 = cVar2 != null ? cVar2.x() : null;
            if (x10 == null) {
                x10 = str2;
            }
            c k10 = k(x10);
            str = k10 != null ? k10.y() : null;
        }
        if (!f0.g(str, "custom")) {
            return context.getString(com.tplink.apps.feature.qos.dpi.bean.a.c(str));
        }
        c cVar3 = this.f38715f;
        if (cVar3 != null && (name = cVar3.getName()) != null) {
            return name;
        }
        c cVar4 = this.f38715f;
        String x11 = cVar4 != null ? cVar4.x() : null;
        if (x11 != null) {
            str2 = x11;
        }
        c k11 = k(str2);
        if (k11 != null) {
            return k11.getName();
        }
        return null;
    }

    @Nullable
    public final c y() {
        c cVar = this.f38715f;
        String x10 = cVar != null ? cVar.x() : null;
        if (x10 == null) {
            x10 = "";
        }
        return k(x10);
    }

    /* JADX WARNING: type inference failed for: r2v5, types: [java.util.List] */
    /* JADX WARNING: type inference failed for: r2v6, types: [java.util.List] */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void z(@org.jetbrains.annotations.Nullable com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo r19) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = 0
            if (r1 != 0) goto L_0x000b
        L_0x0007:
            r0.f38715f = r2
            goto L_0x0086
        L_0x000b:
            java.lang.String r3 = r19.getId()
            com.tplink.apps.data.qos.dpi.model.c r3 = r0.k(r3)
            r0.f38716g = r1
            com.tplink.apps.data.qos.dpi.model.c r15 = new com.tplink.apps.data.qos.dpi.model.c
            java.lang.String r5 = r19.getId()
            if (r3 == 0) goto L_0x0023
            java.lang.Boolean r1 = r3.A()
            r6 = r1
            goto L_0x0024
        L_0x0023:
            r6 = r2
        L_0x0024:
            if (r3 == 0) goto L_0x002c
            java.lang.String r1 = r3.getName()
            r7 = r1
            goto L_0x002d
        L_0x002c:
            r7 = r2
        L_0x002d:
            if (r3 == 0) goto L_0x0035
            java.lang.String r1 = r3.y()
            r8 = r1
            goto L_0x0036
        L_0x0035:
            r8 = r2
        L_0x0036:
            r9 = 0
            if (r3 == 0) goto L_0x003f
            java.lang.Integer r1 = r3.z()
            r10 = r1
            goto L_0x0040
        L_0x003f:
            r10 = r2
        L_0x0040:
            if (r3 == 0) goto L_0x0048
            java.lang.String r1 = r3.w()
            r11 = r1
            goto L_0x0049
        L_0x0048:
            r11 = r2
        L_0x0049:
            if (r3 == 0) goto L_0x0051
            java.lang.Boolean r1 = r3.C()
            r12 = r1
            goto L_0x0052
        L_0x0051:
            r12 = r2
        L_0x0052:
            java.util.ArrayList r13 = new java.util.ArrayList
            if (r3 == 0) goto L_0x005b
            java.util.List r1 = r3.v()
            goto L_0x005c
        L_0x005b:
            r1 = r2
        L_0x005c:
            if (r1 != 0) goto L_0x0062
            java.util.List r1 = kotlin.collections.CollectionsKt__CollectionsKt.F()
        L_0x0062:
            java.util.Collection r1 = (java.util.Collection) r1
            r13.<init>(r1)
            java.util.ArrayList r14 = new java.util.ArrayList
            if (r3 == 0) goto L_0x006f
            java.util.List r2 = r3.u()
        L_0x006f:
            if (r2 != 0) goto L_0x0075
            java.util.List r2 = kotlin.collections.CollectionsKt__CollectionsKt.F()
        L_0x0075:
            java.util.Collection r2 = (java.util.Collection) r2
            r14.<init>(r2)
            r1 = 0
            r16 = 1040(0x410, float:1.457E-42)
            r17 = 0
            r4 = r15
            r2 = r15
            r15 = r1
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            goto L_0x0007
        L_0x0086:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel.z(com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo):void");
    }
}
