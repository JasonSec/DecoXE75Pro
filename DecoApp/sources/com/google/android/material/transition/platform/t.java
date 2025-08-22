package com.google.android.material.transition.platform;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.transition.PathMotion;
import android.transition.PatternPathMotion;
import android.transition.Transition;
import android.transition.TransitionSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.graphics.a2;
import com.google.android.material.shape.d;
import com.google.android.material.shape.n;
import w2.a;

@RequiresApi(21)
class t {

    /* renamed from: a  reason: collision with root package name */
    static final int f25768a = -1;
    @AttrRes

    /* renamed from: b  reason: collision with root package name */
    static final int f25769b = 0;

    /* renamed from: c  reason: collision with root package name */
    private static final int f25770c = 0;

    /* renamed from: d  reason: collision with root package name */
    private static final int f25771d = 1;

    /* renamed from: e  reason: collision with root package name */
    private static final RectF f25772e = new RectF();

    class a implements b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RectF f25773a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ RectF f25774b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ float f25775c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ float f25776d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ float f25777e;

        a(RectF rectF, RectF rectF2, float f10, float f11, float f12) {
            this.f25773a = rectF;
            this.f25774b = rectF2;
            this.f25775c = f10;
            this.f25776d = f11;
            this.f25777e = f12;
        }

        @NonNull
        public d a(@NonNull d dVar, @NonNull d dVar2) {
            return new com.google.android.material.shape.a(t.n(dVar.a(this.f25773a), dVar2.a(this.f25774b), this.f25775c, this.f25776d, this.f25777e));
        }
    }

    interface b {
        @NonNull
        d a(@NonNull d dVar, @NonNull d dVar2);
    }

    private t() {
    }

    static float b(@NonNull RectF rectF) {
        return rectF.width() * rectF.height();
    }

    static n c(n nVar, RectF rectF) {
        return nVar.y(new s(rectF));
    }

    static Shader d(@ColorInt int i10) {
        return new LinearGradient(0.0f, 0.0f, 0.0f, 0.0f, i10, i10, Shader.TileMode.CLAMP);
    }

    @NonNull
    static <T> T e(@Nullable T t10, @NonNull T t11) {
        return t10 != null ? t10 : t11;
    }

    static View f(View view, @IdRes int i10) {
        String resourceName = view.getResources().getResourceName(i10);
        while (view != null) {
            if (view.getId() != i10) {
                ViewParent parent = view.getParent();
                if (!(parent instanceof View)) {
                    break;
                }
                view = (View) parent;
            } else {
                return view;
            }
        }
        throw new IllegalArgumentException(resourceName + " is not a valid ancestor");
    }

    static View g(View view, @IdRes int i10) {
        View findViewById = view.findViewById(i10);
        return findViewById != null ? findViewById : f(view, i10);
    }

    static RectF h(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i10 = iArr[0];
        int i11 = iArr[1];
        return new RectF((float) i10, (float) i11, (float) (view.getWidth() + i10), (float) (view.getHeight() + i11));
    }

    static RectF i(View view) {
        return new RectF((float) view.getLeft(), (float) view.getTop(), (float) view.getRight(), (float) view.getBottom());
    }

    static Rect j(View view) {
        return new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
    }

    private static boolean k(n nVar, RectF rectF) {
        return (nVar.r().a(rectF) == 0.0f && nVar.t().a(rectF) == 0.0f && nVar.l().a(rectF) == 0.0f && nVar.j().a(rectF) == 0.0f) ? false : true;
    }

    static float m(float f10, float f11, float f12) {
        return f10 + (f12 * (f11 - f10));
    }

    static float n(float f10, float f11, @FloatRange(from = 0.0d, to = 1.0d) float f12, @FloatRange(from = 0.0d, to = 1.0d) float f13, @FloatRange(from = 0.0d, to = 1.0d) float f14) {
        return o(f10, f11, f12, f13, f14, false);
    }

    static float o(float f10, float f11, @FloatRange(from = 0.0d, to = 1.0d) float f12, @FloatRange(from = 0.0d, to = 1.0d) float f13, @FloatRange(from = 0.0d) float f14, boolean z10) {
        return (!z10 || (f14 >= 0.0f && f14 <= 1.0f)) ? f14 < f12 ? f10 : f14 > f13 ? f11 : m(f10, f11, (f14 - f12) / (f13 - f12)) : m(f10, f11, f14);
    }

    static int p(int i10, int i11, @FloatRange(from = 0.0d, to = 1.0d) float f10, @FloatRange(from = 0.0d, to = 1.0d) float f11, @FloatRange(from = 0.0d, to = 1.0d) float f12) {
        return f12 < f10 ? i10 : f12 > f11 ? i11 : (int) m((float) i10, (float) i11, (f12 - f10) / (f11 - f10));
    }

    static n q(n nVar, n nVar2, RectF rectF, RectF rectF2, @FloatRange(from = 0.0d, to = 1.0d) float f10, @FloatRange(from = 0.0d, to = 1.0d) float f11, @FloatRange(from = 0.0d, to = 1.0d) float f12) {
        return f12 < f10 ? nVar : f12 > f11 ? nVar2 : z(nVar, nVar2, rectF, new a(rectF, rectF2, f10, f11, f12));
    }

    static void r(TransitionSet transitionSet, @Nullable Transition transition) {
        if (transition != null) {
            transitionSet.addTransition(transition);
        }
    }

    static boolean s(Transition transition, Context context, @AttrRes int i10) {
        int f10;
        if (i10 == 0 || transition.getDuration() != -1 || (f10 = c3.a.f(context, i10, -1)) == -1) {
            return false;
        }
        transition.setDuration((long) f10);
        return true;
    }

    static boolean t(Transition transition, Context context, @AttrRes int i10, TimeInterpolator timeInterpolator) {
        if (i10 == 0 || transition.getInterpolator() != null) {
            return false;
        }
        transition.setInterpolator(c3.a.g(context, i10, timeInterpolator));
        return true;
    }

    static boolean u(Transition transition, Context context, @AttrRes int i10) {
        PathMotion w10;
        if (i10 == 0 || (w10 = w(context, i10)) == null) {
            return false;
        }
        transition.setPathMotion(w10);
        return true;
    }

    static void v(TransitionSet transitionSet, @Nullable Transition transition) {
        if (transition != null) {
            transitionSet.removeTransition(transition);
        }
    }

    @Nullable
    static PathMotion w(Context context, @AttrRes int i10) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i10, typedValue, true)) {
            return null;
        }
        int i11 = typedValue.type;
        if (i11 == 16) {
            int i12 = typedValue.data;
            if (i12 == 0) {
                return null;
            }
            if (i12 == 1) {
                return new k();
            }
            throw new IllegalArgumentException("Invalid motion path type: " + i12);
        } else if (i11 == 3) {
            return new PatternPathMotion(a2.e(String.valueOf(typedValue.string)));
        } else {
            throw new IllegalArgumentException("Motion path theme attribute must either be an enum value or path data string");
        }
    }

    private static int x(Canvas canvas, Rect rect, int i10) {
        RectF rectF = f25772e;
        rectF.set(rect);
        return canvas.saveLayerAlpha(rectF, i10);
    }

    static void y(Canvas canvas, Rect rect, float f10, float f11, float f12, int i10, a.C0322a aVar) {
        if (i10 > 0) {
            int save = canvas.save();
            canvas.translate(f10, f11);
            canvas.scale(f12, f12);
            if (i10 < 255) {
                x(canvas, rect, i10);
            }
            aVar.a(canvas);
            canvas.restoreToCount(save);
        }
    }

    static n z(n nVar, n nVar2, RectF rectF, b bVar) {
        return (k(nVar, rectF) ? nVar : nVar2).v().L(bVar.a(nVar.r(), nVar2.r())).Q(bVar.a(nVar.t(), nVar2.t())).y(bVar.a(nVar.j(), nVar2.j())).D(bVar.a(nVar.l(), nVar2.l())).m();
    }
}
