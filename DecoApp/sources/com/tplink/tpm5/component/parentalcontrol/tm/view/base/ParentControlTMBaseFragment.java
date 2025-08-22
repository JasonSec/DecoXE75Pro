package com.tplink.tpm5.component.parentalcontrol.tm.view.base;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseFragment;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.tm.view.ParentControlTMProfileSettingFragment;
import com.tplink.tpm5.component.parentalcontrol.tm.viewmodel.f0;
import org.jetbrains.annotations.Nullable;
import t1.c;
import x2.b;

public abstract class ParentControlTMBaseFragment<T extends c> extends BaseFragment<T> {

    /* renamed from: l  reason: collision with root package name */
    protected OwnerBean f75914l;

    /* renamed from: m  reason: collision with root package name */
    protected f0 f75915m;

    /* renamed from: n  reason: collision with root package name */
    protected MenuItem f75916n;

    /* access modifiers changed from: private */
    public /* synthetic */ void y1(DialogInterface dialogInterface, int i10) {
        q1();
    }

    /* access modifiers changed from: protected */
    public void A1() {
        new b(getContext(), 2132017852).m(R.string.parent_control_discard_change_message).r(R.string.parent_control_discard, new b(this)).B(R.string.parent_control_keep_editing, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.f75915m = (f0) (getActivity() instanceof ParentControlTMContainerActivity ? new w0((a1) requireActivity(), (w0.b) new i(requireActivity())) : new w0((a1) this, (w0.b) new i((Fragment) this))).a(f0.class);
        z1();
        r1();
        x1();
        w1();
    }

    public boolean m() {
        u1();
        return true;
    }

    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        super.onCreateOptionsMenu(menu, menuInflater);
        if (s1() > 0) {
            menuInflater.inflate(s1(), menu);
            if (t1() > 0) {
                this.f75916n = menu.findItem(t1());
                p1();
            }
        }
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (t1() > 0 && itemId == t1()) {
            v1();
        } else if (itemId == 16908332) {
            u1();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void p1() {
        MenuItem menuItem = this.f75916n;
        if (menuItem != null) {
            menuItem.setEnabled(false);
        }
    }

    /* access modifiers changed from: protected */
    public void q1() {
        if (getActivity() != null && (getActivity() instanceof ParentControlTMContainerActivity)) {
            getActivity().finish();
        }
    }

    /* access modifiers changed from: protected */
    public void r1() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f75914l = (OwnerBean) arguments.getSerializable(ParentControlTMProfileSettingFragment.M4);
        }
    }

    /* access modifiers changed from: protected */
    public int s1() {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int t1() {
        return 0;
    }

    /* access modifiers changed from: protected */
    public abstract void u1();

    /* access modifiers changed from: protected */
    public void v1() {
    }

    /* access modifiers changed from: protected */
    public abstract void w1();

    /* access modifiers changed from: protected */
    public abstract void x1();

    /* access modifiers changed from: protected */
    public abstract void z1();
}
