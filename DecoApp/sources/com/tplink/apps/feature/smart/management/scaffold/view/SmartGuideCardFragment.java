package com.tplink.apps.feature.smart.management.scaffold.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.w0;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.apps.feature.smart.management.scaffold.viewmodel.SmartClientListCardViewModel;
import com.tplink.design.util.accessibility.g;
import dagger.hilt.android.AndroidEntryPoint;
import sb.c;
import sb.d;
import v8.q;

@AndroidEntryPoint
public class SmartGuideCardFragment extends e<q> {

    /* renamed from: o  reason: collision with root package name */
    private SmartClientListCardViewModel f40530o;

    /* renamed from: p  reason: collision with root package name */
    private c f40531p;

    /* access modifiers changed from: private */
    public /* synthetic */ String A1() {
        return getString(c.h.mp_iot_activate_to_learn_more);
    }

    private void w1() {
        Y0("CategoryNetwork", "ActionClick", "smartHome");
        O0(SmartDetailActivity.class);
        SmartClientListCardViewModel smartClientListCardViewModel = this.f40530o;
        smartClientListCardViewModel.O(smartClientListCardViewModel.w());
    }

    private void x1() {
        ((q) this.f28066b).f52434d.setText(String.format(getString(c.h.mp_iot_smart_guide_card_tip_place_holder), new Object[]{e7.c.b(requireContext())}));
        ((q) this.f28066b).f52433c.setOnClickListener(new m0(this));
        ((q) this.f28066b).f52436f.setCompoundDrawablesWithIntrinsicBounds(0, 0, this.f40530o.z() ? c.d.mp_iot_svg_works_with_matter : 0, 0);
        ((q) this.f28066b).f52432b.setFocusable(false);
        ((q) this.f28066b).f52432b.setClickable(false);
        g.g(((q) this.f28066b).f52433c).g().r(new n0(this)).h(new o0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y1(View view) {
        if (this.f40531p == null) {
            this.f40531p = new sb.c();
        }
        if (!this.f40531p.b(d.b("com/tplink/apps/feature/smart/management/scaffold/view/SmartGuideCardFragment", "lambda$initView$0", new Object[]{view}))) {
            w1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String z1() {
        return g.s(((q) this.f28066b).f52436f.getText().toString(), ((q) this.f28066b).f52434d.getText().toString());
    }

    public void f1() {
        super.f1();
        this.f40530o.M();
    }

    public void g1() {
        super.g1();
        this.f40530o.K();
    }

    /* access modifiers changed from: protected */
    public void h1() {
        super.h1();
        this.f40530o.t();
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        this.f40530o = (SmartClientListCardViewModel) new w0(this).a(SmartClientListCardViewModel.class);
        x1();
    }

    /* access modifiers changed from: protected */
    /* renamed from: v1 */
    public q q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return q.d(layoutInflater, viewGroup, false);
    }
}
