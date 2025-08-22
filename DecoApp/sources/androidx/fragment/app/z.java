package androidx.fragment.app;

import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager.widget.a;

@Deprecated
public abstract class z extends a {

    /* renamed from: j  reason: collision with root package name */
    private static final String f11824j = "FragmentPagerAdapter";

    /* renamed from: k  reason: collision with root package name */
    private static final boolean f11825k = false;
    @Deprecated

    /* renamed from: l  reason: collision with root package name */
    public static final int f11826l = 0;

    /* renamed from: m  reason: collision with root package name */
    public static final int f11827m = 1;

    /* renamed from: e  reason: collision with root package name */
    private final FragmentManager f11828e;

    /* renamed from: f  reason: collision with root package name */
    private final int f11829f;

    /* renamed from: g  reason: collision with root package name */
    private f0 f11830g;

    /* renamed from: h  reason: collision with root package name */
    private Fragment f11831h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f11832i;

    @Deprecated
    public z(@NonNull FragmentManager fragmentManager) {
        this(fragmentManager, 0);
    }

    public z(@NonNull FragmentManager fragmentManager, int i10) {
        this.f11830g = null;
        this.f11831h = null;
        this.f11828e = fragmentManager;
        this.f11829f = i10;
    }

    private static String x(int i10, long j10) {
        return "android:switcher:" + i10 + ":" + j10;
    }

    public void b(@NonNull ViewGroup viewGroup, int i10, @NonNull Object obj) {
        Fragment fragment = (Fragment) obj;
        if (this.f11830g == null) {
            this.f11830g = this.f11828e.u();
        }
        this.f11830g.v(fragment);
        if (fragment.equals(this.f11831h)) {
            this.f11831h = null;
        }
    }

    /* JADX INFO: finally extract failed */
    public void d(@NonNull ViewGroup viewGroup) {
        f0 f0Var = this.f11830g;
        if (f0Var != null) {
            if (!this.f11832i) {
                try {
                    this.f11832i = true;
                    f0Var.t();
                    this.f11832i = false;
                } catch (Throwable th2) {
                    this.f11832i = false;
                    throw th2;
                }
            }
            this.f11830g = null;
        }
    }

    @NonNull
    public Object j(@NonNull ViewGroup viewGroup, int i10) {
        if (this.f11830g == null) {
            this.f11830g = this.f11828e.u();
        }
        long w10 = w(i10);
        Fragment s02 = this.f11828e.s0(x(viewGroup.getId(), w10));
        if (s02 != null) {
            this.f11830g.p(s02);
        } else {
            s02 = v(i10);
            this.f11830g.g(viewGroup.getId(), s02, x(viewGroup.getId(), w10));
        }
        if (s02 != this.f11831h) {
            s02.setMenuVisibility(false);
            if (this.f11829f == 1) {
                this.f11830g.O(s02, Lifecycle.State.STARTED);
            } else {
                s02.setUserVisibleHint(false);
            }
        }
        return s02;
    }

    public boolean k(@NonNull View view, @NonNull Object obj) {
        return ((Fragment) obj).getView() == view;
    }

    public void n(@Nullable Parcelable parcelable, @Nullable ClassLoader classLoader) {
    }

    @Nullable
    public Parcelable o() {
        return null;
    }

    public void q(@NonNull ViewGroup viewGroup, int i10, @NonNull Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.f11831h;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                if (this.f11829f == 1) {
                    if (this.f11830g == null) {
                        this.f11830g = this.f11828e.u();
                    }
                    this.f11830g.O(this.f11831h, Lifecycle.State.STARTED);
                } else {
                    this.f11831h.setUserVisibleHint(false);
                }
            }
            fragment.setMenuVisibility(true);
            if (this.f11829f == 1) {
                if (this.f11830g == null) {
                    this.f11830g = this.f11828e.u();
                }
                this.f11830g.O(fragment, Lifecycle.State.RESUMED);
            } else {
                fragment.setUserVisibleHint(true);
            }
            this.f11831h = fragment;
        }
    }

    public void t(@NonNull ViewGroup viewGroup) {
        if (viewGroup.getId() == -1) {
            throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
        }
    }

    @NonNull
    public abstract Fragment v(int i10);

    public long w(int i10) {
        return (long) i10;
    }
}
