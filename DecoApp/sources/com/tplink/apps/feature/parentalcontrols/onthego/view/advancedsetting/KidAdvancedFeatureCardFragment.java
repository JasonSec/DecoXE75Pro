package com.tplink.apps.feature.parentalcontrols.onthego.view.advancedsetting;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmFragment;
import i8.e;

public class KidAdvancedFeatureCardFragment extends BaseMvvmFragment<e> {

    /* renamed from: k  reason: collision with root package name */
    public static final String f37637k = "app_control_introduction";

    /* renamed from: l  reason: collision with root package name */
    public static final String f37638l = "time_control_introduction";

    /* renamed from: m  reason: collision with root package name */
    private static final String f37639m = "card_content";

    /* renamed from: j  reason: collision with root package name */
    private String f37640j = f37637k;

    private void p1() {
        if (getArguments() != null && getArguments().containsKey(f37639m)) {
            this.f37640j = getArguments().getString(f37639m, f37637k);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0028  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x005d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void q1() {
        /*
            r3 = this;
            java.lang.String r0 = r3.f37640j
            int r1 = r0.hashCode()
            r2 = -826692838(0xffffffffceb9ab1a, float:-1.55749914E9)
            if (r1 == r2) goto L_0x001b
            r2 = -296405522(0xffffffffee5535ee, float:-1.6496376E28)
            if (r1 == r2) goto L_0x0011
            goto L_0x0025
        L_0x0011:
            java.lang.String r1 = "time_control_introduction"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0025
            r0 = 1
            goto L_0x0026
        L_0x001b:
            java.lang.String r1 = "app_control_introduction"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0025
            r0 = 0
            goto L_0x0026
        L_0x0025:
            r0 = -1
        L_0x0026:
            if (r0 == 0) goto L_0x005d
            T r0 = r3.f28066b
            i8.e r0 = (i8.e) r0
            com.tplink.design.text.TPTextView r0 = r0.f48019f
            int r1 = com.tplink.apps.feature.parentalcontrols.onthego.c.f.kid_shield_advanced_feature_time_title
            r0.setText(r1)
            T r0 = r3.f28066b
            i8.e r0 = (i8.e) r0
            com.tplink.design.text.TPTextViewDrawable r0 = r0.f48016c
            int r1 = com.tplink.apps.feature.parentalcontrols.onthego.c.f.kid_shield_advanced_feature_time_tip_1
            r0.setText(r1)
            T r0 = r3.f28066b
            i8.e r0 = (i8.e) r0
            com.tplink.design.text.TPTextViewDrawable r0 = r0.f48017d
            int r1 = com.tplink.apps.feature.parentalcontrols.onthego.c.f.kid_shield_advanced_feature_time_tip_2
            r0.setText(r1)
            T r0 = r3.f28066b
            i8.e r0 = (i8.e) r0
            com.tplink.design.text.TPTextViewDrawable r0 = r0.f48018e
            int r1 = com.tplink.apps.feature.parentalcontrols.onthego.c.f.kid_shield_advanced_feature_time_tip_3
            r0.setText(r1)
            T r0 = r3.f28066b
            i8.e r0 = (i8.e) r0
            android.widget.ImageView r0 = r0.f48015b
            int r1 = com.tplink.apps.feature.parentalcontrols.onthego.c.b.svg_time_control
            goto L_0x0091
        L_0x005d:
            T r0 = r3.f28066b
            i8.e r0 = (i8.e) r0
            com.tplink.design.text.TPTextView r0 = r0.f48019f
            int r1 = com.tplink.apps.feature.parentalcontrols.onthego.c.f.kid_shield_advanced_feature_app_title
            r0.setText(r1)
            T r0 = r3.f28066b
            i8.e r0 = (i8.e) r0
            com.tplink.design.text.TPTextViewDrawable r0 = r0.f48016c
            int r1 = com.tplink.apps.feature.parentalcontrols.onthego.c.f.kid_shield_advanced_feature_app_tip_1
            r0.setText(r1)
            T r0 = r3.f28066b
            i8.e r0 = (i8.e) r0
            com.tplink.design.text.TPTextViewDrawable r0 = r0.f48017d
            int r1 = com.tplink.apps.feature.parentalcontrols.onthego.c.f.kid_shield_advanced_feature_app_tip_2
            r0.setText(r1)
            T r0 = r3.f28066b
            i8.e r0 = (i8.e) r0
            com.tplink.design.text.TPTextViewDrawable r0 = r0.f48018e
            int r1 = com.tplink.apps.feature.parentalcontrols.onthego.c.f.kid_shield_advanced_feature_app_tip_3
            r0.setText(r1)
            T r0 = r3.f28066b
            i8.e r0 = (i8.e) r0
            android.widget.ImageView r0 = r0.f48015b
            int r1 = com.tplink.apps.feature.parentalcontrols.onthego.c.e.ill_any_app
        L_0x0091:
            r0.setImageResource(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.onthego.view.advancedsetting.KidAdvancedFeatureCardFragment.q1():void");
    }

    public static KidAdvancedFeatureCardFragment r1(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(f37639m, str);
        KidAdvancedFeatureCardFragment kidAdvancedFeatureCardFragment = new KidAdvancedFeatureCardFragment();
        kidAdvancedFeatureCardFragment.setArguments(bundle);
        return kidAdvancedFeatureCardFragment;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        q1();
    }

    /* access modifiers changed from: protected */
    /* renamed from: o1 */
    public e q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        p1();
        return e.d(layoutInflater, viewGroup, false);
    }
}
