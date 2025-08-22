package com.tplink.apps.feature.trafficusage.view;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelLazy;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.d;
import com.tplink.apps.data.trafficusage.model.TrafficUsageClientBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.trafficusage.bean.TrafficUsageParams;
import com.tplink.apps.feature.trafficusage.c;
import com.tplink.apps.feature.trafficusage.helper.a;
import com.tplink.apps.feature.trafficusage.view.TrafficUsageClientInfoFragment;
import com.tplink.apps.feature.trafficusage.viewmodel.TrafficUsageClientViewModel;
import com.tplink.design.topbar.TPMaterialToolBar;
import dagger.hilt.android.AndroidEntryPoint;
import java.io.Serializable;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b \u0010!J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\u0012\u0010\n\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014J\u0012\u0010\u000b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014R\u001b\u0010\u0011\u001a\u00020\f8BX\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001c¨\u0006$"}, d2 = {"Lcom/tplink/apps/feature/trafficusage/view/TrafficUsageClientActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Lu9/a;", "Lkotlin/d1;", "q2", "u2", "s2", "v2", "Landroid/os/Bundle;", "savedInstanceState", "p2", "e2", "Lcom/tplink/apps/feature/trafficusage/viewmodel/TrafficUsageClientViewModel;", "S", "Lkotlin/p;", "r2", "()Lcom/tplink/apps/feature/trafficusage/viewmodel/TrafficUsageClientViewModel;", "mViewModel", "Lcom/tplink/apps/data/trafficusage/model/TrafficUsageClientBean;", "W", "Lcom/tplink/apps/data/trafficusage/model/TrafficUsageClientBean;", "mClient", "", "X", "Ljava/lang/String;", "mDisplayMode", "Lcom/tplink/apps/feature/trafficusage/bean/TrafficUsageParams;", "Y", "Lcom/tplink/apps/feature/trafficusage/bean/TrafficUsageParams;", "mDayTrafficUsageParams", "Z", "mWeekTrafficUsageParams", "<init>", "()V", "b1", "a", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
public final class TrafficUsageClientActivity extends Hilt_TrafficUsageClientActivity<u9.a> {
    @NotNull

    /* renamed from: b1  reason: collision with root package name */
    public static final a f43247b1 = new a((u) null);
    @NotNull

    /* renamed from: i1  reason: collision with root package name */
    public static final String f43248i1 = "trafficUsageParams";
    @NotNull

    /* renamed from: v1  reason: collision with root package name */
    public static final String f43249v1 = "trafficUsageClient";
    @NotNull
    private final p S = new ViewModelLazy(n0.d(TrafficUsageClientViewModel.class), new TrafficUsageClientActivity$special$$inlined$viewModels$default$2(this), new TrafficUsageClientActivity$special$$inlined$viewModels$default$1(this), new TrafficUsageClientActivity$special$$inlined$viewModels$default$3((gm.a) null, this));
    /* access modifiers changed from: private */
    @Nullable
    public TrafficUsageClientBean W;
    @NotNull
    private String X = "day";
    /* access modifiers changed from: private */
    @Nullable
    public TrafficUsageParams Y;
    /* access modifiers changed from: private */
    @Nullable
    public TrafficUsageParams Z;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/tplink/apps/feature/trafficusage/view/TrafficUsageClientActivity$a;", "", "", "TRAFFIC_USAGE_CLIENT", "Ljava/lang/String;", "TRAFFIC_USAGE_PARAMS", "<init>", "()V", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/trafficusage/view/TrafficUsageClientActivity$b", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "", "position", "Lkotlin/d1;", "onPageSelected", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TrafficUsageClientActivity f43250a;

        b(TrafficUsageClientActivity trafficUsageClientActivity) {
            this.f43250a = trafficUsageClientActivity;
        }

        public void onPageSelected(int i10) {
            if (i10 == 1) {
                this.f43250a.r2().F0();
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/apps/feature/trafficusage/view/TrafficUsageClientActivity$c", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "", "getItemCount", "position", "Landroidx/fragment/app/Fragment;", "g", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
    public static final class c extends FragmentStateAdapter {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ TrafficUsageClientActivity f43251l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(TrafficUsageClientActivity trafficUsageClientActivity) {
            super((FragmentActivity) trafficUsageClientActivity);
            this.f43251l = trafficUsageClientActivity;
        }

        @NotNull
        public Fragment g(int i10) {
            TrafficUsageClientInfoFragment.a aVar;
            TrafficUsageParams trafficUsageParams;
            if (i10 == 0 || i10 != 1) {
                aVar = TrafficUsageClientInfoFragment.C;
                trafficUsageParams = this.f43251l.Y;
            } else {
                aVar = TrafficUsageClientInfoFragment.C;
                trafficUsageParams = this.f43251l.Z;
            }
            return aVar.a(trafficUsageParams, this.f43251l.W);
        }

        public int getItemCount() {
            return 2;
        }
    }

    private final void q2() {
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            Serializable serializable = extras.getSerializable(f43248i1);
            if (serializable != null) {
                Calendar L = b7.b.L();
                L.set(11, 12);
                long timeInMillis = L.getTimeInMillis();
                f0.n(serializable, "null cannot be cast to non-null type com.tplink.apps.feature.trafficusage.bean.TrafficUsageParams");
                TrafficUsageParams trafficUsageParams = (TrafficUsageParams) serializable;
                if (f0.g(trafficUsageParams.getPeriodMode(), "day")) {
                    this.X = "day";
                    this.Y = trafficUsageParams;
                    a.C0365a aVar = com.tplink.apps.feature.trafficusage.helper.a.f43219a;
                    trafficUsageParams = new TrafficUsageParams("week", aVar.h(timeInMillis), Long.valueOf(aVar.f(timeInMillis)));
                } else {
                    this.X = "week";
                    this.Y = new TrafficUsageParams("day", timeInMillis, (Long) null);
                }
                this.Z = trafficUsageParams;
            }
            Serializable serializable2 = extras.getSerializable(f43249v1);
            if (serializable2 != null) {
                f0.n(serializable2, "null cannot be cast to non-null type com.tplink.apps.data.trafficusage.model.TrafficUsageClientBean");
                this.W = (TrafficUsageClientBean) serializable2;
            }
        }
    }

    /* access modifiers changed from: private */
    public final TrafficUsageClientViewModel r2() {
        return (TrafficUsageClientViewModel) this.S.getValue();
    }

    private final void s2() {
        v2();
        new d(((u9.a) J1()).f51959d, ((u9.a) J1()).f51961f, new f()).a();
    }

    /* access modifiers changed from: private */
    public static final void t2(TabLayout.g gVar, int i10) {
        f0.p(gVar, "tab");
        gVar.C((i10 == 0 || i10 != 1) ? c.f.mp_gc_traffic_usage_day : c.f.mp_gc_traffic_usage_week);
    }

    private final void u2() {
        String str;
        ((u9.a) J1()).f51961f.setVisibility(0);
        TPMaterialToolBar tPMaterialToolBar = ((u9.a) J1()).f51960e.f22378b;
        TrafficUsageClientBean trafficUsageClientBean = this.W;
        if (trafficUsageClientBean == null || (str = trafficUsageClientBean.getClientName()) == null) {
            str = getString(c.k.unknown_client_name);
        }
        tPMaterialToolBar.setTitle(str);
        f1(((u9.a) J1()).f51960e.f22378b);
        s2();
        ((u9.a) J1()).getRoot().setBackgroundResource(b.e.tpds_color_surface);
        ((u9.a) J1()).f51961f.setCurrentItem(f0.g(this.X, "day") ^ true ? 1 : 0, true);
    }

    private final void v2() {
        ((u9.a) J1()).f51961f.setAdapter(new c(this));
        ((u9.a) J1()).f51961f.setCurrentItem(0, true);
        ((u9.a) J1()).f51961f.setUserInputEnabled(false);
        ((u9.a) J1()).f51961f.registerOnPageChangeCallback(new b(this));
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        q2();
        u2();
        r2().V();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: p2 */
    public u9.a t1(@Nullable Bundle bundle) {
        u9.a c10 = u9.a.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }
}
