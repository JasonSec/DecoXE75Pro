package com.tplink.apps.feature.parentalcontrols.athome.view.base;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.n;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.u;
import com.tplink.design.searchview.TPSearchBar;
import java.util.List;
import java.util.Objects;
import t1.c;

public abstract class AtHomeBaseModalSheet<T extends c, R extends u> extends BaseMvvmModalSheet<T> {
    protected R V1;

    /* renamed from: b2  reason: collision with root package name */
    protected String f36482b2;

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        y3();
        t3();
        x3();
        z3();
    }

    /* access modifiers changed from: protected */
    public boolean s3(FragmentManager fragmentManager) {
        List<Fragment> I0 = fragmentManager.I0();
        if (I0.isEmpty() || I0.get(0) == null) {
            return true;
        }
        return !Objects.equals(I0.get(0).getTag(), AtHomeBaseFragment.f36477n) && !Objects.equals(I0.get(0).getTag(), TPSearchBar.f46655w3);
    }

    public void show(@NonNull FragmentManager fragmentManager, @Nullable String str) {
        if (s3(fragmentManager)) {
            super.show(fragmentManager, str);
        }
    }

    /* access modifiers changed from: protected */
    public abstract void t3();

    /* access modifiers changed from: protected */
    public abstract Class<? extends R> u3();

    /* access modifiers changed from: protected */
    public a1 v3() {
        return this;
    }

    /* access modifiers changed from: protected */
    public void w3(String str) {
        if (isAdded()) {
            n<String, Bundle> g22 = AtHomeBaseActivity.g2(this.V1.T(), str);
            c3((String) g22.f9452a, (Bundle) g22.f9453b);
        }
    }

    /* access modifiers changed from: protected */
    public abstract void x3();

    /* access modifiers changed from: protected */
    public void y3() {
        this.V1 = (u) new w0(v3()).a(u3());
    }

    /* access modifiers changed from: protected */
    public abstract void z3();
}
