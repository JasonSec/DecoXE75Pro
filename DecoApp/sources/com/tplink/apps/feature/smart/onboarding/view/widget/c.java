package com.tplink.apps.feature.smart.onboarding.view.widget;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;

public class c implements ViewPager2.PageTransformer {

    /* renamed from: a  reason: collision with root package name */
    private static final float f41860a = 0.85f;

    /* renamed from: b  reason: collision with root package name */
    private static final float f41861b = 0.5f;

    public void transformPage(View view, float f10) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (f10 >= -1.0f && f10 <= 1.0f) {
            float max = Math.max(f41860a, 1.0f - Math.abs(f10));
            float f11 = 1.0f - max;
            float f12 = (((float) height) * f11) / 2.0f;
            float f13 = (((float) width) * f11) / 2.0f;
            if (f10 < 0.0f) {
                view.setTranslationX(f13 - (f12 / 2.0f));
            } else {
                view.setTranslationX((-f13) + (f12 / 2.0f));
            }
            view.setScaleX(max);
            view.setScaleY(max);
            view.setAlpha((((max - f41860a) / 0.14999998f) * 0.5f) + 0.5f);
            return;
        }
        view.setAlpha(0.0f);
    }
}
