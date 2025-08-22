package com.tplink.apps.feature.parentalcontrols.athome.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import g8.v;
import java.util.Objects;

@AndroidEntryPoint
public class ParentControlRandomMacGuideDetailFragment extends c0<v> {

    /* renamed from: r  reason: collision with root package name */
    public static final String f36245r = "model_type";

    /* renamed from: s  reason: collision with root package name */
    public static final String f36246s = "Android";

    /* renamed from: t  reason: collision with root package name */
    public static final String f36247t = "iOS";

    /* renamed from: o  reason: collision with root package name */
    private final int f36248o = 6;

    /* renamed from: p  reason: collision with root package name */
    private final int f36249p = 4;

    /* renamed from: q  reason: collision with root package name */
    private String f36250q = "Android";

    private String D1(TPTextViewDrawable tPTextViewDrawable, int i10) {
        return g.s(getString(c.h.mp_hs_parent_control_random_mac_tip_number, Integer.valueOf(tPTextViewDrawable.getStepNumber()), Integer.valueOf(i10)), tPTextViewDrawable.getText().toString());
    }

    private void E1() {
        g.g(((v) this.f28066b).f47660d).r(new u0(this));
        g.g(((v) this.f28066b).f47661e).r(new v0(this));
        g.g(((v) this.f28066b).f47662f).r(new w0(this));
        g.g(((v) this.f28066b).f47663g).r(new x0(this));
        g.g(((v) this.f28066b).f47664h).r(new y0(this));
        g.g(((v) this.f28066b).f47665i).r(new z0(this));
        g.g(((v) this.f28066b).f47668l).r(new a1(this));
        g.g(((v) this.f28066b).f47669m).r(new b1(this));
        g.g(((v) this.f28066b).f47670n).r(new c1(this));
        g.g(((v) this.f28066b).f47671o).r(new d1(this));
    }

    private void F1() {
        if (getArguments() != null && getArguments().containsKey("model_type")) {
            this.f36250q = getArguments().getString("model_type");
        }
    }

    private void G1() {
        if (Objects.equals(this.f36250q, "Android")) {
            ((v) this.f28066b).f47658b.setVisibility(0);
            ((v) this.f28066b).f47666j.setVisibility(8);
        } else {
            ((v) this.f28066b).f47658b.setVisibility(8);
            ((v) this.f28066b).f47666j.setVisibility(0);
        }
        E1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String H1() {
        return D1(((v) this.f28066b).f47660d, 6);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String I1() {
        return D1(((v) this.f28066b).f47661e, 6);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String J1() {
        return D1(((v) this.f28066b).f47662f, 6);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String K1() {
        return D1(((v) this.f28066b).f47663g, 6);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String L1() {
        return D1(((v) this.f28066b).f47664h, 6);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String M1() {
        return D1(((v) this.f28066b).f47665i, 6);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String N1() {
        return D1(((v) this.f28066b).f47668l, 4);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String O1() {
        return D1(((v) this.f28066b).f47669m, 4);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String P1() {
        return D1(((v) this.f28066b).f47670n, 4);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String Q1() {
        return D1(((v) this.f28066b).f47671o, 4);
    }

    public static ParentControlRandomMacGuideDetailFragment R1(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("model_type", str);
        ParentControlRandomMacGuideDetailFragment parentControlRandomMacGuideDetailFragment = new ParentControlRandomMacGuideDetailFragment();
        parentControlRandomMacGuideDetailFragment.setArguments(bundle);
        return parentControlRandomMacGuideDetailFragment;
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: C1 */
    public v q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return v.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        F1();
        G1();
    }
}
