package com.tplink.tpm5.component.antivirus.tm.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.base.BaseFragment;
import gk.l8;

public class SecurityIntroductionFragment extends BaseFragment<l8> {

    /* renamed from: m  reason: collision with root package name */
    private static final String f59980m = "img";

    /* renamed from: n  reason: collision with root package name */
    private static final String f59981n = "title";

    /* renamed from: o  reason: collision with root package name */
    private static final String f59982o = "content";

    /* renamed from: l  reason: collision with root package name */
    private l8 f59983l;

    private void p1() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f59983l.f83427c.setImageResource(((Integer) arguments.get(f59980m)).intValue());
            this.f59983l.f83428d.setText(((Integer) arguments.get("title")).intValue());
            this.f59983l.f83426b.setText(((Integer) arguments.get(f59982o)).intValue());
        }
    }

    public static SecurityIntroductionFragment q1(int i10, int i11, int i12) {
        SecurityIntroductionFragment securityIntroductionFragment = new SecurityIntroductionFragment();
        Bundle bundle = new Bundle();
        bundle.putInt(f59980m, i10);
        bundle.putInt("title", i11);
        bundle.putInt(f59982o, i12);
        securityIntroductionFragment.setArguments(bundle);
        return securityIntroductionFragment;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        p1();
        g.g(this.f59983l.f83428d).t();
    }

    /* access modifiers changed from: protected */
    /* renamed from: o1 */
    public l8 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        l8 d10 = l8.d(layoutInflater, viewGroup, false);
        this.f59983l = d10;
        return d10;
    }

    public void onStart() {
        super.onStart();
        ViewParent parent = ((l8) this.f28066b).getRoot().getParent();
        if (parent instanceof ViewGroup) {
            ViewCompat.R1((View) parent, 2);
        }
    }
}
