package com.tplink.apps.feature.parentalcontrols.scaffold.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.apps.design.c;
import j8.c;

public class ParentalControlUserNotMatchFragment extends BaseMvvmFragment<c> {
    private void p1() {
        ((c) this.f28066b).f48243c.f22378b.setNavigationIcon(c.f.mp_svg_nav_drawer);
        j1(((j8.c) this.f28066b).f48243c.f22378b);
    }

    /* access modifiers changed from: protected */
    public void h1() {
        super.h1();
        ((j8.c) this.f28066b).f48243c.f22378b.setVisibility(0);
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        p1();
    }

    /* access modifiers changed from: protected */
    /* renamed from: o1 */
    public j8.c q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return j8.c.d(layoutInflater, viewGroup, false);
    }
}
