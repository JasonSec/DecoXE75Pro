package com.google.android.material.badge;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.f0;
import com.google.android.material.badge.BadgeState;
import com.google.android.material.internal.ParcelableSparseArray;
import com.google.android.material.internal.c0;
import v2.a;

@ExperimentalBadgeUtils
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f22749a = false;

    /* renamed from: b  reason: collision with root package name */
    private static final String f22750b = "BadgeUtils";

    /* renamed from: com.google.android.material.badge.a$a  reason: collision with other inner class name */
    class C0255a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Toolbar f22751a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f22752b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ BadgeDrawable f22753c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ FrameLayout f22754d;

        C0255a(Toolbar toolbar, int i10, BadgeDrawable badgeDrawable, FrameLayout frameLayout) {
            this.f22751a = toolbar;
            this.f22752b = i10;
            this.f22753c = badgeDrawable;
            this.f22754d = frameLayout;
        }

        public void run() {
            ActionMenuItemView a10 = c0.a(this.f22751a, this.f22752b);
            if (a10 != null) {
                a.n(this.f22753c, this.f22751a.getResources());
                a.d(this.f22753c, a10, this.f22754d);
                a.b(this.f22753c, a10);
            }
        }
    }

    class b extends androidx.core.view.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ BadgeDrawable f22755d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(View.AccessibilityDelegate accessibilityDelegate, BadgeDrawable badgeDrawable) {
            super(accessibilityDelegate);
            this.f22755d = badgeDrawable;
        }

        public void C(View view, f0 f0Var) {
            super.C(view, f0Var);
            f0Var.d1(this.f22755d.o());
        }
    }

    class c extends androidx.core.view.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ BadgeDrawable f22756d;

        c(BadgeDrawable badgeDrawable) {
            this.f22756d = badgeDrawable;
        }

        public void C(View view, f0 f0Var) {
            super.C(view, f0Var);
            f0Var.d1(this.f22756d.o());
        }
    }

    class d extends androidx.core.view.a {
        d(View.AccessibilityDelegate accessibilityDelegate) {
            super(accessibilityDelegate);
        }

        public void C(View view, f0 f0Var) {
            super.C(view, f0Var);
            f0Var.d1((CharSequence) null);
        }
    }

    private a() {
    }

    /* access modifiers changed from: private */
    public static void b(@NonNull BadgeDrawable badgeDrawable, @NonNull View view) {
        ViewCompat.B1(view, (Build.VERSION.SDK_INT < 29 || !ViewCompat.G0(view)) ? new c(badgeDrawable) : new b(view.getAccessibilityDelegate(), badgeDrawable));
    }

    public static void c(@NonNull BadgeDrawable badgeDrawable, @NonNull View view) {
        d(badgeDrawable, view, (FrameLayout) null);
    }

    public static void d(@NonNull BadgeDrawable badgeDrawable, @NonNull View view, @Nullable FrameLayout frameLayout) {
        m(badgeDrawable, view, frameLayout);
        if (badgeDrawable.p() != null) {
            badgeDrawable.p().setForeground(badgeDrawable);
        } else if (!f22749a) {
            view.getOverlay().add(badgeDrawable);
        } else {
            throw new IllegalArgumentException("Trying to reference null customBadgeParent");
        }
    }

    public static void e(@NonNull BadgeDrawable badgeDrawable, @NonNull Toolbar toolbar, @IdRes int i10) {
        f(badgeDrawable, toolbar, i10, (FrameLayout) null);
    }

    public static void f(@NonNull BadgeDrawable badgeDrawable, @NonNull Toolbar toolbar, @IdRes int i10, @Nullable FrameLayout frameLayout) {
        toolbar.post(new C0255a(toolbar, i10, badgeDrawable, frameLayout));
    }

    @NonNull
    public static SparseArray<BadgeDrawable> g(Context context, @NonNull ParcelableSparseArray parcelableSparseArray) {
        SparseArray<BadgeDrawable> sparseArray = new SparseArray<>(parcelableSparseArray.size());
        int i10 = 0;
        while (i10 < parcelableSparseArray.size()) {
            int keyAt = parcelableSparseArray.keyAt(i10);
            BadgeState.State state = (BadgeState.State) parcelableSparseArray.valueAt(i10);
            if (state != null) {
                sparseArray.put(keyAt, BadgeDrawable.f(context, state));
                i10++;
            } else {
                throw new IllegalArgumentException("BadgeDrawable's savedState cannot be null");
            }
        }
        return sparseArray;
    }

    @NonNull
    public static ParcelableSparseArray h(@NonNull SparseArray<BadgeDrawable> sparseArray) {
        ParcelableSparseArray parcelableSparseArray = new ParcelableSparseArray();
        int i10 = 0;
        while (i10 < sparseArray.size()) {
            int keyAt = sparseArray.keyAt(i10);
            BadgeDrawable valueAt = sparseArray.valueAt(i10);
            if (valueAt != null) {
                parcelableSparseArray.put(keyAt, valueAt.v());
                i10++;
            } else {
                throw new IllegalArgumentException("badgeDrawable cannot be null");
            }
        }
        return parcelableSparseArray;
    }

    private static void i(@NonNull View view) {
        ViewCompat.B1(view, (Build.VERSION.SDK_INT < 29 || !ViewCompat.G0(view)) ? null : new d(view.getAccessibilityDelegate()));
    }

    public static void j(@Nullable BadgeDrawable badgeDrawable, @NonNull View view) {
        if (badgeDrawable != null) {
            if (f22749a || badgeDrawable.p() != null) {
                badgeDrawable.p().setForeground((Drawable) null);
            } else {
                view.getOverlay().remove(badgeDrawable);
            }
        }
    }

    public static void k(@Nullable BadgeDrawable badgeDrawable, @NonNull Toolbar toolbar, @IdRes int i10) {
        if (badgeDrawable != null) {
            ActionMenuItemView a10 = c0.a(toolbar, i10);
            if (a10 != null) {
                l(badgeDrawable);
                j(badgeDrawable, a10);
                i(a10);
                return;
            }
            Log.w(f22750b, "Trying to remove badge from a null menuItemView: " + i10);
        }
    }

    @VisibleForTesting
    static void l(BadgeDrawable badgeDrawable) {
        badgeDrawable.M(0);
        badgeDrawable.N(0);
    }

    public static void m(@NonNull BadgeDrawable badgeDrawable, @NonNull View view, @Nullable FrameLayout frameLayout) {
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        badgeDrawable.setBounds(rect);
        badgeDrawable.n0(view, frameLayout);
    }

    @VisibleForTesting
    static void n(BadgeDrawable badgeDrawable, Resources resources) {
        badgeDrawable.M(resources.getDimensionPixelOffset(a.f.mtrl_badge_toolbar_action_menu_item_horizontal_offset));
        badgeDrawable.N(resources.getDimensionPixelOffset(a.f.mtrl_badge_toolbar_action_menu_item_vertical_offset));
    }

    public static void o(@NonNull Rect rect, float f10, float f11, float f12, float f13) {
        rect.set((int) (f10 - f12), (int) (f11 - f13), (int) (f10 + f12), (int) (f11 + f13));
    }
}
