package com.tplink.apps.feature.advanced.more.rebootschedule.view;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.format.DateFormat;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import b.b;
import com.google.android.material.timepicker.MaterialTimePicker;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.advanced.more.c;
import com.tplink.apps.feature.advanced.more.rebootschedule.bean.RebootScheduleType;
import com.tplink.apps.feature.advanced.more.rebootschedule.viewModel.RebootScheduleViewModel;
import com.tplink.design.extentions.f;
import com.tplink.tpm5.component.more.wireless.viewmodel.a0;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import java.util.ArrayList;
import k7.m;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import m7.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.d;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 G2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001HB\u0007¢\u0006\u0004\bE\u0010FJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002J\b\u0010\u000b\u001a\u00020\u0004H\u0002J;\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00040\fH\u0002J\u0014\u0010\u0015\u001a\u00020\u0004*\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\f\u0010\u0016\u001a\u00020\u0004*\u00020\u0012H\u0002J\u000e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002J$\u0010 \u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0014J\u0012\u0010!\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0014J\u0018\u0010%\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u001b\u001a\u00020$H\u0016J\u0010\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020\u0012H\u0016J\u0018\u0010,\u001a\u00020\u00042\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\tH\u0016J\b\u0010-\u001a\u00020'H\u0014R\u001b\u00103\u001a\u00020.8BX\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0018\u00106\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010:\u001a\u0002078\u0002X\u0004¢\u0006\u0006\n\u0004\b8\u00109R$\u0010?\u001a\u0012\u0012\u0004\u0012\u00020\t0;j\b\u0012\u0004\u0012\u00020\t`<8\u0002X\u0004¢\u0006\u0006\n\u0004\b=\u0010>R$\u0010A\u001a\u0012\u0012\u0004\u0012\u00020\t0;j\b\u0012\u0004\u0012\u00020\t`<8\u0002X\u0004¢\u0006\u0006\n\u0004\b@\u0010>R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006I"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/rebootschedule/view/RebootScheduleFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lk7/m;", "Lm7/b$a;", "Lkotlin/d1;", "Q1", "", "hour", "minute", "", "O1", "R1", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "time", "onSuccess", "U1", "Landroid/view/MenuItem;", "Landroid/content/Context;", "context", "W1", "X1", "Landroidx/activity/result/g;", "Landroid/content/Intent;", "M1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "L1", "l1", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "onCreateOptionsMenu", "item", "", "onOptionsItemSelected", "Lcom/tplink/apps/feature/advanced/more/rebootschedule/bean/RebootScheduleType;", "type", "value", "I", "Q0", "Lcom/tplink/apps/feature/advanced/more/rebootschedule/viewModel/RebootScheduleViewModel;", "o", "Lkotlin/p;", "P1", "()Lcom/tplink/apps/feature/advanced/more/rebootschedule/viewModel/RebootScheduleViewModel;", "viewModel", "p", "Landroid/view/MenuItem;", "loadingMenuItem", "Lm7/b;", "q", "Lm7/b;", "adapter", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "r", "Ljava/util/ArrayList;", "week", "s", "mouth", "t", "Landroidx/activity/result/g;", "systemTimeLauncher", "<init>", "()V", "u", "a", "more_release"}, k = 1, mv = {1, 7, 1})
public final class RebootScheduleFragment extends Hilt_RebootScheduleFragment<m> implements b.a {
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    public static final a f30209u = new a((u) null);
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    private static final String f30210v = "from_conflict_page";

    /* renamed from: w  reason: collision with root package name */
    private static sb.c f30211w;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f30212o = FragmentViewModelLazyKt.h(this, n0.d(RebootScheduleViewModel.class), new RebootScheduleFragment$special$$inlined$activityViewModels$default$1(this), new RebootScheduleFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new RebootScheduleFragment$special$$inlined$activityViewModels$default$3(this));
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    public MenuItem f30213p;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    public final m7.b f30214q = new m7.b();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public final ArrayList<String> f30215r = new ArrayList<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    public final ArrayList<String> f30216s = new ArrayList<>();
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    private final g<Intent> f30217t = M1();

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/rebootschedule/view/RebootScheduleFragment$a;", "", "", "FROM_CONFLICT_PAGE", "Ljava/lang/String;", "<init>", "()V", "more_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f30218a;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        static {
            /*
                com.tplink.apps.feature.advanced.more.rebootschedule.bean.RebootScheduleType[] r0 = com.tplink.apps.feature.advanced.more.rebootschedule.bean.RebootScheduleType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.apps.feature.advanced.more.rebootschedule.bean.RebootScheduleType r1 = com.tplink.apps.feature.advanced.more.rebootschedule.bean.RebootScheduleType.REPEAT     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.tplink.apps.feature.advanced.more.rebootschedule.bean.RebootScheduleType r1 = com.tplink.apps.feature.advanced.more.rebootschedule.bean.RebootScheduleType.REBOOT_TIME     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f30218a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.advanced.more.rebootschedule.view.RebootScheduleFragment.b.<clinit>():void");
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/apps/feature/advanced/more/rebootschedule/view/RebootScheduleFragment$c", "Lcom/tplink/design/extentions/b;", "Landroid/widget/CompoundButton;", "button", "", "isChecked", "fromUser", "Lkotlin/d1;", "j", "more_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements com.tplink.design.extentions.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RebootScheduleFragment f30219a;

        c(RebootScheduleFragment rebootScheduleFragment) {
            this.f30219a = rebootScheduleFragment;
        }

        public void j(@NotNull CompoundButton compoundButton, boolean z10, boolean z11) {
            f0.p(compoundButton, a0.B);
            if (!z11) {
                return;
            }
            if (!z10 || this.f30219a.P1().C()) {
                this.f30219a.P1().N(z10);
            } else {
                this.f30219a.R1();
            }
        }
    }

    public static final /* synthetic */ m F1(RebootScheduleFragment rebootScheduleFragment) {
        return (m) rebootScheduleFragment.N0();
    }

    private final g<Intent> M1() {
        g<Intent> registerForActivityResult = registerForActivityResult(new b.n(), new j(this));
        f0.o(registerForActivityResult, "registerForActivityResul…systemTimeGet()\n        }");
        return registerForActivityResult;
    }

    /* access modifiers changed from: private */
    public static final void N1(RebootScheduleFragment rebootScheduleFragment, ActivityResult activityResult) {
        f0.p(rebootScheduleFragment, "this$0");
        rebootScheduleFragment.P1().S();
    }

    /* access modifiers changed from: private */
    public final String O1(int i10, int i11) {
        String string;
        String str;
        if (DateFormat.is24HourFormat(getContext())) {
            string = getString(c.g.mp_ad_led_time_format_24hr, Integer.valueOf(i10), Integer.valueOf(i11));
            str = "{\n            getString(…e\n            )\n        }";
        } else {
            int i12 = c.g.mp_ad_led_time_format_12hr;
            Object[] objArr = new Object[3];
            objArr[0] = Integer.valueOf(i10 == 0 ? 12 : i10 > 12 ? i10 - 12 : i10);
            objArr[1] = Integer.valueOf(i11);
            objArr[2] = getString(i10 < 12 ? c.k.common_unit_am : c.k.common_unit_pm);
            string = getString(i12, objArr);
            str = "{\n            getString(…)\n            )\n        }";
        }
        f0.o(string, str);
        return string;
    }

    /* access modifiers changed from: private */
    public final RebootScheduleViewModel P1() {
        return (RebootScheduleViewModel) this.f30212o.getValue();
    }

    private final void Q1() {
        ((m) N0()).f33745f.setAdapter(this.f30214q);
        this.f30214q.n(this);
        ((m) N0()).f33746g.f22378b.setTitle(getString(c.g.mp_ad_reboot_schedule));
        ((m) N0()).f33746g.f22378b.setNavigationIcon(F0(c.f.mp_svg_nav_arrow_start));
        j1(((m) N0()).f33746g.f22378b);
        ((m) N0()).f33743d.getActionSwitch().setOnUserCheckedChangeListener(new c(this));
        this.f30215r.add(getString(c.k.parent_control_time_control_sunday));
        this.f30215r.add(getString(c.k.parent_control_time_control_monday));
        this.f30215r.add(getString(c.k.parent_control_time_control_tuesday));
        this.f30215r.add(getString(c.k.parent_control_time_control_wednesday));
        this.f30215r.add(getString(c.k.parent_control_time_control_thursday));
        this.f30215r.add(getString(c.k.parent_control_time_control_friday));
        this.f30215r.add(getString(c.k.parent_control_time_control_saturday));
        ArrayList<String> arrayList = this.f30216s;
        String[] stringArray = getResources().getStringArray(c.a.mp_ad_reboot_schedule_mouth);
        f0.o(stringArray, "resources.getStringArray…ad_reboot_schedule_mouth)");
        arrayList.addAll(m.t(stringArray));
    }

    /* access modifiers changed from: private */
    public final void R1() {
        new x2.b(requireContext()).m(c.g.mp_ad_reboot_schedule_enable_tip).B(c.g.mp_ad_go_to_system_time_action, new g(this)).r(c.k.common_cancel, new h(this)).d(false).O();
    }

    /* access modifiers changed from: private */
    public static final void S1(RebootScheduleFragment rebootScheduleFragment, DialogInterface dialogInterface, int i10) {
        f0.p(rebootScheduleFragment, "this$0");
        ((m) rebootScheduleFragment.N0()).f33743d.getActionSwitch().toggle();
        Intent s02 = BaseMvvmFragment.s0(rebootScheduleFragment, "tplink://modular.platform/feature/more/system/system_time", (Bundle) null, (Integer) null, 6, (Object) null);
        s02.putExtra(f30210v, true);
        rebootScheduleFragment.f30217t.b(s02);
    }

    /* access modifiers changed from: private */
    public static final void T1(RebootScheduleFragment rebootScheduleFragment, DialogInterface dialogInterface, int i10) {
        f0.p(rebootScheduleFragment, "this$0");
        ((m) rebootScheduleFragment.N0()).f33743d.getActionSwitch().toggle();
    }

    /* access modifiers changed from: private */
    public final void U1(int i10, int i11, l<? super Integer, d1> lVar) {
        MaterialTimePicker.d m10 = new MaterialTimePicker.d().k(i10).m(i11);
        f0.o(m10, "Builder()\n            .s…       .setMinute(minute)");
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        MaterialTimePicker j10 = f.m(m10, requireContext).l(0).t(c.g.mp_ad_reboot_schedule_timepicker_card_title).j();
        f0.o(j10, "Builder()\n            .s…tle)\n            .build()");
        j10.w0(new i(j10, lVar));
        FragmentActivity activity = getActivity();
        FragmentManager B0 = activity != null ? activity.B0() : null;
        f0.m(B0);
        j10.show(B0, RebootScheduleFragment.class.getSimpleName());
    }

    /* access modifiers changed from: private */
    public static final void V1(MaterialTimePicker materialTimePicker, l lVar, View view) {
        if (f30211w == null) {
            f30211w = new sb.c();
        }
        if (!f30211w.b(d.b("com/tplink/apps/feature/advanced/more/rebootschedule/view/RebootScheduleFragment", "showTimePicker$lambda$6", new Object[]{view}))) {
            f0.p(materialTimePicker, "$picker");
            f0.p(lVar, "$onSuccess");
            lVar.invoke(Integer.valueOf((materialTimePicker.y0() * 60) + materialTimePicker.A0()));
        }
    }

    private final void W1(MenuItem menuItem, Context context) {
        menuItem.setActionView(View.inflate(context, b.k.tpds_menu_action_view_toolbar_loading, (ViewGroup) null));
    }

    /* access modifiers changed from: private */
    public final void X1(MenuItem menuItem) {
        menuItem.setActionView((View) null);
    }

    /* access modifiers changed from: private */
    public static final void Y1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void Z1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void a2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void b2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public void I(@NotNull RebootScheduleType rebootScheduleType, @NotNull String str) {
        f0.p(rebootScheduleType, "type");
        f0.p(str, "value");
        int i10 = b.f30218a[rebootScheduleType.ordinal()];
        if (i10 == 1) {
            androidx.navigation.fragment.f.a(this).V(c.C0293c.action_rebootScheduleFragment_to_repeatFragment);
        } else if (i10 == 2) {
            P1().R();
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: L1 */
    public m q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        setHasOptionsMenu(true);
        m d10 = m.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }

    /* access modifiers changed from: protected */
    public boolean Q0() {
        MenuItem menuItem = this.f30213p;
        return menuItem != null && menuItem.isEnabled();
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        Q1();
        P1().B().j(getViewLifecycleOwner(), new c(new RebootScheduleFragment$subscribeViewModel$1(this)));
        P1().z().j(getViewLifecycleOwner(), new com.tplink.apps.extensions.livedata.b(new RebootScheduleFragment$subscribeViewModel$2(this)));
        P1().x().j(getViewLifecycleOwner(), new com.tplink.apps.extensions.livedata.b(new RebootScheduleFragment$subscribeViewModel$3(this)));
        P1().y().j(getViewLifecycleOwner(), new d(new RebootScheduleFragment$subscribeViewModel$4(this)));
        P1().s().j(getViewLifecycleOwner(), new e(new RebootScheduleFragment$subscribeViewModel$5(this)));
        P1().w().j(getViewLifecycleOwner(), new f(new RebootScheduleFragment$subscribeViewModel$6(this)));
    }

    public void onCreateOptionsMenu(@NotNull Menu menu, @NotNull MenuInflater menuInflater) {
        f0.p(menu, "menu");
        f0.p(menuInflater, "inflater");
        super.onCreateOptionsMenu(menu, menuInflater);
        menu.clear();
        menuInflater.inflate(c.i.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(c.g.common_save);
        this.f30213p = findItem;
        if (findItem != null) {
            findItem.setVisible(true);
        }
        MenuItem menuItem = this.f30213p;
        if (menuItem != null) {
            menuItem.setShowAsAction(2);
        }
        MenuItem menuItem2 = this.f30213p;
        if (menuItem2 != null) {
            Boolean f10 = P1().B().f();
            menuItem2.setEnabled(f10 == null ? false : f10.booleanValue());
        }
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (f0.g(menuItem, this.f30213p)) {
            Context requireContext = requireContext();
            f0.o(requireContext, "requireContext()");
            W1(menuItem, requireContext);
            P1().F();
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
