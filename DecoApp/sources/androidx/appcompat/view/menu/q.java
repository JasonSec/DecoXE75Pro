package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.widget.MenuPopupWindow;
import androidx.core.view.ViewCompat;
import d.a;

final class q extends k implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, m, View.OnKeyListener {

    /* renamed from: v  reason: collision with root package name */
    private static final int f879v = a.j.abc_popup_menu_item_layout;

    /* renamed from: b  reason: collision with root package name */
    private final Context f880b;

    /* renamed from: c  reason: collision with root package name */
    private final f f881c;

    /* renamed from: d  reason: collision with root package name */
    private final e f882d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f883e;

    /* renamed from: f  reason: collision with root package name */
    private final int f884f;

    /* renamed from: g  reason: collision with root package name */
    private final int f885g;

    /* renamed from: h  reason: collision with root package name */
    private final int f886h;

    /* renamed from: i  reason: collision with root package name */
    final MenuPopupWindow f887i;

    /* renamed from: j  reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f888j = new a();

    /* renamed from: k  reason: collision with root package name */
    private final View.OnAttachStateChangeListener f889k = new b();

    /* renamed from: l  reason: collision with root package name */
    private PopupWindow.OnDismissListener f890l;

    /* renamed from: m  reason: collision with root package name */
    private View f891m;

    /* renamed from: n  reason: collision with root package name */
    View f892n;

    /* renamed from: o  reason: collision with root package name */
    private m.a f893o;

    /* renamed from: p  reason: collision with root package name */
    ViewTreeObserver f894p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f895q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f896r;

    /* renamed from: s  reason: collision with root package name */
    private int f897s;

    /* renamed from: t  reason: collision with root package name */
    private int f898t = 0;

    /* renamed from: u  reason: collision with root package name */
    private boolean f899u;

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        public void onGlobalLayout() {
            if (q.this.isShowing() && !q.this.f887i.K()) {
                View view = q.this.f892n;
                if (view == null || !view.isShown()) {
                    q.this.dismiss();
                } else {
                    q.this.f887i.a();
                }
            }
        }
    }

    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        public void onViewAttachedToWindow(View view) {
        }

        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = q.this.f894p;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    q.this.f894p = view.getViewTreeObserver();
                }
                q qVar = q.this;
                qVar.f894p.removeGlobalOnLayoutListener(qVar.f888j);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public q(Context context, f fVar, View view, int i10, int i11, boolean z10) {
        this.f880b = context;
        this.f881c = fVar;
        this.f883e = z10;
        this.f882d = new e(fVar, LayoutInflater.from(context), z10, f879v);
        this.f885g = i10;
        this.f886h = i11;
        Resources resources = context.getResources();
        this.f884f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(a.e.abc_config_prefDialogWidth));
        this.f891m = view;
        this.f887i = new MenuPopupWindow(context, (AttributeSet) null, i10, i11);
        fVar.c(this, context);
    }

    private boolean B() {
        View view;
        if (isShowing()) {
            return true;
        }
        if (this.f895q || (view = this.f891m) == null) {
            return false;
        }
        this.f892n = view;
        this.f887i.d0(this);
        this.f887i.e0(this);
        this.f887i.c0(true);
        View view2 = this.f892n;
        boolean z10 = this.f894p == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f894p = viewTreeObserver;
        if (z10) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f888j);
        }
        view2.addOnAttachStateChangeListener(this.f889k);
        this.f887i.R(view2);
        this.f887i.V(this.f898t);
        if (!this.f896r) {
            this.f897s = k.q(this.f882d, (ViewGroup) null, this.f880b, this.f884f);
            this.f896r = true;
        }
        this.f887i.T(this.f897s);
        this.f887i.Z(2);
        this.f887i.W(o());
        this.f887i.a();
        ListView p10 = this.f887i.p();
        p10.setOnKeyListener(this);
        if (this.f899u && this.f881c.A() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f880b).inflate(a.j.abc_popup_menu_header_item_layout, p10, false);
            TextView textView = (TextView) frameLayout.findViewById(16908310);
            if (textView != null) {
                textView.setText(this.f881c.A());
            }
            frameLayout.setEnabled(false);
            p10.addHeaderView(frameLayout, (Object) null, false);
        }
        this.f887i.n(this.f882d);
        this.f887i.a();
        return true;
    }

    public void a() {
        if (!B()) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    public void b(f fVar, boolean z10) {
        if (fVar == this.f881c) {
            dismiss();
            m.a aVar = this.f893o;
            if (aVar != null) {
                aVar.b(fVar, z10);
            }
        }
    }

    public void d(m.a aVar) {
        this.f893o = aVar;
    }

    public void dismiss() {
        if (isShowing()) {
            this.f887i.dismiss();
        }
    }

    public void e(Parcelable parcelable) {
    }

    public boolean f(r rVar) {
        if (rVar.hasVisibleItems()) {
            l lVar = new l(this.f880b, rVar, this.f892n, this.f883e, this.f885g, this.f886h);
            lVar.a(this.f893o);
            lVar.i(k.z(rVar));
            lVar.k(this.f890l);
            this.f890l = null;
            this.f881c.f(false);
            int c10 = this.f887i.c();
            int l10 = this.f887i.l();
            if ((Gravity.getAbsoluteGravity(this.f898t, ViewCompat.Z(this.f891m)) & 7) == 5) {
                c10 += this.f891m.getWidth();
            }
            if (lVar.p(c10, l10)) {
                m.a aVar = this.f893o;
                if (aVar == null) {
                    return true;
                }
                aVar.c(rVar);
                return true;
            }
        }
        return false;
    }

    public Parcelable h() {
        return null;
    }

    public void i(boolean z10) {
        this.f896r = false;
        e eVar = this.f882d;
        if (eVar != null) {
            eVar.notifyDataSetChanged();
        }
    }

    public boolean isShowing() {
        return !this.f895q && this.f887i.isShowing();
    }

    public boolean j() {
        return false;
    }

    public void m(f fVar) {
    }

    public void onDismiss() {
        this.f895q = true;
        this.f881c.close();
        ViewTreeObserver viewTreeObserver = this.f894p;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f894p = this.f892n.getViewTreeObserver();
            }
            this.f894p.removeGlobalOnLayoutListener(this.f888j);
            this.f894p = null;
        }
        this.f892n.removeOnAttachStateChangeListener(this.f889k);
        PopupWindow.OnDismissListener onDismissListener = this.f890l;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i10 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    public ListView p() {
        return this.f887i.p();
    }

    public void r(View view) {
        this.f891m = view;
    }

    public void t(boolean z10) {
        this.f882d.e(z10);
    }

    public void u(int i10) {
        this.f898t = i10;
    }

    public void v(int i10) {
        this.f887i.e(i10);
    }

    public void w(PopupWindow.OnDismissListener onDismissListener) {
        this.f890l = onDismissListener;
    }

    public void x(boolean z10) {
        this.f899u = z10;
    }

    public void y(int i10) {
        this.f887i.i(i10);
    }
}
