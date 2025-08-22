package com.tplink.apps.feature.parentalcontrols.onthego.view.base;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.apps.architecture.f;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.onthego.bean.analysis.KidShieldAnalysis;
import com.tplink.apps.feature.parentalcontrols.onthego.view.location.KidShieldLocationActivity;
import com.tplink.apps.feature.parentalcontrols.onthego.view.profile.OnTheGoContainerActivity;
import com.tplink.apps.feature.parentalcontrols.onthego.view.profile.OnTheGoProfileCreateFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileDetailViewModel;
import com.tplink.design.snackbar.TPSnackBar;
import kotlin.d1;
import t1.c;
import td.a;
import x2.b;

public abstract class OnTheGoBaseFragment<T extends c> extends BaseMvvmFragment<T> {

    /* renamed from: o  reason: collision with root package name */
    public static final String f37725o = "terminal_id";

    /* renamed from: j  reason: collision with root package name */
    protected String f37726j;

    /* renamed from: k  reason: collision with root package name */
    protected String f37727k;

    /* renamed from: l  reason: collision with root package name */
    protected ProfileSummaryBean f37728l;

    /* renamed from: m  reason: collision with root package name */
    protected OnTheGoProfileDetailViewModel f37729m;

    /* renamed from: n  reason: collision with root package name */
    protected MenuItem f37730n;

    /* access modifiers changed from: private */
    public /* synthetic */ void B1(DialogInterface dialogInterface, int i10) {
        r1();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 C1(TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.L(true);
        aVar.Q(0);
        aVar.D(Integer.valueOf(c.f.mp_svg_nav_cross_surface));
        return null;
    }

    /* access modifiers changed from: protected */
    public void A1() {
        this.f37729m = (OnTheGoProfileDetailViewModel) new w0(v1()).a(OnTheGoProfileDetailViewModel.class);
    }

    /* access modifiers changed from: protected */
    public void D1() {
    }

    /* access modifiers changed from: protected */
    public abstract void E1();

    /* access modifiers changed from: protected */
    public void F1(CharSequence charSequence) {
        TPSnackBar.p(this.f28066b.getRoot(), charSequence, new c());
    }

    /* access modifiers changed from: protected */
    public void G1() {
    }

    /* access modifiers changed from: protected */
    public void c1() {
        new b(requireContext(), c.l.ThemeOverlay_MP_Dialog_Error_Negative).m(c.h.parent_control_discard_change_message).r(c.h.parent_control_discard, new b(this)).B(c.h.parent_control_keep_editing, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: protected */
    public void f1() {
        a.c("Fragment Action:" + getClass().getSimpleName() + " onUserInvisible!");
        String L0 = L0();
        if (L0 != null) {
            X0(L0, KidShieldAnalysis.ACTION_KSP_EXIT);
        }
        G1();
    }

    /* access modifiers changed from: protected */
    public void g1() {
        a.c("Fragment Action:" + getClass().getSimpleName() + " onUserVisible!");
        String L0 = L0();
        if (L0 != null) {
            X0(L0, KidShieldAnalysis.ACTION_KSP_ENTRY);
        }
        if (!S0()) {
            D1();
        }
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        A1();
        E1();
        s1();
        z1();
        y1();
    }

    public boolean m() {
        if (Q0()) {
            c1();
            return true;
        } else if (w1()) {
            return true;
        } else {
            return super.m();
        }
    }

    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        super.onCreateOptionsMenu(menu, menuInflater);
        if (t1() > 0) {
            menuInflater.inflate(t1(), menu);
            if (u1() > 0) {
                this.f37730n = menu.findItem(u1());
                q1();
            }
        }
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (u1() > 0 && itemId == u1()) {
            x1();
        } else if (itemId == 16908332 && m()) {
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void q1() {
        MenuItem menuItem = this.f37730n;
        if (menuItem != null) {
            menuItem.setEnabled(false);
        }
    }

    /* access modifiers changed from: protected */
    public void r1() {
        if (!f.a(this)) {
            z0();
        }
    }

    /* access modifiers changed from: protected */
    public void s1() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f37726j = arguments.getString(OnTheGoProfileCreateFragment.M3);
            this.f37727k = arguments.getString(f37725o);
            this.f37728l = this.f37729m.P4(this.f37726j);
            this.f37729m.e5(this.f37727k);
        }
        this.f37729m.e5(this.f37727k);
        this.f37729m.c5(this.f37726j);
        this.f37728l = this.f37729m.P4(this.f37726j);
    }

    /* access modifiers changed from: protected */
    public int t1() {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int u1() {
        return 0;
    }

    /* access modifiers changed from: protected */
    public a1 v1() {
        return ((getActivity() instanceof OnTheGoContainerActivity) || (getActivity() instanceof KidShieldLocationActivity)) ? requireActivity() : this;
    }

    /* access modifiers changed from: protected */
    public boolean w1() {
        return false;
    }

    /* access modifiers changed from: protected */
    public void x1() {
    }

    /* access modifiers changed from: protected */
    public void y1() {
    }

    public void z0() {
        if (getParentFragmentManager().B0() > 0) {
            super.z0();
        } else if (getActivity() != null) {
            getActivity().finish();
        }
    }

    /* access modifiers changed from: protected */
    public abstract void z1();
}
