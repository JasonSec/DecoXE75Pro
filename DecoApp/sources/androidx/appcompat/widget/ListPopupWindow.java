package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.annotation.AttrRes;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.view.menu.p;
import androidx.core.view.ViewCompat;
import androidx.core.widget.q;
import d.a;
import java.lang.reflect.Method;

public class ListPopupWindow implements p {
    private static final String G = "ListPopupWindow";
    private static final boolean H = false;
    static final int I = 250;
    private static Method J = null;
    private static Method K = null;
    private static Method L = null;
    public static final int M = 0;
    public static final int P = 1;
    public static final int Q = -1;
    public static final int S = -2;
    public static final int W = 0;
    public static final int X = 1;
    public static final int Y = 2;
    private Runnable A;
    final Handler B;
    private final Rect C;
    private Rect D;
    private boolean E;
    PopupWindow F;

    /* renamed from: a  reason: collision with root package name */
    private Context f1152a;

    /* renamed from: b  reason: collision with root package name */
    private ListAdapter f1153b;

    /* renamed from: c  reason: collision with root package name */
    i0 f1154c;

    /* renamed from: d  reason: collision with root package name */
    private int f1155d;

    /* renamed from: e  reason: collision with root package name */
    private int f1156e;

    /* renamed from: f  reason: collision with root package name */
    private int f1157f;

    /* renamed from: g  reason: collision with root package name */
    private int f1158g;

    /* renamed from: h  reason: collision with root package name */
    private int f1159h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f1160i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f1161j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f1162k;

    /* renamed from: l  reason: collision with root package name */
    private int f1163l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f1164m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f1165n;

    /* renamed from: o  reason: collision with root package name */
    int f1166o;

    /* renamed from: p  reason: collision with root package name */
    private View f1167p;

    /* renamed from: q  reason: collision with root package name */
    private int f1168q;

    /* renamed from: r  reason: collision with root package name */
    private DataSetObserver f1169r;

    /* renamed from: s  reason: collision with root package name */
    private View f1170s;

    /* renamed from: t  reason: collision with root package name */
    private Drawable f1171t;

    /* renamed from: u  reason: collision with root package name */
    private AdapterView.OnItemClickListener f1172u;

    /* renamed from: v  reason: collision with root package name */
    private AdapterView.OnItemSelectedListener f1173v;

    /* renamed from: w  reason: collision with root package name */
    final j f1174w;

    /* renamed from: x  reason: collision with root package name */
    private final i f1175x;

    /* renamed from: y  reason: collision with root package name */
    private final h f1176y;

    /* renamed from: z  reason: collision with root package name */
    private final f f1177z;

    class a extends l0 {
        a(View view) {
            super(view);
        }

        /* renamed from: k */
        public ListPopupWindow b() {
            return ListPopupWindow.this;
        }
    }

    class b implements Runnable {
        b() {
        }

        public void run() {
            View u10 = ListPopupWindow.this.u();
            if (u10 != null && u10.getWindowToken() != null) {
                ListPopupWindow.this.a();
            }
        }
    }

    class c implements AdapterView.OnItemSelectedListener {
        c() {
        }

        public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
            i0 i0Var;
            if (i10 != -1 && (i0Var = ListPopupWindow.this.f1154c) != null) {
                i0Var.setListSelectionHidden(false);
            }
        }

        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    @RequiresApi(24)
    static class d {
        private d() {
        }

        @DoNotInline
        static int a(PopupWindow popupWindow, View view, int i10, boolean z10) {
            return popupWindow.getMaxAvailableHeight(view, i10, z10);
        }
    }

    @RequiresApi(29)
    static class e {
        private e() {
        }

        @DoNotInline
        static void a(PopupWindow popupWindow, Rect rect) {
            popupWindow.setEpicenterBounds(rect);
        }

        @DoNotInline
        static void b(PopupWindow popupWindow, boolean z10) {
            popupWindow.setIsClippedToScreen(z10);
        }
    }

    private class f implements Runnable {
        f() {
        }

        public void run() {
            ListPopupWindow.this.r();
        }
    }

    private class g extends DataSetObserver {
        g() {
        }

        public void onChanged() {
            if (ListPopupWindow.this.isShowing()) {
                ListPopupWindow.this.a();
            }
        }

        public void onInvalidated() {
            ListPopupWindow.this.dismiss();
        }
    }

    private class h implements AbsListView.OnScrollListener {
        h() {
        }

        public void onScroll(AbsListView absListView, int i10, int i11, int i12) {
        }

        public void onScrollStateChanged(AbsListView absListView, int i10) {
            if (i10 == 1 && !ListPopupWindow.this.J() && ListPopupWindow.this.F.getContentView() != null) {
                ListPopupWindow listPopupWindow = ListPopupWindow.this;
                listPopupWindow.B.removeCallbacks(listPopupWindow.f1174w);
                ListPopupWindow.this.f1174w.run();
            }
        }
    }

    private class i implements View.OnTouchListener {
        i() {
        }

        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x10 = (int) motionEvent.getX();
            int y10 = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = ListPopupWindow.this.F) != null && popupWindow.isShowing() && x10 >= 0 && x10 < ListPopupWindow.this.F.getWidth() && y10 >= 0 && y10 < ListPopupWindow.this.F.getHeight()) {
                ListPopupWindow listPopupWindow = ListPopupWindow.this;
                listPopupWindow.B.postDelayed(listPopupWindow.f1174w, 250);
                return false;
            } else if (action != 1) {
                return false;
            } else {
                ListPopupWindow listPopupWindow2 = ListPopupWindow.this;
                listPopupWindow2.B.removeCallbacks(listPopupWindow2.f1174w);
                return false;
            }
        }
    }

    private class j implements Runnable {
        j() {
        }

        public void run() {
            i0 i0Var = ListPopupWindow.this.f1154c;
            if (i0Var != null && ViewCompat.O0(i0Var) && ListPopupWindow.this.f1154c.getCount() > ListPopupWindow.this.f1154c.getChildCount()) {
                int childCount = ListPopupWindow.this.f1154c.getChildCount();
                ListPopupWindow listPopupWindow = ListPopupWindow.this;
                if (childCount <= listPopupWindow.f1166o) {
                    listPopupWindow.F.setInputMethodMode(2);
                    ListPopupWindow.this.a();
                }
            }
        }
    }

    static {
        Class<PopupWindow> cls = PopupWindow.class;
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                J = cls.getDeclaredMethod("setClipToScreenEnabled", new Class[]{Boolean.TYPE});
            } catch (NoSuchMethodException unused) {
                Log.i(G, "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                L = cls.getDeclaredMethod("setEpicenterBounds", new Class[]{Rect.class});
            } catch (NoSuchMethodException unused2) {
                Log.i(G, "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
    }

    public ListPopupWindow(@NonNull Context context) {
        this(context, (AttributeSet) null, a.b.listPopupWindowStyle);
    }

    public ListPopupWindow(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, a.b.listPopupWindowStyle);
    }

    public ListPopupWindow(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i10) {
        this(context, attributeSet, i10, 0);
    }

    public ListPopupWindow(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i10, @StyleRes int i11) {
        this.f1155d = -2;
        this.f1156e = -2;
        this.f1159h = 1002;
        this.f1163l = 0;
        this.f1164m = false;
        this.f1165n = false;
        this.f1166o = Integer.MAX_VALUE;
        this.f1168q = 0;
        this.f1174w = new j();
        this.f1175x = new i();
        this.f1176y = new h();
        this.f1177z = new f();
        this.C = new Rect();
        this.f1152a = context;
        this.B = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.m.ListPopupWindow, i10, i11);
        this.f1157f = obtainStyledAttributes.getDimensionPixelOffset(a.m.ListPopupWindow_android_dropDownHorizontalOffset, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(a.m.ListPopupWindow_android_dropDownVerticalOffset, 0);
        this.f1158g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f1160i = true;
        }
        obtainStyledAttributes.recycle();
        AppCompatPopupWindow appCompatPopupWindow = new AppCompatPopupWindow(context, attributeSet, i10, i11);
        this.F = appCompatPopupWindow;
        appCompatPopupWindow.setInputMethodMode(1);
    }

    private static boolean H(int i10) {
        return i10 == 66 || i10 == 23;
    }

    private void Q() {
        View view = this.f1167p;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f1167p);
            }
        }
    }

    private void h0(boolean z10) {
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = J;
            if (method != null) {
                try {
                    method.invoke(this.F, new Object[]{Boolean.valueOf(z10)});
                } catch (Exception unused) {
                    Log.i(G, "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            e.b(this.F, z10);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v23, resolved type: androidx.appcompat.widget.i0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v24, resolved type: androidx.appcompat.widget.i0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v3, resolved type: android.widget.LinearLayout} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v29, resolved type: androidx.appcompat.widget.i0} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0150  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int q() {
        /*
            r12 = this;
            androidx.appcompat.widget.i0 r0 = r12.f1154c
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = -1
            r3 = 1
            r4 = 0
            if (r0 != 0) goto L_0x00be
            android.content.Context r0 = r12.f1152a
            androidx.appcompat.widget.ListPopupWindow$b r5 = new androidx.appcompat.widget.ListPopupWindow$b
            r5.<init>()
            r12.A = r5
            boolean r5 = r12.E
            r5 = r5 ^ r3
            androidx.appcompat.widget.i0 r5 = r12.t(r0, r5)
            r12.f1154c = r5
            android.graphics.drawable.Drawable r6 = r12.f1171t
            if (r6 == 0) goto L_0x0022
            r5.setSelector(r6)
        L_0x0022:
            androidx.appcompat.widget.i0 r5 = r12.f1154c
            android.widget.ListAdapter r6 = r12.f1153b
            r5.setAdapter(r6)
            androidx.appcompat.widget.i0 r5 = r12.f1154c
            android.widget.AdapterView$OnItemClickListener r6 = r12.f1172u
            r5.setOnItemClickListener(r6)
            androidx.appcompat.widget.i0 r5 = r12.f1154c
            r5.setFocusable(r3)
            androidx.appcompat.widget.i0 r5 = r12.f1154c
            r5.setFocusableInTouchMode(r3)
            androidx.appcompat.widget.i0 r5 = r12.f1154c
            androidx.appcompat.widget.ListPopupWindow$c r6 = new androidx.appcompat.widget.ListPopupWindow$c
            r6.<init>()
            r5.setOnItemSelectedListener(r6)
            androidx.appcompat.widget.i0 r5 = r12.f1154c
            androidx.appcompat.widget.ListPopupWindow$h r6 = r12.f1176y
            r5.setOnScrollListener(r6)
            android.widget.AdapterView$OnItemSelectedListener r5 = r12.f1173v
            if (r5 == 0) goto L_0x0054
            androidx.appcompat.widget.i0 r6 = r12.f1154c
            r6.setOnItemSelectedListener(r5)
        L_0x0054:
            androidx.appcompat.widget.i0 r5 = r12.f1154c
            android.view.View r6 = r12.f1167p
            if (r6 == 0) goto L_0x00b7
            android.widget.LinearLayout r7 = new android.widget.LinearLayout
            r7.<init>(r0)
            r7.setOrientation(r3)
            android.widget.LinearLayout$LayoutParams r0 = new android.widget.LinearLayout$LayoutParams
            r8 = 1065353216(0x3f800000, float:1.0)
            r0.<init>(r2, r4, r8)
            int r8 = r12.f1168q
            if (r8 == 0) goto L_0x008f
            if (r8 == r3) goto L_0x0088
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r5 = "Invalid hint position "
            r0.append(r5)
            int r5 = r12.f1168q
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            java.lang.String r5 = "ListPopupWindow"
            android.util.Log.e(r5, r0)
            goto L_0x0095
        L_0x0088:
            r7.addView(r5, r0)
            r7.addView(r6)
            goto L_0x0095
        L_0x008f:
            r7.addView(r6)
            r7.addView(r5, r0)
        L_0x0095:
            int r0 = r12.f1156e
            if (r0 < 0) goto L_0x009b
            r5 = r1
            goto L_0x009d
        L_0x009b:
            r0 = r4
            r5 = r0
        L_0x009d:
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r5)
            r6.measure(r0, r4)
            android.view.ViewGroup$LayoutParams r0 = r6.getLayoutParams()
            android.widget.LinearLayout$LayoutParams r0 = (android.widget.LinearLayout.LayoutParams) r0
            int r5 = r6.getMeasuredHeight()
            int r6 = r0.topMargin
            int r5 = r5 + r6
            int r0 = r0.bottomMargin
            int r5 = r5 + r0
            r0 = r5
            r5 = r7
            goto L_0x00b8
        L_0x00b7:
            r0 = r4
        L_0x00b8:
            android.widget.PopupWindow r6 = r12.F
            r6.setContentView(r5)
            goto L_0x00dc
        L_0x00be:
            android.widget.PopupWindow r0 = r12.F
            android.view.View r0 = r0.getContentView()
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            android.view.View r0 = r12.f1167p
            if (r0 == 0) goto L_0x00db
            android.view.ViewGroup$LayoutParams r5 = r0.getLayoutParams()
            android.widget.LinearLayout$LayoutParams r5 = (android.widget.LinearLayout.LayoutParams) r5
            int r0 = r0.getMeasuredHeight()
            int r6 = r5.topMargin
            int r0 = r0 + r6
            int r5 = r5.bottomMargin
            int r0 = r0 + r5
            goto L_0x00dc
        L_0x00db:
            r0 = r4
        L_0x00dc:
            android.widget.PopupWindow r5 = r12.F
            android.graphics.drawable.Drawable r5 = r5.getBackground()
            if (r5 == 0) goto L_0x00f8
            android.graphics.Rect r6 = r12.C
            r5.getPadding(r6)
            android.graphics.Rect r5 = r12.C
            int r6 = r5.top
            int r5 = r5.bottom
            int r5 = r5 + r6
            boolean r7 = r12.f1160i
            if (r7 != 0) goto L_0x00fe
            int r6 = -r6
            r12.f1158g = r6
            goto L_0x00fe
        L_0x00f8:
            android.graphics.Rect r5 = r12.C
            r5.setEmpty()
            r5 = r4
        L_0x00fe:
            android.widget.PopupWindow r6 = r12.F
            int r6 = r6.getInputMethodMode()
            r7 = 2
            if (r6 != r7) goto L_0x0108
            goto L_0x0109
        L_0x0108:
            r3 = r4
        L_0x0109:
            android.view.View r4 = r12.u()
            int r6 = r12.f1158g
            int r3 = r12.z(r4, r6, r3)
            boolean r4 = r12.f1164m
            if (r4 != 0) goto L_0x0161
            int r4 = r12.f1155d
            if (r4 != r2) goto L_0x011c
            goto L_0x0161
        L_0x011c:
            int r4 = r12.f1156e
            r6 = -2
            if (r4 == r6) goto L_0x012a
            r1 = 1073741824(0x40000000, float:2.0)
            if (r4 == r2) goto L_0x012a
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r4, r1)
            goto L_0x0142
        L_0x012a:
            android.content.Context r2 = r12.f1152a
            android.content.res.Resources r2 = r2.getResources()
            android.util.DisplayMetrics r2 = r2.getDisplayMetrics()
            int r2 = r2.widthPixels
            android.graphics.Rect r4 = r12.C
            int r6 = r4.left
            int r4 = r4.right
            int r6 = r6 + r4
            int r2 = r2 - r6
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r1)
        L_0x0142:
            r7 = r1
            androidx.appcompat.widget.i0 r6 = r12.f1154c
            r8 = 0
            r9 = -1
            int r10 = r3 - r0
            r11 = -1
            int r1 = r6.e(r7, r8, r9, r10, r11)
            if (r1 <= 0) goto L_0x015f
            androidx.appcompat.widget.i0 r2 = r12.f1154c
            int r2 = r2.getPaddingTop()
            androidx.appcompat.widget.i0 r3 = r12.f1154c
            int r3 = r3.getPaddingBottom()
            int r2 = r2 + r3
            int r5 = r5 + r2
            int r0 = r0 + r5
        L_0x015f:
            int r1 = r1 + r0
            return r1
        L_0x0161:
            int r3 = r3 + r5
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ListPopupWindow.q():int");
    }

    private int z(View view, int i10, boolean z10) {
        return d.a(this.F, view, i10, z10);
    }

    public int A() {
        return this.f1168q;
    }

    @Nullable
    public Object B() {
        if (!isShowing()) {
            return null;
        }
        return this.f1154c.getSelectedItem();
    }

    public long C() {
        if (!isShowing()) {
            return Long.MIN_VALUE;
        }
        return this.f1154c.getSelectedItemId();
    }

    public int D() {
        if (!isShowing()) {
            return -1;
        }
        return this.f1154c.getSelectedItemPosition();
    }

    @Nullable
    public View E() {
        if (!isShowing()) {
            return null;
        }
        return this.f1154c.getSelectedView();
    }

    public int F() {
        return this.F.getSoftInputMode();
    }

    public int G() {
        return this.f1156e;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public boolean I() {
        return this.f1164m;
    }

    public boolean J() {
        return this.F.getInputMethodMode() == 2;
    }

    public boolean K() {
        return this.E;
    }

    public boolean L(int i10, @NonNull KeyEvent keyEvent) {
        int i11;
        int i12;
        if (isShowing() && i10 != 62 && (this.f1154c.getSelectedItemPosition() >= 0 || !H(i10))) {
            int selectedItemPosition = this.f1154c.getSelectedItemPosition();
            boolean z10 = !this.F.isAboveAnchor();
            ListAdapter listAdapter = this.f1153b;
            if (listAdapter != null) {
                boolean areAllItemsEnabled = listAdapter.areAllItemsEnabled();
                i11 = areAllItemsEnabled ? 0 : this.f1154c.d(0, true);
                i12 = areAllItemsEnabled ? listAdapter.getCount() - 1 : this.f1154c.d(listAdapter.getCount() - 1, false);
            } else {
                i11 = Integer.MAX_VALUE;
                i12 = Integer.MIN_VALUE;
            }
            if ((!z10 || i10 != 19 || selectedItemPosition > i11) && (z10 || i10 != 20 || selectedItemPosition < i12)) {
                this.f1154c.setListSelectionHidden(false);
                if (this.f1154c.onKeyDown(i10, keyEvent)) {
                    this.F.setInputMethodMode(2);
                    this.f1154c.requestFocusFromTouch();
                    a();
                    if (i10 == 19 || i10 == 20 || i10 == 23 || i10 == 66) {
                        return true;
                    }
                } else if (!z10 || i10 != 20) {
                    return !z10 && i10 == 19 && selectedItemPosition == i11;
                } else {
                    if (selectedItemPosition == i12) {
                        return true;
                    }
                }
            } else {
                r();
                this.F.setInputMethodMode(1);
                a();
                return true;
            }
        }
    }

    public boolean M(int i10, @NonNull KeyEvent keyEvent) {
        if (i10 != 4 || !isShowing()) {
            return false;
        }
        View view = this.f1170s;
        if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
            KeyEvent.DispatcherState keyDispatcherState = view.getKeyDispatcherState();
            if (keyDispatcherState != null) {
                keyDispatcherState.startTracking(keyEvent, this);
            }
            return true;
        } else if (keyEvent.getAction() != 1) {
            return false;
        } else {
            KeyEvent.DispatcherState keyDispatcherState2 = view.getKeyDispatcherState();
            if (keyDispatcherState2 != null) {
                keyDispatcherState2.handleUpEvent(keyEvent);
            }
            if (!keyEvent.isTracking() || keyEvent.isCanceled()) {
                return false;
            }
            dismiss();
            return true;
        }
    }

    public boolean N(int i10, @NonNull KeyEvent keyEvent) {
        if (!isShowing() || this.f1154c.getSelectedItemPosition() < 0) {
            return false;
        }
        boolean onKeyUp = this.f1154c.onKeyUp(i10, keyEvent);
        if (onKeyUp && H(i10)) {
            dismiss();
        }
        return onKeyUp;
    }

    public boolean O(int i10) {
        if (!isShowing()) {
            return false;
        }
        if (this.f1172u == null) {
            return true;
        }
        i0 i0Var = this.f1154c;
        int i11 = i10;
        this.f1172u.onItemClick(i0Var, i0Var.getChildAt(i10 - i0Var.getFirstVisiblePosition()), i11, i0Var.getAdapter().getItemId(i10));
        return true;
    }

    public void P() {
        this.B.post(this.A);
    }

    public void R(@Nullable View view) {
        this.f1170s = view;
    }

    public void S(@StyleRes int i10) {
        this.F.setAnimationStyle(i10);
    }

    public void T(int i10) {
        Drawable background = this.F.getBackground();
        if (background != null) {
            background.getPadding(this.C);
            Rect rect = this.C;
            this.f1156e = rect.left + rect.right + i10;
            return;
        }
        m0(i10);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void U(boolean z10) {
        this.f1164m = z10;
    }

    public void V(int i10) {
        this.f1163l = i10;
    }

    public void W(@Nullable Rect rect) {
        this.D = rect != null ? new Rect(rect) : null;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void X(boolean z10) {
        this.f1165n = z10;
    }

    public void Y(int i10) {
        if (i10 >= 0 || -2 == i10 || -1 == i10) {
            this.f1155d = i10;
            return;
        }
        throw new IllegalArgumentException("Invalid height. Must be a positive value, MATCH_PARENT, or WRAP_CONTENT.");
    }

    public void Z(int i10) {
        this.F.setInputMethodMode(i10);
    }

    public void a() {
        int q10 = q();
        boolean J2 = J();
        q.d(this.F, this.f1159h);
        boolean z10 = true;
        if (!this.F.isShowing()) {
            int i10 = this.f1156e;
            if (i10 == -1) {
                i10 = -1;
            } else if (i10 == -2) {
                i10 = u().getWidth();
            }
            int i11 = this.f1155d;
            if (i11 == -1) {
                q10 = -1;
            } else if (i11 != -2) {
                q10 = i11;
            }
            this.F.setWidth(i10);
            this.F.setHeight(q10);
            h0(true);
            this.F.setOutsideTouchable(!this.f1165n && !this.f1164m);
            this.F.setTouchInterceptor(this.f1175x);
            if (this.f1162k) {
                q.c(this.F, this.f1161j);
            }
            if (Build.VERSION.SDK_INT <= 28) {
                Method method = L;
                if (method != null) {
                    try {
                        method.invoke(this.F, new Object[]{this.D});
                    } catch (Exception e10) {
                        Log.e(G, "Could not invoke setEpicenterBounds on PopupWindow", e10);
                    }
                }
            } else {
                e.a(this.F, this.D);
            }
            q.e(this.F, u(), this.f1157f, this.f1158g, this.f1163l);
            this.f1154c.setSelection(-1);
            if (!this.E || this.f1154c.isInTouchMode()) {
                r();
            }
            if (!this.E) {
                this.B.post(this.f1177z);
            }
        } else if (ViewCompat.O0(u())) {
            int i12 = this.f1156e;
            if (i12 == -1) {
                i12 = -1;
            } else if (i12 == -2) {
                i12 = u().getWidth();
            }
            int i13 = this.f1155d;
            if (i13 == -1) {
                if (!J2) {
                    q10 = -1;
                }
                if (J2) {
                    this.F.setWidth(this.f1156e == -1 ? -1 : 0);
                    this.F.setHeight(0);
                } else {
                    this.F.setWidth(this.f1156e == -1 ? -1 : 0);
                    this.F.setHeight(-1);
                }
            } else if (i13 != -2) {
                q10 = i13;
            }
            PopupWindow popupWindow = this.F;
            if (this.f1165n || this.f1164m) {
                z10 = false;
            }
            popupWindow.setOutsideTouchable(z10);
            this.F.update(u(), this.f1157f, this.f1158g, i12 < 0 ? -1 : i12, q10 < 0 ? -1 : q10);
        }
    }

    /* access modifiers changed from: package-private */
    public void a0(int i10) {
        this.f1166o = i10;
    }

    public void b(@Nullable Drawable drawable) {
        this.F.setBackgroundDrawable(drawable);
    }

    public void b0(Drawable drawable) {
        this.f1171t = drawable;
    }

    public int c() {
        return this.f1157f;
    }

    public void c0(boolean z10) {
        this.E = z10;
        this.F.setFocusable(z10);
    }

    public void d0(@Nullable PopupWindow.OnDismissListener onDismissListener) {
        this.F.setOnDismissListener(onDismissListener);
    }

    public void dismiss() {
        this.F.dismiss();
        Q();
        this.F.setContentView((View) null);
        this.f1154c = null;
        this.B.removeCallbacks(this.f1174w);
    }

    public void e(int i10) {
        this.f1157f = i10;
    }

    public void e0(@Nullable AdapterView.OnItemClickListener onItemClickListener) {
        this.f1172u = onItemClickListener;
    }

    public void f0(@Nullable AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.f1173v = onItemSelectedListener;
    }

    @Nullable
    public Drawable g() {
        return this.F.getBackground();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void g0(boolean z10) {
        this.f1162k = true;
        this.f1161j = z10;
    }

    public void i(int i10) {
        this.f1158g = i10;
        this.f1160i = true;
    }

    public void i0(int i10) {
        this.f1168q = i10;
    }

    public boolean isShowing() {
        return this.F.isShowing();
    }

    public void j0(@Nullable View view) {
        boolean isShowing = isShowing();
        if (isShowing) {
            Q();
        }
        this.f1167p = view;
        if (isShowing) {
            a();
        }
    }

    public void k0(int i10) {
        i0 i0Var = this.f1154c;
        if (isShowing() && i0Var != null) {
            i0Var.setListSelectionHidden(false);
            i0Var.setSelection(i10);
            if (i0Var.getChoiceMode() != 0) {
                i0Var.setItemChecked(i10, true);
            }
        }
    }

    public int l() {
        if (!this.f1160i) {
            return 0;
        }
        return this.f1158g;
    }

    public void l0(int i10) {
        this.F.setSoftInputMode(i10);
    }

    public void m0(int i10) {
        this.f1156e = i10;
    }

    public void n(@Nullable ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f1169r;
        if (dataSetObserver == null) {
            this.f1169r = new g();
        } else {
            ListAdapter listAdapter2 = this.f1153b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f1153b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f1169r);
        }
        i0 i0Var = this.f1154c;
        if (i0Var != null) {
            i0Var.setAdapter(this.f1153b);
        }
    }

    public void n0(int i10) {
        this.f1159h = i10;
    }

    @Nullable
    public ListView p() {
        return this.f1154c;
    }

    public void r() {
        i0 i0Var = this.f1154c;
        if (i0Var != null) {
            i0Var.setListSelectionHidden(true);
            i0Var.requestLayout();
        }
    }

    public View.OnTouchListener s(View view) {
        return new a(view);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public i0 t(Context context, boolean z10) {
        return new i0(context, z10);
    }

    @Nullable
    public View u() {
        return this.f1170s;
    }

    @StyleRes
    public int v() {
        return this.F.getAnimationStyle();
    }

    @Nullable
    public Rect w() {
        if (this.D != null) {
            return new Rect(this.D);
        }
        return null;
    }

    public int x() {
        return this.f1155d;
    }

    public int y() {
        return this.F.getInputMethodMode();
    }
}
