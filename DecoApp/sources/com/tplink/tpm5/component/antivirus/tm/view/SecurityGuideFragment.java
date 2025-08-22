package com.tplink.tpm5.component.antivirus.tm.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import gk.k8;

public class SecurityGuideFragment extends BaseMvvmModalSheet<k8> {
    public static final String V1 = "type";

    /* renamed from: b2  reason: collision with root package name */
    public static final String f59974b2 = "has_ddos";

    class a extends FragmentStateAdapter {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ boolean f59975l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(Fragment fragment, boolean z10) {
            super(fragment);
            this.f59975l = z10;
        }

        @NonNull
        public Fragment g(int i10) {
            int i11;
            int i12;
            int i13;
            if (i10 == 1) {
                i11 = R.string.security_item_defense_title;
                i12 = R.string.security_item_defense_description;
                i13 = R.mipmap.ic_intrusion_prevention_guide;
            } else if (i10 != 2) {
                i11 = R.string.security_item_interception_title;
                i12 = R.string.home_care_antivirus_malicious_content_description;
                i13 = R.mipmap.ic_malicious_content_filter_guide;
            } else if (this.f59975l) {
                i11 = R.string.home_care_antivirus_ddos_prevention_system;
                i12 = R.string.home_care_antivirus_ddos_prevention_system_detail;
                i13 = R.mipmap.ic_ddos_prevention_guide;
            } else {
                i11 = R.string.security_item_block_title;
                i12 = R.string.security_item_block_description;
                i13 = R.mipmap.ic_infected_devices_quarantine_guide;
            }
            return SecurityIntroductionFragment.q1(i13, i11, i12);
        }

        public int getItemCount() {
            return 3;
        }
    }

    class b extends ViewPager2.OnPageChangeCallback {
        b() {
        }

        public void onPageSelected(int i10) {
            super.onPageSelected(i10);
        }
    }

    private void t3() {
        if (getArguments() != null) {
            int i10 = getArguments().getInt("type", 0);
            ((k8) this.Y).f83147b.setAdapter(new a(this, getArguments().getBoolean(f59974b2, false)));
            ((k8) this.Y).f83147b.setOffscreenPageLimit(2);
            ((k8) this.Y).f83147b.registerOnPageChangeCallback(new b());
            ((k8) this.Y).f83147b.setSaveEnabled(false);
            ((k8) this.Y).f83147b.setCurrentItem(i10, false);
            T t10 = this.Y;
            ((k8) t10).f83148c.setViewPager(((k8) t10).f83147b);
        }
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        k2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        g2(Integer.valueOf(R.string.talkback_close));
        m2(new t(this));
        S1(Integer.valueOf(R.layout.fragment_antivirus_guide));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        t3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: s3 */
    public k8 G2(@NonNull View view, @Nullable Bundle bundle) {
        return k8.a(view);
    }
}
