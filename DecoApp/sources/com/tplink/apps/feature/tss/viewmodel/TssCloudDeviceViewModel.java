package com.tplink.apps.feature.tss.viewmodel;

import android.widget.ImageView;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.apps.data.tss.model.TssResourceBean;
import com.tplink.apps.data.tss.repository.c;
import com.tplink.apps.data.tss.repository.h;
import dagger.hilt.android.lifecycle.HiltViewModel;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001/B!\b\u0007\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010%\u001a\u00020\"\u0012\u0006\u0010)\u001a\u00020&¢\u0006\u0004\b,\u0010-J\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u0014\u0010\n\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0014\u0010\u000b\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0014\u0010\f\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0006\u0010\r\u001a\u00020\u0002J\u0006\u0010\u000f\u001a\u00020\u000eJ\u0006\u0010\u0010\u001a\u00020\u0002J\u000e\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0004J\u0014\u0010\u0013\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0014\u0010\u0014\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0014\u0010\u0015\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0014\u0010\u0016\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0006\u0010\u0017\u001a\u00020\u0002J\u0006\u0010\u0018\u001a\u00020\u000eJ\u0014\u0010\u001a\u001a\u00020\u00192\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u000e\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004J\u0016\u0010 \u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eJ\u0006\u0010!\u001a\u00020\u0002R\u0014\u0010%\u001a\u00020\"8\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8\u0002X\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u00060"}, d2 = {"Lcom/tplink/apps/feature/tss/viewmodel/TssCloudDeviceViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "", "q", "", "brandType", "m", "", "Lcom/tplink/apps/data/tss/model/TssDeviceBean;", "tssDeviceList", "p", "n", "w", "s", "Lkotlin/d1;", "i", "v", "deviceType", "l", "k", "u", "t", "j", "r", "y", "", "h", "g", "Landroid/widget/ImageView;", "imageView", "Lcom/tplink/apps/data/tss/model/TssResourceBean;", "tssDevice", "x", "o", "Lcom/tplink/apps/data/tss/repository/c;", "c", "Lcom/tplink/apps/data/tss/repository/c;", "tssCloudRepository", "Lcom/tplink/apps/data/tss/repository/h;", "d", "Lcom/tplink/apps/data/tss/repository/h;", "tssResourceRepository", "Landroidx/lifecycle/m0;", "stateHandle", "<init>", "(Landroidx/lifecycle/m0;Lcom/tplink/apps/data/tss/repository/c;Lcom/tplink/apps/data/tss/repository/h;)V", "e", "a", "tss_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class TssCloudDeviceViewModel extends BaseSavedStateViewModel {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f43523e = new a((u) null);
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final String f43524f = "RANGEEXTENDER";
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final c f43525c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final h f43526d;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\u0006R\u001a\u0010\u0003\u001a\u00020\u00028\u0002XD¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/tplink/apps/feature/tss/viewmodel/TssCloudDeviceViewModel$a;", "", "", "RE_DEVICE_TYPE", "Ljava/lang/String;", "getRE_DEVICE_TYPE$annotations", "()V", "<init>", "tss_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        private static /* synthetic */ void a() {
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public TssCloudDeviceViewModel(@NotNull m0 m0Var, @NotNull c cVar, @NotNull h hVar) {
        super(m0Var);
        f0.p(m0Var, "stateHandle");
        f0.p(cVar, "tssCloudRepository");
        f0.p(hVar, "tssResourceRepository");
        this.f43525c = cVar;
        this.f43526d = hVar;
    }

    public final void g(@NotNull String str) {
        f0.p(str, "brandType");
        this.f43526d.b(str);
    }

    public final int h(@NotNull List<TssDeviceBean> list) {
        f0.p(list, "tssDeviceList");
        return this.f43525c.D(list);
    }

    public final void i() {
        this.f43525c.b();
    }

    public final boolean j(@NotNull List<TssDeviceBean> list) {
        f0.p(list, "tssDeviceList");
        for (TssDeviceBean deviceType : list) {
            if (!f0.g(deviceType.getDeviceType(), f43524f)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x003b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean k(@org.jetbrains.annotations.NotNull java.util.List<com.tplink.apps.data.tss.model.TssDeviceBean> r6) {
        /*
            r5 = this;
            java.lang.String r0 = "tssDeviceList"
            kotlin.jvm.internal.f0.p(r6, r0)
            int r0 = r6.size()
            r1 = 0
            r2 = 1
            if (r0 > r2) goto L_0x000e
            return r1
        L_0x000e:
            java.lang.Object r0 = r6.get(r1)
            com.tplink.apps.data.tss.model.TssDeviceBean r0 = (com.tplink.apps.data.tss.model.TssDeviceBean) r0
            java.lang.String r0 = r0.getDeviceGroupId()
            java.lang.Object r3 = r6.get(r1)
            com.tplink.apps.data.tss.model.TssDeviceBean r3 = (com.tplink.apps.data.tss.model.TssDeviceBean) r3
            java.lang.String r3 = r3.getBrandType()
            java.lang.String r4 = "Deco"
            boolean r3 = kotlin.jvm.internal.f0.g(r4, r3)
            if (r3 == 0) goto L_0x0057
            boolean r3 = android.text.TextUtils.isEmpty(r0)
            if (r3 == 0) goto L_0x0031
            goto L_0x0057
        L_0x0031:
            java.util.Iterator r6 = r6.iterator()
        L_0x0035:
            boolean r3 = r6.hasNext()
            if (r3 == 0) goto L_0x0056
            java.lang.Object r3 = r6.next()
            com.tplink.apps.data.tss.model.TssDeviceBean r3 = (com.tplink.apps.data.tss.model.TssDeviceBean) r3
            java.lang.String r4 = r3.getDeviceGroupId()
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 != 0) goto L_0x0055
            java.lang.String r3 = r3.getDeviceGroupId()
            boolean r3 = kotlin.jvm.internal.f0.g(r0, r3)
            if (r3 != 0) goto L_0x0035
        L_0x0055:
            return r1
        L_0x0056:
            return r2
        L_0x0057:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.tss.viewmodel.TssCloudDeviceViewModel.k(java.util.List):boolean");
    }

    public final boolean l(@NotNull String str) {
        f0.p(str, "deviceType");
        return f0.g(str, "Deco") && this.f43525c.l().contains("Deco");
    }

    public final boolean m(@NotNull String str) {
        f0.p(str, "brandType");
        return !this.f43525c.l().contains(str);
    }

    public final boolean n(@NotNull List<TssDeviceBean> list) {
        f0.p(list, "tssDeviceList");
        for (TssDeviceBean deviceMac : list) {
            if (this.f43525c.p(deviceMac.getDeviceMac(), "Easy Mesh")) {
                return true;
            }
        }
        return false;
    }

    public final boolean o() {
        return this.f43525c.d() && this.f43525c.l().contains("Archer");
    }

    public final boolean p(@NotNull List<TssDeviceBean> list) {
        f0.p(list, "tssDeviceList");
        for (TssDeviceBean foundByGatewayDevice : list) {
            if (foundByGatewayDevice.getFoundByGatewayDevice()) {
                return false;
            }
        }
        return true;
    }

    public final boolean q() {
        return this.f43525c.y();
    }

    public final boolean r() {
        return this.f43525c.r();
    }

    public final boolean s() {
        return this.f43525c.j().isEmpty();
    }

    public final boolean t(@NotNull List<TssDeviceBean> list) {
        f0.p(list, "tssDeviceList");
        for (TssDeviceBean deviceMac : list) {
            if (this.f43525c.p(deviceMac.getDeviceMac(), "One Mesh")) {
                return true;
            }
        }
        return false;
    }

    public final boolean u(@NotNull List<TssDeviceBean> list) {
        f0.p(list, "tssDeviceList");
        return this.f43525c.A(list);
    }

    public final boolean v() {
        return this.f43525c.B();
    }

    public final boolean w(@NotNull List<TssDeviceBean> list) {
        f0.p(list, "tssDeviceList");
        return this.f43525c.i(list);
    }

    public final void x(@NotNull ImageView imageView, @NotNull TssResourceBean tssResourceBean) {
        f0.p(imageView, "imageView");
        f0.p(tssResourceBean, "tssDevice");
        this.f43526d.a(imageView, tssResourceBean);
    }

    public final void y() {
        this.f43525c.o();
    }
}
