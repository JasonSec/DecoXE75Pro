package com.tplink.apps.feature.security.homeshield.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.f0;
import androidx.lifecycle.w0;
import com.tplink.apps.feature.security.homeshield.c;
import com.tplink.apps.feature.security.homeshield.viewmodel.AntivirusScanScaffoldViewModel;
import dagger.hilt.android.AndroidEntryPoint;
import o8.d;

@AndroidEntryPoint
public class AntivirusContainerFragment extends p4<d> {

    /* renamed from: o  reason: collision with root package name */
    private AntivirusScanScaffoldViewModel f39247o;

    /* renamed from: p  reason: collision with root package name */
    private Fragment f39248p;

    /* access modifiers changed from: private */
    public void u1(Boolean bool) {
        w1((bool == null || bool.booleanValue()) ? new AntivirusScanScaffoldFragment() : new AntivirusUserNotMatchFragment());
    }

    private void v1() {
        this.f39247o.v().j(getViewLifecycleOwner(), new v(this));
    }

    private void w1(Fragment fragment) {
        if (fragment != null) {
            Fragment fragment2 = this.f39248p;
            if (fragment2 == null || !fragment2.getClass().equals(fragment.getClass())) {
                f0 u10 = getChildFragmentManager().u();
                Fragment fragment3 = this.f39248p;
                if (fragment3 != null) {
                    u10.y(fragment3);
                }
                String canonicalName = fragment.getClass().getCanonicalName();
                if (fragment.isAdded()) {
                    u10.T(fragment);
                } else {
                    u10.g(c.C0341c.antivirus_fragment_container, fragment, canonicalName);
                }
                this.f39248p = fragment;
                u10.q();
            }
        }
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f39247o = (AntivirusScanScaffoldViewModel) new w0(this).a(AntivirusScanScaffoldViewModel.class);
        v1();
    }

    /* access modifiers changed from: protected */
    /* renamed from: t1 */
    public d q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return d.d(layoutInflater, viewGroup, false);
    }
}
