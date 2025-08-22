package com.tplink.apps.feature.security.homeshield.view;

import android.os.Bundle;
import android.view.View;
import com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.security.homeshield.c;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import o8.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class AntivirusIntroduceFragment extends TPModalBottomSheet {
    private static final String Z = "antivirus_type";
    private AntivirusSecurityType X = AntivirusSecurityType.WEB_PROTECTION;
    private s Y;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f39249a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType[] r0 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f39249a = r0
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r1 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.INTRUSION_PREVENTION     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f39249a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r1 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.IOT_PROTECTION     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f39249a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r1 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.WEB_PROTECTION     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.security.homeshield.view.AntivirusIntroduceFragment.a.<clinit>():void");
        }
    }

    private void H2() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        k2(Integer.valueOf(c.f.mp_svg_nav_cross));
        g2(Integer.valueOf(c.k.common_close));
        h2(Boolean.TRUE);
        U1(Boolean.FALSE);
        S1(Integer.valueOf(c.d.sheet_antivirus_introduce));
        V1(new x(this));
    }

    private void I2() {
        if (getArguments() != null && getArguments().containsKey(Z)) {
            this.X = (AntivirusSecurityType) getArguments().getSerializable(Z);
        }
    }

    private void J2() {
        this.Y.f49428d.setText(c.f.home_care_antivirus_intrusion_prevention);
        this.Y.f49426b.setImageResource(c.e.ic_intrusion_prevention_guide);
        this.Y.f49427c.setText(c.f.intrusion_prevention_introduce_note);
    }

    private void K2() {
        this.Y.f49428d.setText(c.f.homecare_guide_item_iot_protection_title);
        this.Y.f49426b.setImageResource(c.e.ill_client_isolation);
        this.Y.f49427c.setText(c.f.iot_protection_introduce_note);
    }

    private void L2() {
        int i10 = a.f39249a[this.X.ordinal()];
        if (i10 == 1) {
            J2();
        } else if (i10 != 2) {
            M2();
        } else {
            K2();
        }
    }

    private void M2() {
        this.Y.f49428d.setText(c.f.security_scan_web_protection_title);
        this.Y.f49426b.setImageResource(c.e.ic_malicious_content_filter_guide);
        this.Y.f49427c.setText(c.f.web_protection_introduce_note);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N2(TPModalBottomSheet tPModalBottomSheet) {
        dismiss();
    }

    public static AntivirusIntroduceFragment O2(AntivirusSecurityType antivirusSecurityType) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(Z, antivirusSecurityType);
        AntivirusIntroduceFragment antivirusIntroduceFragment = new AntivirusIntroduceFragment();
        antivirusIntroduceFragment.setArguments(bundle);
        return antivirusIntroduceFragment;
    }

    private void P2() {
    }

    public void L1(@NotNull View view, @Nullable Bundle bundle) {
        this.Y = s.a(view);
        I2();
        L2();
        P2();
    }

    public void onCreate(@androidx.annotation.Nullable Bundle bundle) {
        super.onCreate(bundle);
        H2();
    }
}
