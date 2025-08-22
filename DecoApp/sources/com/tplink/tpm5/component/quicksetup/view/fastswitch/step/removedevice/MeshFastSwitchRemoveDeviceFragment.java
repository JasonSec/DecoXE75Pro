package com.tplink.tpm5.component.quicksetup.view.fastswitch.step.removedevice;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.adapter.n0;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.fastswitch.b0;
import gk.eb;
import java.util.List;
import sb.c;

public class MeshFastSwitchRemoveDeviceFragment extends MeshOnboardingBaseFragment<eb, b0> {

    /* renamed from: r  reason: collision with root package name */
    private n0 f78144r;

    /* renamed from: s  reason: collision with root package name */
    private c f78145s;

    private void J1() {
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.l();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K1(int i10) {
        Button button = ((eb) this.f21616j).f81612d;
        boolean z10 = true;
        if (i10 < 1) {
            z10 = false;
        }
        button.setEnabled(z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L1(View view) {
        if (this.f78145s == null) {
            this.f78145s = new c();
        }
        if (!this.f78145s.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/fastswitch/step/removedevice/MeshFastSwitchRemoveDeviceFragment", "lambda$initView$1", new Object[]{view}))) {
            Q1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M1(View view) {
        if (this.f78145s == null) {
            this.f78145s = new c();
        }
        if (!this.f78145s.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/fastswitch/step/removedevice/MeshFastSwitchRemoveDeviceFragment", "lambda$initView$2", new Object[]{view}))) {
            p.t().W0(((b0) this.f77872l).v().size(), 0, this.f77875o.G1());
            J1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N1(List list, DialogInterface dialogInterface, int i10) {
        p.t().W0(((b0) this.f77872l).v().size(), list.size(), this.f77875o.G1());
        ((b0) this.f77872l).N(list);
        dialogInterface.dismiss();
        J1();
    }

    @NonNull
    public static MeshFastSwitchRemoveDeviceFragment P1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshFastSwitchRemoveDeviceFragment meshFastSwitchRemoveDeviceFragment = new MeshFastSwitchRemoveDeviceFragment();
        meshFastSwitchRemoveDeviceFragment.setArguments(bundle);
        return meshFastSwitchRemoveDeviceFragment;
    }

    private void Q1() {
        String str;
        List<String> g10 = this.f78144r.g();
        x2.b Z = new x2.b(requireContext(), 2132017987).d(false);
        if (g10.size() == 1) {
            str = getString(R.string.fast_switch_remove_a_deco);
        } else {
            str = getString(R.string.fast_switch_remove_decos, Integer.valueOf(g10.size()));
        }
        Z.K(str).m(R.string.fast_switch_remove_deco_message).B(R.string.common_remove, new a(this, g10)).r(R.string.common_cancel, new b()).O();
    }

    /* access modifiers changed from: protected */
    /* renamed from: H1 */
    public eb q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return eb.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public String I1() {
        return this.f77876p.b().getNewFap().getDeviceId();
    }

    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        super.onCreateOptionsMenu(menu, menuInflater);
        menuInflater.inflate(R.menu.mp_menu_save, menu);
        menu.findItem(R.id.common_save).setTitle(R.string.common_skip);
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.common_save) {
            p.t().W0(((b0) this.f77872l).v().size(), 0, this.f77875o.G1());
            J1();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public Class<b0> r1() {
        return b0.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((eb) this.f21616j).f81617i.f22378b);
        ((eb) this.f21616j).f81617i.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((eb) this.f21616j).f81617i.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        n0 n0Var = new n0(((b0) this.f77872l).v(), I1());
        this.f78144r = n0Var;
        n0Var.m(new c(this));
        this.f78144r.setHasStableIds(true);
        ((eb) this.f21616j).f81614f.setAdapter(this.f78144r);
        ((eb) this.f21616j).f81614f.setItemAnimator((RecyclerView.ItemAnimator) null);
        ((eb) this.f21616j).f81612d.setOnClickListener(new d(this));
        ((eb) this.f21616j).f81612d.setEnabled(false);
        ((eb) this.f21616j).f81611c.setOnClickListener(new e(this));
        T t10 = this.f21616j;
        g.x(((eb) t10).f81617i.f22378b, ((eb) t10).f81616h);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
