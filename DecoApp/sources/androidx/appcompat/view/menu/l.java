package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.annotation.AttrRes;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.view.menu.m;
import androidx.core.view.ViewCompat;
import androidx.core.view.d0;
import d.a;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class l implements h {

    /* renamed from: m  reason: collision with root package name */
    private static final int f864m = 48;

    /* renamed from: a  reason: collision with root package name */
    private final Context f865a;

    /* renamed from: b  reason: collision with root package name */
    private final f f866b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f867c;

    /* renamed from: d  reason: collision with root package name */
    private final int f868d;

    /* renamed from: e  reason: collision with root package name */
    private final int f869e;

    /* renamed from: f  reason: collision with root package name */
    private View f870f;

    /* renamed from: g  reason: collision with root package name */
    private int f871g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f872h;

    /* renamed from: i  reason: collision with root package name */
    private m.a f873i;

    /* renamed from: j  reason: collision with root package name */
    private k f874j;

    /* renamed from: k  reason: collision with root package name */
    private PopupWindow.OnDismissListener f875k;

    /* renamed from: l  reason: collision with root package name */
    private final PopupWindow.OnDismissListener f876l;

    class a implements PopupWindow.OnDismissListener {
        a() {
        }

        public void onDismiss() {
            l.this.g();
        }
    }

    @RequiresApi(17)
    static class b {
        private b() {
        }

        @DoNotInline
        static void a(Display display, Point point) {
            display.getRealSize(point);
        }
    }

    public l(@NonNull Context context, @NonNull f fVar) {
        this(context, fVar, (View) null, false, a.b.popupMenuStyle, 0);
    }

    public l(@NonNull Context context, @NonNull f fVar, @NonNull View view) {
        this(context, fVar, view, false, a.b.popupMenuStyle, 0);
    }

    public l(@NonNull Context context, @NonNull f fVar, @NonNull View view, boolean z10, @AttrRes int i10) {
        this(context, fVar, view, z10, i10, 0);
    }

    public l(@NonNull Context context, @NonNull f fVar, @NonNull View view, boolean z10, @AttrRes int i10, @StyleRes int i11) {
        this.f871g = d0.f9814b;
        this.f876l = new a();
        this.f865a = context;
        this.f866b = fVar;
        this.f870f = view;
        this.f867c = z10;
        this.f868d = i10;
        this.f869e = i11;
    }

    /* JADX WARNING: type inference failed for: r0v7, types: [androidx.appcompat.view.menu.m, androidx.appcompat.view.menu.k] */
    /* JADX WARNING: type inference failed for: r7v1, types: [androidx.appcompat.view.menu.q] */
    /* JADX WARNING: type inference failed for: r1v13, types: [androidx.appcompat.view.menu.CascadingMenuPopup] */
    /* JADX WARNING: Multi-variable type inference failed */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private androidx.appcompat.view.menu.k b() {
        /*
            r14 = this;
            android.content.Context r0 = r14.f865a
            java.lang.String r1 = "window"
            java.lang.Object r0 = r0.getSystemService(r1)
            android.view.WindowManager r0 = (android.view.WindowManager) r0
            android.view.Display r0 = r0.getDefaultDisplay()
            android.graphics.Point r1 = new android.graphics.Point
            r1.<init>()
            androidx.appcompat.view.menu.l.b.a(r0, r1)
            int r0 = r1.x
            int r1 = r1.y
            int r0 = java.lang.Math.min(r0, r1)
            android.content.Context r1 = r14.f865a
            android.content.res.Resources r1 = r1.getResources()
            int r2 = d.a.e.abc_cascading_menus_min_smallest_width
            int r1 = r1.getDimensionPixelSize(r2)
            if (r0 < r1) goto L_0x002e
            r0 = 1
            goto L_0x002f
        L_0x002e:
            r0 = 0
        L_0x002f:
            if (r0 == 0) goto L_0x0042
            androidx.appcompat.view.menu.CascadingMenuPopup r0 = new androidx.appcompat.view.menu.CascadingMenuPopup
            android.content.Context r2 = r14.f865a
            android.view.View r3 = r14.f870f
            int r4 = r14.f868d
            int r5 = r14.f869e
            boolean r6 = r14.f867c
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6)
            goto L_0x0054
        L_0x0042:
            androidx.appcompat.view.menu.q r0 = new androidx.appcompat.view.menu.q
            android.content.Context r8 = r14.f865a
            androidx.appcompat.view.menu.f r9 = r14.f866b
            android.view.View r10 = r14.f870f
            int r11 = r14.f868d
            int r12 = r14.f869e
            boolean r13 = r14.f867c
            r7 = r0
            r7.<init>(r8, r9, r10, r11, r12, r13)
        L_0x0054:
            androidx.appcompat.view.menu.f r1 = r14.f866b
            r0.m(r1)
            android.widget.PopupWindow$OnDismissListener r1 = r14.f876l
            r0.w(r1)
            android.view.View r1 = r14.f870f
            r0.r(r1)
            androidx.appcompat.view.menu.m$a r1 = r14.f873i
            r0.d(r1)
            boolean r1 = r14.f872h
            r0.t(r1)
            int r1 = r14.f871g
            r0.u(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.l.b():androidx.appcompat.view.menu.k");
    }

    private void n(int i10, int i11, boolean z10, boolean z11) {
        k e10 = e();
        e10.x(z11);
        if (z10) {
            if ((d0.d(this.f871g, ViewCompat.Z(this.f870f)) & 7) == 5) {
                i10 -= this.f870f.getWidth();
            }
            e10.v(i10);
            e10.y(i11);
            int i12 = (int) ((this.f865a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            e10.s(new Rect(i10 - i12, i11 - i12, i10 + i12, i11 + i12));
        }
        e10.a();
    }

    public void a(@Nullable m.a aVar) {
        this.f873i = aVar;
        k kVar = this.f874j;
        if (kVar != null) {
            kVar.d(aVar);
        }
    }

    public int c() {
        return this.f871g;
    }

    public ListView d() {
        return e().p();
    }

    public void dismiss() {
        if (f()) {
            this.f874j.dismiss();
        }
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public k e() {
        if (this.f874j == null) {
            this.f874j = b();
        }
        return this.f874j;
    }

    public boolean f() {
        k kVar = this.f874j;
        return kVar != null && kVar.isShowing();
    }

    /* access modifiers changed from: protected */
    public void g() {
        this.f874j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f875k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public void h(@NonNull View view) {
        this.f870f = view;
    }

    public void i(boolean z10) {
        this.f872h = z10;
        k kVar = this.f874j;
        if (kVar != null) {
            kVar.t(z10);
        }
    }

    public void j(int i10) {
        this.f871g = i10;
    }

    public void k(@Nullable PopupWindow.OnDismissListener onDismissListener) {
        this.f875k = onDismissListener;
    }

    public void l() {
        if (!o()) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    public void m(int i10, int i11) {
        if (!p(i10, i11)) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    public boolean o() {
        if (f()) {
            return true;
        }
        if (this.f870f == null) {
            return false;
        }
        n(0, 0, false, false);
        return true;
    }

    public boolean p(int i10, int i11) {
        if (f()) {
            return true;
        }
        if (this.f870f == null) {
            return false;
        }
        n(i10, i11, true, true);
        return true;
    }
}
