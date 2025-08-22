package com.google.android.material.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;

class g0 implements i0 {

    /* renamed from: a  reason: collision with root package name */
    protected a f24101a;

    @SuppressLint({"ViewConstructor", "PrivateApi"})
    static class a extends ViewGroup {

        /* renamed from: f  reason: collision with root package name */
        static Method f24102f;

        /* renamed from: a  reason: collision with root package name */
        ViewGroup f24103a;

        /* renamed from: b  reason: collision with root package name */
        View f24104b;

        /* renamed from: c  reason: collision with root package name */
        ArrayList<Drawable> f24105c = null;

        /* renamed from: d  reason: collision with root package name */
        g0 f24106d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f24107e;

        static {
            Class<ViewGroup> cls = ViewGroup.class;
            try {
                Class cls2 = Integer.TYPE;
                f24102f = cls.getDeclaredMethod("invalidateChildInParentFast", new Class[]{cls2, cls2, Rect.class});
            } catch (NoSuchMethodException unused) {
            }
        }

        a(Context context, ViewGroup viewGroup, View view, g0 g0Var) {
            super(context);
            this.f24103a = viewGroup;
            this.f24104b = view;
            setRight(viewGroup.getWidth());
            setBottom(viewGroup.getHeight());
            viewGroup.addView(this);
            this.f24106d = g0Var;
        }

        private void c() {
            if (this.f24107e) {
                throw new IllegalStateException("This overlay was disposed already. Please use a new one via ViewGroupUtils.getOverlay()");
            }
        }

        private void d() {
            if (getChildCount() == 0) {
                ArrayList<Drawable> arrayList = this.f24105c;
                if (arrayList == null || arrayList.size() == 0) {
                    this.f24107e = true;
                    this.f24103a.removeView(this);
                }
            }
        }

        private void e(int[] iArr) {
            int[] iArr2 = new int[2];
            int[] iArr3 = new int[2];
            this.f24103a.getLocationOnScreen(iArr2);
            this.f24104b.getLocationOnScreen(iArr3);
            iArr[0] = iArr3[0] - iArr2[0];
            iArr[1] = iArr3[1] - iArr2[1];
        }

        public void a(Drawable drawable) {
            c();
            if (this.f24105c == null) {
                this.f24105c = new ArrayList<>();
            }
            if (!this.f24105c.contains(drawable)) {
                this.f24105c.add(drawable);
                invalidate(drawable.getBounds());
                drawable.setCallback(this);
            }
        }

        public void b(View view) {
            c();
            if (view.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (!(viewGroup == this.f24103a || viewGroup.getParent() == null || !ViewCompat.O0(viewGroup))) {
                    int[] iArr = new int[2];
                    int[] iArr2 = new int[2];
                    viewGroup.getLocationOnScreen(iArr);
                    this.f24103a.getLocationOnScreen(iArr2);
                    ViewCompat.e1(view, iArr[0] - iArr2[0]);
                    ViewCompat.f1(view, iArr[1] - iArr2[1]);
                }
                viewGroup.removeView(view);
                if (view.getParent() != null) {
                    viewGroup.removeView(view);
                }
            }
            super.addView(view);
        }

        /* access modifiers changed from: protected */
        public void dispatchDraw(Canvas canvas) {
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            this.f24103a.getLocationOnScreen(iArr);
            this.f24104b.getLocationOnScreen(iArr2);
            canvas.translate((float) (iArr2[0] - iArr[0]), (float) (iArr2[1] - iArr[1]));
            canvas.clipRect(new Rect(0, 0, this.f24104b.getWidth(), this.f24104b.getHeight()));
            super.dispatchDraw(canvas);
            ArrayList<Drawable> arrayList = this.f24105c;
            int size = arrayList == null ? 0 : arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f24105c.get(i10).draw(canvas);
            }
        }

        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            return false;
        }

        /* access modifiers changed from: protected */
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public ViewParent f(int i10, int i11, Rect rect) {
            if (this.f24103a == null || f24102f == null) {
                return null;
            }
            try {
                e(new int[2]);
                f24102f.invoke(this.f24103a, new Object[]{Integer.valueOf(i10), Integer.valueOf(i11), rect});
                return null;
            } catch (IllegalAccessException | InvocationTargetException e10) {
                e10.printStackTrace();
                return null;
            }
        }

        public void g(Drawable drawable) {
            ArrayList<Drawable> arrayList = this.f24105c;
            if (arrayList != null) {
                arrayList.remove(drawable);
                invalidate(drawable.getBounds());
                drawable.setCallback((Drawable.Callback) null);
                d();
            }
        }

        public void h(View view) {
            super.removeView(view);
            d();
        }

        public ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
            if (this.f24103a == null) {
                return null;
            }
            rect.offset(iArr[0], iArr[1]);
            if (this.f24103a != null) {
                iArr[0] = 0;
                iArr[1] = 0;
                int[] iArr2 = new int[2];
                e(iArr2);
                rect.offset(iArr2[0], iArr2[1]);
                return super.invalidateChildInParent(iArr, rect);
            }
            invalidate(rect);
            return null;
        }

        public void invalidateDrawable(@NonNull Drawable drawable) {
            invalidate(drawable.getBounds());
        }

        /* access modifiers changed from: protected */
        public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        }

        /* access modifiers changed from: protected */
        /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
            r0 = r1.f24105c;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean verifyDrawable(@androidx.annotation.NonNull android.graphics.drawable.Drawable r2) {
            /*
                r1 = this;
                boolean r0 = super.verifyDrawable(r2)
                if (r0 != 0) goto L_0x0013
                java.util.ArrayList<android.graphics.drawable.Drawable> r0 = r1.f24105c
                if (r0 == 0) goto L_0x0011
                boolean r2 = r0.contains(r2)
                if (r2 == 0) goto L_0x0011
                goto L_0x0013
            L_0x0011:
                r2 = 0
                goto L_0x0014
            L_0x0013:
                r2 = 1
            L_0x0014:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.internal.g0.a.verifyDrawable(android.graphics.drawable.Drawable):boolean");
        }
    }

    g0(Context context, ViewGroup viewGroup, View view) {
        this.f24101a = new a(context, viewGroup, view, this);
    }

    static g0 e(View view) {
        ViewGroup j10 = j0.j(view);
        if (j10 == null) {
            return null;
        }
        int childCount = j10.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = j10.getChildAt(i10);
            if (childAt instanceof a) {
                return ((a) childAt).f24106d;
            }
        }
        return new d0(j10.getContext(), j10, view);
    }

    public void a(@NonNull Drawable drawable) {
        this.f24101a.a(drawable);
    }

    public void b(@NonNull Drawable drawable) {
        this.f24101a.g(drawable);
    }
}
