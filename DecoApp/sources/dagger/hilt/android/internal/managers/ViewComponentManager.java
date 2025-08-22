package dagger.hilt.android.internal.managers;

import al.e;
import al.g;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.u;
import androidx.lifecycle.x;
import dagger.hilt.EntryPoint;
import dagger.hilt.InstallIn;
import dl.d;
import yk.c;

public final class ViewComponentManager implements dl.b<Object> {

    /* renamed from: a  reason: collision with root package name */
    private volatile Object f80222a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f80223b = new Object();

    /* renamed from: c  reason: collision with root package name */
    private final boolean f80224c;

    /* renamed from: d  reason: collision with root package name */
    private final View f80225d;

    public static final class FragmentContextWrapper extends ContextWrapper {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public Fragment f80226a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public LayoutInflater f80227b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public LayoutInflater f80228c;

        /* renamed from: d  reason: collision with root package name */
        private final u f80229d;

        FragmentContextWrapper(Context context, Fragment fragment) {
            super((Context) d.b(context));
            AnonymousClass1 r22 = new u() {
                public void h(x xVar, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        Fragment unused = FragmentContextWrapper.this.f80226a = null;
                        LayoutInflater unused2 = FragmentContextWrapper.this.f80227b = null;
                        LayoutInflater unused3 = FragmentContextWrapper.this.f80228c = null;
                    }
                }
            };
            this.f80229d = r22;
            this.f80227b = null;
            Fragment fragment2 = (Fragment) d.b(fragment);
            this.f80226a = fragment2;
            fragment2.getLifecycle().a(r22);
        }

        FragmentContextWrapper(LayoutInflater layoutInflater, Fragment fragment) {
            super((Context) d.b(((LayoutInflater) d.b(layoutInflater)).getContext()));
            AnonymousClass1 r02 = new u() {
                public void h(x xVar, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        Fragment unused = FragmentContextWrapper.this.f80226a = null;
                        LayoutInflater unused2 = FragmentContextWrapper.this.f80227b = null;
                        LayoutInflater unused3 = FragmentContextWrapper.this.f80228c = null;
                    }
                }
            };
            this.f80229d = r02;
            this.f80227b = layoutInflater;
            Fragment fragment2 = (Fragment) d.b(fragment);
            this.f80226a = fragment2;
            fragment2.getLifecycle().a(r02);
        }

        /* access modifiers changed from: package-private */
        public Fragment d() {
            d.c(this.f80226a, "The fragment has already been destroyed.");
            return this.f80226a;
        }

        public Object getSystemService(String str) {
            if (!"layout_inflater".equals(str)) {
                return getBaseContext().getSystemService(str);
            }
            if (this.f80228c == null) {
                if (this.f80227b == null) {
                    this.f80227b = (LayoutInflater) getBaseContext().getSystemService("layout_inflater");
                }
                this.f80228c = this.f80227b.cloneInContext(this);
            }
            return this.f80228c;
        }
    }

    @EntryPoint
    @InstallIn({yk.a.class})
    public interface a {
        e V();
    }

    @EntryPoint
    @InstallIn({c.class})
    public interface b {
        g j0();
    }

    public ViewComponentManager(View view, boolean z10) {
        this.f80225d = view;
        this.f80224c = z10;
    }

    private Object a() {
        dl.b<?> b10 = b(false);
        return this.f80224c ? ((b) dagger.hilt.a.a(b10, b.class)).j0().a(this.f80225d).c() : ((a) dagger.hilt.a.a(b10, a.class)).V().a(this.f80225d).c();
    }

    private dl.b<?> b(boolean z10) {
        Class<dl.b> cls = dl.b.class;
        if (this.f80224c) {
            Context c10 = c(FragmentContextWrapper.class, z10);
            if (c10 instanceof FragmentContextWrapper) {
                return (dl.b) ((FragmentContextWrapper) c10).d();
            }
            if (z10) {
                return null;
            }
            Context c11 = c(cls, z10);
            d.d(!(c11 instanceof dl.b), "%s, @WithFragmentBindings Hilt view must be attached to an @AndroidEntryPoint Fragment. Was attached to context %s", this.f80225d.getClass(), c11.getClass().getName());
        } else {
            Context c12 = c(cls, z10);
            if (c12 instanceof dl.b) {
                return (dl.b) c12;
            }
            if (z10) {
                return null;
            }
        }
        throw new IllegalStateException(String.format("%s, Hilt view must be attached to an @AndroidEntryPoint Fragment or Activity.", new Object[]{this.f80225d.getClass()}));
    }

    private Context c(Class<?> cls, boolean z10) {
        Context e10 = e(this.f80225d.getContext(), cls);
        if (e10 != zk.a.a(e10.getApplicationContext())) {
            return e10;
        }
        d.d(z10, "%s, Hilt view cannot be created using the application context. Use a Hilt Fragment or Activity context.", this.f80225d.getClass());
        return null;
    }

    private static Context e(Context context, Class<?> cls) {
        while ((context instanceof ContextWrapper) && !cls.isInstance(context)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        return context;
    }

    public Object Q() {
        if (this.f80222a == null) {
            synchronized (this.f80223b) {
                if (this.f80222a == null) {
                    this.f80222a = a();
                }
            }
        }
        return this.f80222a;
    }

    public dl.b<?> d() {
        return b(true);
    }
}
