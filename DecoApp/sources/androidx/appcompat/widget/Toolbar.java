package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.o;
import androidx.annotation.ColorInt;
import androidx.annotation.DoNotInline;
import androidx.annotation.DrawableRes;
import androidx.annotation.MainThread;
import androidx.annotation.MenuRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.view.menu.n;
import androidx.appcompat.view.menu.r;
import androidx.appcompat.widget.ActionMenuView;
import androidx.core.view.ViewCompat;
import androidx.core.view.d0;
import androidx.core.view.e1;
import androidx.core.view.i0;
import androidx.core.view.l0;
import androidx.core.view.o0;
import androidx.customview.view.AbsSavedState;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.x;
import d.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

public class Toolbar extends ViewGroup implements l0 {

    /* renamed from: x1  reason: collision with root package name */
    private static final String f1308x1 = "Toolbar";
    private ColorStateList A;
    private boolean B;
    private boolean C;
    private final ArrayList<View> D;
    private final ArrayList<View> E;
    private final int[] F;
    final o0 G;
    private ArrayList<MenuItem> H;
    h I;
    private final ActionMenuView.e J;
    private h1 K;
    private ActionMenuPresenter L;
    private f M;
    private m.a P;
    f.a Q;
    private boolean S;
    private OnBackInvokedCallback W;

    /* renamed from: a  reason: collision with root package name */
    ActionMenuView f1309a;

    /* renamed from: b  reason: collision with root package name */
    private TextView f1310b;

    /* renamed from: b1  reason: collision with root package name */
    private OnBackInvokedDispatcher f1311b1;

    /* renamed from: c  reason: collision with root package name */
    private TextView f1312c;

    /* renamed from: d  reason: collision with root package name */
    private ImageButton f1313d;

    /* renamed from: e  reason: collision with root package name */
    private ImageView f1314e;

    /* renamed from: f  reason: collision with root package name */
    private Drawable f1315f;

    /* renamed from: g  reason: collision with root package name */
    private CharSequence f1316g;

    /* renamed from: h  reason: collision with root package name */
    ImageButton f1317h;

    /* renamed from: i  reason: collision with root package name */
    View f1318i;

    /* renamed from: i1  reason: collision with root package name */
    private boolean f1319i1;

    /* renamed from: j  reason: collision with root package name */
    private Context f1320j;

    /* renamed from: k  reason: collision with root package name */
    private int f1321k;

    /* renamed from: l  reason: collision with root package name */
    private int f1322l;

    /* renamed from: m  reason: collision with root package name */
    private int f1323m;

    /* renamed from: n  reason: collision with root package name */
    int f1324n;

    /* renamed from: o  reason: collision with root package name */
    private int f1325o;

    /* renamed from: p  reason: collision with root package name */
    private int f1326p;

    /* renamed from: q  reason: collision with root package name */
    private int f1327q;

    /* renamed from: r  reason: collision with root package name */
    private int f1328r;

    /* renamed from: s  reason: collision with root package name */
    private int f1329s;

    /* renamed from: t  reason: collision with root package name */
    private t0 f1330t;

    /* renamed from: u  reason: collision with root package name */
    private int f1331u;

    /* renamed from: v  reason: collision with root package name */
    private int f1332v;

    /* renamed from: v1  reason: collision with root package name */
    private final Runnable f1333v1;

    /* renamed from: w  reason: collision with root package name */
    private int f1334w;

    /* renamed from: x  reason: collision with root package name */
    private CharSequence f1335x;

    /* renamed from: y  reason: collision with root package name */
    private CharSequence f1336y;

    /* renamed from: z  reason: collision with root package name */
    private ColorStateList f1337z;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: c  reason: collision with root package name */
        int f1338c;

        /* renamed from: d  reason: collision with root package name */
        boolean f1339d;

        class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, (ClassLoader) null);
            }

            /* renamed from: b */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            /* renamed from: c */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        public SavedState(Parcel parcel) {
            this(parcel, (ClassLoader) null);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1338c = parcel.readInt();
            this.f1339d = parcel.readInt() != 0;
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f1338c);
            parcel.writeInt(this.f1339d ? 1 : 0);
        }
    }

    class a implements ActionMenuView.e {
        a() {
        }

        public boolean onMenuItemClick(MenuItem menuItem) {
            if (Toolbar.this.G.j(menuItem)) {
                return true;
            }
            h hVar = Toolbar.this.I;
            if (hVar != null) {
                return hVar.onMenuItemClick(menuItem);
            }
            return false;
        }
    }

    class b implements Runnable {
        b() {
        }

        public void run() {
            Toolbar.this.P();
        }
    }

    class c implements f.a {
        c() {
        }

        public boolean a(@NonNull androidx.appcompat.view.menu.f fVar, @NonNull MenuItem menuItem) {
            f.a aVar = Toolbar.this.Q;
            return aVar != null && aVar.a(fVar, menuItem);
        }

        public void b(@NonNull androidx.appcompat.view.menu.f fVar) {
            if (!Toolbar.this.f1309a.M()) {
                Toolbar.this.G.k(fVar);
            }
            f.a aVar = Toolbar.this.Q;
            if (aVar != null) {
                aVar.b(fVar);
            }
        }
    }

    class d implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        private sb.c f1344b;

        d() {
        }

        public void onClick(View view) {
            if (this.f1344b == null) {
                this.f1344b = new sb.c();
            }
            if (!this.f1344b.b(sb.d.b("androidx/appcompat/widget/Toolbar$4", "onClick", new Object[]{view}))) {
                Toolbar.this.e();
            }
        }
    }

    @RequiresApi(33)
    static class e {
        private e() {
        }

        @DoNotInline
        @Nullable
        static OnBackInvokedDispatcher a(@NonNull View view) {
            return view.findOnBackInvokedDispatcher();
        }

        @DoNotInline
        @NonNull
        static OnBackInvokedCallback b(@NonNull Runnable runnable) {
            Objects.requireNonNull(runnable);
            return new o(runnable);
        }

        @DoNotInline
        static void c(@NonNull Object obj, @NonNull Object obj2) {
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(kotlin.time.f.f92937a, (OnBackInvokedCallback) obj2);
        }

        @DoNotInline
        static void d(@NonNull Object obj, @NonNull Object obj2) {
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    private class f implements m {

        /* renamed from: a  reason: collision with root package name */
        androidx.appcompat.view.menu.f f1345a;

        /* renamed from: b  reason: collision with root package name */
        i f1346b;

        f() {
        }

        public void b(androidx.appcompat.view.menu.f fVar, boolean z10) {
        }

        public boolean c(androidx.appcompat.view.menu.f fVar, i iVar) {
            Toolbar.this.g();
            ViewParent parent = Toolbar.this.f1317h.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f1317h);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.f1317h);
            }
            Toolbar.this.f1318i = iVar.getActionView();
            this.f1346b = iVar;
            ViewParent parent2 = Toolbar.this.f1318i.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.f1318i);
                }
                g m10 = Toolbar.this.generateDefaultLayoutParams();
                Toolbar toolbar4 = Toolbar.this;
                m10.f184a = (toolbar4.f1324n & 112) | d0.f9814b;
                m10.f1351b = 2;
                toolbar4.f1318i.setLayoutParams(m10);
                Toolbar toolbar5 = Toolbar.this;
                toolbar5.addView(toolbar5.f1318i);
            }
            Toolbar.this.M();
            Toolbar.this.requestLayout();
            iVar.t(true);
            View view = Toolbar.this.f1318i;
            if (view instanceof androidx.appcompat.view.c) {
                ((androidx.appcompat.view.c) view).b();
            }
            Toolbar.this.Q();
            return true;
        }

        public void d(m.a aVar) {
        }

        public void e(Parcelable parcelable) {
        }

        public boolean f(r rVar) {
            return false;
        }

        public n g(ViewGroup viewGroup) {
            return null;
        }

        public int getId() {
            return 0;
        }

        public Parcelable h() {
            return null;
        }

        public void i(boolean z10) {
            if (this.f1346b != null) {
                androidx.appcompat.view.menu.f fVar = this.f1345a;
                boolean z11 = false;
                if (fVar != null) {
                    int size = fVar.size();
                    int i10 = 0;
                    while (true) {
                        if (i10 >= size) {
                            break;
                        } else if (this.f1345a.getItem(i10) == this.f1346b) {
                            z11 = true;
                            break;
                        } else {
                            i10++;
                        }
                    }
                }
                if (!z11) {
                    k(this.f1345a, this.f1346b);
                }
            }
        }

        public boolean j() {
            return false;
        }

        public boolean k(androidx.appcompat.view.menu.f fVar, i iVar) {
            View view = Toolbar.this.f1318i;
            if (view instanceof androidx.appcompat.view.c) {
                ((androidx.appcompat.view.c) view).e();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.f1318i);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.f1317h);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.f1318i = null;
            toolbar3.a();
            this.f1346b = null;
            Toolbar.this.requestLayout();
            iVar.t(false);
            Toolbar.this.Q();
            return true;
        }

        public void l(Context context, androidx.appcompat.view.menu.f fVar) {
            i iVar;
            androidx.appcompat.view.menu.f fVar2 = this.f1345a;
            if (!(fVar2 == null || (iVar = this.f1346b) == null)) {
                fVar2.g(iVar);
            }
            this.f1345a = fVar;
        }
    }

    public static class g extends ActionBar.a {

        /* renamed from: c  reason: collision with root package name */
        static final int f1348c = 0;

        /* renamed from: d  reason: collision with root package name */
        static final int f1349d = 1;

        /* renamed from: e  reason: collision with root package name */
        static final int f1350e = 2;

        /* renamed from: b  reason: collision with root package name */
        int f1351b;

        public g(int i10) {
            this(-2, -1, i10);
        }

        public g(int i10, int i11) {
            super(i10, i11);
            this.f1351b = 0;
            this.f184a = 8388627;
        }

        public g(int i10, int i11, int i12) {
            super(i10, i11);
            this.f1351b = 0;
            this.f184a = i12;
        }

        public g(@NonNull Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1351b = 0;
        }

        public g(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1351b = 0;
        }

        public g(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super((ViewGroup.LayoutParams) marginLayoutParams);
            this.f1351b = 0;
            a(marginLayoutParams);
        }

        public g(ActionBar.a aVar) {
            super(aVar);
            this.f1351b = 0;
        }

        public g(g gVar) {
            super((ActionBar.a) gVar);
            this.f1351b = 0;
            this.f1351b = gVar.f1351b;
        }

        /* access modifiers changed from: package-private */
        public void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            this.leftMargin = marginLayoutParams.leftMargin;
            this.topMargin = marginLayoutParams.topMargin;
            this.rightMargin = marginLayoutParams.rightMargin;
            this.bottomMargin = marginLayoutParams.bottomMargin;
        }
    }

    public interface h {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public Toolbar(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public Toolbar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, a.b.toolbarStyle);
    }

    public Toolbar(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f1334w = 8388627;
        this.D = new ArrayList<>();
        this.E = new ArrayList<>();
        this.F = new int[2];
        this.G = new o0(new f1(this));
        this.H = new ArrayList<>();
        this.J = new a();
        this.f1333v1 = new b();
        Context context2 = getContext();
        int[] iArr = a.m.Toolbar;
        e1 G2 = e1.G(context2, attributeSet, iArr, i10, 0);
        ViewCompat.z1(this, context, iArr, attributeSet, G2.B(), i10, 0);
        this.f1322l = G2.u(a.m.Toolbar_titleTextAppearance, 0);
        this.f1323m = G2.u(a.m.Toolbar_subtitleTextAppearance, 0);
        this.f1334w = G2.p(a.m.Toolbar_android_gravity, this.f1334w);
        this.f1324n = G2.p(a.m.Toolbar_buttonGravity, 48);
        int f10 = G2.f(a.m.Toolbar_titleMargin, 0);
        int i11 = a.m.Toolbar_titleMargins;
        f10 = G2.C(i11) ? G2.f(i11, f10) : f10;
        this.f1329s = f10;
        this.f1328r = f10;
        this.f1327q = f10;
        this.f1326p = f10;
        int f11 = G2.f(a.m.Toolbar_titleMarginStart, -1);
        if (f11 >= 0) {
            this.f1326p = f11;
        }
        int f12 = G2.f(a.m.Toolbar_titleMarginEnd, -1);
        if (f12 >= 0) {
            this.f1327q = f12;
        }
        int f13 = G2.f(a.m.Toolbar_titleMarginTop, -1);
        if (f13 >= 0) {
            this.f1328r = f13;
        }
        int f14 = G2.f(a.m.Toolbar_titleMarginBottom, -1);
        if (f14 >= 0) {
            this.f1329s = f14;
        }
        this.f1325o = G2.g(a.m.Toolbar_maxButtonHeight, -1);
        int f15 = G2.f(a.m.Toolbar_contentInsetStart, Integer.MIN_VALUE);
        int f16 = G2.f(a.m.Toolbar_contentInsetEnd, Integer.MIN_VALUE);
        int g10 = G2.g(a.m.Toolbar_contentInsetLeft, 0);
        int g11 = G2.g(a.m.Toolbar_contentInsetRight, 0);
        h();
        this.f1330t.e(g10, g11);
        if (!(f15 == Integer.MIN_VALUE && f16 == Integer.MIN_VALUE)) {
            this.f1330t.g(f15, f16);
        }
        this.f1331u = G2.f(a.m.Toolbar_contentInsetStartWithNavigation, Integer.MIN_VALUE);
        this.f1332v = G2.f(a.m.Toolbar_contentInsetEndWithActions, Integer.MIN_VALUE);
        this.f1315f = G2.h(a.m.Toolbar_collapseIcon);
        this.f1316g = G2.x(a.m.Toolbar_collapseContentDescription);
        CharSequence x10 = G2.x(a.m.Toolbar_title);
        if (!TextUtils.isEmpty(x10)) {
            setTitle(x10);
        }
        CharSequence x11 = G2.x(a.m.Toolbar_subtitle);
        if (!TextUtils.isEmpty(x11)) {
            setSubtitle(x11);
        }
        this.f1320j = getContext();
        setPopupTheme(G2.u(a.m.Toolbar_popupTheme, 0));
        Drawable h10 = G2.h(a.m.Toolbar_navigationIcon);
        if (h10 != null) {
            setNavigationIcon(h10);
        }
        CharSequence x12 = G2.x(a.m.Toolbar_navigationContentDescription);
        if (!TextUtils.isEmpty(x12)) {
            setNavigationContentDescription(x12);
        }
        Drawable h11 = G2.h(a.m.Toolbar_logo);
        if (h11 != null) {
            setLogo(h11);
        }
        CharSequence x13 = G2.x(a.m.Toolbar_logoDescription);
        if (!TextUtils.isEmpty(x13)) {
            setLogoDescription(x13);
        }
        int i12 = a.m.Toolbar_titleTextColor;
        if (G2.C(i12)) {
            setTitleTextColor(G2.d(i12));
        }
        int i13 = a.m.Toolbar_subtitleTextColor;
        if (G2.C(i13)) {
            setSubtitleTextColor(G2.d(i13));
        }
        int i14 = a.m.Toolbar_menu;
        if (G2.C(i14)) {
            x(G2.u(i14, 0));
        }
        G2.I();
    }

    private int E(View view, int i10, int[] iArr, int i11) {
        g gVar = (g) view.getLayoutParams();
        int i12 = gVar.leftMargin - iArr[0];
        int max = i10 + Math.max(0, i12);
        iArr[0] = Math.max(0, -i12);
        int q10 = q(view, i11);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max, q10, max + measuredWidth, view.getMeasuredHeight() + q10);
        return max + measuredWidth + gVar.rightMargin;
    }

    private int F(View view, int i10, int[] iArr, int i11) {
        g gVar = (g) view.getLayoutParams();
        int i12 = gVar.rightMargin - iArr[1];
        int max = i10 - Math.max(0, i12);
        iArr[1] = Math.max(0, -i12);
        int q10 = q(view, i11);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max - measuredWidth, q10, max, view.getMeasuredHeight() + q10);
        return max - (measuredWidth + gVar.leftMargin);
    }

    private int G(View view, int i10, int i11, int i12, int i13, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i14 = marginLayoutParams.leftMargin - iArr[0];
        int i15 = marginLayoutParams.rightMargin - iArr[1];
        int max = Math.max(0, i14) + Math.max(0, i15);
        iArr[0] = Math.max(0, -i14);
        iArr[1] = Math.max(0, -i15);
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight() + max + i11, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i12, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, marginLayoutParams.height));
        return view.getMeasuredWidth() + max;
    }

    private void I(View view, int i10, int i11, int i12, int i13, int i14) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i12, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i14 >= 0) {
            if (mode != 0) {
                i14 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i14);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i14, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    private void K() {
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        this.G.h(menu, getMenuInflater());
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.H = currentMenuItems2;
    }

    private void L() {
        removeCallbacks(this.f1333v1);
        post(this.f1333v1);
    }

    private boolean N() {
        if (!this.S) {
            return false;
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (O(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean O(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    private void b(List<View> list, int i10) {
        boolean z10 = ViewCompat.Z(this) == 1;
        int childCount = getChildCount();
        int d10 = d0.d(i10, ViewCompat.Z(this));
        list.clear();
        if (z10) {
            for (int i11 = childCount - 1; i11 >= 0; i11--) {
                View childAt = getChildAt(i11);
                g gVar = (g) childAt.getLayoutParams();
                if (gVar.f1351b == 0 && O(childAt) && p(gVar.f184a) == d10) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt2 = getChildAt(i12);
            g gVar2 = (g) childAt2.getLayoutParams();
            if (gVar2.f1351b == 0 && O(childAt2) && p(gVar2.f184a) == d10) {
                list.add(childAt2);
            }
        }
    }

    private void c(View view, boolean z10) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        g m10 = layoutParams == null ? generateDefaultLayoutParams() : !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (g) layoutParams;
        m10.f1351b = 1;
        if (!z10 || this.f1318i == null) {
            addView(view, m10);
            return;
        }
        view.setLayoutParams(m10);
        this.E.add(view);
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i10 = 0; i10 < menu.size(); i10++) {
            arrayList.add(menu.getItem(i10));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new androidx.appcompat.view.h(getContext());
    }

    private void h() {
        if (this.f1330t == null) {
            this.f1330t = new t0();
        }
    }

    private void i() {
        if (this.f1314e == null) {
            this.f1314e = new AppCompatImageView(getContext());
        }
    }

    private void j() {
        k();
        if (this.f1309a.Q() == null) {
            androidx.appcompat.view.menu.f fVar = (androidx.appcompat.view.menu.f) this.f1309a.getMenu();
            if (this.M == null) {
                this.M = new f();
            }
            this.f1309a.setExpandedActionViewsExclusive(true);
            fVar.c(this.M, this.f1320j);
            Q();
        }
    }

    private void k() {
        if (this.f1309a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f1309a = actionMenuView;
            actionMenuView.setPopupTheme(this.f1321k);
            this.f1309a.setOnMenuItemClickListener(this.J);
            this.f1309a.setMenuCallbacks(this.P, new c());
            g m10 = generateDefaultLayoutParams();
            m10.f184a = (this.f1324n & 112) | d0.f9815c;
            this.f1309a.setLayoutParams(m10);
            c(this.f1309a, false);
        }
    }

    private void l() {
        if (this.f1313d == null) {
            this.f1313d = new AppCompatImageButton(getContext(), (AttributeSet) null, a.b.toolbarNavigationButtonStyle);
            g m10 = generateDefaultLayoutParams();
            m10.f184a = (this.f1324n & 112) | d0.f9814b;
            this.f1313d.setLayoutParams(m10);
        }
    }

    private int p(int i10) {
        int Z = ViewCompat.Z(this);
        int d10 = d0.d(i10, Z) & 7;
        return (d10 == 1 || d10 == 3 || d10 == 5) ? d10 : Z == 1 ? 5 : 3;
    }

    private int q(View view, int i10) {
        g gVar = (g) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i11 = i10 > 0 ? (measuredHeight - i10) / 2 : 0;
        int r10 = r(gVar.f184a);
        if (r10 == 48) {
            return getPaddingTop() - i11;
        }
        if (r10 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - gVar.bottomMargin) - i11;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int i12 = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i13 = gVar.topMargin;
        if (i12 < i13) {
            i12 = i13;
        } else {
            int i14 = (((height - paddingBottom) - measuredHeight) - i12) - paddingTop;
            int i15 = gVar.bottomMargin;
            if (i14 < i15) {
                i12 = Math.max(0, i12 - (i15 - i14));
            }
        }
        return paddingTop + i12;
    }

    private int r(int i10) {
        int i11 = i10 & 112;
        return (i11 == 16 || i11 == 48 || i11 == 80) ? i11 : this.f1334w & 112;
    }

    private int s(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return i0.c(marginLayoutParams) + i0.b(marginLayoutParams);
    }

    private int t(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    private int u(List<View> list, int[] iArr) {
        int i10 = iArr[0];
        int i11 = iArr[1];
        int size = list.size();
        int i12 = 0;
        int i13 = 0;
        while (i12 < size) {
            View view = list.get(i12);
            g gVar = (g) view.getLayoutParams();
            int i14 = gVar.leftMargin - i10;
            int i15 = gVar.rightMargin - i11;
            int max = Math.max(0, i14);
            int max2 = Math.max(0, i15);
            int max3 = Math.max(0, -i14);
            int max4 = Math.max(0, -i15);
            i13 += max + view.getMeasuredWidth() + max2;
            i12++;
            i11 = max4;
            i10 = max3;
        }
        return i13;
    }

    private boolean z(View view) {
        return view.getParent() == this || this.E.contains(view);
    }

    @SuppressLint({"LambdaLast"})
    @MainThread
    public void A(@NonNull e1 e1Var, @NonNull x xVar, @NonNull Lifecycle.State state) {
        this.G.e(e1Var, xVar, state);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public boolean B() {
        ActionMenuView actionMenuView = this.f1309a;
        return actionMenuView != null && actionMenuView.L();
    }

    public boolean C() {
        ActionMenuView actionMenuView = this.f1309a;
        return actionMenuView != null && actionMenuView.M();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public boolean D() {
        Layout layout;
        TextView textView = this.f1310b;
        if (textView == null || (layout = textView.getLayout()) == null) {
            return false;
        }
        int lineCount = layout.getLineCount();
        for (int i10 = 0; i10 < lineCount; i10++) {
            if (layout.getEllipsisCount(i10) > 0) {
                return true;
            }
        }
        return false;
    }

    @MainThread
    public void H(@NonNull e1 e1Var, @NonNull x xVar) {
        this.G.d(e1Var, xVar);
    }

    @MainThread
    public void J(@NonNull e1 e1Var) {
        this.G.l(e1Var);
    }

    /* access modifiers changed from: package-private */
    public void M() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (!(((g) childAt.getLayoutParams()).f1351b == 2 || childAt == this.f1309a)) {
                removeViewAt(childCount);
                this.E.add(childAt);
            }
        }
    }

    public boolean P() {
        ActionMenuView actionMenuView = this.f1309a;
        return actionMenuView != null && actionMenuView.R();
    }

    /* access modifiers changed from: package-private */
    public void Q() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher a10 = e.a(this);
            boolean z10 = v() && a10 != null && ViewCompat.O0(this) && this.f1319i1;
            if (z10 && this.f1311b1 == null) {
                if (this.W == null) {
                    this.W = e.b(new g1(this));
                }
                e.c(a10, this.W);
            } else if (!z10 && (onBackInvokedDispatcher = this.f1311b1) != null) {
                e.d(onBackInvokedDispatcher, this.W);
                a10 = null;
            } else {
                return;
            }
            this.f1311b1 = a10;
        }
    }

    /* access modifiers changed from: package-private */
    public void a() {
        for (int size = this.E.size() - 1; size >= 0; size--) {
            addView(this.E.get(size));
        }
        this.E.clear();
    }

    @MainThread
    public void c0(@NonNull e1 e1Var) {
        this.G.c(e1Var);
    }

    /* access modifiers changed from: protected */
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof g);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r0 = r1.f1309a;
     */
    @androidx.annotation.RestrictTo({androidx.annotation.RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean d() {
        /*
            r1 = this;
            int r0 = r1.getVisibility()
            if (r0 != 0) goto L_0x0012
            androidx.appcompat.widget.ActionMenuView r0 = r1.f1309a
            if (r0 == 0) goto L_0x0012
            boolean r0 = r0.N()
            if (r0 == 0) goto L_0x0012
            r0 = 1
            goto L_0x0013
        L_0x0012:
            r0 = 0
        L_0x0013:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.d():boolean");
    }

    public void e() {
        f fVar = this.M;
        i iVar = fVar == null ? null : fVar.f1346b;
        if (iVar != null) {
            iVar.collapseActionView();
        }
    }

    @MainThread
    public void e0() {
        Iterator<MenuItem> it2 = this.H.iterator();
        while (it2.hasNext()) {
            getMenu().removeItem(it2.next().getItemId());
        }
        K();
    }

    public void f() {
        ActionMenuView actionMenuView = this.f1309a;
        if (actionMenuView != null) {
            actionMenuView.E();
        }
    }

    /* access modifiers changed from: package-private */
    public void g() {
        if (this.f1317h == null) {
            AppCompatImageButton appCompatImageButton = new AppCompatImageButton(getContext(), (AttributeSet) null, a.b.toolbarNavigationButtonStyle);
            this.f1317h = appCompatImageButton;
            appCompatImageButton.setImageDrawable(this.f1315f);
            this.f1317h.setContentDescription(this.f1316g);
            g m10 = generateDefaultLayoutParams();
            m10.f184a = (this.f1324n & 112) | d0.f9814b;
            m10.f1351b = 2;
            this.f1317h.setLayoutParams(m10);
            this.f1317h.setOnClickListener(new d());
        }
    }

    @Nullable
    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.f1317h;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    @Nullable
    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.f1317h;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        t0 t0Var = this.f1330t;
        if (t0Var != null) {
            return t0Var.a();
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i10 = this.f1332v;
        return i10 != Integer.MIN_VALUE ? i10 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        t0 t0Var = this.f1330t;
        if (t0Var != null) {
            return t0Var.b();
        }
        return 0;
    }

    public int getContentInsetRight() {
        t0 t0Var = this.f1330t;
        if (t0Var != null) {
            return t0Var.c();
        }
        return 0;
    }

    public int getContentInsetStart() {
        t0 t0Var = this.f1330t;
        if (t0Var != null) {
            return t0Var.d();
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i10 = this.f1331u;
        return i10 != Integer.MIN_VALUE ? i10 : getContentInsetStart();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0005, code lost:
        r0 = r0.Q();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int getCurrentContentInsetEnd() {
        /*
            r3 = this;
            androidx.appcompat.widget.ActionMenuView r0 = r3.f1309a
            r1 = 0
            if (r0 == 0) goto L_0x0013
            androidx.appcompat.view.menu.f r0 = r0.Q()
            if (r0 == 0) goto L_0x0013
            boolean r0 = r0.hasVisibleItems()
            if (r0 == 0) goto L_0x0013
            r0 = 1
            goto L_0x0014
        L_0x0013:
            r0 = r1
        L_0x0014:
            if (r0 == 0) goto L_0x0025
            int r0 = r3.getContentInsetEnd()
            int r2 = r3.f1332v
            int r1 = java.lang.Math.max(r2, r1)
            int r0 = java.lang.Math.max(r0, r1)
            goto L_0x0029
        L_0x0025:
            int r0 = r3.getContentInsetEnd()
        L_0x0029:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.getCurrentContentInsetEnd():int");
    }

    public int getCurrentContentInsetLeft() {
        return ViewCompat.Z(this) == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return ViewCompat.Z(this) == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f1331u, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.f1314e;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.f1314e;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        j();
        return this.f1309a.getMenu();
    }

    /* access modifiers changed from: package-private */
    @Nullable
    @RestrictTo({RestrictTo.Scope.TESTS})
    public View getNavButtonView() {
        return this.f1313d;
    }

    @Nullable
    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.f1313d;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    @Nullable
    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.f1313d;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public ActionMenuPresenter getOuterActionMenuPresenter() {
        return this.L;
    }

    @Nullable
    public Drawable getOverflowIcon() {
        j();
        return this.f1309a.getOverflowIcon();
    }

    /* access modifiers changed from: package-private */
    public Context getPopupContext() {
        return this.f1320j;
    }

    @StyleRes
    public int getPopupTheme() {
        return this.f1321k;
    }

    public CharSequence getSubtitle() {
        return this.f1336y;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    @RestrictTo({RestrictTo.Scope.TESTS})
    public final TextView getSubtitleTextView() {
        return this.f1312c;
    }

    public CharSequence getTitle() {
        return this.f1335x;
    }

    public int getTitleMarginBottom() {
        return this.f1329s;
    }

    public int getTitleMarginEnd() {
        return this.f1327q;
    }

    public int getTitleMarginStart() {
        return this.f1326p;
    }

    public int getTitleMarginTop() {
        return this.f1328r;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    @RestrictTo({RestrictTo.Scope.TESTS})
    public final TextView getTitleTextView() {
        return this.f1310b;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public b0 getWrapper() {
        if (this.K == null) {
            this.K = new h1(this, true);
        }
        return this.K;
    }

    /* access modifiers changed from: protected */
    /* renamed from: m */
    public g generateDefaultLayoutParams() {
        return new g(-2, -2);
    }

    /* renamed from: n */
    public g generateLayoutParams(AttributeSet attributeSet) {
        return new g(getContext(), attributeSet);
    }

    /* access modifiers changed from: protected */
    /* renamed from: o */
    public g generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof g ? new g((g) layoutParams) : layoutParams instanceof ActionBar.a ? new g((ActionBar.a) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new g((ViewGroup.MarginLayoutParams) layoutParams) : new g(layoutParams);
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Q();
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f1333v1);
        Q();
    }

    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.C = false;
        }
        if (!this.C) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.C = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.C = false;
        }
        return true;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x0295 A[LOOP:0: B:106:0x0293->B:107:0x0295, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x02b7 A[LOOP:1: B:109:0x02b5->B:110:0x02b7, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x02e1  */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x02f0 A[LOOP:2: B:117:0x02ee->B:118:0x02f0, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x005d  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00ad  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00c2  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00dd  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00f6  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00fb  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0113  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0123  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0126  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x012a  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x012d  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x015e  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x019c  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x01ad  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x021d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onLayout(boolean r20, int r21, int r22, int r23, int r24) {
        /*
            r19 = this;
            r0 = r19
            int r1 = androidx.core.view.ViewCompat.Z(r19)
            r2 = 0
            r3 = 1
            if (r1 != r3) goto L_0x000c
            r1 = r3
            goto L_0x000d
        L_0x000c:
            r1 = r2
        L_0x000d:
            int r4 = r19.getWidth()
            int r5 = r19.getHeight()
            int r6 = r19.getPaddingLeft()
            int r7 = r19.getPaddingRight()
            int r8 = r19.getPaddingTop()
            int r9 = r19.getPaddingBottom()
            int r10 = r4 - r7
            int[] r11 = r0.F
            r11[r3] = r2
            r11[r2] = r2
            int r12 = androidx.core.view.ViewCompat.e0(r19)
            if (r12 < 0) goto L_0x003a
            int r13 = r24 - r22
            int r12 = java.lang.Math.min(r12, r13)
            goto L_0x003b
        L_0x003a:
            r12 = r2
        L_0x003b:
            android.widget.ImageButton r13 = r0.f1313d
            boolean r13 = r0.O(r13)
            if (r13 == 0) goto L_0x0053
            android.widget.ImageButton r13 = r0.f1313d
            if (r1 == 0) goto L_0x004e
            int r13 = r0.F(r13, r10, r11, r12)
            r14 = r13
            r13 = r6
            goto L_0x0055
        L_0x004e:
            int r13 = r0.E(r13, r6, r11, r12)
            goto L_0x0054
        L_0x0053:
            r13 = r6
        L_0x0054:
            r14 = r10
        L_0x0055:
            android.widget.ImageButton r15 = r0.f1317h
            boolean r15 = r0.O(r15)
            if (r15 == 0) goto L_0x006a
            android.widget.ImageButton r15 = r0.f1317h
            if (r1 == 0) goto L_0x0066
            int r14 = r0.F(r15, r14, r11, r12)
            goto L_0x006a
        L_0x0066:
            int r13 = r0.E(r15, r13, r11, r12)
        L_0x006a:
            androidx.appcompat.widget.ActionMenuView r15 = r0.f1309a
            boolean r15 = r0.O(r15)
            if (r15 == 0) goto L_0x007f
            androidx.appcompat.widget.ActionMenuView r15 = r0.f1309a
            if (r1 == 0) goto L_0x007b
            int r13 = r0.E(r15, r13, r11, r12)
            goto L_0x007f
        L_0x007b:
            int r14 = r0.F(r15, r14, r11, r12)
        L_0x007f:
            int r15 = r19.getCurrentContentInsetLeft()
            int r16 = r19.getCurrentContentInsetRight()
            int r3 = r15 - r13
            int r3 = java.lang.Math.max(r2, r3)
            r11[r2] = r3
            int r3 = r10 - r14
            int r3 = r16 - r3
            int r3 = java.lang.Math.max(r2, r3)
            r17 = 1
            r11[r17] = r3
            int r3 = java.lang.Math.max(r13, r15)
            int r10 = r10 - r16
            int r10 = java.lang.Math.min(r14, r10)
            android.view.View r13 = r0.f1318i
            boolean r13 = r0.O(r13)
            if (r13 == 0) goto L_0x00ba
            android.view.View r13 = r0.f1318i
            if (r1 == 0) goto L_0x00b6
            int r10 = r0.F(r13, r10, r11, r12)
            goto L_0x00ba
        L_0x00b6:
            int r3 = r0.E(r13, r3, r11, r12)
        L_0x00ba:
            android.widget.ImageView r13 = r0.f1314e
            boolean r13 = r0.O(r13)
            if (r13 == 0) goto L_0x00cf
            android.widget.ImageView r13 = r0.f1314e
            if (r1 == 0) goto L_0x00cb
            int r10 = r0.F(r13, r10, r11, r12)
            goto L_0x00cf
        L_0x00cb:
            int r3 = r0.E(r13, r3, r11, r12)
        L_0x00cf:
            android.widget.TextView r13 = r0.f1310b
            boolean r13 = r0.O(r13)
            android.widget.TextView r14 = r0.f1312c
            boolean r14 = r0.O(r14)
            if (r13 == 0) goto L_0x00f6
            android.widget.TextView r15 = r0.f1310b
            android.view.ViewGroup$LayoutParams r15 = r15.getLayoutParams()
            androidx.appcompat.widget.Toolbar$g r15 = (androidx.appcompat.widget.Toolbar.g) r15
            int r2 = r15.topMargin
            r23 = r7
            android.widget.TextView r7 = r0.f1310b
            int r7 = r7.getMeasuredHeight()
            int r2 = r2 + r7
            int r7 = r15.bottomMargin
            int r2 = r2 + r7
            r7 = 0
            int r2 = r2 + r7
            goto L_0x00f9
        L_0x00f6:
            r23 = r7
            r2 = 0
        L_0x00f9:
            if (r14 == 0) goto L_0x0113
            android.widget.TextView r7 = r0.f1312c
            android.view.ViewGroup$LayoutParams r7 = r7.getLayoutParams()
            androidx.appcompat.widget.Toolbar$g r7 = (androidx.appcompat.widget.Toolbar.g) r7
            int r15 = r7.topMargin
            r16 = r4
            android.widget.TextView r4 = r0.f1312c
            int r4 = r4.getMeasuredHeight()
            int r15 = r15 + r4
            int r4 = r7.bottomMargin
            int r15 = r15 + r4
            int r2 = r2 + r15
            goto L_0x0115
        L_0x0113:
            r16 = r4
        L_0x0115:
            if (r13 != 0) goto L_0x0121
            if (r14 == 0) goto L_0x011a
            goto L_0x0121
        L_0x011a:
            r18 = r6
            r22 = r12
        L_0x011e:
            r1 = 0
            goto L_0x0286
        L_0x0121:
            if (r13 == 0) goto L_0x0126
            android.widget.TextView r4 = r0.f1310b
            goto L_0x0128
        L_0x0126:
            android.widget.TextView r4 = r0.f1312c
        L_0x0128:
            if (r14 == 0) goto L_0x012d
            android.widget.TextView r7 = r0.f1312c
            goto L_0x012f
        L_0x012d:
            android.widget.TextView r7 = r0.f1310b
        L_0x012f:
            android.view.ViewGroup$LayoutParams r4 = r4.getLayoutParams()
            androidx.appcompat.widget.Toolbar$g r4 = (androidx.appcompat.widget.Toolbar.g) r4
            android.view.ViewGroup$LayoutParams r7 = r7.getLayoutParams()
            androidx.appcompat.widget.Toolbar$g r7 = (androidx.appcompat.widget.Toolbar.g) r7
            if (r13 == 0) goto L_0x0145
            android.widget.TextView r15 = r0.f1310b
            int r15 = r15.getMeasuredWidth()
            if (r15 > 0) goto L_0x014f
        L_0x0145:
            if (r14 == 0) goto L_0x0152
            android.widget.TextView r15 = r0.f1312c
            int r15 = r15.getMeasuredWidth()
            if (r15 <= 0) goto L_0x0152
        L_0x014f:
            r17 = 1
            goto L_0x0154
        L_0x0152:
            r17 = 0
        L_0x0154:
            int r15 = r0.f1334w
            r15 = r15 & 112(0x70, float:1.57E-43)
            r18 = r6
            r6 = 48
            if (r15 == r6) goto L_0x019c
            r6 = 80
            if (r15 == r6) goto L_0x018e
            int r6 = r5 - r8
            int r6 = r6 - r9
            int r6 = r6 - r2
            int r6 = r6 / 2
            int r15 = r4.topMargin
            r22 = r12
            int r12 = r0.f1328r
            r24 = r3
            int r3 = r15 + r12
            if (r6 >= r3) goto L_0x0177
            int r6 = r15 + r12
            goto L_0x018c
        L_0x0177:
            int r5 = r5 - r9
            int r5 = r5 - r2
            int r5 = r5 - r6
            int r5 = r5 - r8
            int r2 = r4.bottomMargin
            int r3 = r0.f1329s
            int r2 = r2 + r3
            if (r5 >= r2) goto L_0x018c
            int r2 = r7.bottomMargin
            int r2 = r2 + r3
            int r2 = r2 - r5
            int r6 = r6 - r2
            r2 = 0
            int r6 = java.lang.Math.max(r2, r6)
        L_0x018c:
            int r8 = r8 + r6
            goto L_0x01ab
        L_0x018e:
            r24 = r3
            r22 = r12
            int r5 = r5 - r9
            int r3 = r7.bottomMargin
            int r5 = r5 - r3
            int r3 = r0.f1329s
            int r5 = r5 - r3
            int r8 = r5 - r2
            goto L_0x01ab
        L_0x019c:
            r24 = r3
            r22 = r12
            int r2 = r19.getPaddingTop()
            int r3 = r4.topMargin
            int r2 = r2 + r3
            int r3 = r0.f1328r
            int r8 = r2 + r3
        L_0x01ab:
            if (r1 == 0) goto L_0x021d
            if (r17 == 0) goto L_0x01b2
            int r1 = r0.f1326p
            goto L_0x01b3
        L_0x01b2:
            r1 = 0
        L_0x01b3:
            r2 = 1
            r3 = r11[r2]
            int r1 = r1 - r3
            r3 = 0
            int r4 = java.lang.Math.max(r3, r1)
            int r10 = r10 - r4
            int r1 = -r1
            int r1 = java.lang.Math.max(r3, r1)
            r11[r2] = r1
            if (r13 == 0) goto L_0x01ea
            android.widget.TextView r1 = r0.f1310b
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            androidx.appcompat.widget.Toolbar$g r1 = (androidx.appcompat.widget.Toolbar.g) r1
            android.widget.TextView r2 = r0.f1310b
            int r2 = r2.getMeasuredWidth()
            int r2 = r10 - r2
            android.widget.TextView r3 = r0.f1310b
            int r3 = r3.getMeasuredHeight()
            int r3 = r3 + r8
            android.widget.TextView r4 = r0.f1310b
            r4.layout(r2, r8, r10, r3)
            int r4 = r0.f1327q
            int r2 = r2 - r4
            int r1 = r1.bottomMargin
            int r8 = r3 + r1
            goto L_0x01eb
        L_0x01ea:
            r2 = r10
        L_0x01eb:
            if (r14 == 0) goto L_0x0211
            android.widget.TextView r1 = r0.f1312c
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            androidx.appcompat.widget.Toolbar$g r1 = (androidx.appcompat.widget.Toolbar.g) r1
            int r1 = r1.topMargin
            int r8 = r8 + r1
            android.widget.TextView r1 = r0.f1312c
            int r1 = r1.getMeasuredWidth()
            int r1 = r10 - r1
            android.widget.TextView r3 = r0.f1312c
            int r3 = r3.getMeasuredHeight()
            int r3 = r3 + r8
            android.widget.TextView r4 = r0.f1312c
            r4.layout(r1, r8, r10, r3)
            int r1 = r0.f1327q
            int r1 = r10 - r1
            goto L_0x0212
        L_0x0211:
            r1 = r10
        L_0x0212:
            if (r17 == 0) goto L_0x0219
            int r1 = java.lang.Math.min(r2, r1)
            r10 = r1
        L_0x0219:
            r3 = r24
            goto L_0x011e
        L_0x021d:
            if (r17 == 0) goto L_0x0223
            int r7 = r0.f1326p
            r1 = 0
            goto L_0x0225
        L_0x0223:
            r1 = 0
            r7 = 0
        L_0x0225:
            r2 = r11[r1]
            int r7 = r7 - r2
            int r2 = java.lang.Math.max(r1, r7)
            int r3 = r24 + r2
            int r2 = -r7
            int r2 = java.lang.Math.max(r1, r2)
            r11[r1] = r2
            if (r13 == 0) goto L_0x025a
            android.widget.TextView r2 = r0.f1310b
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            androidx.appcompat.widget.Toolbar$g r2 = (androidx.appcompat.widget.Toolbar.g) r2
            android.widget.TextView r4 = r0.f1310b
            int r4 = r4.getMeasuredWidth()
            int r4 = r4 + r3
            android.widget.TextView r5 = r0.f1310b
            int r5 = r5.getMeasuredHeight()
            int r5 = r5 + r8
            android.widget.TextView r6 = r0.f1310b
            r6.layout(r3, r8, r4, r5)
            int r6 = r0.f1327q
            int r4 = r4 + r6
            int r2 = r2.bottomMargin
            int r8 = r5 + r2
            goto L_0x025b
        L_0x025a:
            r4 = r3
        L_0x025b:
            if (r14 == 0) goto L_0x027f
            android.widget.TextView r2 = r0.f1312c
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            androidx.appcompat.widget.Toolbar$g r2 = (androidx.appcompat.widget.Toolbar.g) r2
            int r2 = r2.topMargin
            int r8 = r8 + r2
            android.widget.TextView r2 = r0.f1312c
            int r2 = r2.getMeasuredWidth()
            int r2 = r2 + r3
            android.widget.TextView r5 = r0.f1312c
            int r5 = r5.getMeasuredHeight()
            int r5 = r5 + r8
            android.widget.TextView r6 = r0.f1312c
            r6.layout(r3, r8, r2, r5)
            int r5 = r0.f1327q
            int r2 = r2 + r5
            goto L_0x0280
        L_0x027f:
            r2 = r3
        L_0x0280:
            if (r17 == 0) goto L_0x0286
            int r3 = java.lang.Math.max(r4, r2)
        L_0x0286:
            java.util.ArrayList<android.view.View> r2 = r0.D
            r4 = 3
            r0.b(r2, r4)
            java.util.ArrayList<android.view.View> r2 = r0.D
            int r2 = r2.size()
            r7 = r1
        L_0x0293:
            if (r7 >= r2) goto L_0x02a6
            java.util.ArrayList<android.view.View> r4 = r0.D
            java.lang.Object r4 = r4.get(r7)
            android.view.View r4 = (android.view.View) r4
            r12 = r22
            int r3 = r0.E(r4, r3, r11, r12)
            int r7 = r7 + 1
            goto L_0x0293
        L_0x02a6:
            r12 = r22
            java.util.ArrayList<android.view.View> r2 = r0.D
            r4 = 5
            r0.b(r2, r4)
            java.util.ArrayList<android.view.View> r2 = r0.D
            int r2 = r2.size()
            r7 = r1
        L_0x02b5:
            if (r7 >= r2) goto L_0x02c6
            java.util.ArrayList<android.view.View> r4 = r0.D
            java.lang.Object r4 = r4.get(r7)
            android.view.View r4 = (android.view.View) r4
            int r10 = r0.F(r4, r10, r11, r12)
            int r7 = r7 + 1
            goto L_0x02b5
        L_0x02c6:
            java.util.ArrayList<android.view.View> r2 = r0.D
            r4 = 1
            r0.b(r2, r4)
            java.util.ArrayList<android.view.View> r2 = r0.D
            int r2 = r0.u(r2, r11)
            int r4 = r16 - r18
            int r4 = r4 - r23
            int r4 = r4 / 2
            int r6 = r18 + r4
            int r4 = r2 / 2
            int r6 = r6 - r4
            int r2 = r2 + r6
            if (r6 >= r3) goto L_0x02e1
            goto L_0x02e8
        L_0x02e1:
            if (r2 <= r10) goto L_0x02e7
            int r2 = r2 - r10
            int r3 = r6 - r2
            goto L_0x02e8
        L_0x02e7:
            r3 = r6
        L_0x02e8:
            java.util.ArrayList<android.view.View> r2 = r0.D
            int r2 = r2.size()
        L_0x02ee:
            if (r1 >= r2) goto L_0x02ff
            java.util.ArrayList<android.view.View> r4 = r0.D
            java.lang.Object r4 = r4.get(r1)
            android.view.View r4 = (android.view.View) r4
            int r3 = r0.E(r4, r3, r11, r12)
            int r1 = r1 + 1
            goto L_0x02ee
        L_0x02ff:
            java.util.ArrayList<android.view.View> r1 = r0.D
            r1.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.onLayout(boolean, int, int, int, int):void");
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int[] iArr = this.F;
        char b10 = p1.b(this);
        int i19 = 0;
        char c10 = b10 ^ 1;
        if (O(this.f1313d)) {
            I(this.f1313d, i10, 0, i11, 0, this.f1325o);
            i14 = this.f1313d.getMeasuredWidth() + s(this.f1313d);
            i13 = Math.max(0, this.f1313d.getMeasuredHeight() + t(this.f1313d));
            i12 = View.combineMeasuredStates(0, this.f1313d.getMeasuredState());
        } else {
            i14 = 0;
            i13 = 0;
            i12 = 0;
        }
        if (O(this.f1317h)) {
            I(this.f1317h, i10, 0, i11, 0, this.f1325o);
            i14 = this.f1317h.getMeasuredWidth() + s(this.f1317h);
            i13 = Math.max(i13, this.f1317h.getMeasuredHeight() + t(this.f1317h));
            i12 = View.combineMeasuredStates(i12, this.f1317h.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int max = 0 + Math.max(currentContentInsetStart, i14);
        iArr[b10] = Math.max(0, currentContentInsetStart - i14);
        if (O(this.f1309a)) {
            I(this.f1309a, i10, max, i11, 0, this.f1325o);
            i15 = this.f1309a.getMeasuredWidth() + s(this.f1309a);
            i13 = Math.max(i13, this.f1309a.getMeasuredHeight() + t(this.f1309a));
            i12 = View.combineMeasuredStates(i12, this.f1309a.getMeasuredState());
        } else {
            i15 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int max2 = max + Math.max(currentContentInsetEnd, i15);
        iArr[c10] = Math.max(0, currentContentInsetEnd - i15);
        if (O(this.f1318i)) {
            max2 += G(this.f1318i, i10, max2, i11, 0, iArr);
            i13 = Math.max(i13, this.f1318i.getMeasuredHeight() + t(this.f1318i));
            i12 = View.combineMeasuredStates(i12, this.f1318i.getMeasuredState());
        }
        if (O(this.f1314e)) {
            max2 += G(this.f1314e, i10, max2, i11, 0, iArr);
            i13 = Math.max(i13, this.f1314e.getMeasuredHeight() + t(this.f1314e));
            i12 = View.combineMeasuredStates(i12, this.f1314e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i20 = 0; i20 < childCount; i20++) {
            View childAt = getChildAt(i20);
            if (((g) childAt.getLayoutParams()).f1351b == 0 && O(childAt)) {
                max2 += G(childAt, i10, max2, i11, 0, iArr);
                i13 = Math.max(i13, childAt.getMeasuredHeight() + t(childAt));
                i12 = View.combineMeasuredStates(i12, childAt.getMeasuredState());
            }
        }
        int i21 = this.f1328r + this.f1329s;
        int i22 = this.f1326p + this.f1327q;
        if (O(this.f1310b)) {
            G(this.f1310b, i10, max2 + i22, i11, i21, iArr);
            int measuredWidth = this.f1310b.getMeasuredWidth() + s(this.f1310b);
            i16 = this.f1310b.getMeasuredHeight() + t(this.f1310b);
            i18 = View.combineMeasuredStates(i12, this.f1310b.getMeasuredState());
            i17 = measuredWidth;
        } else {
            i16 = 0;
            i18 = i12;
            i17 = 0;
        }
        if (O(this.f1312c)) {
            i17 = Math.max(i17, G(this.f1312c, i10, max2 + i22, i11, i16 + i21, iArr));
            i16 += this.f1312c.getMeasuredHeight() + t(this.f1312c);
            i18 = View.combineMeasuredStates(i18, this.f1312c.getMeasuredState());
        } else {
            int i23 = i18;
        }
        int max3 = Math.max(i13, i16);
        int paddingLeft = max2 + i17 + getPaddingLeft() + getPaddingRight();
        int paddingTop = max3 + getPaddingTop() + getPaddingBottom();
        int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i10, -16777216 & i18);
        int resolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i11, i18 << 16);
        if (!N()) {
            i19 = resolveSizeAndState2;
        }
        setMeasuredDimension(resolveSizeAndState, i19);
    }

    /* access modifiers changed from: protected */
    public void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem findItem;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.b());
        ActionMenuView actionMenuView = this.f1309a;
        androidx.appcompat.view.menu.f Q2 = actionMenuView != null ? actionMenuView.Q() : null;
        int i10 = savedState.f1338c;
        if (!(i10 == 0 || this.M == null || Q2 == null || (findItem = Q2.findItem(i10)) == null)) {
            findItem.expandActionView();
        }
        if (savedState.f1339d) {
            L();
        }
    }

    public void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        h();
        t0 t0Var = this.f1330t;
        boolean z10 = true;
        if (i10 != 1) {
            z10 = false;
        }
        t0Var.f(z10);
    }

    /* access modifiers changed from: protected */
    public Parcelable onSaveInstanceState() {
        i iVar;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        f fVar = this.M;
        if (!(fVar == null || (iVar = fVar.f1346b) == null)) {
            savedState.f1338c = iVar.getItemId();
        }
        savedState.f1339d = C();
        return savedState;
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.B = false;
        }
        if (!this.B) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.B = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.B = false;
        }
        return true;
    }

    public void setBackInvokedCallbackEnabled(boolean z10) {
        if (this.f1319i1 != z10) {
            this.f1319i1 = z10;
            Q();
        }
    }

    public void setCollapseContentDescription(@StringRes int i10) {
        setCollapseContentDescription(i10 != 0 ? getContext().getText(i10) : null);
    }

    public void setCollapseContentDescription(@Nullable CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        ImageButton imageButton = this.f1317h;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(@DrawableRes int i10) {
        setCollapseIcon(e.a.b(getContext(), i10));
    }

    public void setCollapseIcon(@Nullable Drawable drawable) {
        if (drawable != null) {
            g();
            this.f1317h.setImageDrawable(drawable);
            return;
        }
        ImageButton imageButton = this.f1317h;
        if (imageButton != null) {
            imageButton.setImageDrawable(this.f1315f);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setCollapsible(boolean z10) {
        this.S = z10;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i10) {
        if (i10 < 0) {
            i10 = Integer.MIN_VALUE;
        }
        if (i10 != this.f1332v) {
            this.f1332v = i10;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i10) {
        if (i10 < 0) {
            i10 = Integer.MIN_VALUE;
        }
        if (i10 != this.f1331u) {
            this.f1331u = i10;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetsAbsolute(int i10, int i11) {
        h();
        this.f1330t.e(i10, i11);
    }

    public void setContentInsetsRelative(int i10, int i11) {
        h();
        this.f1330t.g(i10, i11);
    }

    public void setLogo(@DrawableRes int i10) {
        setLogo(e.a.b(getContext(), i10));
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            i();
            if (!z(this.f1314e)) {
                c(this.f1314e, true);
            }
        } else {
            ImageView imageView = this.f1314e;
            if (imageView != null && z(imageView)) {
                removeView(this.f1314e);
                this.E.remove(this.f1314e);
            }
        }
        ImageView imageView2 = this.f1314e;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(@StringRes int i10) {
        setLogoDescription(getContext().getText(i10));
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            i();
        }
        ImageView imageView = this.f1314e;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void setMenu(androidx.appcompat.view.menu.f fVar, ActionMenuPresenter actionMenuPresenter) {
        if (fVar != null || this.f1309a != null) {
            k();
            androidx.appcompat.view.menu.f Q2 = this.f1309a.Q();
            if (Q2 != fVar) {
                if (Q2 != null) {
                    Q2.S(this.L);
                    Q2.S(this.M);
                }
                if (this.M == null) {
                    this.M = new f();
                }
                actionMenuPresenter.K(true);
                if (fVar != null) {
                    fVar.c(actionMenuPresenter, this.f1320j);
                    fVar.c(this.M, this.f1320j);
                } else {
                    actionMenuPresenter.l(this.f1320j, (androidx.appcompat.view.menu.f) null);
                    this.M.l(this.f1320j, (androidx.appcompat.view.menu.f) null);
                    actionMenuPresenter.i(true);
                    this.M.i(true);
                }
                this.f1309a.setPopupTheme(this.f1321k);
                this.f1309a.setPresenter(actionMenuPresenter);
                this.L = actionMenuPresenter;
                Q();
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setMenuCallbacks(m.a aVar, f.a aVar2) {
        this.P = aVar;
        this.Q = aVar2;
        ActionMenuView actionMenuView = this.f1309a;
        if (actionMenuView != null) {
            actionMenuView.setMenuCallbacks(aVar, aVar2);
        }
    }

    public void setNavigationContentDescription(@StringRes int i10) {
        setNavigationContentDescription(i10 != 0 ? getContext().getText(i10) : null);
    }

    public void setNavigationContentDescription(@Nullable CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            l();
        }
        ImageButton imageButton = this.f1313d;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
            j1.a(this.f1313d, charSequence);
        }
    }

    public void setNavigationIcon(@DrawableRes int i10) {
        setNavigationIcon(e.a.b(getContext(), i10));
    }

    public void setNavigationIcon(@Nullable Drawable drawable) {
        if (drawable != null) {
            l();
            if (!z(this.f1313d)) {
                c(this.f1313d, true);
            }
        } else {
            ImageButton imageButton = this.f1313d;
            if (imageButton != null && z(imageButton)) {
                removeView(this.f1313d);
                this.E.remove(this.f1313d);
            }
        }
        ImageButton imageButton2 = this.f1313d;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        l();
        this.f1313d.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(h hVar) {
        this.I = hVar;
    }

    public void setOverflowIcon(@Nullable Drawable drawable) {
        j();
        this.f1309a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(@StyleRes int i10) {
        if (this.f1321k != i10) {
            this.f1321k = i10;
            if (i10 == 0) {
                this.f1320j = getContext();
            } else {
                this.f1320j = new ContextThemeWrapper(getContext(), i10);
            }
        }
    }

    public void setSubtitle(@StringRes int i10) {
        setSubtitle(getContext().getText(i10));
    }

    public void setSubtitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.f1312c == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context);
                this.f1312c = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.f1312c.setEllipsize(TextUtils.TruncateAt.END);
                int i10 = this.f1323m;
                if (i10 != 0) {
                    this.f1312c.setTextAppearance(context, i10);
                }
                ColorStateList colorStateList = this.A;
                if (colorStateList != null) {
                    this.f1312c.setTextColor(colorStateList);
                }
            }
            if (!z(this.f1312c)) {
                c(this.f1312c, true);
            }
        } else {
            TextView textView = this.f1312c;
            if (textView != null && z(textView)) {
                removeView(this.f1312c);
                this.E.remove(this.f1312c);
            }
        }
        TextView textView2 = this.f1312c;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f1336y = charSequence;
    }

    public void setSubtitleTextAppearance(Context context, @StyleRes int i10) {
        this.f1323m = i10;
        TextView textView = this.f1312c;
        if (textView != null) {
            textView.setTextAppearance(context, i10);
        }
    }

    public void setSubtitleTextColor(@ColorInt int i10) {
        setSubtitleTextColor(ColorStateList.valueOf(i10));
    }

    public void setSubtitleTextColor(@NonNull ColorStateList colorStateList) {
        this.A = colorStateList;
        TextView textView = this.f1312c;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(@StringRes int i10) {
        setTitle(getContext().getText(i10));
    }

    public void setTitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.f1310b == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context);
                this.f1310b = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.f1310b.setEllipsize(TextUtils.TruncateAt.END);
                int i10 = this.f1322l;
                if (i10 != 0) {
                    this.f1310b.setTextAppearance(context, i10);
                }
                ColorStateList colorStateList = this.f1337z;
                if (colorStateList != null) {
                    this.f1310b.setTextColor(colorStateList);
                }
            }
            if (!z(this.f1310b)) {
                c(this.f1310b, true);
            }
        } else {
            TextView textView = this.f1310b;
            if (textView != null && z(textView)) {
                removeView(this.f1310b);
                this.E.remove(this.f1310b);
            }
        }
        TextView textView2 = this.f1310b;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f1335x = charSequence;
    }

    public void setTitleMargin(int i10, int i11, int i12, int i13) {
        this.f1326p = i10;
        this.f1328r = i11;
        this.f1327q = i12;
        this.f1329s = i13;
        requestLayout();
    }

    public void setTitleMarginBottom(int i10) {
        this.f1329s = i10;
        requestLayout();
    }

    public void setTitleMarginEnd(int i10) {
        this.f1327q = i10;
        requestLayout();
    }

    public void setTitleMarginStart(int i10) {
        this.f1326p = i10;
        requestLayout();
    }

    public void setTitleMarginTop(int i10) {
        this.f1328r = i10;
        requestLayout();
    }

    public void setTitleTextAppearance(Context context, @StyleRes int i10) {
        this.f1322l = i10;
        TextView textView = this.f1310b;
        if (textView != null) {
            textView.setTextAppearance(context, i10);
        }
    }

    public void setTitleTextColor(@ColorInt int i10) {
        setTitleTextColor(ColorStateList.valueOf(i10));
    }

    public void setTitleTextColor(@NonNull ColorStateList colorStateList) {
        this.f1337z = colorStateList;
        TextView textView = this.f1310b;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public boolean v() {
        f fVar = this.M;
        return (fVar == null || fVar.f1346b == null) ? false : true;
    }

    public boolean w() {
        ActionMenuView actionMenuView = this.f1309a;
        return actionMenuView != null && actionMenuView.K();
    }

    public void x(@MenuRes int i10) {
        getMenuInflater().inflate(i10, getMenu());
    }

    public boolean y() {
        return this.f1319i1;
    }
}
