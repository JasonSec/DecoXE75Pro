package com.tplink.apps.feature.trafficusage.view;

import android.os.Bundle;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.lifecycle.ViewModelLazy;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.trafficusage.c;
import com.tplink.apps.feature.trafficusage.viewmodel.TrafficUsageDetailViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import gm.a;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u9.b;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0012\u0010\b\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014R\u001b\u0010\u000f\u001a\u00020\n8BX\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/tplink/apps/feature/trafficusage/view/TrafficUsageSettingsActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Lu9/b;", "Lkotlin/d1;", "u2", "q2", "Landroid/os/Bundle;", "savedInstanceState", "p2", "e2", "Lcom/tplink/apps/feature/trafficusage/viewmodel/TrafficUsageDetailViewModel;", "S", "Lkotlin/p;", "t2", "()Lcom/tplink/apps/feature/trafficusage/viewmodel/TrafficUsageDetailViewModel;", "mViewModel", "<init>", "()V", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class TrafficUsageSettingsActivity extends Hilt_TrafficUsageSettingsActivity<b> {
    @NotNull
    private final p S = new ViewModelLazy(n0.d(TrafficUsageDetailViewModel.class), new TrafficUsageSettingsActivity$special$$inlined$viewModels$default$2(this), new TrafficUsageSettingsActivity$special$$inlined$viewModels$default$1(this), new TrafficUsageSettingsActivity$special$$inlined$viewModels$default$3((a) null, this));

    public static final /* synthetic */ b o2(TrafficUsageSettingsActivity trafficUsageSettingsActivity) {
        return (b) trafficUsageSettingsActivity.J1();
    }

    private final void q2() {
        t2().D().j(this, new m1(new TrafficUsageSettingsActivity$doSubscribeViewModel$1(this)));
        t2().J().j(this, new n1(new TrafficUsageSettingsActivity$doSubscribeViewModel$2(this)));
    }

    /* access modifiers changed from: private */
    public static final void r2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void s2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final TrafficUsageDetailViewModel t2() {
        return (TrafficUsageDetailViewModel) this.S.getValue();
    }

    private final void u2() {
        TextView textView;
        setTitle(c.f.mp_gc_traffic_usage_settings);
        int i10 = 0;
        if (t2().S()) {
            ((b) J1()).f51966e.setActionMode(0);
            ((b) J1()).f51966e.setContentText(f0.g(t2().D().f(), Boolean.TRUE) ? c.k.common_enabled : c.k.common_disabled);
            ((b) J1()).f51964c.setText(c.f.mp_gc_manager_disable_hint);
            textView = ((b) J1()).f51965d;
            i10 = 8;
        } else {
            ((b) J1()).f51966e.setActionMode(3);
            ((b) J1()).f51966e.getActionSwitch().setOnUserCheckedChangeListener(new l1(this));
            ((b) J1()).f51966e.getActionSwitch().setEnabled(false);
            ((b) J1()).f51964c.setText(c.f.mp_gc_detailed_traffic_usage_tip1);
            textView = ((b) J1()).f51965d;
        }
        textView.setVisibility(i10);
    }

    /* access modifiers changed from: private */
    public static final void v2(TrafficUsageSettingsActivity trafficUsageSettingsActivity, CompoundButton compoundButton, boolean z10, boolean z11) {
        f0.p(trafficUsageSettingsActivity, "this$0");
        f0.p(compoundButton, "<anonymous parameter 0>");
        if (z11) {
            trafficUsageSettingsActivity.t2().e0(z10);
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        u2();
        q2();
        t2().C();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: p2 */
    public b t1(@Nullable Bundle bundle) {
        b c10 = b.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }
}
