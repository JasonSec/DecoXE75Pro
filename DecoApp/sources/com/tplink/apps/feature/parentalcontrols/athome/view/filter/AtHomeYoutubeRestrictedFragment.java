package com.tplink.apps.feature.parentalcontrols.athome.view.filter;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.data.parentalcontrols.athome.model.a;
import com.tplink.apps.data.parentalcontrols.athome.model.o;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.bean.analysis.ParentalControlsAnalysis;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseFragment;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.AtHomeProfileDetailViewModel;
import com.tplink.design.text.TPTextView;
import g8.y;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;

public class AtHomeYoutubeRestrictedFragment extends AtHomeBaseFragment<y, AtHomeProfileDetailViewModel> {

    /* renamed from: o  reason: collision with root package name */
    private y f36634o;

    /* renamed from: p  reason: collision with root package name */
    private c f36635p;

    /* access modifiers changed from: private */
    public /* synthetic */ void M1(View view) {
        if (this.f36635p == null) {
            this.f36635p = new c();
        }
        if (!this.f36635p.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/filter/AtHomeYoutubeRestrictedFragment", "lambda$initView$0", new Object[]{view}))) {
            x1(ParentalControlsAnalysis.LABEL_ENTRY_IAP_PARENTAL_CONTROL_YOUTUBE_RESTRICTED);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N1(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            this.f36634o.f47728c.getActionSwitch().setStateLoading(true);
            a aVar = new a(this.f36478j);
            aVar.g1(new o(this.f36634o.f47728c.I()));
            ((AtHomeProfileDetailViewModel) this.f36480l).R3(aVar);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O1(Boolean bool) {
        if (bool != null) {
            this.f36634o.f47728c.getActionSwitch().setStateLoading(false);
            if (!bool.booleanValue()) {
                com.tplink.apps.feature.parentalcontrols.athome.utils.d.w(getString(c.k.common_failed_to_save_changes, getString(c.h.parent_control_youtube_restricted)), ((y) this.f28066b).f47728c);
                this.f36634o.f47728c.getActionSwitch().toggle();
            }
        }
    }

    public static AtHomeYoutubeRestrictedFragment P1(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(AtHomeBaseActivity.S, str);
        AtHomeYoutubeRestrictedFragment atHomeYoutubeRestrictedFragment = new AtHomeYoutubeRestrictedFragment();
        atHomeYoutubeRestrictedFragment.setArguments(bundle);
        return atHomeYoutubeRestrictedFragment;
    }

    /* access modifiers changed from: protected */
    public void C1() {
        this.f36634o.f47734i.setText(H0(((AtHomeProfileDetailViewModel) this.f36480l).m0()));
        TPTextView tPTextView = this.f36634o.f47734i;
        tPTextView.setContentDescription(this.f36634o.f47734i.getText() + ", " + getString(c.k.common_button));
        this.f36634o.f47734i.setOnClickListener(new d0(this));
        this.f36634o.f47728c.setActionChecked(this.f36479k.I0());
        this.f36634o.f47728c.setActionCheckedChangeListener(new e0(this));
        if (((AtHomeProfileDetailViewModel) this.f36480l).m()) {
            this.f36634o.f47731f.setVisibility(0);
            this.f36634o.f47729d.setVisibility(8);
            return;
        }
        this.f36634o.f47731f.setVisibility(8);
        this.f36634o.f47729d.setVisibility(0);
    }

    /* access modifiers changed from: protected */
    public void G1() {
        ((AtHomeProfileDetailViewModel) this.f36480l).a0().j(this, new f0(this));
    }

    /* access modifiers changed from: protected */
    /* renamed from: L1 */
    public y q0(@NotNull @NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        y d10 = y.d(layoutInflater, viewGroup, false);
        this.f36634o = d10;
        d10.f47733h.f22378b.setTitle(c.h.parent_control_youtube_restricted);
        setHasOptionsMenu(true);
        return this.f36634o;
    }

    /* access modifiers changed from: protected */
    public Class<? extends AtHomeProfileDetailViewModel> v1() {
        return AtHomeProfileDetailViewModel.class;
    }
}
