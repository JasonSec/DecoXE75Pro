package com.tplink.tpm5.component.quicksetup.view.re.step.communication;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.feedback.view.CommonWebActivity;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.adapter.i0;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.re.c0;
import gk.bc;
import java.util.ArrayList;
import java.util.List;
import sb.c;

public class MeshReOnboardingSignalFragment extends MeshOnboardingBaseFragment<bc, c0> {

    /* renamed from: w  reason: collision with root package name */
    private static final String f78288w = "isPlc";

    /* renamed from: x  reason: collision with root package name */
    private static final String f78289x = "isFar";

    /* renamed from: y  reason: collision with root package name */
    private static final String f78290y = "isUnavailable";

    /* renamed from: r  reason: collision with root package name */
    private boolean f78291r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f78292s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f78293t;

    /* renamed from: u  reason: collision with root package name */
    private final List<Fragment> f78294u = new ArrayList();

    /* renamed from: v  reason: collision with root package name */
    private c f78295v;

    private void F1() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            if (arguments.containsKey(f78288w)) {
                this.f78291r = arguments.getBoolean(f78288w, false);
            }
            if (arguments.containsKey(f78289x)) {
                this.f78292s = arguments.getBoolean(f78289x, false);
            }
            if (arguments.containsKey(f78290y)) {
                this.f78293t = arguments.getBoolean(f78290y, false);
            }
        }
    }

    private void G1() {
        if (this.f77877q != null) {
            this.f77876p.b().setIptvIncompatible(((c0) this.f77872l).U());
            this.f77876p.b().setDeviceAliasList(((c0) this.f77872l).x());
            this.f77877q.Z(this.f77876p);
            this.f77877q.l();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H1(View view) {
        d<MeshOnboardingCriteria> dVar;
        if (this.f78295v == null) {
            this.f78295v = new c();
        }
        if (!this.f78295v.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/re/step/communication/MeshReOnboardingSignalFragment", "lambda$initView$0", new Object[]{view})) && (dVar = this.f77877q) != null) {
            dVar.e();
            ((c0) this.f77872l).s0();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I1(View view) {
        if (this.f78295v == null) {
            this.f78295v = new c();
        }
        if (!this.f78295v.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/re/step/communication/MeshReOnboardingSignalFragment", "lambda$initView$1", new Object[]{view}))) {
            Intent intent = new Intent(requireActivity(), CommonWebActivity.class);
            intent.putExtra("url", "https://www.tp-link.com/en/support/faq/1447/?app=deco");
            startActivity(intent);
        }
    }

    @NonNull
    public static MeshReOnboardingSignalFragment J1(boolean z10, boolean z11, boolean z12, b<MeshOnboardingCriteria> bVar) {
        MeshReOnboardingSignalFragment meshReOnboardingSignalFragment = new MeshReOnboardingSignalFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean(f78288w, z10);
        bundle.putBoolean(f78289x, z11);
        bundle.putBoolean(f78290y, z12);
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        meshReOnboardingSignalFragment.setArguments(bundle);
        return meshReOnboardingSignalFragment;
    }

    /* access modifiers changed from: protected */
    /* renamed from: E1 */
    public bc q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return bc.d(layoutInflater, viewGroup, false);
    }

    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        super.onCreateOptionsMenu(menu, menuInflater);
        menuInflater.inflate(R.menu.menu_rescan, menu);
        MenuItem findItem = menu.findItem(R.id.rescan);
        findItem.setTitle(R.string.common_skip);
        findItem.setVisible(!this.f78293t);
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.rescan) {
            G1();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public Class<c0> r1() {
        return c0.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        Object obj;
        List<Fragment> list;
        this.f78294u.clear();
        if (this.f78291r) {
            this.f78294u.add(new MeshSignalPlcFirstFragment());
            list = this.f78294u;
            obj = new MeshSignalPlcSecondFragment();
        } else {
            this.f78294u.add(MeshSignalFirstFragment.r1(this.f78292s, this.f78293t));
            list = this.f78294u;
            obj = new MeshSignalSecondFragment();
        }
        list.add(obj);
        i0 i0Var = new i0(this, this.f78294u);
        ((bc) this.f21616j).f80747g.setAdapter(i0Var);
        T t10 = this.f21616j;
        ((bc) t10).f80744d.setViewPager(((bc) t10).f80747g);
        i0Var.registerAdapterDataObserver(((bc) this.f21616j).f80744d.getAdapterDataObserver());
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((bc) this.f21616j).f80746f.f22378b);
        ((bc) this.f21616j).f80746f.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((bc) this.f21616j).f80746f.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        ((bc) this.f21616j).f80745e.setOnClickListener(new k(this));
        ((bc) this.f21616j).f80743c.setOnClickListener(new l(this));
    }

    /* access modifiers changed from: protected */
    public void z1() {
        F1();
    }
}
