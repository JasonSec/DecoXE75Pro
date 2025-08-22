package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;

public class h extends Transition {

    /* renamed from: i1  reason: collision with root package name */
    private static final String f14567i1 = "android:clipBounds:clip";

    /* renamed from: v1  reason: collision with root package name */
    private static final String f14568v1 = "android:clipBounds:bounds";

    /* renamed from: x1  reason: collision with root package name */
    private static final String[] f14569x1 = {f14567i1};

    class a extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f14570a;

        a(View view) {
            this.f14570a = view;
        }

        public void onAnimationEnd(Animator animator) {
            ViewCompat.M1(this.f14570a, (Rect) null);
        }
    }

    public h() {
    }

    public h(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void E0(p0 p0Var) {
        View view = p0Var.f14719b;
        if (view.getVisibility() != 8) {
            Rect P = ViewCompat.P(view);
            p0Var.f14718a.put(f14567i1, P);
            if (P == null) {
                p0Var.f14718a.put(f14568v1, new Rect(0, 0, view.getWidth(), view.getHeight()));
            }
        }
    }

    @NonNull
    public String[] V() {
        return f14569x1;
    }

    public void k(@NonNull p0 p0Var) {
        E0(p0Var);
    }

    public void o(@NonNull p0 p0Var) {
        E0(p0Var);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: android.graphics.Rect} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v8, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v8, resolved type: android.graphics.Rect} */
    /* JADX WARNING: Multi-variable type inference failed */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.animation.Animator s(@androidx.annotation.NonNull android.view.ViewGroup r8, @androidx.annotation.Nullable androidx.transition.p0 r9, @androidx.annotation.Nullable androidx.transition.p0 r10) {
        /*
            r7 = this;
            r8 = 0
            if (r9 == 0) goto L_0x007e
            if (r10 == 0) goto L_0x007e
            java.util.Map<java.lang.String, java.lang.Object> r0 = r9.f14718a
            java.lang.String r1 = "android:clipBounds:clip"
            boolean r0 = r0.containsKey(r1)
            if (r0 == 0) goto L_0x007e
            java.util.Map<java.lang.String, java.lang.Object> r0 = r10.f14718a
            boolean r0 = r0.containsKey(r1)
            if (r0 != 0) goto L_0x0018
            goto L_0x007e
        L_0x0018:
            java.util.Map<java.lang.String, java.lang.Object> r0 = r9.f14718a
            java.lang.Object r0 = r0.get(r1)
            android.graphics.Rect r0 = (android.graphics.Rect) r0
            java.util.Map<java.lang.String, java.lang.Object> r2 = r10.f14718a
            java.lang.Object r1 = r2.get(r1)
            android.graphics.Rect r1 = (android.graphics.Rect) r1
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L_0x002e
            r4 = r2
            goto L_0x002f
        L_0x002e:
            r4 = r3
        L_0x002f:
            if (r0 != 0) goto L_0x0034
            if (r1 != 0) goto L_0x0034
            return r8
        L_0x0034:
            java.lang.String r5 = "android:clipBounds:bounds"
            if (r0 != 0) goto L_0x0042
            java.util.Map<java.lang.String, java.lang.Object> r9 = r9.f14718a
            java.lang.Object r9 = r9.get(r5)
            r0 = r9
            android.graphics.Rect r0 = (android.graphics.Rect) r0
            goto L_0x004d
        L_0x0042:
            if (r1 != 0) goto L_0x004d
            java.util.Map<java.lang.String, java.lang.Object> r9 = r10.f14718a
            java.lang.Object r9 = r9.get(r5)
            r1 = r9
            android.graphics.Rect r1 = (android.graphics.Rect) r1
        L_0x004d:
            boolean r9 = r0.equals(r1)
            if (r9 == 0) goto L_0x0054
            return r8
        L_0x0054:
            android.view.View r8 = r10.f14719b
            androidx.core.view.ViewCompat.M1(r8, r0)
            androidx.transition.e0 r8 = new androidx.transition.e0
            android.graphics.Rect r9 = new android.graphics.Rect
            r9.<init>()
            r8.<init>(r9)
            android.view.View r9 = r10.f14719b
            android.util.Property<android.view.View, android.graphics.Rect> r5 = androidx.transition.c1.f14515d
            r6 = 2
            android.graphics.Rect[] r6 = new android.graphics.Rect[r6]
            r6[r3] = r0
            r6[r2] = r1
            android.animation.ObjectAnimator r8 = android.animation.ObjectAnimator.ofObject(r9, r5, r8, r6)
            if (r4 == 0) goto L_0x007e
            android.view.View r9 = r10.f14719b
            androidx.transition.h$a r10 = new androidx.transition.h$a
            r10.<init>(r9)
            r8.addListener(r10)
        L_0x007e:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.h.s(android.view.ViewGroup, androidx.transition.p0, androidx.transition.p0):android.animation.Animator");
    }
}
