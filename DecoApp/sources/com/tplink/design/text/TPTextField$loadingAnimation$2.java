package com.tplink.design.text;

import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/view/animation/RotateAnimation;", "a", "()Landroid/view/animation/RotateAnimation;"}, k = 3, mv = {1, 7, 1})
final class TPTextField$loadingAnimation$2 extends Lambda implements a<RotateAnimation> {

    /* renamed from: a  reason: collision with root package name */
    public static final TPTextField$loadingAnimation$2 f46815a = new TPTextField$loadingAnimation$2();

    TPTextField$loadingAnimation$2() {
        super(0);
    }

    @NotNull
    /* renamed from: a */
    public final RotateAnimation invoke() {
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setDuration(1000);
        rotateAnimation.setRepeatCount(-1);
        rotateAnimation.setRepeatMode(1);
        rotateAnimation.setInterpolator(new LinearInterpolator());
        return rotateAnimation;
    }
}
