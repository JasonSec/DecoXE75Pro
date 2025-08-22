package com.tplink.apps.feature.parentalcontrols.onthego.view.advancedsetting;

import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.onthego.bean.analysis.KidShieldAnalysis;
import g8.c;

public class AdvancedSetupActivity extends BaseMvvmActivity<c> implements q {
    private static final String M = "TAG_FRAGMENT_STACK";

    private Fragment h2() {
        int size = B0().I0().size();
        if (size >= 2) {
            return B0().I0().get(size - 2);
        }
        return null;
    }

    private void i2(Fragment fragment) {
        FragmentManager B0 = B0();
        int i10 = c.d.parental_control_container;
        Fragment r02 = B0.r0(i10);
        if (r02 != null) {
            B0().u().y(r02).s();
        }
        (fragment.isAdded() ? B0().u().T(fragment) : B0().u().g(i10, fragment, M).o((String) null)).r();
    }

    /* access modifiers changed from: protected */
    public String B1() {
        return KidShieldAnalysis.CATEGORY_KSP_ADVANCED;
    }

    public void d0(String str) {
        if (str == null) {
            finish();
        } else {
            i2(ManageAppGuideFragment.f37644p.equals(str) ? new KidAdvancedFeatureFragment() : ManageAppGuideFragment.g2(str));
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        d0(ManageAppGuideFragment.f37644p);
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: g2 */
    public g8.c t1(@Nullable Bundle bundle) {
        return g8.c.c(getLayoutInflater());
    }

    public void onBackPressed() {
        if (B0().B0() <= 1) {
            finish();
            return;
        }
        Fragment h22 = h2();
        if (h22 != null) {
            B0().r1();
            B0().u().T(h22).r();
            return;
        }
        super.onBackPressed();
    }
}
