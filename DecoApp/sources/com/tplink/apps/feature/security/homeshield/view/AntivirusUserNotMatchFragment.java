package com.tplink.apps.feature.security.homeshield.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.apps.design.c;
import o8.f;

public class AntivirusUserNotMatchFragment extends BaseMvvmFragment<f> {
    private void p1() {
        ((f) this.f28066b).f49334c.f22378b.setNavigationIcon(c.f.mp_svg_nav_drawer);
        j1(((f) this.f28066b).f49334c.f22378b);
    }

    /* access modifiers changed from: protected */
    public void h1() {
        super.h1();
        ((f) this.f28066b).f49334c.f22378b.setVisibility(0);
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        p1();
    }

    /* access modifiers changed from: protected */
    /* renamed from: o1 */
    public f q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return f.d(layoutInflater, viewGroup, false);
    }
}
