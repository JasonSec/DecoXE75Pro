package com.tplink.tpm5.component.dashboard.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.design.topbar.TPMaterialToolBar;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.core.b;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.dashboard.viewmodel.d1;
import com.tplink.tpm5.component.dashboard.viewmodel.q;
import gk.zc;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class NetworkRebootFragment extends BaseFragment<zc> {

    /* renamed from: o  reason: collision with root package name */
    private static final int f60773o = 100;

    /* renamed from: l  reason: collision with root package name */
    private Runnable f60774l = null;

    /* renamed from: m  reason: collision with root package name */
    private d1 f60775m = null;

    /* renamed from: n  reason: collision with root package name */
    private q f60776n = null;

    private void s1() {
        if (getArguments() == null) {
            return;
        }
        if (getArguments().getBoolean("is_reboot_from_dashboard", false) || getArguments().getBoolean("is_reboot_to_ap", false)) {
            ((zc) this.f21616j).f86897e.setText(this.f60776n.J());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t1(GenericNetwork genericNetwork) {
        if (genericNetwork != null) {
            w1(genericNetwork);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u1(float f10) {
        T t10 = this.f21616j;
        if (t10 != null) {
            ((zc) t10).f86896d.setContentDescription(g.s(getString(R.string.common_reboot), ((zc) this.f21616j).f86896d.getProgressTextView().getText().toString()));
            if (f10 == ((float) ((zc) this.f21616j).f86896d.getProgressView().getMaxProgress())) {
                this.f60775m.j2(true, false);
                this.f60776n.B();
                this.f60775m.d2();
            }
        }
    }

    /* access modifiers changed from: private */
    public void v1(Boolean bool) {
        TPMaterialToolBar tPMaterialToolBar;
        String str;
        if (Boolean.TRUE.equals(bool)) {
            ((zc) this.f21616j).f86894b.f81576g.setNavigationIcon((int) R.drawable.layer_svg_nav_drawer_message_new);
            tPMaterialToolBar = ((zc) this.f21616j).f86894b.f81576g;
            str = g.s(getString(R.string.sidebar_app_settings), getString(R.string.dashboard_network_unread));
        } else {
            ((zc) this.f21616j).f86894b.f81576g.setNavigationIcon((int) R.drawable.mp_svg_nav_drawer);
            tPMaterialToolBar = ((zc) this.f21616j).f86894b.f81576g;
            str = getString(R.string.sidebar_app_settings);
        }
        tPMaterialToolBar.setNavigationContentDescription((CharSequence) str);
    }

    private void w1(GenericNetwork genericNetwork) {
        this.f60775m.a2(this, ((zc) this.f21616j).f86894b, genericNetwork);
    }

    private void x1() {
        boolean z10;
        this.f60775m.r0().j(getViewLifecycleOwner(), new u3(this));
        int i10 = 3;
        int i11 = 0;
        if (getArguments() != null) {
            i10 = getArguments().getInt("working_mode_reboot_time", 3);
            z10 = getArguments().getBoolean("working_mode_reboot_set_wan", false);
        } else {
            z10 = false;
        }
        if (i10 > 5) {
            i10 -= 5;
        }
        ((zc) this.f21616j).f86896d.getProgressView().setProgressAnimatorDuration(i10 * 1000);
        ((zc) this.f21616j).f86896d.getProgressView().setMaxProgress(100);
        ((zc) this.f21616j).f86896d.getProgressView().setProgress(100.0f);
        ((zc) this.f21616j).f86896d.getProgressTextView().setImportantForAccessibility(2);
        ((zc) this.f21616j).f86896d.setOnProgressListener(new v3(this));
        TextView textView = ((zc) this.f21616j).f86898f;
        if (!z10) {
            i11 = 8;
        }
        textView.setVisibility(i11);
        this.f60775m.B0().j(getViewLifecycleOwner(), new w3(this));
    }

    public void g1() {
        super.g1();
        j1(((zc) this.f21616j).f86894b.f81576g);
        ((zc) this.f21616j).f86894b.f81576g.setNavigationContentDescription((CharSequence) getString(R.string.sidebar_app_settings));
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.f60775m = (d1) new w0((a1) requireActivity(), (w0.b) new b(requireActivity())).a(d1.class);
        this.f60776n = (q) new w0((a1) requireParentFragment(), (w0.b) new i(requireParentFragment())).a(q.class);
        s1();
        x1();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setHasOptionsMenu(true);
    }

    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        menu.clear();
        super.onCreateOptionsMenu(menu, menuInflater);
    }

    public void onDestroyView() {
        Runnable runnable = this.f60774l;
        if (runnable != null) {
            this.f21617k.removeCallbacks(runnable);
            this.f60774l = null;
        }
        super.onDestroyView();
        d1 d1Var = this.f60775m;
        if (d1Var != null) {
            d1Var.V(this);
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: r1 */
    public zc q0(@NotNull @NonNull LayoutInflater layoutInflater, @androidx.annotation.Nullable ViewGroup viewGroup, @androidx.annotation.Nullable Bundle bundle) {
        return zc.d(layoutInflater, viewGroup, false);
    }
}
