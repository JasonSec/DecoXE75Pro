package com.tplink.tpm5.component.quicksetup.view.re.step.discover;

import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.MeshOnboardingActivity;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import gk.wb;
import sb.c;

public class MeshAPNoInternetFragment extends MeshOnboardingBaseFragment<wb, a> {

    /* renamed from: r  reason: collision with root package name */
    private c f78311r;

    /* access modifiers changed from: private */
    public /* synthetic */ void F1(View view) {
        d<MeshOnboardingCriteria> dVar;
        if (this.f78311r == null) {
            this.f78311r = new c();
        }
        if (!this.f78311r.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/re/step/discover/MeshAPNoInternetFragment", "lambda$initView$0", new Object[]{view})) && (dVar = this.f77877q) != null) {
            dVar.y(Integer.valueOf(MeshOnboardingActivity.f76505b2), (Intent) null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G1(View view) {
        if (this.f78311r == null) {
            this.f78311r = new c();
        }
        if (!this.f78311r.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/re/step/discover/MeshAPNoInternetFragment", "lambda$initView$1", new Object[]{view}))) {
            s1();
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: E1 */
    public wb q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return wb.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public Class<a> r1() {
        return null;
    }

    /* access modifiers changed from: protected */
    public void t1() {
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((wb) this.f21616j).f86147f.f22378b);
        ((wb) this.f21616j).f86147f.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((wb) this.f21616j).f86147f.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        ImageSpan imageSpan = new ImageSpan(((wb) this.f21616j).f86143b.getContext(), R.drawable.mp_svg_nav_add);
        String string = getString(R.string.quicksetup_internet_unavailable_start_again);
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(imageSpan, string.indexOf("%s"), string.indexOf("%s") + 2, 33);
        ((wb) this.f21616j).f86143b.setText(spannableString);
        ((wb) this.f21616j).f86145d.setOnClickListener(new a(this));
        ((wb) this.f21616j).f86144c.setOnClickListener(new b(this));
        g.g(((wb) this.f21616j).f86146e).t();
        T t10 = this.f21616j;
        g.x(((wb) t10).f86147f.f22378b, ((wb) t10).f86146e);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
