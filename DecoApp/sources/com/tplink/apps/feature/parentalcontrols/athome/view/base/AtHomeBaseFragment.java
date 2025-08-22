package com.tplink.apps.feature.parentalcontrols.athome.view.base;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.n;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.apps.architecture.f;
import com.tplink.apps.data.parentalcontrols.athome.model.a;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.profile.AtHomeContainerActivity;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.u;
import com.tplink.design.searchview.TPSearchBar;
import java.util.List;
import java.util.Objects;
import t1.c;
import x2.b;

public abstract class AtHomeBaseFragment<T extends c, R extends u> extends BaseMvvmFragment<T> {

    /* renamed from: n  reason: collision with root package name */
    public static final String f36477n = "DIALOG_APP_MANAGEMENT";

    /* renamed from: j  reason: collision with root package name */
    protected String f36478j;

    /* renamed from: k  reason: collision with root package name */
    protected a f36479k;
    /* access modifiers changed from: protected */

    /* renamed from: l  reason: collision with root package name */
    public R f36480l;

    /* renamed from: m  reason: collision with root package name */
    protected MenuItem f36481m;

    /* access modifiers changed from: private */
    public /* synthetic */ void E1(DialogInterface dialogInterface, int i10) {
        r1();
    }

    /* access modifiers changed from: protected */
    public void A1() {
    }

    /* access modifiers changed from: protected */
    public void B1() {
    }

    /* access modifiers changed from: protected */
    public abstract void C1();

    /* access modifiers changed from: protected */
    public void D1() {
        this.f36480l = (u) new w0(w1()).a(v1());
    }

    /* access modifiers changed from: protected */
    public void F1() {
    }

    /* access modifiers changed from: protected */
    public abstract void G1();

    /* access modifiers changed from: protected */
    public void H1() {
    }

    /* access modifiers changed from: protected */
    public void c1() {
        new b(requireContext(), c.l.ThemeOverlay_MP_Dialog_Error_Negative).m(c.h.parent_control_discard_change_message).r(c.h.parent_control_discard, new a(this)).B(c.h.parent_control_keep_editing, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: protected */
    public void f1() {
        td.a.c("Fragment Action:" + getClass().getSimpleName() + " onUserInvisible!");
        H1();
    }

    /* access modifiers changed from: protected */
    public void g1() {
        td.a.c("Fragment Action:" + getClass().getSimpleName() + " onUserVisible!");
        F1();
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        D1();
        G1();
        s1();
        C1();
        B1();
    }

    public boolean m() {
        if (Q0()) {
            c1();
            return true;
        } else if (z1()) {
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
                this.f36481m = menu.findItem(u1());
                p1();
            }
        }
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (u1() > 0 && itemId == u1()) {
            A1();
        } else if (itemId == 16908332 && m()) {
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void p1() {
        MenuItem menuItem = this.f36481m;
        if (menuItem != null) {
            menuItem.setEnabled(false);
        }
    }

    /* access modifiers changed from: protected */
    public boolean q1() {
        List<Fragment> I0 = getChildFragmentManager().I0();
        if (I0.isEmpty() || I0.get(0) == null) {
            return true;
        }
        return !Objects.equals(I0.get(0).getTag(), f36477n) && !Objects.equals(I0.get(0).getTag(), TPSearchBar.f46655w3);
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
            String string = arguments.getString(AtHomeBaseActivity.S);
            this.f36478j = string;
            this.f36479k = this.f36480l.c0(string);
        }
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
    public abstract Class<? extends R> v1();

    /* access modifiers changed from: protected */
    public a1 w1() {
        return getActivity() instanceof AtHomeContainerActivity ? requireActivity() : this;
    }

    /* access modifiers changed from: protected */
    public void x1(String str) {
        if (isAdded()) {
            n<String, Bundle> g22 = AtHomeBaseActivity.g2(this.f36480l.T(), str);
            U0((String) g22.f9452a, (Bundle) g22.f9453b);
        }
    }

    /* access modifiers changed from: protected */
    public void y1(String str) {
        if (isAdded()) {
            n<String, Bundle> h22 = AtHomeBaseActivity.h2(this.f36480l.T(), str);
            U0((String) h22.f9452a, (Bundle) h22.f9453b);
        }
    }

    public void z0() {
        if (getParentFragmentManager().B0() > 0) {
            super.z0();
        } else if (getActivity() != null) {
            getActivity().finish();
        }
    }

    /* access modifiers changed from: protected */
    public boolean z1() {
        return false;
    }
}
