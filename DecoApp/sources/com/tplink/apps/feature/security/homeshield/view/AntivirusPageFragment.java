package com.tplink.apps.feature.security.homeshield.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.tplink.apps.architecture.BaseMvvmFragment;
import com.tplink.apps.extensions.spannable.a;
import com.tplink.apps.feature.security.homeshield.c;
import o8.m;

public class AntivirusPageFragment extends BaseMvvmFragment<m> {

    /* renamed from: k  reason: collision with root package name */
    private static final String f39250k = "antivirus_type";

    /* renamed from: l  reason: collision with root package name */
    private static final String f39251l = "sans-serif-medium";

    /* renamed from: j  reason: collision with root package name */
    private int f39252j = 0;

    public static AntivirusPageFragment p1(int i10) {
        AntivirusPageFragment antivirusPageFragment = new AntivirusPageFragment();
        Bundle bundle = new Bundle();
        bundle.putInt(f39250k, i10);
        antivirusPageFragment.setArguments(bundle);
        return antivirusPageFragment;
    }

    private void q1() {
        Bundle arguments = getArguments();
        if (getArguments() != null && arguments.containsKey(f39250k)) {
            this.f39252j = arguments.getInt(f39250k, 0);
        }
    }

    private void r1() {
        a H;
        String H0;
        int i10;
        int i11 = this.f39252j;
        if (i11 == 0) {
            ((m) this.f28066b).getRoot().setCardBackgroundColor(ContextCompat.getColor(requireContext(), c.a.color_card_blue_unsubscribe_background));
            ((m) this.f28066b).f49377d.setText(c.f.security_try_web_protection_tips);
            ((m) this.f28066b).f49375b.setImageResource(c.b.svg_web_protection_no_subscribe);
            H = a.H();
            H0 = H0(c.f.security_try_web_protection_des);
            i10 = c.f.security_scan_web_protection_title;
        } else if (i11 == 1) {
            ((m) this.f28066b).getRoot().setCardBackgroundColor(ContextCompat.getColor(requireContext(), c.a.color_card_green_unsubscribe_background));
            ((m) this.f28066b).f49377d.setText(c.f.security_try_intrusion_prevention_tips);
            ((m) this.f28066b).f49375b.setImageResource(c.b.svg_intrusion_prevention_no_subscribe);
            H = a.H();
            H0 = getString(c.f.security_try_intrusion_prevention_des);
            i10 = c.f.home_care_antivirus_intrusion_prevention;
        } else if (i11 == 2) {
            ((m) this.f28066b).getRoot().setCardBackgroundColor(ContextCompat.getColor(requireContext(), c.a.color_card_yellow_unsubscribe_background));
            ((m) this.f28066b).f49377d.setText(c.f.security_try_iot_protection_tips);
            ((m) this.f28066b).f49375b.setImageResource(c.b.svg_iot_protection_no_subscribe);
            H = a.H();
            H0 = H0(c.f.security_try_iot_protection_des);
            i10 = c.f.homecare_guide_item_iot_protection_title;
        } else {
            return;
        }
        ((m) this.f28066b).f49376c.setText(H.u(H0, H0(i10), f39251l, (int) (requireContext().getResources().getConfiguration().fontScale * 14.0f), ContextCompat.getColor(requireContext(), c.a.text_color_primary_alpha_70)));
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        q1();
        r1();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: o1 */
    public m q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return m.d(layoutInflater, viewGroup, false);
    }
}
