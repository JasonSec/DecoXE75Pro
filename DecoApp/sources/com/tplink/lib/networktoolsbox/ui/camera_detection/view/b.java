package com.tplink.lib.networktoolsbox.ui.camera_detection.view;

import android.animation.ValueAnimator;
import com.google.android.material.appbar.AppBarLayout;

public final /* synthetic */ class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f54274a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f54275b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ CameraDetectionActivity f54276c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f54277d;

    public /* synthetic */ b(AppBarLayout appBarLayout, int i10, CameraDetectionActivity cameraDetectionActivity, int i11) {
        this.f54274a = appBarLayout;
        this.f54275b = i10;
        this.f54276c = cameraDetectionActivity;
        this.f54277d = i11;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        CameraDetectionActivity.U3(this.f54274a, this.f54275b, this.f54276c, this.f54277d, valueAnimator);
    }
}
