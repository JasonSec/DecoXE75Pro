package com.tplink.apps.feature.parentalcontrols.athome.view.filter;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.data.parentalcontrols.athome.model.a;
import com.tplink.apps.data.parentalcontrols.athome.model.j;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.bean.analysis.ParentalControlsAnalysis;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.design.text.TPTextView;
import dagger.hilt.android.AndroidEntryPoint;
import g8.w;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class AtHomeSafeSearchFragment extends l0<w, AtHomeProfileDetailViewModel> {

    /* renamed from: t  reason: collision with root package name */
    private c f36628t;

    /* access modifiers changed from: private */
    public /* synthetic */ void Q1(View view) {
        if (this.f36628t == null) {
            this.f36628t = new c();
        }
        if (!this.f36628t.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/filter/AtHomeSafeSearchFragment", "lambda$initView$0", new Object[]{view}))) {
            x1(ParentalControlsAnalysis.LABEL_ENTRY_IAP_PARENTAL_CONTROL_SAFE_SEARCH);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R1(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            a aVar = new a(this.f36478j);
            aVar.X0(new j(((w) this.f28066b).f47683c.I()));
            ((AtHomeProfileDetailViewModel) this.f36480l).Q3(aVar);
            ((w) this.f28066b).f47683c.getActionSwitch().setStateLoading(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S1(Boolean bool) {
        if (bool != null) {
            ((w) this.f28066b).f47683c.getActionSwitch().setStateLoading(false);
            if (!bool.booleanValue()) {
                com.tplink.apps.feature.parentalcontrols.athome.utils.d.w(getString(c.k.common_failed_to_save_changes, getString(c.h.parent_control_safe_search)), ((w) this.f28066b).f47689i);
                ((w) this.f28066b).f47683c.getActionSwitch().toggle();
            }
        }
    }

    public static AtHomeSafeSearchFragment T1(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(AtHomeBaseActivity.S, str);
        AtHomeSafeSearchFragment atHomeSafeSearchFragment = new AtHomeSafeSearchFragment();
        atHomeSafeSearchFragment.setArguments(bundle);
        return atHomeSafeSearchFragment;
    }

    /* access modifiers changed from: protected */
    public void C1() {
        ((w) this.f28066b).f47692l.setText(H0(((AtHomeProfileDetailViewModel) this.f36480l).m0()));
        TPTextView tPTextView = ((w) this.f28066b).f47692l;
        tPTextView.setContentDescription(((w) this.f28066b).f47692l.getText() + ", " + getString(c.k.common_button));
        ((w) this.f28066b).f47692l.setOnClickListener(new u(this));
        ((w) this.f28066b).f47683c.setActionChecked(this.f36479k.G0());
        ((w) this.f28066b).f47683c.setActionCheckedChangeListener(new v(this));
        if (((AtHomeProfileDetailViewModel) this.f36480l).m()) {
            ((w) this.f28066b).f47687g.setVisibility(0);
            ((w) this.f28066b).f47684d.setVisibility(8);
            return;
        }
        ((w) this.f28066b).f47687g.setVisibility(8);
        ((w) this.f28066b).f47684d.setVisibility(0);
    }

    /* access modifiers changed from: protected */
    public void G1() {
        ((AtHomeProfileDetailViewModel) this.f36480l).a0().j(this, new t(this));
    }

    /* access modifiers changed from: protected */
    /* renamed from: P1 */
    public w q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        w d10 = w.d(layoutInflater, viewGroup, false);
        d10.f47691k.f22378b.setTitle(c.h.parent_control_safe_search);
        setHasOptionsMenu(true);
        return d10;
    }

    /* access modifiers changed from: protected */
    public Class<? extends AtHomeProfileDetailViewModel> v1() {
        return AtHomeProfileDetailViewModel.class;
    }
}
