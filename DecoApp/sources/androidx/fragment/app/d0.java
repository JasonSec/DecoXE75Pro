package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager.widget.a;
import java.util.ArrayList;

@Deprecated
public abstract class d0 extends a {

    /* renamed from: l  reason: collision with root package name */
    private static final String f11689l = "FragmentStatePagerAdapt";

    /* renamed from: m  reason: collision with root package name */
    private static final boolean f11690m = false;
    @Deprecated

    /* renamed from: n  reason: collision with root package name */
    public static final int f11691n = 0;

    /* renamed from: o  reason: collision with root package name */
    public static final int f11692o = 1;

    /* renamed from: e  reason: collision with root package name */
    private final FragmentManager f11693e;

    /* renamed from: f  reason: collision with root package name */
    private final int f11694f;

    /* renamed from: g  reason: collision with root package name */
    private f0 f11695g;

    /* renamed from: h  reason: collision with root package name */
    private ArrayList<Fragment.SavedState> f11696h;

    /* renamed from: i  reason: collision with root package name */
    private ArrayList<Fragment> f11697i;

    /* renamed from: j  reason: collision with root package name */
    private Fragment f11698j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f11699k;

    @Deprecated
    public d0(@NonNull FragmentManager fragmentManager) {
        this(fragmentManager, 0);
    }

    public d0(@NonNull FragmentManager fragmentManager, int i10) {
        this.f11695g = null;
        this.f11696h = new ArrayList<>();
        this.f11697i = new ArrayList<>();
        this.f11698j = null;
        this.f11693e = fragmentManager;
        this.f11694f = i10;
    }

    public void b(@NonNull ViewGroup viewGroup, int i10, @NonNull Object obj) {
        Fragment fragment = (Fragment) obj;
        if (this.f11695g == null) {
            this.f11695g = this.f11693e.u();
        }
        while (this.f11696h.size() <= i10) {
            this.f11696h.add((Object) null);
        }
        this.f11696h.set(i10, fragment.isAdded() ? this.f11693e.T1(fragment) : null);
        this.f11697i.set(i10, (Object) null);
        this.f11695g.B(fragment);
        if (fragment.equals(this.f11698j)) {
            this.f11698j = null;
        }
    }

    /* JADX INFO: finally extract failed */
    public void d(@NonNull ViewGroup viewGroup) {
        f0 f0Var = this.f11695g;
        if (f0Var != null) {
            if (!this.f11699k) {
                try {
                    this.f11699k = true;
                    f0Var.t();
                    this.f11699k = false;
                } catch (Throwable th2) {
                    this.f11699k = false;
                    throw th2;
                }
            }
            this.f11695g = null;
        }
    }

    @NonNull
    public Object j(@NonNull ViewGroup viewGroup, int i10) {
        Fragment.SavedState savedState;
        Fragment fragment;
        if (this.f11697i.size() > i10 && (fragment = this.f11697i.get(i10)) != null) {
            return fragment;
        }
        if (this.f11695g == null) {
            this.f11695g = this.f11693e.u();
        }
        Fragment v10 = v(i10);
        if (this.f11696h.size() > i10 && (savedState = this.f11696h.get(i10)) != null) {
            v10.setInitialSavedState(savedState);
        }
        while (this.f11697i.size() <= i10) {
            this.f11697i.add((Object) null);
        }
        v10.setMenuVisibility(false);
        if (this.f11694f == 0) {
            v10.setUserVisibleHint(false);
        }
        this.f11697i.set(i10, v10);
        this.f11695g.f(viewGroup.getId(), v10);
        if (this.f11694f == 1) {
            this.f11695g.O(v10, Lifecycle.State.STARTED);
        }
        return v10;
    }

    public boolean k(@NonNull View view, @NonNull Object obj) {
        return ((Fragment) obj).getView() == view;
    }

    public void n(@Nullable Parcelable parcelable, @Nullable ClassLoader classLoader) {
        if (parcelable != null) {
            Bundle bundle = (Bundle) parcelable;
            bundle.setClassLoader(classLoader);
            Parcelable[] parcelableArray = bundle.getParcelableArray("states");
            this.f11696h.clear();
            this.f11697i.clear();
            if (parcelableArray != null) {
                for (Parcelable parcelable2 : parcelableArray) {
                    this.f11696h.add((Fragment.SavedState) parcelable2);
                }
            }
            for (String str : bundle.keySet()) {
                if (str.startsWith("f")) {
                    int parseInt = Integer.parseInt(str.substring(1));
                    Fragment E0 = this.f11693e.E0(bundle, str);
                    if (E0 != null) {
                        while (this.f11697i.size() <= parseInt) {
                            this.f11697i.add((Object) null);
                        }
                        E0.setMenuVisibility(false);
                        this.f11697i.set(parseInt, E0);
                    } else {
                        Log.w(f11689l, "Bad fragment at key " + str);
                    }
                }
            }
        }
    }

    @Nullable
    public Parcelable o() {
        Bundle bundle;
        if (this.f11696h.size() > 0) {
            bundle = new Bundle();
            Fragment.SavedState[] savedStateArr = new Fragment.SavedState[this.f11696h.size()];
            this.f11696h.toArray(savedStateArr);
            bundle.putParcelableArray("states", savedStateArr);
        } else {
            bundle = null;
        }
        for (int i10 = 0; i10 < this.f11697i.size(); i10++) {
            Fragment fragment = this.f11697i.get(i10);
            if (fragment != null && fragment.isAdded()) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                this.f11693e.A1(bundle, "f" + i10, fragment);
            }
        }
        return bundle;
    }

    public void q(@NonNull ViewGroup viewGroup, int i10, @NonNull Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.f11698j;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                if (this.f11694f == 1) {
                    if (this.f11695g == null) {
                        this.f11695g = this.f11693e.u();
                    }
                    this.f11695g.O(this.f11698j, Lifecycle.State.STARTED);
                } else {
                    this.f11698j.setUserVisibleHint(false);
                }
            }
            fragment.setMenuVisibility(true);
            if (this.f11694f == 1) {
                if (this.f11695g == null) {
                    this.f11695g = this.f11693e.u();
                }
                this.f11695g.O(fragment, Lifecycle.State.RESUMED);
            } else {
                fragment.setUserVisibleHint(true);
            }
            this.f11698j = fragment;
        }
    }

    public void t(@NonNull ViewGroup viewGroup) {
        if (viewGroup.getId() == -1) {
            throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
        }
    }

    @NonNull
    public abstract Fragment v(int i10);
}
