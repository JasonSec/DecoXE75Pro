package com.tplink.apps.feature.tss.viewmodel;

import android.widget.ImageView;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.tss.model.TssResourceBean;
import com.tplink.apps.data.tss.repository.f;
import com.tplink.apps.data.tss.repository.h;
import dagger.hilt.android.lifecycle.HiltViewModel;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010\u0018\u001a\u00020\u0015\u0012\u0006\u0010\u001c\u001a\u00020\u0019¢\u0006\u0004\b\u001f\u0010 J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0014\u0010\n\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0006\u0010\f\u001a\u00020\u000bJ\u0006\u0010\r\u001a\u00020\u0004J\u0006\u0010\u000e\u001a\u00020\u000bJ\u000e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002J\u0016\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006!"}, d2 = {"Lcom/tplink/apps/feature/tss/viewmodel/TssLocalDeviceViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "", "brandType", "", "j", "i", "", "Lcom/tplink/apps/data/tss/model/TssDeviceBean;", "result", "k", "Lkotlin/d1;", "h", "l", "n", "g", "Landroid/widget/ImageView;", "imageView", "Lcom/tplink/apps/data/tss/model/TssResourceBean;", "tssDevice", "m", "Lcom/tplink/apps/data/tss/repository/f;", "c", "Lcom/tplink/apps/data/tss/repository/f;", "tssLocalRepository", "Lcom/tplink/apps/data/tss/repository/h;", "d", "Lcom/tplink/apps/data/tss/repository/h;", "tssResourceRepository", "Landroidx/lifecycle/m0;", "stateHandle", "<init>", "(Landroidx/lifecycle/m0;Lcom/tplink/apps/data/tss/repository/f;Lcom/tplink/apps/data/tss/repository/h;)V", "tss_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class TssLocalDeviceViewModel extends BaseSavedStateViewModel {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final f f43527c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final h f43528d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public TssLocalDeviceViewModel(@NotNull m0 m0Var, @NotNull f fVar, @NotNull h hVar) {
        super(m0Var);
        f0.p(m0Var, "stateHandle");
        f0.p(fVar, "tssLocalRepository");
        f0.p(hVar, "tssResourceRepository");
        this.f43527c = fVar;
        this.f43528d = hVar;
    }

    public final void g(@NotNull String str) {
        f0.p(str, "brandType");
        this.f43528d.b(str);
    }

    public final void h() {
        this.f43527c.b();
    }

    public final boolean i(@NotNull String str) {
        f0.p(str, "brandType");
        return f0.g(str, "Deco") && this.f43527c.l().contains("Deco");
    }

    public final boolean j(@NotNull String str) {
        f0.p(str, "brandType");
        return !this.f43527c.l().contains(str);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0022, code lost:
        r3 = (r3 = r2.f43527c.s(r3.next().getDeviceMac())).getMeshType();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean k(@org.jetbrains.annotations.NotNull java.util.List<com.tplink.apps.data.tss.model.TssDeviceBean> r3) {
        /*
            r2 = this;
            java.lang.String r0 = "result"
            kotlin.jvm.internal.f0.p(r3, r0)
            java.util.Iterator r3 = r3.iterator()
            boolean r0 = r3.hasNext()
            r1 = 0
            if (r0 == 0) goto L_0x0033
            java.lang.Object r3 = r3.next()
            com.tplink.apps.data.tss.model.TssDeviceBean r3 = (com.tplink.apps.data.tss.model.TssDeviceBean) r3
            com.tplink.apps.data.tss.repository.f r0 = r2.f43527c
            java.lang.String r3 = r3.getDeviceMac()
            com.tplink.apps.data.tss.model.TssNetworkBean r3 = r0.s(r3)
            if (r3 == 0) goto L_0x0033
            java.util.List r3 = r3.getMeshType()
            if (r3 == 0) goto L_0x0033
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            r0 = 1
            r3 = r3 ^ r0
            if (r3 != r0) goto L_0x0033
            r1 = r0
        L_0x0033:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.tss.viewmodel.TssLocalDeviceViewModel.k(java.util.List):boolean");
    }

    public final boolean l() {
        return this.f43527c.r();
    }

    public final void m(@NotNull ImageView imageView, @NotNull TssResourceBean tssResourceBean) {
        f0.p(imageView, "imageView");
        f0.p(tssResourceBean, "tssDevice");
        this.f43528d.a(imageView, tssResourceBean);
    }

    public final void n() {
        this.f43527c.o();
    }
}
