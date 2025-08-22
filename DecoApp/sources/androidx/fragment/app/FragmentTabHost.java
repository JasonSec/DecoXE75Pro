package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TabHost;
import android.widget.TabWidget;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;

@Deprecated
public class FragmentTabHost extends TabHost implements TabHost.OnTabChangeListener {

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<b> f11577a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private FrameLayout f11578b;

    /* renamed from: c  reason: collision with root package name */
    private Context f11579c;

    /* renamed from: d  reason: collision with root package name */
    private FragmentManager f11580d;

    /* renamed from: e  reason: collision with root package name */
    private int f11581e;

    /* renamed from: f  reason: collision with root package name */
    private TabHost.OnTabChangeListener f11582f;

    /* renamed from: g  reason: collision with root package name */
    private b f11583g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f11584h;

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        String f11585a;

        class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* renamed from: b */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        SavedState(Parcel parcel) {
            super(parcel);
            this.f11585a = parcel.readString();
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @NonNull
        public String toString() {
            return "FragmentTabHost.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " curTab=" + this.f11585a + "}";
        }

        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f11585a);
        }
    }

    static class a implements TabHost.TabContentFactory {

        /* renamed from: a  reason: collision with root package name */
        private final Context f11586a;

        public a(Context context) {
            this.f11586a = context;
        }

        public View createTabContent(String str) {
            View view = new View(this.f11586a);
            view.setMinimumWidth(0);
            view.setMinimumHeight(0);
            return view;
        }
    }

    static final class b {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        final String f11587a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        final Class<?> f11588b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        final Bundle f11589c;

        /* renamed from: d  reason: collision with root package name */
        Fragment f11590d;

        b(@NonNull String str, @NonNull Class<?> cls, @Nullable Bundle bundle) {
            this.f11587a = str;
            this.f11588b = cls;
            this.f11589c = bundle;
        }
    }

    @Deprecated
    public FragmentTabHost(@NonNull Context context) {
        super(context, (AttributeSet) null);
        f(context, (AttributeSet) null);
    }

    @Deprecated
    public FragmentTabHost(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        f(context, attributeSet);
    }

    @Nullable
    private f0 b(@Nullable String str, @Nullable f0 f0Var) {
        Fragment fragment;
        b e10 = e(str);
        if (this.f11583g != e10) {
            if (f0Var == null) {
                f0Var = this.f11580d.u();
            }
            b bVar = this.f11583g;
            if (!(bVar == null || (fragment = bVar.f11590d) == null)) {
                f0Var.v(fragment);
            }
            if (e10 != null) {
                Fragment fragment2 = e10.f11590d;
                if (fragment2 == null) {
                    Fragment a10 = this.f11580d.G0().a(this.f11579c.getClassLoader(), e10.f11588b.getName());
                    e10.f11590d = a10;
                    a10.setArguments(e10.f11589c);
                    f0Var.g(this.f11581e, e10.f11590d, e10.f11587a);
                } else {
                    f0Var.p(fragment2);
                }
            }
            this.f11583g = e10;
        }
        return f0Var;
    }

    private void c() {
        if (this.f11578b == null) {
            FrameLayout frameLayout = (FrameLayout) findViewById(this.f11581e);
            this.f11578b = frameLayout;
            if (frameLayout == null) {
                throw new IllegalStateException("No tab content FrameLayout found for id " + this.f11581e);
            }
        }
    }

    private void d(Context context) {
        if (findViewById(16908307) == null) {
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
            TabWidget tabWidget = new TabWidget(context);
            tabWidget.setId(16908307);
            tabWidget.setOrientation(0);
            linearLayout.addView(tabWidget, new LinearLayout.LayoutParams(-1, -2, 0.0f));
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setId(16908305);
            linearLayout.addView(frameLayout, new LinearLayout.LayoutParams(0, 0, 0.0f));
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.f11578b = frameLayout2;
            frameLayout2.setId(this.f11581e);
            linearLayout.addView(frameLayout2, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        }
    }

    @Nullable
    private b e(String str) {
        int size = this.f11577a.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = this.f11577a.get(i10);
            if (bVar.f11587a.equals(str)) {
                return bVar;
            }
        }
        return null;
    }

    private void f(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{16842995}, 0, 0);
        this.f11581e = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        super.setOnTabChangedListener(this);
    }

    @Deprecated
    public void a(@NonNull TabHost.TabSpec tabSpec, @NonNull Class<?> cls, @Nullable Bundle bundle) {
        tabSpec.setContent(new a(this.f11579c));
        String tag = tabSpec.getTag();
        b bVar = new b(tag, cls, bundle);
        if (this.f11584h) {
            Fragment s02 = this.f11580d.s0(tag);
            bVar.f11590d = s02;
            if (s02 != null && !s02.isDetached()) {
                f0 u10 = this.f11580d.u();
                u10.v(bVar.f11590d);
                u10.q();
            }
        }
        this.f11577a.add(bVar);
        addTab(tabSpec);
    }

    /* access modifiers changed from: protected */
    @Deprecated
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String currentTabTag = getCurrentTabTag();
        int size = this.f11577a.size();
        f0 f0Var = null;
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = this.f11577a.get(i10);
            Fragment s02 = this.f11580d.s0(bVar.f11587a);
            bVar.f11590d = s02;
            if (s02 != null && !s02.isDetached()) {
                if (bVar.f11587a.equals(currentTabTag)) {
                    this.f11583g = bVar;
                } else {
                    if (f0Var == null) {
                        f0Var = this.f11580d.u();
                    }
                    f0Var.v(bVar.f11590d);
                }
            }
        }
        this.f11584h = true;
        f0 b10 = b(currentTabTag, f0Var);
        if (b10 != null) {
            b10.q();
            this.f11580d.n0();
        }
    }

    /* access modifiers changed from: protected */
    @Deprecated
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f11584h = false;
    }

    /* access modifiers changed from: protected */
    @Deprecated
    public void onRestoreInstanceState(@SuppressLint({"UnknownNullness"}) Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setCurrentTabByTag(savedState.f11585a);
    }

    /* access modifiers changed from: protected */
    @NonNull
    @Deprecated
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f11585a = getCurrentTabTag();
        return savedState;
    }

    @Deprecated
    public void onTabChanged(@Nullable String str) {
        f0 b10;
        if (this.f11584h && (b10 = b(str, (f0) null)) != null) {
            b10.q();
        }
        TabHost.OnTabChangeListener onTabChangeListener = this.f11582f;
        if (onTabChangeListener != null) {
            onTabChangeListener.onTabChanged(str);
        }
    }

    @Deprecated
    public void setOnTabChangedListener(@Nullable TabHost.OnTabChangeListener onTabChangeListener) {
        this.f11582f = onTabChangeListener;
    }

    @Deprecated
    public void setup() {
        throw new IllegalStateException("Must call setup() that takes a Context and FragmentManager");
    }

    @Deprecated
    public void setup(@NonNull Context context, @NonNull FragmentManager fragmentManager) {
        d(context);
        super.setup();
        this.f11579c = context;
        this.f11580d = fragmentManager;
        c();
    }

    @Deprecated
    public void setup(@NonNull Context context, @NonNull FragmentManager fragmentManager, int i10) {
        d(context);
        super.setup();
        this.f11579c = context;
        this.f11580d = fragmentManager;
        this.f11581e = i10;
        c();
        this.f11578b.setId(i10);
        if (getId() == -1) {
            setId(16908306);
        }
    }
}
