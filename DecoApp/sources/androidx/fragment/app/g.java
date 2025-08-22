package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Transformation;
import androidx.annotation.AnimRes;
import androidx.annotation.NonNull;
import androidx.core.view.r1;
import i0.a;

class g {

    static class a {

        /* renamed from: a  reason: collision with root package name */
        public final Animation f11742a;

        /* renamed from: b  reason: collision with root package name */
        public final Animator f11743b;

        a(Animator animator) {
            this.f11742a = null;
            this.f11743b = animator;
            if (animator == null) {
                throw new IllegalStateException("Animator cannot be null");
            }
        }

        a(Animation animation) {
            this.f11742a = animation;
            this.f11743b = null;
            if (animation == null) {
                throw new IllegalStateException("Animation cannot be null");
            }
        }
    }

    static class b extends AnimationSet implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final ViewGroup f11744a;

        /* renamed from: b  reason: collision with root package name */
        private final View f11745b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f11746c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f11747d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f11748e = true;

        b(@NonNull Animation animation, @NonNull ViewGroup viewGroup, @NonNull View view) {
            super(false);
            this.f11744a = viewGroup;
            this.f11745b = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        public boolean getTransformation(long j10, @NonNull Transformation transformation) {
            this.f11748e = true;
            if (this.f11746c) {
                return !this.f11747d;
            }
            if (!super.getTransformation(j10, transformation)) {
                this.f11746c = true;
                r1.a(this.f11744a, this);
            }
            return true;
        }

        public boolean getTransformation(long j10, @NonNull Transformation transformation, float f10) {
            this.f11748e = true;
            if (this.f11746c) {
                return !this.f11747d;
            }
            if (!super.getTransformation(j10, transformation, f10)) {
                this.f11746c = true;
                r1.a(this.f11744a, this);
            }
            return true;
        }

        public void run() {
            if (this.f11746c || !this.f11748e) {
                this.f11744a.endViewTransition(this.f11745b);
                this.f11747d = true;
                return;
            }
            this.f11748e = false;
            this.f11744a.post(this);
        }
    }

    private g() {
    }

    @AnimRes
    private static int a(Fragment fragment, boolean z10, boolean z11) {
        return z11 ? z10 ? fragment.getPopEnterAnim() : fragment.getPopExitAnim() : z10 ? fragment.getEnterAnim() : fragment.getExitAnim();
    }

    static a b(@NonNull Context context, @NonNull Fragment fragment, boolean z10, boolean z11) {
        int nextTransition = fragment.getNextTransition();
        int a10 = a(fragment, z10, z11);
        boolean z12 = false;
        fragment.setAnimations(0, 0, 0, 0);
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            int i10 = a.c.visible_removing_fragment_view_tag;
            if (viewGroup.getTag(i10) != null) {
                fragment.mContainer.setTag(i10, (Object) null);
            }
        }
        ViewGroup viewGroup2 = fragment.mContainer;
        if (viewGroup2 != null && viewGroup2.getLayoutTransition() != null) {
            return null;
        }
        Animation onCreateAnimation = fragment.onCreateAnimation(nextTransition, z10, a10);
        if (onCreateAnimation != null) {
            return new a(onCreateAnimation);
        }
        Animator onCreateAnimator = fragment.onCreateAnimator(nextTransition, z10, a10);
        if (onCreateAnimator != null) {
            return new a(onCreateAnimator);
        }
        if (a10 == 0 && nextTransition != 0) {
            a10 = d(context, nextTransition, z10);
        }
        if (a10 != 0) {
            boolean equals = com.tplink.tpresourceupdate.b.f79974k.equals(context.getResources().getResourceTypeName(a10));
            if (equals) {
                try {
                    Animation loadAnimation = AnimationUtils.loadAnimation(context, a10);
                    if (loadAnimation != null) {
                        return new a(loadAnimation);
                    }
                    z12 = true;
                } catch (Resources.NotFoundException e10) {
                    throw e10;
                } catch (RuntimeException unused) {
                }
            }
            if (!z12) {
                try {
                    Animator loadAnimator = AnimatorInflater.loadAnimator(context, a10);
                    if (loadAnimator != null) {
                        return new a(loadAnimator);
                    }
                } catch (RuntimeException e11) {
                    if (!equals) {
                        Animation loadAnimation2 = AnimationUtils.loadAnimation(context, a10);
                        if (loadAnimation2 != null) {
                            return new a(loadAnimation2);
                        }
                    } else {
                        throw e11;
                    }
                }
            }
        }
        return null;
    }

    @AnimRes
    private static int c(@NonNull Context context, int i10) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(16973825, new int[]{i10});
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    @AnimRes
    private static int d(@NonNull Context context, int i10, boolean z10) {
        int i11;
        if (i10 == 4097) {
            return z10 ? a.b.fragment_open_enter : a.b.fragment_open_exit;
        }
        if (i10 == 8194) {
            return z10 ? a.b.fragment_close_enter : a.b.fragment_close_exit;
        }
        if (i10 == 8197) {
            i11 = z10 ? 16842938 : 16842939;
        } else if (i10 == 4099) {
            return z10 ? a.b.fragment_fade_enter : a.b.fragment_fade_exit;
        } else {
            if (i10 != 4100) {
                return -1;
            }
            i11 = z10 ? 16842936 : 16842937;
        }
        return c(context, i11);
    }
}
