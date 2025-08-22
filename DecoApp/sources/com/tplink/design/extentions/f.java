package com.tplink.design.extentions;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.text.method.LinkMovementMethod;
import android.text.method.MovementMethod;
import android.util.TypedValue;
import android.view.View;
import android.webkit.WebSettings;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.bottomnavigation.BottomNavigationItemView;
import com.google.android.material.bottomnavigation.BottomNavigationMenuView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.snackbar.SnackbarContentLayout;
import com.google.android.material.timepicker.MaterialTimePicker;
import fr.bmartel.protocol.http.utils.c;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0005\u001a\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0000\u001a$\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\t\u001a\u00020\u0000H\u0000\u001a$\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\t\u001a\u00020\u0000H\u0000\u001a\u0012\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\nH\u0000\u001a\u0014\u0010\u0014\u001a\u00020\u0013*\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0011H\u0000\u001a\u0012\u0010\u0016\u001a\u00020\u0015*\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u0005\u001a\n\u0010\u0019\u001a\u00020\u0018*\u00020\u0017\u001a\u0012\u0010\u001e\u001a\u00020\u001d*\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001b\u001a\u000e\u0010!\u001a\u00020\u0000*\u00060\u001fR\u00020 \u001a\u0018\u0010%\u001a\u00020\u0018*\u00020\"2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#H\u0007\u001a\n\u0010'\u001a\u00020\u0018*\u00020&\u001a\n\u0010)\u001a\u00020\u0013*\u00020(\u001a$\u0010.\u001a\u0004\u0018\u00010*2\b\u0010+\u001a\u0004\u0018\u00010*2\b\u0010,\u001a\u0004\u0018\u00010*2\u0006\u0010-\u001a\u00020*¨\u0006/"}, d2 = {"", "value", "Landroid/graphics/PorterDuff$Mode;", "defaultMode", "g", "Landroid/content/Context;", "context", "Landroid/content/res/TypedArray;", "attributes", "index", "Landroid/content/res/ColorStateList;", "c", "Landroid/graphics/drawable/Drawable;", "d", "rippleColor", "h", "Lcom/google/android/material/shape/n;", "Landroid/graphics/RectF;", "bounds", "", "f", "Lcom/google/android/material/timepicker/MaterialTimePicker$d;", "m", "Lcom/google/android/material/bottomnavigation/BottomNavigationView;", "Lkotlin/d1;", "n", "Lx2/b;", "Lcom/tplink/design/extentions/a;", "listener", "Landroidx/appcompat/app/c;", "o", "Landroid/content/res/Resources$Theme;", "Landroid/content/res/Resources;", "b", "Lcom/google/android/material/snackbar/Snackbar;", "Landroid/text/method/MovementMethod;", "movement", "k", "Landroid/webkit/WebSettings;", "i", "Landroid/widget/EditText;", "e", "", "joinerA", "joinerB", "joiner", "a", "libtpdesign_release"}, k = 2, mv = {1, 7, 1})
public final class f {
    @Nullable
    public static final CharSequence a(@Nullable CharSequence charSequence, @Nullable CharSequence charSequence2, @NotNull CharSequence charSequence3) {
        f0.p(charSequence3, "joiner");
        if (TextUtils.isEmpty(charSequence) && TextUtils.isEmpty(charSequence2)) {
            return null;
        }
        if (TextUtils.isEmpty(charSequence)) {
            return charSequence2;
        }
        if (TextUtils.isEmpty(charSequence2)) {
            return charSequence;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(charSequence);
        sb2.append(charSequence3);
        sb2.append(charSequence2);
        return sb2.toString();
    }

    public static final int b(@NotNull Resources.Theme theme) {
        f0.p(theme, "<this>");
        TypedValue typedValue = new TypedValue();
        if (theme.resolveAttribute(16843499, typedValue, true)) {
            return TypedValue.complexToDimensionPixelSize(typedValue.data, theme.getResources().getDisplayMetrics());
        }
        return 0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0017, code lost:
        r1 = e.a.a(r1, (r0 = r2.getResourceId(r3, 0)));
     */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final android.content.res.ColorStateList c(@org.jetbrains.annotations.NotNull android.content.Context r1, @org.jetbrains.annotations.NotNull android.content.res.TypedArray r2, @androidx.annotation.StyleableRes int r3) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "attributes"
            kotlin.jvm.internal.f0.p(r2, r0)
            boolean r0 = r2.hasValue(r3)
            if (r0 == 0) goto L_0x001e
            r0 = 0
            int r0 = r2.getResourceId(r3, r0)
            if (r0 == 0) goto L_0x001e
            android.content.res.ColorStateList r1 = e.a.a(r1, r0)
            if (r1 == 0) goto L_0x001e
            return r1
        L_0x001e:
            android.content.res.ColorStateList r1 = r2.getColorStateList(r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.design.extentions.f.c(android.content.Context, android.content.res.TypedArray, int):android.content.res.ColorStateList");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0017, code lost:
        r1 = e.a.b(r1, (r0 = r2.getResourceId(r3, 0)));
     */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final android.graphics.drawable.Drawable d(@org.jetbrains.annotations.NotNull android.content.Context r1, @org.jetbrains.annotations.NotNull android.content.res.TypedArray r2, @androidx.annotation.StyleableRes int r3) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "attributes"
            kotlin.jvm.internal.f0.p(r2, r0)
            boolean r0 = r2.hasValue(r3)
            if (r0 == 0) goto L_0x001e
            r0 = 0
            int r0 = r2.getResourceId(r3, r0)
            if (r0 == 0) goto L_0x001e
            android.graphics.drawable.Drawable r1 = e.a.b(r1, r0)
            if (r1 == 0) goto L_0x001e
            return r1
        L_0x001e:
            android.graphics.drawable.Drawable r1 = r2.getDrawable(r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.design.extentions.f.d(android.content.Context, android.content.res.TypedArray, int):android.graphics.drawable.Drawable");
    }

    public static final boolean e(@NotNull EditText editText) {
        f0.p(editText, "<this>");
        int inputType = editText.getInputType() & c.f80366b;
        return (inputType == 129) || (inputType == 225) || (inputType == 18);
    }

    /* JADX WARNING: Removed duplicated region for block: B:35:0x00a7  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00a9  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean f(@org.jetbrains.annotations.NotNull com.google.android.material.shape.n r5, @org.jetbrains.annotations.NotNull android.graphics.RectF r6) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.f0.p(r5, r0)
            java.lang.String r0 = "bounds"
            kotlin.jvm.internal.f0.p(r6, r0)
            com.google.android.material.shape.g r0 = r5.n()
            java.lang.Class r0 = r0.getClass()
            java.lang.Class<com.google.android.material.shape.g> r1 = com.google.android.material.shape.g.class
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L_0x0048
            com.google.android.material.shape.g r0 = r5.o()
            java.lang.Class r0 = r0.getClass()
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            if (r0 == 0) goto L_0x0048
            com.google.android.material.shape.g r0 = r5.p()
            java.lang.Class r0 = r0.getClass()
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            if (r0 == 0) goto L_0x0048
            com.google.android.material.shape.g r0 = r5.h()
            java.lang.Class r0 = r0.getClass()
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            if (r0 == 0) goto L_0x0048
            r0 = r2
            goto L_0x0049
        L_0x0048:
            r0 = r3
        L_0x0049:
            com.google.android.material.shape.d r1 = r5.r()
            float r1 = r1.a(r6)
            com.google.android.material.shape.d r4 = r5.t()
            float r4 = r4.a(r6)
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 != 0) goto L_0x005f
            r4 = r2
            goto L_0x0060
        L_0x005f:
            r4 = r3
        L_0x0060:
            if (r4 == 0) goto L_0x0086
            com.google.android.material.shape.d r4 = r5.j()
            float r4 = r4.a(r6)
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 != 0) goto L_0x0070
            r4 = r2
            goto L_0x0071
        L_0x0070:
            r4 = r3
        L_0x0071:
            if (r4 == 0) goto L_0x0086
            com.google.android.material.shape.d r4 = r5.l()
            float r6 = r4.a(r6)
            int r6 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r6 != 0) goto L_0x0081
            r6 = r2
            goto L_0x0082
        L_0x0081:
            r6 = r3
        L_0x0082:
            if (r6 == 0) goto L_0x0086
            r6 = r2
            goto L_0x0087
        L_0x0086:
            r6 = r3
        L_0x0087:
            com.google.android.material.shape.e r1 = r5.s()
            boolean r1 = r1 instanceof com.google.android.material.shape.m
            if (r1 == 0) goto L_0x00a9
            com.google.android.material.shape.e r1 = r5.q()
            boolean r1 = r1 instanceof com.google.android.material.shape.m
            if (r1 == 0) goto L_0x00a9
            com.google.android.material.shape.e r1 = r5.k()
            boolean r1 = r1 instanceof com.google.android.material.shape.m
            if (r1 == 0) goto L_0x00a9
            com.google.android.material.shape.e r5 = r5.i()
            boolean r5 = r5 instanceof com.google.android.material.shape.m
            if (r5 == 0) goto L_0x00a9
            r5 = r2
            goto L_0x00aa
        L_0x00a9:
            r5 = r3
        L_0x00aa:
            if (r0 == 0) goto L_0x00b1
            if (r6 == 0) goto L_0x00b1
            if (r5 == 0) goto L_0x00b1
            goto L_0x00b2
        L_0x00b1:
            r2 = r3
        L_0x00b2:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.design.extentions.f.f(com.google.android.material.shape.n, android.graphics.RectF):boolean");
    }

    @Nullable
    public static final PorterDuff.Mode g(int i10, @Nullable PorterDuff.Mode mode) {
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

    @NotNull
    public static final ColorStateList h(@Nullable ColorStateList colorStateList) {
        if (colorStateList != null) {
            return colorStateList;
        }
        ColorStateList valueOf = ColorStateList.valueOf(0);
        f0.o(valueOf, "valueOf(Color.TRANSPARENT)");
        return valueOf;
    }

    public static final void i(@NotNull WebSettings webSettings) {
        f0.p(webSettings, "<this>");
        webSettings.setAllowFileAccess(false);
        webSettings.setAllowContentAccess(false);
        webSettings.setSavePassword(false);
    }

    @JvmOverloads
    public static final void j(@NotNull Snackbar snackbar) {
        f0.p(snackbar, "<this>");
        l(snackbar, (MovementMethod) null, 1, (Object) null);
    }

    @JvmOverloads
    public static final void k(@NotNull Snackbar snackbar, @Nullable MovementMethod movementMethod) {
        f0.p(snackbar, "<this>");
        View M = snackbar.M();
        f0.n(M, "null cannot be cast to non-null type android.widget.FrameLayout");
        View childAt = ((FrameLayout) M).getChildAt(0);
        f0.n(childAt, "null cannot be cast to non-null type com.google.android.material.snackbar.SnackbarContentLayout");
        TextView textView = (TextView) ((SnackbarContentLayout) childAt).findViewById(b.h.snackbar_text);
        textView.setHighlightColor(0);
        textView.setMovementMethod(movementMethod);
    }

    public static /* synthetic */ void l(Snackbar snackbar, MovementMethod movementMethod, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            movementMethod = LinkMovementMethod.getInstance();
        }
        k(snackbar, movementMethod);
    }

    @NotNull
    public static final MaterialTimePicker.d m(@NotNull MaterialTimePicker.d dVar, @NotNull Context context) {
        f0.p(dVar, "<this>");
        f0.p(context, "context");
        MaterialTimePicker.d s10 = dVar.s(DateFormat.is24HourFormat(context) ? 1 : 0);
        f0.o(s10, "this.setTimeFormat(clockFormat)");
        return s10;
    }

    public static final void n(@NotNull BottomNavigationView bottomNavigationView) {
        f0.p(bottomNavigationView, "<this>");
        View childAt = bottomNavigationView.getChildAt(0);
        if (childAt instanceof BottomNavigationMenuView) {
            BottomNavigationMenuView bottomNavigationMenuView = (BottomNavigationMenuView) childAt;
            int childCount = bottomNavigationMenuView.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt2 = bottomNavigationMenuView.getChildAt(i10);
                f0.n(childAt2, "null cannot be cast to non-null type com.google.android.material.bottomnavigation.BottomNavigationItemView");
                View findViewById = ((BottomNavigationItemView) childAt2).findViewById(b.h.navigation_bar_item_large_label_view);
                if (findViewById instanceof TextView) {
                    findViewById.setPaddingRelative(0, 0, 0, 0);
                    ((TextView) findViewById).setEllipsize(TextUtils.TruncateAt.END);
                }
            }
        }
    }

    @NotNull
    public static final androidx.appcompat.app.c o(@NotNull x2.b bVar, @NotNull a aVar) {
        f0.p(bVar, "<this>");
        f0.p(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        androidx.appcompat.app.c O = bVar.O();
        f0.o(O, "dialog");
        aVar.a(O);
        return O;
    }
}
