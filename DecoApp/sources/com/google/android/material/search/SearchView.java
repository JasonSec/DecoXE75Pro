package com.google.android.material.search;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.MenuRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.widget.TextViewCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.color.n;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.TouchObserverFrameLayout;
import com.google.android.material.internal.c0;
import com.google.android.material.internal.h;
import com.google.android.material.internal.j0;
import com.google.android.material.shape.j;
import com.tplink.cloud.bean.ota.AppPlatform;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import sb.c;
import sb.d;
import v2.a;

public class SearchView extends FrameLayout implements CoordinatorLayout.b {
    private static final long B = 100;
    private static final int C = a.n.Widget_Material3_SearchView;
    private c A;

    /* renamed from: a  reason: collision with root package name */
    final View f24511a;

    /* renamed from: b  reason: collision with root package name */
    final ClippableRoundedCornerLayout f24512b;

    /* renamed from: c  reason: collision with root package name */
    final View f24513c;

    /* renamed from: d  reason: collision with root package name */
    final View f24514d;

    /* renamed from: e  reason: collision with root package name */
    final FrameLayout f24515e;

    /* renamed from: f  reason: collision with root package name */
    final FrameLayout f24516f;

    /* renamed from: g  reason: collision with root package name */
    final MaterialToolbar f24517g;

    /* renamed from: h  reason: collision with root package name */
    final Toolbar f24518h;

    /* renamed from: i  reason: collision with root package name */
    final TextView f24519i;

    /* renamed from: j  reason: collision with root package name */
    final EditText f24520j;

    /* renamed from: k  reason: collision with root package name */
    final ImageButton f24521k;

    /* renamed from: l  reason: collision with root package name */
    final View f24522l;

    /* renamed from: m  reason: collision with root package name */
    final TouchObserverFrameLayout f24523m;

    /* renamed from: n  reason: collision with root package name */
    private final boolean f24524n;

    /* renamed from: o  reason: collision with root package name */
    private final z f24525o;

    /* renamed from: p  reason: collision with root package name */
    private final z2.a f24526p;

    /* renamed from: q  reason: collision with root package name */
    private final Set<b> f24527q;
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    private SearchBar f24528r;

    /* renamed from: s  reason: collision with root package name */
    private int f24529s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f24530t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f24531u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f24532v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f24533w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f24534x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    private TransitionState f24535y;

    /* renamed from: z  reason: collision with root package name */
    private Map<View, Integer> f24536z;

    public static class Behavior extends CoordinatorLayout.c<SearchView> {
        public Behavior() {
        }

        public Behavior(@NonNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        /* renamed from: J */
        public boolean l(@NonNull CoordinatorLayout coordinatorLayout, @NonNull SearchView searchView, @NonNull View view) {
            if (searchView.v() || !(view instanceof SearchBar)) {
                return false;
            }
            searchView.setupWithSearchBar((SearchBar) view);
            return false;
        }
    }

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: c  reason: collision with root package name */
        String f24537c;

        /* renamed from: d  reason: collision with root package name */
        int f24538d;

        class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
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

        public SavedState(Parcel parcel, @Nullable ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f24537c = parcel.readString();
            this.f24538d = parcel.readInt();
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f24537c);
            parcel.writeInt(this.f24538d);
        }
    }

    public enum TransitionState {
        HIDING,
        HIDDEN,
        SHOWING,
        SHOWN
    }

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            SearchView.this.f24521k.setVisibility(charSequence.length() > 0 ? 0 : 8);
        }
    }

    public interface b {
        void a(@NonNull SearchView searchView, @NonNull TransitionState transitionState, @NonNull TransitionState transitionState2);
    }

    public SearchView(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public SearchView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, a.c.materialSearchViewStyle);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public SearchView(@androidx.annotation.NonNull android.content.Context r9, @androidx.annotation.Nullable android.util.AttributeSet r10, int r11) {
        /*
            r8 = this;
            int r4 = C
            android.content.Context r9 = d3.a.c(r9, r10, r11, r4)
            r8.<init>(r9, r10, r11)
            java.util.LinkedHashSet r9 = new java.util.LinkedHashSet
            r9.<init>()
            r8.f24527q = r9
            r9 = 16
            r8.f24529s = r9
            com.google.android.material.search.SearchView$TransitionState r9 = com.google.android.material.search.SearchView.TransitionState.HIDDEN
            r8.f24535y = r9
            android.content.Context r9 = r8.getContext()
            int[] r2 = v2.a.o.SearchView
            r6 = 0
            int[] r5 = new int[r6]
            r0 = r9
            r1 = r10
            r3 = r11
            android.content.res.TypedArray r10 = com.google.android.material.internal.b0.k(r0, r1, r2, r3, r4, r5)
            int r11 = v2.a.o.SearchView_headerLayout
            r0 = -1
            int r11 = r10.getResourceId(r11, r0)
            int r1 = v2.a.o.SearchView_android_textAppearance
            int r0 = r10.getResourceId(r1, r0)
            int r1 = v2.a.o.SearchView_android_text
            java.lang.String r1 = r10.getString(r1)
            int r2 = v2.a.o.SearchView_android_hint
            java.lang.String r2 = r10.getString(r2)
            int r3 = v2.a.o.SearchView_searchPrefixText
            java.lang.String r3 = r10.getString(r3)
            int r4 = v2.a.o.SearchView_useDrawerArrowDrawable
            boolean r4 = r10.getBoolean(r4, r6)
            int r5 = v2.a.o.SearchView_animateNavigationIcon
            r7 = 1
            boolean r5 = r10.getBoolean(r5, r7)
            r8.f24530t = r5
            int r5 = v2.a.o.SearchView_animateMenuItems
            boolean r5 = r10.getBoolean(r5, r7)
            r8.f24531u = r5
            int r5 = v2.a.o.SearchView_hideNavigationIcon
            boolean r5 = r10.getBoolean(r5, r6)
            int r6 = v2.a.o.SearchView_autoShowKeyboard
            boolean r6 = r10.getBoolean(r6, r7)
            r8.f24532v = r6
            r10.recycle()
            android.view.LayoutInflater r10 = android.view.LayoutInflater.from(r9)
            int r6 = v2.a.k.mtrl_search_view
            r10.inflate(r6, r8)
            r8.f24524n = r7
            int r10 = v2.a.h.search_view_scrim
            android.view.View r10 = r8.findViewById(r10)
            r8.f24511a = r10
            int r10 = v2.a.h.search_view_root
            android.view.View r10 = r8.findViewById(r10)
            com.google.android.material.internal.ClippableRoundedCornerLayout r10 = (com.google.android.material.internal.ClippableRoundedCornerLayout) r10
            r8.f24512b = r10
            int r10 = v2.a.h.search_view_background
            android.view.View r10 = r8.findViewById(r10)
            r8.f24513c = r10
            int r10 = v2.a.h.search_view_status_bar_spacer
            android.view.View r10 = r8.findViewById(r10)
            r8.f24514d = r10
            int r10 = v2.a.h.search_view_header_container
            android.view.View r10 = r8.findViewById(r10)
            android.widget.FrameLayout r10 = (android.widget.FrameLayout) r10
            r8.f24515e = r10
            int r10 = v2.a.h.search_view_toolbar_container
            android.view.View r10 = r8.findViewById(r10)
            android.widget.FrameLayout r10 = (android.widget.FrameLayout) r10
            r8.f24516f = r10
            int r10 = v2.a.h.search_view_toolbar
            android.view.View r10 = r8.findViewById(r10)
            com.google.android.material.appbar.MaterialToolbar r10 = (com.google.android.material.appbar.MaterialToolbar) r10
            r8.f24517g = r10
            int r10 = v2.a.h.search_view_dummy_toolbar
            android.view.View r10 = r8.findViewById(r10)
            androidx.appcompat.widget.Toolbar r10 = (androidx.appcompat.widget.Toolbar) r10
            r8.f24518h = r10
            int r10 = v2.a.h.search_view_search_prefix
            android.view.View r10 = r8.findViewById(r10)
            android.widget.TextView r10 = (android.widget.TextView) r10
            r8.f24519i = r10
            int r10 = v2.a.h.search_view_edit_text
            android.view.View r10 = r8.findViewById(r10)
            android.widget.EditText r10 = (android.widget.EditText) r10
            r8.f24520j = r10
            int r10 = v2.a.h.search_view_clear_button
            android.view.View r10 = r8.findViewById(r10)
            android.widget.ImageButton r10 = (android.widget.ImageButton) r10
            r8.f24521k = r10
            int r10 = v2.a.h.search_view_divider
            android.view.View r10 = r8.findViewById(r10)
            r8.f24522l = r10
            int r10 = v2.a.h.search_view_content_container
            android.view.View r10 = r8.findViewById(r10)
            com.google.android.material.internal.TouchObserverFrameLayout r10 = (com.google.android.material.internal.TouchObserverFrameLayout) r10
            r8.f24523m = r10
            com.google.android.material.search.z r10 = new com.google.android.material.search.z
            r10.<init>(r8)
            r8.f24525o = r10
            z2.a r10 = new z2.a
            r10.<init>(r9)
            r8.f24526p = r10
            r8.U()
            r8.O()
            r8.setUpHeaderLayout(r11)
            r8.setSearchPrefixText(r3)
            r8.S(r0, r1, r2)
            r8.N(r4, r5)
            r8.P()
            r8.Q()
            r8.T()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.search.SearchView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A(View view) {
        if (this.A == null) {
            this.A = new c();
        }
        if (!this.A.b(d.b("com/google/android/material/search/SearchView", "lambda$setUpBackButton$1", new Object[]{view}))) {
            o();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B(View view) {
        if (this.A == null) {
            this.A = new c();
        }
        if (!this.A.b(d.b("com/google/android/material/search/SearchView", "lambda$setUpClearButton$2", new Object[]{view}))) {
            n();
            M();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean C(View view, MotionEvent motionEvent) {
        if (!q()) {
            return false;
        }
        m();
        return false;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ WindowInsetsCompat D(ViewGroup.MarginLayoutParams marginLayoutParams, int i10, int i11, View view, WindowInsetsCompat windowInsetsCompat) {
        marginLayoutParams.leftMargin = i10 + windowInsetsCompat.p();
        marginLayoutParams.rightMargin = i11 + windowInsetsCompat.q();
        return windowInsetsCompat;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean E(View view, MotionEvent motionEvent) {
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WindowInsetsCompat F(View view, WindowInsetsCompat windowInsetsCompat) {
        int r10 = windowInsetsCompat.r();
        setUpStatusBarSpacer(r10);
        if (!this.f24534x) {
            setStatusBarSpacerEnabledInternal(r10 > 0);
        }
        return windowInsetsCompat;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ WindowInsetsCompat G(View view, WindowInsetsCompat windowInsetsCompat, j0.f fVar) {
        boolean q10 = j0.q(this.f24517g);
        this.f24517g.setPadding((q10 ? fVar.f24127c : fVar.f24125a) + windowInsetsCompat.p(), fVar.f24126b, (q10 ? fVar.f24125a : fVar.f24127c) + windowInsetsCompat.q(), fVar.f24128d);
        return windowInsetsCompat;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H(View view) {
        if (this.A == null) {
            this.A = new c();
        }
        if (!this.A.b(d.b("com/google/android/material/search/SearchView", "lambda$setupWithSearchBar$7", new Object[]{view}))) {
            X();
        }
    }

    private void N(boolean z10, boolean z11) {
        if (z11) {
            this.f24517g.setNavigationIcon((Drawable) null);
            return;
        }
        this.f24517g.setNavigationOnClickListener(new l(this));
        if (z10) {
            DrawerArrowDrawable drawerArrowDrawable = new DrawerArrowDrawable(getContext());
            drawerArrowDrawable.p(n.d(this, a.c.colorOnSurface));
            this.f24517g.setNavigationIcon(drawerArrowDrawable);
        }
    }

    private void O() {
        setUpBackgroundViewElevationOverlay(getOverlayElevation());
    }

    private void P() {
        this.f24521k.setOnClickListener(new q(this));
        this.f24520j.addTextChangedListener(new a());
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void Q() {
        this.f24523m.setOnTouchListener(new j(this));
    }

    private void R() {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f24522l.getLayoutParams();
        ViewCompat.a2(this.f24522l, new m(marginLayoutParams, marginLayoutParams.leftMargin, marginLayoutParams.rightMargin));
    }

    private void S(@StyleRes int i10, String str, String str2) {
        if (i10 != -1) {
            TextViewCompat.E(this.f24520j, i10);
        }
        this.f24520j.setText(str);
        this.f24520j.setHint(str2);
    }

    private void T() {
        W();
        R();
        V();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void U() {
        this.f24512b.setOnTouchListener(new k());
    }

    private void V() {
        setUpStatusBarSpacer(getStatusBarHeight());
        ViewCompat.a2(this.f24514d, new n(this));
    }

    private void W() {
        j0.f(this.f24517g, new r(this));
    }

    @SuppressLint({"InlinedApi"})
    private void Y(ViewGroup viewGroup, boolean z10) {
        int i10;
        for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
            View childAt = viewGroup.getChildAt(i11);
            if (childAt != this) {
                if (childAt.findViewById(this.f24512b.getId()) != null) {
                    Y((ViewGroup) childAt, z10);
                } else {
                    Map<View, Integer> map = this.f24536z;
                    if (z10) {
                        map.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        i10 = 4;
                    } else if (map != null && map.containsKey(childAt)) {
                        i10 = this.f24536z.get(childAt).intValue();
                    }
                    ViewCompat.R1(childAt, i10);
                }
            }
        }
    }

    private void Z() {
        MaterialToolbar materialToolbar = this.f24517g;
        if (materialToolbar != null && !u(materialToolbar)) {
            int i10 = a.g.ic_arrow_back_black_24;
            if (this.f24528r == null) {
                this.f24517g.setNavigationIcon(i10);
                return;
            }
            Drawable r10 = androidx.core.graphics.drawable.d.r(e.a.b(getContext(), i10).mutate());
            if (this.f24517g.getNavigationIconTint() != null) {
                androidx.core.graphics.drawable.d.n(r10, this.f24517g.getNavigationIconTint().intValue());
            }
            this.f24517g.setNavigationIcon(new h(this.f24528r.getNavigationIcon(), r10));
            a0();
        }
    }

    private void a0() {
        ImageButton e10 = c0.e(this.f24517g);
        if (e10 != null) {
            int i10 = this.f24512b.getVisibility() == 0 ? 1 : 0;
            Drawable q10 = androidx.core.graphics.drawable.d.q(e10.getDrawable());
            if (q10 instanceof DrawerArrowDrawable) {
                ((DrawerArrowDrawable) q10).setProgress((float) i10);
            }
            if (q10 instanceof h) {
                ((h) q10).a((float) i10);
            }
        }
    }

    @Nullable
    private Window getActivityWindow() {
        Activity a10 = com.google.android.material.internal.c.a(getContext());
        if (a10 == null) {
            return null;
        }
        return a10.getWindow();
    }

    private float getOverlayElevation() {
        SearchBar searchBar = this.f24528r;
        return searchBar != null ? searchBar.getCompatElevation() : getResources().getDimension(a.f.m3_searchview_elevation);
    }

    @Px
    private int getStatusBarHeight() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", AppPlatform.ANDROID);
        if (identifier > 0) {
            return getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    private void setStatusBarSpacerEnabledInternal(boolean z10) {
        this.f24514d.setVisibility(z10 ? 0 : 8);
    }

    private void setUpBackgroundViewElevationOverlay(float f10) {
        z2.a aVar = this.f24526p;
        if (aVar != null && this.f24513c != null) {
            this.f24513c.setBackgroundColor(aVar.g(f10));
        }
    }

    private void setUpHeaderLayout(int i10) {
        if (i10 != -1) {
            k(LayoutInflater.from(getContext()).inflate(i10, this.f24515e, false));
        }
    }

    private void setUpStatusBarSpacer(@Px int i10) {
        if (this.f24514d.getLayoutParams().height != i10) {
            this.f24514d.getLayoutParams().height = i10;
            this.f24514d.requestLayout();
        }
    }

    private boolean u(@NonNull Toolbar toolbar) {
        return androidx.core.graphics.drawable.d.q(toolbar.getNavigationIcon()) instanceof DrawerArrowDrawable;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y() {
        this.f24520j.clearFocus();
        SearchBar searchBar = this.f24528r;
        if (searchBar != null) {
            searchBar.requestFocus();
        }
        j0.p(this.f24520j, this.f24533w);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z() {
        if (this.f24520j.requestFocus()) {
            this.f24520j.sendAccessibilityEvent(8);
        }
        j0.y(this.f24520j, this.f24533w);
    }

    public void I() {
        this.f24515e.removeAllViews();
        this.f24515e.setVisibility(8);
    }

    public void J(@NonNull View view) {
        this.f24515e.removeView(view);
        if (this.f24515e.getChildCount() == 0) {
            this.f24515e.setVisibility(8);
        }
    }

    public void K(@NonNull b bVar) {
        this.f24527q.remove(bVar);
    }

    public void L() {
        this.f24520j.postDelayed(new o(this), B);
    }

    /* access modifiers changed from: package-private */
    public void M() {
        if (this.f24532v) {
            L();
        }
    }

    public void X() {
        if (!this.f24535y.equals(TransitionState.SHOWN) && !this.f24535y.equals(TransitionState.SHOWING)) {
            this.f24525o.V();
            setModalForAccessibility(true);
        }
    }

    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (this.f24524n) {
            this.f24523m.addView(view, i10, layoutParams);
        } else {
            super.addView(view, i10, layoutParams);
        }
    }

    public void b0() {
        Window activityWindow = getActivityWindow();
        if (activityWindow != null) {
            this.f24529s = activityWindow.getAttributes().softInputMode;
        }
    }

    @NonNull
    public CoordinatorLayout.c<SearchView> getBehavior() {
        return new Behavior();
    }

    @NonNull
    public TransitionState getCurrentTransitionState() {
        return this.f24535y;
    }

    @NonNull
    public EditText getEditText() {
        return this.f24520j;
    }

    @Nullable
    public CharSequence getHint() {
        return this.f24520j.getHint();
    }

    @NonNull
    public TextView getSearchPrefix() {
        return this.f24519i;
    }

    @Nullable
    public CharSequence getSearchPrefixText() {
        return this.f24519i.getText();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public int getSoftInputMode() {
        return this.f24529s;
    }

    @SuppressLint({"KotlinPropertyAccess"})
    @Nullable
    public Editable getText() {
        return this.f24520j.getText();
    }

    @NonNull
    public Toolbar getToolbar() {
        return this.f24517g;
    }

    public void k(@NonNull View view) {
        this.f24515e.addView(view);
        this.f24515e.setVisibility(0);
    }

    public void l(@NonNull b bVar) {
        this.f24527q.add(bVar);
    }

    public void m() {
        this.f24520j.post(new s(this));
    }

    public void n() {
        this.f24520j.setText("");
    }

    public void o() {
        if (!this.f24535y.equals(TransitionState.HIDDEN) && !this.f24535y.equals(TransitionState.HIDING)) {
            this.f24525o.J();
            setModalForAccessibility(false);
        }
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        j.e(this);
    }

    /* access modifiers changed from: protected */
    public void onFinishInflate() {
        super.onFinishInflate();
        b0();
    }

    /* access modifiers changed from: protected */
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.b());
        setText((CharSequence) savedState.f24537c);
        setVisible(savedState.f24538d == 0);
    }

    /* access modifiers changed from: protected */
    @NonNull
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Editable text = getText();
        savedState.f24537c = text == null ? null : text.toString();
        savedState.f24538d = this.f24512b.getVisibility();
        return savedState;
    }

    public void p(@MenuRes int i10) {
        this.f24517g.x(i10);
    }

    /* access modifiers changed from: package-private */
    public boolean q() {
        return this.f24529s == 48;
    }

    public boolean r() {
        return this.f24530t;
    }

    public boolean s() {
        return this.f24532v;
    }

    public void setAnimatedNavigationIcon(boolean z10) {
        this.f24530t = z10;
    }

    public void setAutoShowKeyboard(boolean z10) {
        this.f24532v = z10;
    }

    @RequiresApi(21)
    public void setElevation(float f10) {
        super.setElevation(f10);
        setUpBackgroundViewElevationOverlay(f10);
    }

    public void setHint(@StringRes int i10) {
        this.f24520j.setHint(i10);
    }

    public void setHint(@Nullable CharSequence charSequence) {
        this.f24520j.setHint(charSequence);
    }

    public void setMenuItemsAnimated(boolean z10) {
        this.f24531u = z10;
    }

    public void setModalForAccessibility(boolean z10) {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        if (z10) {
            this.f24536z = new HashMap(viewGroup.getChildCount());
        }
        Y(viewGroup, z10);
        if (!z10) {
            this.f24536z = null;
        }
    }

    public void setOnMenuItemClickListener(@Nullable Toolbar.h hVar) {
        this.f24517g.setOnMenuItemClickListener(hVar);
    }

    public void setSearchPrefixText(@Nullable CharSequence charSequence) {
        this.f24519i.setText(charSequence);
        this.f24519i.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setStatusBarSpacerEnabled(boolean z10) {
        this.f24534x = true;
        setStatusBarSpacerEnabledInternal(z10);
    }

    public void setText(@StringRes int i10) {
        this.f24520j.setText(i10);
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public void setText(@Nullable CharSequence charSequence) {
        this.f24520j.setText(charSequence);
    }

    public void setToolbarTouchscreenBlocksFocus(boolean z10) {
        this.f24517g.setTouchscreenBlocksFocus(z10);
    }

    /* access modifiers changed from: package-private */
    public void setTransitionState(@NonNull TransitionState transitionState) {
        if (!this.f24535y.equals(transitionState)) {
            TransitionState transitionState2 = this.f24535y;
            this.f24535y = transitionState;
            for (b a10 : new LinkedHashSet(this.f24527q)) {
                a10.a(this, transitionState2, transitionState);
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void setUseWindowInsetsController(boolean z10) {
        this.f24533w = z10;
    }

    public void setVisible(boolean z10) {
        int i10 = 0;
        boolean z11 = this.f24512b.getVisibility() == 0;
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = this.f24512b;
        if (!z10) {
            i10 = 8;
        }
        clippableRoundedCornerLayout.setVisibility(i10);
        a0();
        if (z11 != z10) {
            setModalForAccessibility(z10);
        }
        setTransitionState(z10 ? TransitionState.SHOWN : TransitionState.HIDDEN);
    }

    public void setupWithSearchBar(@Nullable SearchBar searchBar) {
        this.f24528r = searchBar;
        this.f24525o.T(searchBar);
        if (searchBar != null) {
            searchBar.setOnClickListener(new p(this));
        }
        Z();
        O();
    }

    public boolean t() {
        return this.f24531u;
    }

    public boolean v() {
        return this.f24528r != null;
    }

    public boolean w() {
        return this.f24535y.equals(TransitionState.SHOWN) || this.f24535y.equals(TransitionState.SHOWING);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public boolean x() {
        return this.f24533w;
    }
}
