package com.tplink.apps.feature.advanced.more.rebootschedule.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.navigation.fragment.f;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.advanced.more.c;
import com.tplink.apps.feature.advanced.more.rebootschedule.viewModel.RebootScheduleViewModel;
import com.tplink.tpm5.component.more.wireless.viewmodel.a0;
import com.zyyoona7.wheel.WheelView;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import java.util.ArrayList;
import k7.n;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ$\u0010\t\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014J\u0012\u0010\u000b\u001a\u00020\n2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014J\u0006\u0010\f\u001a\u00020\nR\u001b\u0010\u0012\u001a\u00020\r8BX\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R$\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0013j\b\u0012\u0004\u0012\u00020\u0014`\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R$\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0013j\b\u0012\u0004\u0012\u00020\u0014`\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017¨\u0006\u001d"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/rebootschedule/view/RepeatFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lk7/n;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "C1", "Lkotlin/d1;", "l1", "E1", "Lcom/tplink/apps/feature/advanced/more/rebootschedule/viewModel/RebootScheduleViewModel;", "o", "Lkotlin/p;", "D1", "()Lcom/tplink/apps/feature/advanced/more/rebootschedule/viewModel/RebootScheduleViewModel;", "viewModel", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "p", "Ljava/util/ArrayList;", "week", "q", "mouth", "<init>", "()V", "more_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class RepeatFragment extends Hilt_RepeatFragment<n> {

    /* renamed from: r  reason: collision with root package name */
    private static sb.c f30221r;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f30222o = FragmentViewModelLazyKt.h(this, n0.d(RebootScheduleViewModel.class), new RepeatFragment$special$$inlined$activityViewModels$default$1(this), new RepeatFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new RepeatFragment$special$$inlined$activityViewModels$default$3(this));
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    public final ArrayList<String> f30223p = new ArrayList<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    public final ArrayList<String> f30224q = new ArrayList<>();

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J$\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\n"}, d2 = {"com/tplink/apps/feature/advanced/more/rebootschedule/view/RepeatFragment$a", "Lvk/b;", "Lcom/zyyoona7/wheel/WheelView;", "wheelView", "Lcom/zyyoona7/wheel/adapter/a;", "adapter", "", "position", "Lkotlin/d1;", "b", "more_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements vk.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RepeatFragment f30225a;

        a(RepeatFragment repeatFragment) {
            this.f30225a = repeatFragment;
        }

        public void b(@NotNull WheelView wheelView, @NotNull com.zyyoona7.wheel.adapter.a<?> aVar, int i10) {
            f0.p(wheelView, "wheelView");
            f0.p(aVar, "adapter");
            this.f30225a.D1().O(i10);
            RepeatFragment.z1(this.f30225a).f33749c.setContentDescription((CharSequence) RepeatFragment.z1(this.f30225a).f33749c.getItem(i10));
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/advanced/more/rebootschedule/view/RepeatFragment$b", "Lcom/tplink/design/extentions/b;", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", "Lkotlin/d1;", "j", "more_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements com.tplink.design.extentions.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RepeatFragment f30226a;

        b(RepeatFragment repeatFragment) {
            this.f30226a = repeatFragment;
        }

        public void j(@NotNull CompoundButton compoundButton, boolean z10, boolean z11) {
            f0.p(compoundButton, a0.B);
            if (z11 && z10) {
                this.f30226a.D1().q();
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/advanced/more/rebootschedule/view/RepeatFragment$c", "Lcom/tplink/design/extentions/b;", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", "Lkotlin/d1;", "j", "more_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements com.tplink.design.extentions.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RepeatFragment f30227a;

        c(RepeatFragment repeatFragment) {
            this.f30227a = repeatFragment;
        }

        public void j(@NotNull CompoundButton compoundButton, boolean z10, boolean z11) {
            f0.p(compoundButton, a0.B);
            if (z11 && z10) {
                this.f30227a.D1().V();
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/advanced/more/rebootschedule/view/RepeatFragment$d", "Lcom/tplink/design/extentions/b;", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", "Lkotlin/d1;", "j", "more_release"}, k = 1, mv = {1, 7, 1})
    public static final class d implements com.tplink.design.extentions.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RepeatFragment f30228a;

        d(RepeatFragment repeatFragment) {
            this.f30228a = repeatFragment;
        }

        public void j(@NotNull CompoundButton compoundButton, boolean z10, boolean z11) {
            f0.p(compoundButton, a0.B);
            if (z11 && z10) {
                this.f30228a.D1().D();
            }
        }
    }

    /* access modifiers changed from: private */
    public final RebootScheduleViewModel D1() {
        return (RebootScheduleViewModel) this.f30222o.getValue();
    }

    /* access modifiers changed from: private */
    public static final void F1(RepeatFragment repeatFragment, View view) {
        if (f30221r == null) {
            f30221r = new sb.c();
        }
        if (!f30221r.b(sb.d.b("com/tplink/apps/feature/advanced/more/rebootschedule/view/RepeatFragment", "initView$lambda$5", new Object[]{view}))) {
            f0.p(repeatFragment, "this$0");
            f.a(repeatFragment).s0();
        }
    }

    /* access modifiers changed from: private */
    public static final void G1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void H1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void I1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void J1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void K1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public static final /* synthetic */ n z1(RepeatFragment repeatFragment) {
        return (n) repeatFragment.N0();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: C1 */
    public n q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        n d10 = n.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }

    public final void E1() {
        ((n) N0()).f33753g.f22378b.setTitle(getString(c.g.mp_ad_reboot_schedule_repeat));
        ((n) N0()).f33753g.f22378b.setNavigationIcon(F0(c.f.mp_svg_nav_arrow_start));
        j1(((n) N0()).f33753g.f22378b);
        ((n) N0()).f33753g.f22378b.setNavigationOnClickListener(new m(this));
        ((n) N0()).f33749c.setOnItemSelectedListener(new a(this));
        ((n) N0()).f33750d.setOnUserCheckedChangeListener(new b(this));
        ((n) N0()).f33752f.setOnUserCheckedChangeListener(new c(this));
        ((n) N0()).f33751e.setOnUserCheckedChangeListener(new d(this));
        this.f30223p.add(getString(c.k.parent_control_time_control_sunday));
        this.f30223p.add(getString(c.k.parent_control_time_control_monday));
        this.f30223p.add(getString(c.k.parent_control_time_control_tuesday));
        this.f30223p.add(getString(c.k.parent_control_time_control_wednesday));
        this.f30223p.add(getString(c.k.parent_control_time_control_thursday));
        this.f30223p.add(getString(c.k.parent_control_time_control_friday));
        this.f30223p.add(getString(c.k.parent_control_time_control_saturday));
        ArrayList<String> arrayList = this.f30224q;
        String[] stringArray = getResources().getStringArray(c.a.mp_ad_reboot_schedule_mouth);
        f0.o(stringArray, "resources.getStringArray…ad_reboot_schedule_mouth)");
        arrayList.addAll(m.t(stringArray));
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        E1();
        D1().v().j(getViewLifecycleOwner(), new n(new RepeatFragment$subscribeViewModel$1(this)));
        D1().r().j(getViewLifecycleOwner(), new o(new RepeatFragment$subscribeViewModel$2(this)));
        D1().A().j(getViewLifecycleOwner(), new p(new RepeatFragment$subscribeViewModel$3(this)));
        D1().u().j(getViewLifecycleOwner(), new q(new RepeatFragment$subscribeViewModel$4(this)));
        D1().w().j(getViewLifecycleOwner(), new r(new RepeatFragment$subscribeViewModel$5(this)));
    }
}
