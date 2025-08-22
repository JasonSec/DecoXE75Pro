package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.gms.actions.SearchIntents;
import d.a;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

public class SearchView extends LinearLayoutCompat implements androidx.appcompat.view.c {

    /* renamed from: hd  reason: collision with root package name */
    static final boolean f1221hd = false;

    /* renamed from: id  reason: collision with root package name */
    static final String f1222id = "SearchView";

    /* renamed from: jd  reason: collision with root package name */
    private static final String f1223jd = "nm";

    /* renamed from: kd  reason: collision with root package name */
    static final o f1224kd = (Build.VERSION.SDK_INT < 29 ? new o() : null);
    final SearchAutoComplete B;
    private final View C;
    private final View D;
    private final View E;
    private boolean E3;
    private int E4;
    final ImageView F;
    final ImageView G;
    private CharSequence G5;
    private int G6;
    final ImageView H;
    final ImageView I;
    private final View J;
    private p K;
    private Rect L;
    private Rect M;
    private boolean M3;
    private boolean M4;
    private boolean M5;
    androidx.cursoradapter.widget.a O2;
    private int[] P;
    SearchableInfo P7;
    private final Runnable P9;
    private int[] Q;
    private final ImageView S;
    private CharSequence S4;
    private Bundle S7;
    private m V1;
    private boolean V2;
    private final Drawable W;

    /* renamed from: ad  reason: collision with root package name */
    private final TextView.OnEditorActionListener f1225ad;

    /* renamed from: b1  reason: collision with root package name */
    private final int f1226b1;

    /* renamed from: b2  reason: collision with root package name */
    private l f1227b2;

    /* renamed from: cc  reason: collision with root package name */
    private final WeakHashMap<String, Drawable.ConstantState> f1228cc;

    /* renamed from: dc  reason: collision with root package name */
    private final View.OnClickListener f1229dc;

    /* renamed from: ed  reason: collision with root package name */
    private final AdapterView.OnItemClickListener f1230ed;

    /* renamed from: fd  reason: collision with root package name */
    private final AdapterView.OnItemSelectedListener f1231fd;

    /* renamed from: gd  reason: collision with root package name */
    private TextWatcher f1232gd;

    /* renamed from: i1  reason: collision with root package name */
    private final int f1233i1;

    /* renamed from: i2  reason: collision with root package name */
    View.OnFocusChangeListener f1234i2;

    /* renamed from: pc  reason: collision with root package name */
    View.OnKeyListener f1235pc;

    /* renamed from: sa  reason: collision with root package name */
    private Runnable f1236sa;

    /* renamed from: v1  reason: collision with root package name */
    private final Intent f1237v1;

    /* renamed from: v2  reason: collision with root package name */
    private n f1238v2;

    /* renamed from: w2  reason: collision with root package name */
    private View.OnClickListener f1239w2;

    /* renamed from: w3  reason: collision with root package name */
    private CharSequence f1240w3;

    /* renamed from: x1  reason: collision with root package name */
    private final Intent f1241x1;

    /* renamed from: x2  reason: collision with root package name */
    private boolean f1242x2;

    /* renamed from: y1  reason: collision with root package name */
    private final CharSequence f1243y1;

    /* renamed from: y2  reason: collision with root package name */
    private boolean f1244y2;

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: c  reason: collision with root package name */
        boolean f1245c;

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

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1245c = ((Boolean) parcel.readValue((ClassLoader) null)).booleanValue();
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f1245c + "}";
        }

        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeValue(Boolean.valueOf(this.f1245c));
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static class SearchAutoComplete extends AppCompatAutoCompleteTextView {

        /* renamed from: e  reason: collision with root package name */
        private int f1246e;

        /* renamed from: f  reason: collision with root package name */
        private SearchView f1247f;

        /* renamed from: g  reason: collision with root package name */
        private boolean f1248g;

        /* renamed from: h  reason: collision with root package name */
        final Runnable f1249h;

        class a implements Runnable {
            a() {
            }

            public void run() {
                SearchAutoComplete.this.e();
            }
        }

        public SearchAutoComplete(Context context) {
            this(context, (AttributeSet) null);
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, a.b.autoCompleteTextViewStyle);
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i10) {
            super(context, attributeSet, i10);
            this.f1249h = new a();
            this.f1246e = getThreshold();
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i10 = configuration.screenWidthDp;
            int i11 = configuration.screenHeightDp;
            if (i10 >= 960 && i11 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i10 < 600) {
                return (i10 < 640 || i11 < 480) ? 160 : 192;
            }
            return 192;
        }

        /* access modifiers changed from: package-private */
        public void c() {
            if (Build.VERSION.SDK_INT >= 29) {
                k.b(this, 1);
                if (enoughToFilter()) {
                    showDropDown();
                    return;
                }
                return;
            }
            SearchView.f1224kd.c(this);
        }

        /* access modifiers changed from: package-private */
        public boolean d() {
            return TextUtils.getTrimmedLength(getText()) == 0;
        }

        /* access modifiers changed from: package-private */
        public void e() {
            if (this.f1248g) {
                ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this, 0);
                this.f1248g = false;
            }
        }

        public boolean enoughToFilter() {
            return this.f1246e <= 0 || super.enoughToFilter();
        }

        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f1248g) {
                removeCallbacks(this.f1249h);
                post(this.f1249h);
            }
            return onCreateInputConnection;
        }

        /* access modifiers changed from: protected */
        public void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, (float) getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        /* access modifiers changed from: protected */
        public void onFocusChanged(boolean z10, int i10, Rect rect) {
            super.onFocusChanged(z10, i10, rect);
            this.f1247f.f0();
        }

        public boolean onKeyPreIme(int i10, KeyEvent keyEvent) {
            if (i10 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                } else if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f1247f.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i10, keyEvent);
        }

        public void onWindowFocusChanged(boolean z10) {
            super.onWindowFocusChanged(z10);
            if (z10 && this.f1247f.hasFocus() && getVisibility() == 0) {
                this.f1248g = true;
                if (SearchView.Q(getContext())) {
                    c();
                }
            }
        }

        public void performCompletion() {
        }

        /* access modifiers changed from: protected */
        public void replaceText(CharSequence charSequence) {
        }

        /* access modifiers changed from: package-private */
        public void setImeVisibility(boolean z10) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (!z10) {
                this.f1248g = false;
                removeCallbacks(this.f1249h);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else if (inputMethodManager.isActive(this)) {
                this.f1248g = false;
                removeCallbacks(this.f1249h);
                inputMethodManager.showSoftInput(this, 0);
            } else {
                this.f1248g = true;
            }
        }

        /* access modifiers changed from: package-private */
        public void setSearchView(SearchView searchView) {
            this.f1247f = searchView;
        }

        public void setThreshold(int i10) {
            super.setThreshold(i10);
            this.f1246e = i10;
        }
    }

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            SearchView.this.e0(charSequence);
        }
    }

    class b implements Runnable {
        b() {
        }

        public void run() {
            SearchView.this.k0();
        }
    }

    class c implements Runnable {
        c() {
        }

        public void run() {
            androidx.cursoradapter.widget.a aVar = SearchView.this.O2;
            if (aVar instanceof y0) {
                aVar.b((Cursor) null);
            }
        }
    }

    class d implements View.OnFocusChangeListener {
        d() {
        }

        public void onFocusChange(View view, boolean z10) {
            SearchView searchView = SearchView.this;
            View.OnFocusChangeListener onFocusChangeListener = searchView.f1234i2;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(searchView, z10);
            }
        }
    }

    class e implements View.OnLayoutChangeListener {
        e() {
        }

        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            SearchView.this.E();
        }
    }

    class f implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        private sb.c f1257b;

        f() {
        }

        public void onClick(View view) {
            if (this.f1257b == null) {
                this.f1257b = new sb.c();
            }
            if (!this.f1257b.b(sb.d.b("androidx/appcompat/widget/SearchView$5", "onClick", new Object[]{view}))) {
                SearchView searchView = SearchView.this;
                if (view == searchView.F) {
                    searchView.b0();
                } else if (view == searchView.H) {
                    searchView.X();
                } else if (view == searchView.G) {
                    searchView.c0();
                } else if (view == searchView.I) {
                    searchView.g0();
                } else if (view == searchView.B) {
                    searchView.K();
                }
            }
        }
    }

    class g implements View.OnKeyListener {
        g() {
        }

        public boolean onKey(View view, int i10, KeyEvent keyEvent) {
            SearchView searchView = SearchView.this;
            if (searchView.P7 == null) {
                return false;
            }
            if (searchView.B.isPopupShowing() && SearchView.this.B.getListSelection() != -1) {
                return SearchView.this.d0(view, i10, keyEvent);
            }
            if (SearchView.this.B.d() || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i10 != 66) {
                return false;
            }
            view.cancelLongPress();
            SearchView searchView2 = SearchView.this;
            searchView2.V(0, (String) null, searchView2.B.getText().toString());
            return true;
        }
    }

    class h implements TextView.OnEditorActionListener {
        h() {
        }

        public boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
            SearchView.this.c0();
            return true;
        }
    }

    class i implements AdapterView.OnItemClickListener {
        i() {
        }

        public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            SearchView.this.Y(i10, 0, (String) null);
        }
    }

    class j implements AdapterView.OnItemSelectedListener {
        j() {
        }

        public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
            SearchView.this.Z(i10);
        }

        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    @RequiresApi(29)
    static class k {
        private k() {
        }

        @DoNotInline
        static void a(AutoCompleteTextView autoCompleteTextView) {
            autoCompleteTextView.refreshAutoCompleteResults();
        }

        @DoNotInline
        static void b(SearchAutoComplete searchAutoComplete, int i10) {
            searchAutoComplete.setInputMethodMode(i10);
        }
    }

    public interface l {
        boolean a();
    }

    public interface m {
        boolean onQueryTextChange(String str);

        boolean onQueryTextSubmit(String str);
    }

    public interface n {
        boolean onSuggestionClick(int i10);

        boolean onSuggestionSelect(int i10);
    }

    private static class o {

        /* renamed from: a  reason: collision with root package name */
        private Method f1262a = null;

        /* renamed from: b  reason: collision with root package name */
        private Method f1263b = null;

        /* renamed from: c  reason: collision with root package name */
        private Method f1264c = null;

        @SuppressLint({"DiscouragedPrivateApi", "SoonBlockedPrivateApi"})
        o() {
            Class<AutoCompleteTextView> cls = AutoCompleteTextView.class;
            d();
            try {
                Method declaredMethod = cls.getDeclaredMethod("doBeforeTextChanged", new Class[0]);
                this.f1262a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = cls.getDeclaredMethod("doAfterTextChanged", new Class[0]);
                this.f1263b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = cls.getMethod("ensureImeVisible", new Class[]{Boolean.TYPE});
                this.f1264c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
        }

        private static void d() {
            if (Build.VERSION.SDK_INT >= 29) {
                throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
            }
        }

        /* access modifiers changed from: package-private */
        public void a(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f1263b;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, new Object[0]);
                } catch (Exception unused) {
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void b(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f1262a;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, new Object[0]);
                } catch (Exception unused) {
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void c(AutoCompleteTextView autoCompleteTextView) {
            d();
            Method method = this.f1264c;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, new Object[]{Boolean.TRUE});
                } catch (Exception unused) {
                }
            }
        }
    }

    private static class p extends TouchDelegate {

        /* renamed from: a  reason: collision with root package name */
        private final View f1265a;

        /* renamed from: b  reason: collision with root package name */
        private final Rect f1266b = new Rect();

        /* renamed from: c  reason: collision with root package name */
        private final Rect f1267c = new Rect();

        /* renamed from: d  reason: collision with root package name */
        private final Rect f1268d = new Rect();

        /* renamed from: e  reason: collision with root package name */
        private final int f1269e;

        /* renamed from: f  reason: collision with root package name */
        private boolean f1270f;

        public p(Rect rect, Rect rect2, View view) {
            super(rect, view);
            this.f1269e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            a(rect, rect2);
            this.f1265a = view;
        }

        public void a(Rect rect, Rect rect2) {
            this.f1266b.set(rect);
            this.f1268d.set(rect);
            Rect rect3 = this.f1268d;
            int i10 = this.f1269e;
            rect3.inset(-i10, -i10);
            this.f1267c.set(rect2);
        }

        /* JADX WARNING: Removed duplicated region for block: B:18:0x0043  */
        /* JADX WARNING: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean onTouchEvent(android.view.MotionEvent r9) {
            /*
                r8 = this;
                float r0 = r9.getX()
                int r0 = (int) r0
                float r1 = r9.getY()
                int r1 = (int) r1
                int r2 = r9.getAction()
                r3 = 2
                r4 = 0
                r5 = 1
                if (r2 == 0) goto L_0x0033
                if (r2 == r5) goto L_0x0020
                if (r2 == r3) goto L_0x0020
                r6 = 3
                if (r2 == r6) goto L_0x001b
                goto L_0x003f
            L_0x001b:
                boolean r2 = r8.f1270f
                r8.f1270f = r4
                goto L_0x002f
            L_0x0020:
                boolean r2 = r8.f1270f
                if (r2 == 0) goto L_0x002f
                android.graphics.Rect r6 = r8.f1268d
                boolean r6 = r6.contains(r0, r1)
                if (r6 != 0) goto L_0x002f
                r5 = r2
                r2 = r4
                goto L_0x0041
            L_0x002f:
                r7 = r5
                r5 = r2
                r2 = r7
                goto L_0x0041
            L_0x0033:
                android.graphics.Rect r2 = r8.f1266b
                boolean r2 = r2.contains(r0, r1)
                if (r2 == 0) goto L_0x003f
                r8.f1270f = r5
                r2 = r5
                goto L_0x0041
            L_0x003f:
                r2 = r5
                r5 = r4
            L_0x0041:
                if (r5 == 0) goto L_0x0070
                if (r2 == 0) goto L_0x005d
                android.graphics.Rect r2 = r8.f1267c
                boolean r2 = r2.contains(r0, r1)
                if (r2 != 0) goto L_0x005d
                android.view.View r0 = r8.f1265a
                int r0 = r0.getWidth()
                int r0 = r0 / r3
                float r0 = (float) r0
                android.view.View r1 = r8.f1265a
                int r1 = r1.getHeight()
                int r1 = r1 / r3
                goto L_0x0066
            L_0x005d:
                android.graphics.Rect r2 = r8.f1267c
                int r3 = r2.left
                int r0 = r0 - r3
                float r0 = (float) r0
                int r2 = r2.top
                int r1 = r1 - r2
            L_0x0066:
                float r1 = (float) r1
                r9.setLocation(r0, r1)
                android.view.View r0 = r8.f1265a
                boolean r4 = r0.dispatchTouchEvent(r9)
            L_0x0070:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SearchView.p.onTouchEvent(android.view.MotionEvent):boolean");
        }
    }

    public SearchView(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public SearchView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, a.b.searchViewStyle);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SearchView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.L = new Rect();
        this.M = new Rect();
        this.P = new int[2];
        this.Q = new int[2];
        this.P9 = new b();
        this.f1236sa = new c();
        this.f1228cc = new WeakHashMap<>();
        f fVar = new f();
        this.f1229dc = fVar;
        this.f1235pc = new g();
        h hVar = new h();
        this.f1225ad = hVar;
        i iVar = new i();
        this.f1230ed = iVar;
        j jVar = new j();
        this.f1231fd = jVar;
        this.f1232gd = new a();
        int[] iArr = a.m.SearchView;
        AttributeSet attributeSet2 = attributeSet;
        int i11 = i10;
        e1 G2 = e1.G(context, attributeSet2, iArr, i11, 0);
        ViewCompat.z1(this, context, iArr, attributeSet2, G2.B(), i11, 0);
        LayoutInflater.from(context).inflate(G2.u(a.m.SearchView_layout, a.j.abc_search_view), this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(a.g.search_src_text);
        this.B = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.C = findViewById(a.g.search_edit_frame);
        View findViewById = findViewById(a.g.search_plate);
        this.D = findViewById;
        View findViewById2 = findViewById(a.g.submit_area);
        this.E = findViewById2;
        ImageView imageView = (ImageView) findViewById(a.g.search_button);
        this.F = imageView;
        ImageView imageView2 = (ImageView) findViewById(a.g.search_go_btn);
        this.G = imageView2;
        ImageView imageView3 = (ImageView) findViewById(a.g.search_close_btn);
        this.H = imageView3;
        ImageView imageView4 = (ImageView) findViewById(a.g.search_voice_btn);
        this.I = imageView4;
        ImageView imageView5 = (ImageView) findViewById(a.g.search_mag_icon);
        this.S = imageView5;
        ViewCompat.I1(findViewById, G2.h(a.m.SearchView_queryBackground));
        ViewCompat.I1(findViewById2, G2.h(a.m.SearchView_submitBackground));
        int i12 = a.m.SearchView_searchIcon;
        imageView.setImageDrawable(G2.h(i12));
        imageView2.setImageDrawable(G2.h(a.m.SearchView_goIcon));
        imageView3.setImageDrawable(G2.h(a.m.SearchView_closeIcon));
        imageView4.setImageDrawable(G2.h(a.m.SearchView_voiceIcon));
        imageView5.setImageDrawable(G2.h(i12));
        this.W = G2.h(a.m.SearchView_searchHintIcon);
        j1.a(imageView, getResources().getString(a.k.abc_searchview_description_search));
        this.f1226b1 = G2.u(a.m.SearchView_suggestionRowLayout, a.j.abc_search_dropdown_item_icons_2line);
        this.f1233i1 = G2.u(a.m.SearchView_commitIcon, 0);
        imageView.setOnClickListener(fVar);
        imageView3.setOnClickListener(fVar);
        imageView2.setOnClickListener(fVar);
        imageView4.setOnClickListener(fVar);
        searchAutoComplete.setOnClickListener(fVar);
        searchAutoComplete.addTextChangedListener(this.f1232gd);
        searchAutoComplete.setOnEditorActionListener(hVar);
        searchAutoComplete.setOnItemClickListener(iVar);
        searchAutoComplete.setOnItemSelectedListener(jVar);
        searchAutoComplete.setOnKeyListener(this.f1235pc);
        searchAutoComplete.setOnFocusChangeListener(new d());
        setIconifiedByDefault(G2.a(a.m.SearchView_iconifiedByDefault, true));
        int g10 = G2.g(a.m.SearchView_android_maxWidth, -1);
        if (g10 != -1) {
            setMaxWidth(g10);
        }
        this.f1243y1 = G2.x(a.m.SearchView_defaultQueryHint);
        this.f1240w3 = G2.x(a.m.SearchView_queryHint);
        int o10 = G2.o(a.m.SearchView_android_imeOptions, -1);
        if (o10 != -1) {
            setImeOptions(o10);
        }
        int o11 = G2.o(a.m.SearchView_android_inputType, -1);
        if (o11 != -1) {
            setInputType(o11);
        }
        setFocusable(G2.a(a.m.SearchView_android_focusable, true));
        G2.I();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.f1237v1 = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f1241x1 = intent2;
        intent2.addFlags(268435456);
        View findViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.J = findViewById3;
        if (findViewById3 != null) {
            findViewById3.addOnLayoutChangeListener(new e());
        }
        p0(this.f1242x2);
        l0();
    }

    private Intent F(String str, Uri uri, String str2, String str3, int i10, String str4) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.G5);
        if (str3 != null) {
            intent.putExtra(SearchIntents.EXTRA_QUERY, str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.S7;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        if (i10 != 0) {
            intent.putExtra("action_key", i10);
            intent.putExtra("action_msg", str4);
        }
        intent.setComponent(this.P7.getSearchActivity());
        return intent;
    }

    private Intent G(Cursor cursor, int i10, String str) {
        int i11;
        String v10;
        try {
            String v11 = y0.v(cursor, "suggest_intent_action");
            if (v11 == null) {
                v11 = this.P7.getSuggestIntentAction();
            }
            if (v11 == null) {
                v11 = "android.intent.action.SEARCH";
            }
            String str2 = v11;
            String v12 = y0.v(cursor, "suggest_intent_data");
            if (v12 == null) {
                v12 = this.P7.getSuggestIntentData();
            }
            if (!(v12 == null || (v10 = y0.v(cursor, "suggest_intent_data_id")) == null)) {
                v12 = v12 + com.tplink.tpm5.component.more.wan.b.K + Uri.encode(v10);
            }
            return F(str2, v12 == null ? null : Uri.parse(v12), y0.v(cursor, "suggest_intent_extra_data"), y0.v(cursor, "suggest_intent_query"), i10, str);
        } catch (RuntimeException e10) {
            try {
                i11 = cursor.getPosition();
            } catch (RuntimeException unused) {
                i11 = -1;
            }
            Log.w(f1222id, "Search suggestions cursor at row " + i11 + " returned exception.", e10);
            return null;
        }
    }

    private Intent H(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.S7;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String str = null;
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        if (searchActivity != null) {
            str = searchActivity.flattenToShortString();
        }
        intent3.putExtra("calling_package", str);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    private Intent I(Intent intent, SearchableInfo searchableInfo) {
        Intent intent2 = new Intent(intent);
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        intent2.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
        return intent2;
    }

    private void J() {
        this.B.dismissDropDown();
    }

    private void L(View view, Rect rect) {
        view.getLocationInWindow(this.P);
        getLocationInWindow(this.Q);
        int[] iArr = this.P;
        int i10 = iArr[1];
        int[] iArr2 = this.Q;
        int i11 = i10 - iArr2[1];
        int i12 = iArr[0] - iArr2[0];
        rect.set(i12, i11, view.getWidth() + i12, view.getHeight() + i11);
    }

    private CharSequence M(CharSequence charSequence) {
        if (!this.f1242x2 || this.W == null) {
            return charSequence;
        }
        int textSize = (int) (((double) this.B.getTextSize()) * 1.25d);
        this.W.setBounds(0, 0, textSize, textSize);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
        spannableStringBuilder.setSpan(new ImageSpan(this.W), 1, 2, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    private boolean N() {
        SearchableInfo searchableInfo = this.P7;
        if (searchableInfo == null || !searchableInfo.getVoiceSearchEnabled()) {
            return false;
        }
        Intent intent = this.P7.getVoiceSearchLaunchWebSearch() ? this.f1237v1 : this.P7.getVoiceSearchLaunchRecognizer() ? this.f1241x1 : null;
        return (intent == null || getContext().getPackageManager().resolveActivity(intent, 65536) == null) ? false : true;
    }

    static boolean Q(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    private boolean S() {
        return (this.V2 || this.M4) && !P();
    }

    private void U(Intent intent) {
        if (intent != null) {
            try {
                getContext().startActivity(intent);
            } catch (RuntimeException e10) {
                Log.e(f1222id, "Failed launch activity: " + intent, e10);
            }
        }
    }

    private boolean W(int i10, int i11, String str) {
        Cursor d10 = this.O2.d();
        if (d10 == null || !d10.moveToPosition(i10)) {
            return false;
        }
        U(G(d10, i11, str));
        return true;
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(a.e.abc_search_view_preferred_height);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(a.e.abc_search_view_preferred_width);
    }

    private void h0() {
        post(this.P9);
    }

    private void i0(int i10) {
        CharSequence a10;
        Editable text = this.B.getText();
        Cursor d10 = this.O2.d();
        if (d10 != null) {
            if (!d10.moveToPosition(i10) || (a10 = this.O2.a(d10)) == null) {
                setQuery(text);
            } else {
                setQuery(a10);
            }
        }
    }

    private void j0() {
        boolean z10 = true;
        boolean z11 = !TextUtils.isEmpty(this.B.getText());
        int i10 = 0;
        if (!z11 && (!this.f1242x2 || this.M5)) {
            z10 = false;
        }
        ImageView imageView = this.H;
        if (!z10) {
            i10 = 8;
        }
        imageView.setVisibility(i10);
        Drawable drawable = this.H.getDrawable();
        if (drawable != null) {
            drawable.setState(z11 ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    private void l0() {
        CharSequence queryHint = getQueryHint();
        SearchAutoComplete searchAutoComplete = this.B;
        if (queryHint == null) {
            queryHint = "";
        }
        searchAutoComplete.setHint(M(queryHint));
    }

    private void m0() {
        this.B.setThreshold(this.P7.getSuggestThreshold());
        this.B.setImeOptions(this.P7.getImeOptions());
        int inputType = this.P7.getInputType();
        int i10 = 1;
        if ((inputType & 15) == 1) {
            inputType &= -65537;
            if (this.P7.getSuggestAuthority() != null) {
                inputType = inputType | 65536 | 524288;
            }
        }
        this.B.setInputType(inputType);
        androidx.cursoradapter.widget.a aVar = this.O2;
        if (aVar != null) {
            aVar.b((Cursor) null);
        }
        if (this.P7.getSuggestAuthority() != null) {
            y0 y0Var = new y0(getContext(), this, this.P7, this.f1228cc);
            this.O2 = y0Var;
            this.B.setAdapter(y0Var);
            y0 y0Var2 = (y0) this.O2;
            if (this.E3) {
                i10 = 2;
            }
            y0Var2.F(i10);
        }
    }

    private void n0() {
        this.E.setVisibility((!S() || !(this.G.getVisibility() == 0 || this.I.getVisibility() == 0)) ? 8 : 0);
    }

    private void o0(boolean z10) {
        this.G.setVisibility((!this.V2 || !S() || !hasFocus() || (!z10 && this.M4)) ? 8 : 0);
    }

    private void p0(boolean z10) {
        this.f1244y2 = z10;
        int i10 = 0;
        int i11 = z10 ? 0 : 8;
        boolean z11 = !TextUtils.isEmpty(this.B.getText());
        this.F.setVisibility(i11);
        o0(z11);
        this.C.setVisibility(z10 ? 8 : 0);
        if (this.S.getDrawable() == null || this.f1242x2) {
            i10 = 8;
        }
        this.S.setVisibility(i10);
        j0();
        q0(!z11);
        n0();
    }

    private void q0(boolean z10) {
        int i10 = 8;
        if (this.M4 && !P() && z10) {
            this.G.setVisibility(8);
            i10 = 0;
        }
        this.I.setVisibility(i10);
    }

    private void setQuery(CharSequence charSequence) {
        this.B.setText(charSequence);
        this.B.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    /* access modifiers changed from: package-private */
    public void E() {
        if (this.J.getWidth() > 1) {
            Resources resources = getContext().getResources();
            int paddingLeft = this.D.getPaddingLeft();
            Rect rect = new Rect();
            boolean b10 = p1.b(this);
            int dimensionPixelSize = this.f1242x2 ? resources.getDimensionPixelSize(a.e.abc_dropdownitem_icon_width) + resources.getDimensionPixelSize(a.e.abc_dropdownitem_text_padding_left) : 0;
            this.B.getDropDownBackground().getPadding(rect);
            int i10 = rect.left;
            this.B.setDropDownHorizontalOffset(b10 ? -i10 : paddingLeft - (i10 + dimensionPixelSize));
            this.B.setDropDownWidth((((this.J.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
        }
    }

    /* access modifiers changed from: package-private */
    public void K() {
        if (Build.VERSION.SDK_INT >= 29) {
            k.a(this.B);
            return;
        }
        o oVar = f1224kd;
        oVar.b(this.B);
        oVar.a(this.B);
    }

    public boolean O() {
        return this.f1242x2;
    }

    public boolean P() {
        return this.f1244y2;
    }

    public boolean R() {
        return this.E3;
    }

    public boolean T() {
        return this.V2;
    }

    /* access modifiers changed from: package-private */
    public void V(int i10, String str, String str2) {
        getContext().startActivity(F("android.intent.action.SEARCH", (Uri) null, (String) null, str2, i10, str));
    }

    /* access modifiers changed from: package-private */
    public void X() {
        if (!TextUtils.isEmpty(this.B.getText())) {
            this.B.setText("");
            this.B.requestFocus();
            this.B.setImeVisibility(true);
        } else if (this.f1242x2) {
            l lVar = this.f1227b2;
            if (lVar == null || !lVar.a()) {
                clearFocus();
                p0(true);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public boolean Y(int i10, int i11, String str) {
        n nVar = this.f1238v2;
        if (nVar != null && nVar.onSuggestionClick(i10)) {
            return false;
        }
        W(i10, 0, (String) null);
        this.B.setImeVisibility(false);
        J();
        return true;
    }

    /* access modifiers changed from: package-private */
    public boolean Z(int i10) {
        n nVar = this.f1238v2;
        if (nVar != null && nVar.onSuggestionSelect(i10)) {
            return false;
        }
        i0(i10);
        return true;
    }

    /* access modifiers changed from: protected */
    public void a0(@Nullable CharSequence charSequence) {
        setQuery(charSequence);
    }

    public void b() {
        if (!this.M5) {
            this.M5 = true;
            int imeOptions = this.B.getImeOptions();
            this.G6 = imeOptions;
            this.B.setImeOptions(imeOptions | jcifs.ntlmssp.a.f91728w);
            this.B.setText("");
            setIconified(false);
        }
    }

    /* access modifiers changed from: package-private */
    public void b0() {
        p0(false);
        this.B.requestFocus();
        this.B.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f1239w2;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    /* access modifiers changed from: package-private */
    public void c0() {
        Editable text = this.B.getText();
        if (text != null && TextUtils.getTrimmedLength(text) > 0) {
            m mVar = this.V1;
            if (mVar == null || !mVar.onQueryTextSubmit(text.toString())) {
                if (this.P7 != null) {
                    V(0, (String) null, text.toString());
                }
                this.B.setImeVisibility(false);
                J();
            }
        }
    }

    public void clearFocus() {
        this.M3 = true;
        super.clearFocus();
        this.B.clearFocus();
        this.B.setImeVisibility(false);
        this.M3 = false;
    }

    /* access modifiers changed from: package-private */
    public boolean d0(View view, int i10, KeyEvent keyEvent) {
        if (this.P7 != null && this.O2 != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
            if (i10 == 66 || i10 == 84 || i10 == 61) {
                return Y(this.B.getListSelection(), 0, (String) null);
            }
            if (i10 == 21 || i10 == 22) {
                this.B.setSelection(i10 == 21 ? 0 : this.B.length());
                this.B.setListSelection(0);
                this.B.clearListSelection();
                this.B.c();
                return true;
            } else if (i10 == 19) {
                this.B.getListSelection();
                return false;
            }
        }
        return false;
    }

    public void e() {
        setQuery("", false);
        clearFocus();
        p0(true);
        this.B.setImeOptions(this.G6);
        this.M5 = false;
    }

    /* access modifiers changed from: package-private */
    public void e0(CharSequence charSequence) {
        Editable text = this.B.getText();
        this.G5 = text;
        boolean z10 = !TextUtils.isEmpty(text);
        o0(z10);
        q0(!z10);
        j0();
        n0();
        if (this.V1 != null && !TextUtils.equals(charSequence, this.S4)) {
            this.V1.onQueryTextChange(charSequence.toString());
        }
        this.S4 = charSequence.toString();
    }

    /* access modifiers changed from: package-private */
    public void f0() {
        p0(P());
        h0();
        if (this.B.hasFocus()) {
            K();
        }
    }

    /* access modifiers changed from: package-private */
    public void g0() {
        Intent H2;
        SearchableInfo searchableInfo = this.P7;
        if (searchableInfo != null) {
            try {
                if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                    H2 = I(this.f1237v1, searchableInfo);
                } else if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                    H2 = H(this.f1241x1, searchableInfo);
                } else {
                    return;
                }
                getContext().startActivity(H2);
            } catch (ActivityNotFoundException unused) {
                Log.w(f1222id, "Could not find voice search activity");
            }
        }
    }

    public int getImeOptions() {
        return this.B.getImeOptions();
    }

    public int getInputType() {
        return this.B.getInputType();
    }

    public int getMaxWidth() {
        return this.E4;
    }

    public CharSequence getQuery() {
        return this.B.getText();
    }

    @Nullable
    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f1240w3;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.P7;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.f1243y1 : getContext().getText(this.P7.getHintId());
    }

    /* access modifiers changed from: package-private */
    public int getSuggestionCommitIconResId() {
        return this.f1233i1;
    }

    /* access modifiers changed from: package-private */
    public int getSuggestionRowLayout() {
        return this.f1226b1;
    }

    public androidx.cursoradapter.widget.a getSuggestionsAdapter() {
        return this.O2;
    }

    /* access modifiers changed from: package-private */
    public void k0() {
        int[] iArr = this.B.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.D.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.E.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        removeCallbacks(this.P9);
        post(this.f1236sa);
        super.onDetachedFromWindow();
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            L(this.B, this.L);
            Rect rect = this.M;
            Rect rect2 = this.L;
            rect.set(rect2.left, 0, rect2.right, i13 - i11);
            p pVar = this.K;
            if (pVar == null) {
                p pVar2 = new p(this.M, this.L, this.B);
                this.K = pVar2;
                setTouchDelegate(pVar2);
                return;
            }
            pVar.a(this.M, this.L);
        }
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001f, code lost:
        if (r0 <= 0) goto L_0x0039;
     */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x004b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onMeasure(int r4, int r5) {
        /*
            r3 = this;
            boolean r0 = r3.P()
            if (r0 == 0) goto L_0x000a
            super.onMeasure(r4, r5)
            return
        L_0x000a:
            int r0 = android.view.View.MeasureSpec.getMode(r4)
            int r4 = android.view.View.MeasureSpec.getSize(r4)
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = 1073741824(0x40000000, float:2.0)
            if (r0 == r1) goto L_0x002c
            if (r0 == 0) goto L_0x0022
            if (r0 == r2) goto L_0x001d
            goto L_0x0039
        L_0x001d:
            int r0 = r3.E4
            if (r0 <= 0) goto L_0x0039
            goto L_0x0030
        L_0x0022:
            int r4 = r3.E4
            if (r4 <= 0) goto L_0x0027
            goto L_0x0039
        L_0x0027:
            int r4 = r3.getPreferredWidth()
            goto L_0x0039
        L_0x002c:
            int r0 = r3.E4
            if (r0 <= 0) goto L_0x0031
        L_0x0030:
            goto L_0x0035
        L_0x0031:
            int r0 = r3.getPreferredWidth()
        L_0x0035:
            int r4 = java.lang.Math.min(r0, r4)
        L_0x0039:
            int r0 = android.view.View.MeasureSpec.getMode(r5)
            int r5 = android.view.View.MeasureSpec.getSize(r5)
            if (r0 == r1) goto L_0x004b
            if (r0 == 0) goto L_0x0046
            goto L_0x0053
        L_0x0046:
            int r5 = r3.getPreferredHeight()
            goto L_0x0053
        L_0x004b:
            int r0 = r3.getPreferredHeight()
            int r5 = java.lang.Math.min(r0, r5)
        L_0x0053:
            int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r4, r2)
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r2)
            super.onMeasure(r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SearchView.onMeasure(int, int):void");
    }

    /* access modifiers changed from: protected */
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.b());
        p0(savedState.f1245c);
        requestLayout();
    }

    /* access modifiers changed from: protected */
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f1245c = P();
        return savedState;
    }

    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        h0();
    }

    public boolean requestFocus(int i10, Rect rect) {
        if (this.M3 || !isFocusable()) {
            return false;
        }
        if (P()) {
            return super.requestFocus(i10, rect);
        }
        boolean requestFocus = this.B.requestFocus(i10, rect);
        if (requestFocus) {
            p0(false);
        }
        return requestFocus;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setAppSearchData(Bundle bundle) {
        this.S7 = bundle;
    }

    public void setIconified(boolean z10) {
        if (z10) {
            X();
        } else {
            b0();
        }
    }

    public void setIconifiedByDefault(boolean z10) {
        if (this.f1242x2 != z10) {
            this.f1242x2 = z10;
            p0(z10);
            l0();
        }
    }

    public void setImeOptions(int i10) {
        this.B.setImeOptions(i10);
    }

    public void setInputType(int i10) {
        this.B.setInputType(i10);
    }

    public void setMaxWidth(int i10) {
        this.E4 = i10;
        requestLayout();
    }

    public void setOnCloseListener(l lVar) {
        this.f1227b2 = lVar;
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f1234i2 = onFocusChangeListener;
    }

    public void setOnQueryTextListener(m mVar) {
        this.V1 = mVar;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f1239w2 = onClickListener;
    }

    public void setOnSuggestionListener(n nVar) {
        this.f1238v2 = nVar;
    }

    public void setQuery(CharSequence charSequence, boolean z10) {
        this.B.setText(charSequence);
        if (charSequence != null) {
            SearchAutoComplete searchAutoComplete = this.B;
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.G5 = charSequence;
        }
        if (z10 && !TextUtils.isEmpty(charSequence)) {
            c0();
        }
    }

    public void setQueryHint(@Nullable CharSequence charSequence) {
        this.f1240w3 = charSequence;
        l0();
    }

    public void setQueryRefinementEnabled(boolean z10) {
        this.E3 = z10;
        androidx.cursoradapter.widget.a aVar = this.O2;
        if (aVar instanceof y0) {
            ((y0) aVar).F(z10 ? 2 : 1);
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.P7 = searchableInfo;
        if (searchableInfo != null) {
            m0();
            l0();
        }
        boolean N = N();
        this.M4 = N;
        if (N) {
            this.B.setPrivateImeOptions(f1223jd);
        }
        p0(P());
    }

    public void setSubmitButtonEnabled(boolean z10) {
        this.V2 = z10;
        p0(P());
    }

    public void setSuggestionsAdapter(androidx.cursoradapter.widget.a aVar) {
        this.O2 = aVar;
        this.B.setAdapter(aVar);
    }
}
