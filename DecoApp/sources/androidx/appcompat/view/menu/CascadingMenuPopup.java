package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.widget.MenuPopupWindow;
import androidx.appcompat.widget.o0;
import androidx.core.view.ViewCompat;
import androidx.core.view.d0;
import d.a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

final class CascadingMenuPopup extends k implements m, View.OnKeyListener, PopupWindow.OnDismissListener {
    private static final int B = a.j.abc_cascading_menu_item_layout;
    static final int C = 0;
    static final int D = 1;
    static final int E = 200;
    boolean A;

    /* renamed from: b  reason: collision with root package name */
    private final Context f712b;

    /* renamed from: c  reason: collision with root package name */
    private final int f713c;

    /* renamed from: d  reason: collision with root package name */
    private final int f714d;

    /* renamed from: e  reason: collision with root package name */
    private final int f715e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f716f;

    /* renamed from: g  reason: collision with root package name */
    final Handler f717g;

    /* renamed from: h  reason: collision with root package name */
    private final List<f> f718h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    final List<d> f719i = new ArrayList();

    /* renamed from: j  reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f720j = new a();

    /* renamed from: k  reason: collision with root package name */
    private final View.OnAttachStateChangeListener f721k = new b();

    /* renamed from: l  reason: collision with root package name */
    private final o0 f722l = new c();

    /* renamed from: m  reason: collision with root package name */
    private int f723m = 0;

    /* renamed from: n  reason: collision with root package name */
    private int f724n = 0;

    /* renamed from: o  reason: collision with root package name */
    private View f725o;

    /* renamed from: p  reason: collision with root package name */
    View f726p;

    /* renamed from: q  reason: collision with root package name */
    private int f727q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f728r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f729s;

    /* renamed from: t  reason: collision with root package name */
    private int f730t;

    /* renamed from: u  reason: collision with root package name */
    private int f731u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f732v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f733w;

    /* renamed from: x  reason: collision with root package name */
    private m.a f734x;

    /* renamed from: y  reason: collision with root package name */
    ViewTreeObserver f735y;

    /* renamed from: z  reason: collision with root package name */
    private PopupWindow.OnDismissListener f736z;

    @Retention(RetentionPolicy.SOURCE)
    public @interface HorizPosition {
    }

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        public void onGlobalLayout() {
            if (CascadingMenuPopup.this.isShowing() && CascadingMenuPopup.this.f719i.size() > 0 && !CascadingMenuPopup.this.f719i.get(0).f744a.K()) {
                View view = CascadingMenuPopup.this.f726p;
                if (view == null || !view.isShown()) {
                    CascadingMenuPopup.this.dismiss();
                    return;
                }
                for (d dVar : CascadingMenuPopup.this.f719i) {
                    dVar.f744a.a();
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
            ViewTreeObserver viewTreeObserver = CascadingMenuPopup.this.f735y;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    CascadingMenuPopup.this.f735y = view.getViewTreeObserver();
                }
                CascadingMenuPopup cascadingMenuPopup = CascadingMenuPopup.this;
                cascadingMenuPopup.f735y.removeGlobalOnLayoutListener(cascadingMenuPopup.f720j);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    class c implements o0 {

        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ d f740a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ MenuItem f741b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ f f742c;

            a(d dVar, MenuItem menuItem, f fVar) {
                this.f740a = dVar;
                this.f741b = menuItem;
                this.f742c = fVar;
            }

            public void run() {
                d dVar = this.f740a;
                if (dVar != null) {
                    CascadingMenuPopup.this.A = true;
                    dVar.f745b.f(false);
                    CascadingMenuPopup.this.A = false;
                }
                if (this.f741b.isEnabled() && this.f741b.hasSubMenu()) {
                    this.f742c.O(this.f741b, 4);
                }
            }
        }

        c() {
        }

        public void d(@NonNull f fVar, @NonNull MenuItem menuItem) {
            d dVar = null;
            CascadingMenuPopup.this.f717g.removeCallbacksAndMessages((Object) null);
            int size = CascadingMenuPopup.this.f719i.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    i10 = -1;
                    break;
                } else if (fVar == CascadingMenuPopup.this.f719i.get(i10).f745b) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 != -1) {
                int i11 = i10 + 1;
                if (i11 < CascadingMenuPopup.this.f719i.size()) {
                    dVar = CascadingMenuPopup.this.f719i.get(i11);
                }
                CascadingMenuPopup.this.f717g.postAtTime(new a(dVar, menuItem, fVar), fVar, SystemClock.uptimeMillis() + 200);
            }
        }

        public void o(@NonNull f fVar, @NonNull MenuItem menuItem) {
            CascadingMenuPopup.this.f717g.removeCallbacksAndMessages(fVar);
        }
    }

    private static class d {

        /* renamed from: a  reason: collision with root package name */
        public final MenuPopupWindow f744a;

        /* renamed from: b  reason: collision with root package name */
        public final f f745b;

        /* renamed from: c  reason: collision with root package name */
        public final int f746c;

        public d(@NonNull MenuPopupWindow menuPopupWindow, @NonNull f fVar, int i10) {
            this.f744a = menuPopupWindow;
            this.f745b = fVar;
            this.f746c = i10;
        }

        public ListView a() {
            return this.f744a.p();
        }
    }

    public CascadingMenuPopup(@NonNull Context context, @NonNull View view, @AttrRes int i10, @StyleRes int i11, boolean z10) {
        this.f712b = context;
        this.f725o = view;
        this.f714d = i10;
        this.f715e = i11;
        this.f716f = z10;
        this.f732v = false;
        this.f727q = F();
        Resources resources = context.getResources();
        this.f713c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(a.e.abc_config_prefDialogWidth));
        this.f717g = new Handler();
    }

    private MenuPopupWindow B() {
        MenuPopupWindow menuPopupWindow = new MenuPopupWindow(this.f712b, (AttributeSet) null, this.f714d, this.f715e);
        menuPopupWindow.q0(this.f722l);
        menuPopupWindow.e0(this);
        menuPopupWindow.d0(this);
        menuPopupWindow.R(this.f725o);
        menuPopupWindow.V(this.f724n);
        menuPopupWindow.c0(true);
        menuPopupWindow.Z(2);
        return menuPopupWindow;
    }

    private int C(@NonNull f fVar) {
        int size = this.f719i.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (fVar == this.f719i.get(i10).f745b) {
                return i10;
            }
        }
        return -1;
    }

    private MenuItem D(@NonNull f fVar, @NonNull f fVar2) {
        int size = fVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = fVar.getItem(i10);
            if (item.hasSubMenu() && fVar2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    @Nullable
    private View E(@NonNull d dVar, @NonNull f fVar) {
        int i10;
        e eVar;
        int firstVisiblePosition;
        MenuItem D2 = D(dVar.f745b, fVar);
        if (D2 == null) {
            return null;
        }
        ListView a10 = dVar.a();
        ListAdapter adapter = a10.getAdapter();
        int i11 = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            i10 = headerViewListAdapter.getHeadersCount();
            eVar = (e) headerViewListAdapter.getWrappedAdapter();
        } else {
            eVar = (e) adapter;
            i10 = 0;
        }
        int count = eVar.getCount();
        while (true) {
            if (i11 >= count) {
                i11 = -1;
                break;
            } else if (D2 == eVar.getItem(i11)) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 != -1 && (firstVisiblePosition = (i11 + i10) - a10.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < a10.getChildCount()) {
            return a10.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    private int F() {
        return ViewCompat.Z(this.f725o) == 1 ? 0 : 1;
    }

    private int G(int i10) {
        List<d> list = this.f719i;
        ListView a10 = list.get(list.size() - 1).a();
        int[] iArr = new int[2];
        a10.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.f726p.getWindowVisibleDisplayFrame(rect);
        return this.f727q == 1 ? (iArr[0] + a10.getWidth()) + i10 > rect.right ? 0 : 1 : iArr[0] - i10 < 0 ? 1 : 0;
    }

    private void H(@NonNull f fVar) {
        View view;
        d dVar;
        int i10;
        int i11;
        int i12;
        LayoutInflater from = LayoutInflater.from(this.f712b);
        e eVar = new e(fVar, from, this.f716f, B);
        if (!isShowing() && this.f732v) {
            eVar.e(true);
        } else if (isShowing()) {
            eVar.e(k.z(fVar));
        }
        int q10 = k.q(eVar, (ViewGroup) null, this.f712b, this.f713c);
        MenuPopupWindow B2 = B();
        B2.n(eVar);
        B2.T(q10);
        B2.V(this.f724n);
        if (this.f719i.size() > 0) {
            List<d> list = this.f719i;
            dVar = list.get(list.size() - 1);
            view = E(dVar, fVar);
        } else {
            dVar = null;
            view = null;
        }
        if (view != null) {
            B2.r0(false);
            B2.o0((Object) null);
            int G = G(q10);
            boolean z10 = G == 1;
            this.f727q = G;
            if (Build.VERSION.SDK_INT >= 26) {
                B2.R(view);
                i11 = 0;
                i10 = 0;
            } else {
                int[] iArr = new int[2];
                this.f725o.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                view.getLocationOnScreen(iArr2);
                if ((this.f724n & 7) == 5) {
                    iArr[0] = iArr[0] + this.f725o.getWidth();
                    iArr2[0] = iArr2[0] + view.getWidth();
                }
                i10 = iArr2[0] - iArr[0];
                i11 = iArr2[1] - iArr[1];
            }
            if ((this.f724n & 5) != 5) {
                if (z10) {
                    q10 = view.getWidth();
                }
                i12 = i10 - q10;
                B2.e(i12);
                B2.g0(true);
                B2.i(i11);
            } else if (!z10) {
                q10 = view.getWidth();
                i12 = i10 - q10;
                B2.e(i12);
                B2.g0(true);
                B2.i(i11);
            }
            i12 = i10 + q10;
            B2.e(i12);
            B2.g0(true);
            B2.i(i11);
        } else {
            if (this.f728r) {
                B2.e(this.f730t);
            }
            if (this.f729s) {
                B2.i(this.f731u);
            }
            B2.W(o());
        }
        this.f719i.add(new d(B2, fVar, this.f727q));
        B2.a();
        ListView p10 = B2.p();
        p10.setOnKeyListener(this);
        if (dVar == null && this.f733w && fVar.A() != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(a.j.abc_popup_menu_header_item_layout, p10, false);
            frameLayout.setEnabled(false);
            ((TextView) frameLayout.findViewById(16908310)).setText(fVar.A());
            p10.addHeaderView(frameLayout, (Object) null, false);
            B2.a();
        }
    }

    public void a() {
        if (!isShowing()) {
            for (f H : this.f718h) {
                H(H);
            }
            this.f718h.clear();
            View view = this.f725o;
            this.f726p = view;
            if (view != null) {
                boolean z10 = this.f735y == null;
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                this.f735y = viewTreeObserver;
                if (z10) {
                    viewTreeObserver.addOnGlobalLayoutListener(this.f720j);
                }
                this.f726p.addOnAttachStateChangeListener(this.f721k);
            }
        }
    }

    public void b(f fVar, boolean z10) {
        int C2 = C(fVar);
        if (C2 >= 0) {
            int i10 = C2 + 1;
            if (i10 < this.f719i.size()) {
                this.f719i.get(i10).f745b.f(false);
            }
            d remove = this.f719i.remove(C2);
            remove.f745b.S(this);
            if (this.A) {
                remove.f744a.p0((Object) null);
                remove.f744a.S(0);
            }
            remove.f744a.dismiss();
            int size = this.f719i.size();
            this.f727q = size > 0 ? this.f719i.get(size - 1).f746c : F();
            if (size == 0) {
                dismiss();
                m.a aVar = this.f734x;
                if (aVar != null) {
                    aVar.b(fVar, true);
                }
                ViewTreeObserver viewTreeObserver = this.f735y;
                if (viewTreeObserver != null) {
                    if (viewTreeObserver.isAlive()) {
                        this.f735y.removeGlobalOnLayoutListener(this.f720j);
                    }
                    this.f735y = null;
                }
                this.f726p.removeOnAttachStateChangeListener(this.f721k);
                this.f736z.onDismiss();
            } else if (z10) {
                this.f719i.get(0).f745b.f(false);
            }
        }
    }

    public void d(m.a aVar) {
        this.f734x = aVar;
    }

    public void dismiss() {
        int size = this.f719i.size();
        if (size > 0) {
            d[] dVarArr = (d[]) this.f719i.toArray(new d[size]);
            for (int i10 = size - 1; i10 >= 0; i10--) {
                d dVar = dVarArr[i10];
                if (dVar.f744a.isShowing()) {
                    dVar.f744a.dismiss();
                }
            }
        }
    }

    public void e(Parcelable parcelable) {
    }

    public boolean f(r rVar) {
        for (d next : this.f719i) {
            if (rVar == next.f745b) {
                next.a().requestFocus();
                return true;
            }
        }
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        m(rVar);
        m.a aVar = this.f734x;
        if (aVar != null) {
            aVar.c(rVar);
        }
        return true;
    }

    public Parcelable h() {
        return null;
    }

    public void i(boolean z10) {
        for (d a10 : this.f719i) {
            k.A(a10.a().getAdapter()).notifyDataSetChanged();
        }
    }

    public boolean isShowing() {
        return this.f719i.size() > 0 && this.f719i.get(0).f744a.isShowing();
    }

    public boolean j() {
        return false;
    }

    public void m(f fVar) {
        fVar.c(this, this.f712b);
        if (isShowing()) {
            H(fVar);
        } else {
            this.f718h.add(fVar);
        }
    }

    /* access modifiers changed from: protected */
    public boolean n() {
        return false;
    }

    public void onDismiss() {
        d dVar;
        int size = this.f719i.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                dVar = null;
                break;
            }
            dVar = this.f719i.get(i10);
            if (!dVar.f744a.isShowing()) {
                break;
            }
            i10++;
        }
        if (dVar != null) {
            dVar.f745b.f(false);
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
        if (this.f719i.isEmpty()) {
            return null;
        }
        List<d> list = this.f719i;
        return list.get(list.size() - 1).a();
    }

    public void r(@NonNull View view) {
        if (this.f725o != view) {
            this.f725o = view;
            this.f724n = d0.d(this.f723m, ViewCompat.Z(view));
        }
    }

    public void t(boolean z10) {
        this.f732v = z10;
    }

    public void u(int i10) {
        if (this.f723m != i10) {
            this.f723m = i10;
            this.f724n = d0.d(i10, ViewCompat.Z(this.f725o));
        }
    }

    public void v(int i10) {
        this.f728r = true;
        this.f730t = i10;
    }

    public void w(PopupWindow.OnDismissListener onDismissListener) {
        this.f736z = onDismissListener;
    }

    public void x(boolean z10) {
        this.f733w = z10;
    }

    public void y(int i10) {
        this.f729s = true;
        this.f731u = i10;
    }
}
