package com.tplink.apps.feature.parentalcontrols.onthego.view.advancedsetting;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.apps.feature.parentalcontrols.onthego.view.n0;
import com.tplink.nbu.bean.kidshield.TerminalInfoBean;
import i8.o;
import sb.c;
import sb.d;

public class AdvancedSetupCardFragment extends BaseMvvmFragment<o> {

    /* renamed from: l  reason: collision with root package name */
    private static final String f37634l = "tag_advanced_status";

    /* renamed from: j  reason: collision with root package name */
    private String f37635j = TerminalInfoBean.AdvancedStatus.UNSUPERVISED;

    /* renamed from: k  reason: collision with root package name */
    private c f37636k;

    private void q1() {
        Bundle arguments = getArguments();
        if (arguments != null && arguments.getString(f37634l) != null) {
            this.f37635j = arguments.getString(f37634l);
        }
    }

    private void r1() {
        ((o) this.f28066b).getRoot().setVisibility(0);
        boolean equals = TerminalInfoBean.AdvancedStatus.PRESUPERVISED.equals(this.f37635j);
        ((o) this.f28066b).f48112e.setText(equals ? c.f.kid_shield_advanced_setup_incomplete : c.f.kid_shield_advanced_title);
        ((o) this.f28066b).f48111d.setText(equals ? c.f.kid_shield_advanced_setup_incomplete_note_tip : c.f.kid_shield_ios_advanced_setting_tip);
        ((o) this.f28066b).f48110c.setImageResource(equals ? c.b.svg_kid_shield_setup_pre_supervised : c.b.svg_kid_shield_setup_with_pc);
        ((o) this.f28066b).getRoot().setOnClickListener(new a(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s1(View view) {
        if (this.f37636k == null) {
            this.f37636k = new sb.c();
        }
        if (!this.f37636k.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/advancedsetting/AdvancedSetupCardFragment", "lambda$initView$0", new Object[]{view}))) {
            n0.g(requireActivity());
        }
    }

    public static AdvancedSetupCardFragment t1(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(f37634l, str);
        AdvancedSetupCardFragment advancedSetupCardFragment = new AdvancedSetupCardFragment();
        advancedSetupCardFragment.setArguments(bundle);
        return advancedSetupCardFragment;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        r1();
    }

    /* access modifiers changed from: protected */
    /* renamed from: p1 */
    public o q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        q1();
        return o.d(getLayoutInflater(), viewGroup, false);
    }
}
