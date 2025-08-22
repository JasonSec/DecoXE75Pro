package com.tplink.apps.feature.trafficusage.view;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelLazy;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.d;
import com.tplink.apps.feature.trafficusage.c;
import com.tplink.apps.feature.trafficusage.view.TrafficUsageInfoFragment;
import com.tplink.apps.feature.trafficusage.viewmodel.TrafficUsageDetailViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0012\u0010\t\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014R\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/tplink/apps/feature/trafficusage/view/TrafficUsageActivity;", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Lu9/a;", "Lkotlin/d1;", "q2", "o2", "r2", "Landroid/os/Bundle;", "savedInstanceState", "m2", "e2", "Lcom/tplink/apps/feature/trafficusage/viewmodel/TrafficUsageDetailViewModel;", "S", "Lkotlin/p;", "n2", "()Lcom/tplink/apps/feature/trafficusage/viewmodel/TrafficUsageDetailViewModel;", "mViewModel", "<init>", "()V", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class TrafficUsageActivity extends Hilt_TrafficUsageActivity<u9.a> {
    @NotNull
    private final p S = new ViewModelLazy(n0.d(TrafficUsageDetailViewModel.class), new TrafficUsageActivity$special$$inlined$viewModels$default$2(this), new TrafficUsageActivity$special$$inlined$viewModels$default$1(this), new TrafficUsageActivity$special$$inlined$viewModels$default$3((gm.a) null, this));

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/trafficusage/view/TrafficUsageActivity$a", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "", "position", "Lkotlin/d1;", "onPageSelected", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TrafficUsageActivity f43245a;

        a(TrafficUsageActivity trafficUsageActivity) {
            this.f43245a = trafficUsageActivity;
        }

        public void onPageSelected(int i10) {
            if (i10 == 1) {
                this.f43245a.n2().q0();
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/apps/feature/trafficusage/view/TrafficUsageActivity$b", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "", "getItemCount", "position", "Landroidx/fragment/app/Fragment;", "g", "trafficusage_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends FragmentStateAdapter {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f43246l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(TrafficUsageActivity trafficUsageActivity, String str) {
            super((FragmentActivity) trafficUsageActivity);
            this.f43246l = str;
        }

        @NotNull
        public Fragment g(int i10) {
            TrafficUsageInfoFragment.a aVar;
            String str = "day";
            if (i10 == 0 || i10 != 1) {
                aVar = TrafficUsageInfoFragment.H;
            } else {
                aVar = TrafficUsageInfoFragment.H;
                str = "week";
            }
            return aVar.a(str, this.f43246l);
        }

        public int getItemCount() {
            return 2;
        }
    }

    /* access modifiers changed from: private */
    public final TrafficUsageDetailViewModel n2() {
        return (TrafficUsageDetailViewModel) this.S.getValue();
    }

    private final void o2() {
        r2();
        new d(((u9.a) J1()).f51959d, ((u9.a) J1()).f51961f, new d()).a();
    }

    /* access modifiers changed from: private */
    public static final void p2(TabLayout.g gVar, int i10) {
        f0.p(gVar, "tab");
        gVar.C((i10 == 0 || i10 != 1) ? c.f.mp_gc_traffic_usage_day : c.f.mp_gc_traffic_usage_week);
    }

    private final void q2() {
        ((u9.a) J1()).f51960e.f22378b.setTitle(getString(c.f.mp_gc_traffic_usage));
        f1(((u9.a) J1()).f51960e.f22378b);
        o2();
        ((u9.a) J1()).getRoot().setBackgroundResource(b.e.tpds_color_surface);
    }

    private final void r2() {
        ((u9.a) J1()).f51961f.setAdapter(new b(this, getIntent().getStringExtra(com.tplink.tpm5.util.extensions.b.f79475b)));
        ((u9.a) J1()).f51961f.setCurrentItem(0, true);
        ((u9.a) J1()).f51961f.setUserInputEnabled(false);
        if (n2().W()) {
            ((u9.a) J1()).f51961f.registerOnPageChangeCallback(new a(this));
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        q2();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: m2 */
    public u9.a t1(@Nullable Bundle bundle) {
        u9.a c10 = u9.a.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }
}
