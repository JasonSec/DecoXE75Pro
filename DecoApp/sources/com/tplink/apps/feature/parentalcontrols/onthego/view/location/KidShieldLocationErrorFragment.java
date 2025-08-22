package com.tplink.apps.feature.parentalcontrols.onthego.view.location;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.apps.feature.parentalcontrols.onthego.view.base.OnTheGoBaseFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.profile.OnTheGoProfileCreateFragment;
import com.tplink.design.button.TPIndeterminateProgressButton;
import i8.i;
import sb.c;
import sb.d;

public class KidShieldLocationErrorFragment extends OnTheGoBaseFragment<i> {

    /* renamed from: p  reason: collision with root package name */
    private View.OnClickListener f37849p;

    /* renamed from: q  reason: collision with root package name */
    private c f37850q;

    /* access modifiers changed from: private */
    public /* synthetic */ void J1(View view) {
        if (this.f37850q == null) {
            this.f37850q = new c();
        }
        if (!this.f37850q.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/location/KidShieldLocationErrorFragment", "lambda$initView$0", new Object[]{view}))) {
            ((i) this.f28066b).f48058d.setInProgress(false);
            View.OnClickListener onClickListener = this.f37849p;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    public static KidShieldLocationErrorFragment K1(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(OnTheGoProfileCreateFragment.M3, str);
        bundle.putString(OnTheGoBaseFragment.f37725o, str2);
        KidShieldLocationErrorFragment kidShieldLocationErrorFragment = new KidShieldLocationErrorFragment();
        kidShieldLocationErrorFragment.setArguments(bundle);
        return kidShieldLocationErrorFragment;
    }

    private boolean M1() {
        if (!Boolean.TRUE.equals(this.f37729m.S4().f())) {
            return false;
        }
        F1(getString(c.f.kid_shield_location_request_freguent));
        return true;
    }

    /* access modifiers changed from: protected */
    public void E1() {
    }

    /* access modifiers changed from: protected */
    /* renamed from: I1 */
    public i q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return i.d(layoutInflater, viewGroup, false);
    }

    public void L1(View.OnClickListener onClickListener) {
        this.f37849p = onClickListener;
    }

    /* access modifiers changed from: protected */
    public void z1() {
        TPIndeterminateProgressButton tPIndeterminateProgressButton;
        int i10;
        ((i) this.f28066b).f48058d.setInProgress(false);
        ((i) this.f28066b).f48057c.setVisibility(8);
        ((i) this.f28066b).f48056b.setVisibility(0);
        if (this.f37729m.f5()) {
            M1();
            ((i) this.f28066b).f48059e.setBlankLabel((CharSequence) getString(c.f.kid_shield_location_authorization_note, this.f37728l.getProfileName()));
            tPIndeterminateProgressButton = ((i) this.f28066b).f48058d;
            i10 = c.f.kid_shield_location_enable_authorization;
        } else {
            if (!M1()) {
                F1(getString(c.f.kid_shield_location_failed_to_get_real_time, this.f37728l.getProfileName()));
            }
            ((i) this.f28066b).f48059e.setBlankLabel(c.f.kid_shield_location_history_note);
            tPIndeterminateProgressButton = ((i) this.f28066b).f48058d;
            i10 = c.f.kid_shield_location_get_current_action;
        }
        tPIndeterminateProgressButton.setDefaultText(i10);
        ((i) this.f28066b).f48058d.setOnClickListener(new h(this));
    }
}
