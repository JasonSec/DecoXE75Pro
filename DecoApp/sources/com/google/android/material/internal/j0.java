package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.o1;
import androidx.core.view.u5;
import java.util.ArrayList;
import java.util.List;
import v2.a;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class j0 {
    @RequiresApi(16)

    /* renamed from: a  reason: collision with root package name */
    public static final int f24117a = 768;

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f24118a;

        a(View view) {
            this.f24118a = view;
        }

        public void run() {
            ((InputMethodManager) this.f24118a.getContext().getSystemService("input_method")).showSoftInput(this.f24118a, 1);
        }
    }

    class b implements e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f24119a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f24120b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f24121c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ e f24122d;

        b(boolean z10, boolean z11, boolean z12, e eVar) {
            this.f24119a = z10;
            this.f24120b = z11;
            this.f24121c = z12;
            this.f24122d = eVar;
        }

        @NonNull
        public WindowInsetsCompat a(View view, @NonNull WindowInsetsCompat windowInsetsCompat, @NonNull f fVar) {
            if (this.f24119a) {
                fVar.f24128d += windowInsetsCompat.o();
            }
            boolean q10 = j0.q(view);
            if (this.f24120b) {
                if (q10) {
                    fVar.f24127c += windowInsetsCompat.p();
                } else {
                    fVar.f24125a += windowInsetsCompat.p();
                }
            }
            if (this.f24121c) {
                if (q10) {
                    fVar.f24125a += windowInsetsCompat.q();
                } else {
                    fVar.f24127c += windowInsetsCompat.q();
                }
            }
            fVar.a(view);
            e eVar = this.f24122d;
            return eVar != null ? eVar.a(view, windowInsetsCompat, fVar) : windowInsetsCompat;
        }
    }

    class c implements o1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e f24123a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ f f24124b;

        c(e eVar, f fVar) {
            this.f24123a = eVar;
            this.f24124b = fVar;
        }

        public WindowInsetsCompat a(View view, WindowInsetsCompat windowInsetsCompat) {
            return this.f24123a.a(view, windowInsetsCompat, new f(this.f24124b));
        }
    }

    class d implements View.OnAttachStateChangeListener {
        d() {
        }

        public void onViewAttachedToWindow(@NonNull View view) {
            view.removeOnAttachStateChangeListener(this);
            ViewCompat.v1(view);
        }

        public void onViewDetachedFromWindow(View view) {
        }
    }

    public interface e {
        WindowInsetsCompat a(View view, WindowInsetsCompat windowInsetsCompat, f fVar);
    }

    public static class f {

        /* renamed from: a  reason: collision with root package name */
        public int f24125a;

        /* renamed from: b  reason: collision with root package name */
        public int f24126b;

        /* renamed from: c  reason: collision with root package name */
        public int f24127c;

        /* renamed from: d  reason: collision with root package name */
        public int f24128d;

        public f(int i10, int i11, int i12, int i13) {
            this.f24125a = i10;
            this.f24126b = i11;
            this.f24127c = i12;
            this.f24128d = i13;
        }

        public f(@NonNull f fVar) {
            this.f24125a = fVar.f24125a;
            this.f24126b = fVar.f24126b;
            this.f24127c = fVar.f24127c;
            this.f24128d = fVar.f24128d;
        }

        public void a(View view) {
            ViewCompat.d2(view, this.f24125a, this.f24126b, this.f24127c, this.f24128d);
        }
    }

    private j0() {
    }

    public static void a(@Nullable View view, @NonNull ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        if (view != null) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
        }
    }

    @NonNull
    public static Rect b(@NonNull View view) {
        return c(view, 0);
    }

    @NonNull
    public static Rect c(@NonNull View view, int i10) {
        return new Rect(view.getLeft(), view.getTop() + i10, view.getRight(), view.getBottom() + i10);
    }

    public static void d(@NonNull View view, @Nullable AttributeSet attributeSet, int i10, int i11) {
        e(view, attributeSet, i10, i11, (e) null);
    }

    public static void e(@NonNull View view, @Nullable AttributeSet attributeSet, int i10, int i11, @Nullable e eVar) {
        TypedArray obtainStyledAttributes = view.getContext().obtainStyledAttributes(attributeSet, a.o.Insets, i10, i11);
        boolean z10 = obtainStyledAttributes.getBoolean(a.o.Insets_paddingBottomSystemWindowInsets, false);
        boolean z11 = obtainStyledAttributes.getBoolean(a.o.Insets_paddingLeftSystemWindowInsets, false);
        boolean z12 = obtainStyledAttributes.getBoolean(a.o.Insets_paddingRightSystemWindowInsets, false);
        obtainStyledAttributes.recycle();
        f(view, new b(z10, z11, z12, eVar));
    }

    public static void f(@NonNull View view, @NonNull e eVar) {
        ViewCompat.a2(view, new c(eVar, new f(ViewCompat.k0(view), view.getPaddingTop(), ViewCompat.j0(view), view.getPaddingBottom())));
        u(view);
    }

    public static float g(@NonNull Context context, @Dimension(unit = 0) int i10) {
        return TypedValue.applyDimension(1, (float) i10, context.getResources().getDisplayMetrics());
    }

    @Nullable
    public static Integer h(@NonNull View view) {
        if (view.getBackground() instanceof ColorDrawable) {
            return Integer.valueOf(((ColorDrawable) view.getBackground()).getColor());
        }
        return null;
    }

    @NonNull
    public static List<View> i(@Nullable View view) {
        ArrayList arrayList = new ArrayList();
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                arrayList.add(viewGroup.getChildAt(i10));
            }
        }
        return arrayList;
    }

    @Nullable
    public static ViewGroup j(@Nullable View view) {
        if (view == null) {
            return null;
        }
        View rootView = view.getRootView();
        ViewGroup viewGroup = (ViewGroup) rootView.findViewById(16908290);
        if (viewGroup != null) {
            return viewGroup;
        }
        if (rootView == view || !(rootView instanceof ViewGroup)) {
            return null;
        }
        return (ViewGroup) rootView;
    }

    @Nullable
    public static i0 k(@NonNull View view) {
        return m(j(view));
    }

    @Nullable
    private static InputMethodManager l(@NonNull View view) {
        return (InputMethodManager) ContextCompat.getSystemService(view.getContext(), InputMethodManager.class);
    }

    @Nullable
    public static i0 m(@Nullable View view) {
        if (view == null) {
            return null;
        }
        return new h0(view);
    }

    public static float n(@NonNull View view) {
        float f10 = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            f10 += ViewCompat.R((View) parent);
        }
        return f10;
    }

    public static void o(@NonNull View view) {
        p(view, true);
    }

    public static void p(@NonNull View view, boolean z10) {
        u5 B0;
        if (!z10 || (B0 = ViewCompat.B0(view)) == null) {
            InputMethodManager l10 = l(view);
            if (l10 != null) {
                l10.hideSoftInputFromWindow(view.getWindowToken(), 0);
                return;
            }
            return;
        }
        B0.d(WindowInsetsCompat.Type.d());
    }

    public static boolean q(View view) {
        return ViewCompat.Z(view) == 1;
    }

    public static PorterDuff.Mode r(int i10, PorterDuff.Mode mode) {
        if (i10 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i10 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i10 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i10) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    public static void s(@Nullable View view, @NonNull ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        if (view != null) {
            t(view.getViewTreeObserver(), onGlobalLayoutListener);
        }
    }

    public static void t(@NonNull ViewTreeObserver viewTreeObserver, @NonNull ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
    }

    public static void u(@NonNull View view) {
        if (ViewCompat.O0(view)) {
            ViewCompat.v1(view);
        } else {
            view.addOnAttachStateChangeListener(new d());
        }
    }

    public static void v(@NonNull View view) {
        view.requestFocus();
        view.post(new a(view));
    }

    public static void w(@NonNull View view, @NonNull Rect rect) {
        view.setLeft(rect.left);
        view.setTop(rect.top);
        view.setRight(rect.right);
        view.setBottom(rect.bottom);
    }

    public static void x(@NonNull View view) {
        y(view, true);
    }

    public static void y(@NonNull View view, boolean z10) {
        u5 B0;
        if (!z10 || (B0 = ViewCompat.B0(view)) == null) {
            l(view).showSoftInput(view, 1);
        } else {
            B0.k(WindowInsetsCompat.Type.d());
        }
    }
}
