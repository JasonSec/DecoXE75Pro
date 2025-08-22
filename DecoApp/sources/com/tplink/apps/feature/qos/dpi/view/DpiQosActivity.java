package com.tplink.apps.feature.qos.dpi.view;

import android.os.Bundle;
import android.view.MotionEvent;
import androidx.fragment.app.FragmentManager;
import androidx.navigation.NavController;
import androidx.navigation.NavGraph;
import com.tplink.apps.data.qos.dpi.model.b;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosAppViewModel;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import k8.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u001f\u0010 J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0012\u0010\n\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014J\u0012\u0010\u000b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014J\b\u0010\f\u001a\u00020\u0003H\u0016J\u0012\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00178BX\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/view/DpiQosActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Lk8/a;", "Lkotlin/d1;", "r2", "", "startDestinationRes", "u2", "Landroid/os/Bundle;", "savedInstanceState", "o2", "e2", "finish", "Landroid/view/MotionEvent;", "ev", "", "dispatchTouchEvent", "Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosViewModel;", "S", "Lkotlin/p;", "q2", "()Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosViewModel;", "mViewModel", "Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosAppViewModel;", "W", "p2", "()Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosAppViewModel;", "mAppViewModel", "X", "I", "mCurrentStartDestination", "<init>", "()V", "dpi_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class DpiQosActivity extends Hilt_DpiQosActivity<a> {
    @NotNull
    private final p S = r.a(new DpiQosActivity$mViewModel$2(this));
    @NotNull
    private final p W = r.a(new DpiQosActivity$mAppViewModel$2(this));
    /* access modifiers changed from: private */
    public int X;

    private final DpiQosAppViewModel p2() {
        return (DpiQosAppViewModel) this.W.getValue();
    }

    private final DpiQosViewModel q2() {
        return (DpiQosViewModel) this.S.getValue();
    }

    /* access modifiers changed from: private */
    public final void r2() {
        b j10 = q2().j();
        u2((j10 == null || p2().M().isEmpty()) ? c.C0337c.fragment_blank : (!j10.s() || !j10.d()) ? c.C0337c.fragment_introduce : c.C0337c.fragment_overview);
    }

    /* access modifiers changed from: private */
    public static final void s2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void t2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void u2(int i10) {
        if (this.X != i10) {
            NavController a10 = androidx.navigation.b.a(this, c.C0337c.qos_fragment_container);
            NavGraph b10 = a10.M().b(c.f.nav_qos_info_graph);
            b10.u0(i10);
            a10.N0(b10, (Bundle) null);
            this.X = i10;
        }
    }

    public boolean dispatchTouchEvent(@Nullable MotionEvent motionEvent) {
        FragmentManager B0 = B0();
        f0.o(B0, "supportFragmentManager");
        if (t2.a(B0, motionEvent)) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        q2().O();
        q2().m().j(this, new a(new DpiQosActivity$subscribeViewModel$1(this)));
        p2().N().j(this, new b(new DpiQosActivity$subscribeViewModel$2(this)));
    }

    public void finish() {
        if (!androidx.navigation.b.a(this, c.C0337c.qos_fragment_container).s0()) {
            super.finish();
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: o2 */
    public a t1(@Nullable Bundle bundle) {
        a c10 = a.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }
}
