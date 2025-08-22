package dagger.hilt.android.internal.managers;

import al.c;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.fragment.app.Fragment;
import dagger.hilt.EntryPoint;
import dagger.hilt.InstallIn;
import dagger.hilt.android.internal.managers.ViewComponentManager;
import dl.b;
import dl.d;

public class g implements b<Object> {

    /* renamed from: a  reason: collision with root package name */
    private volatile Object f80246a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f80247b = new Object();

    /* renamed from: c  reason: collision with root package name */
    private final Fragment f80248c;

    @EntryPoint
    @InstallIn({yk.a.class})
    public interface a {
        c w1();
    }

    public g(Fragment fragment) {
        this.f80248c = fragment;
    }

    private Object a() {
        d.c(this.f80248c.getHost(), "Hilt Fragments must be attached before creating the component.");
        d.d(this.f80248c.getHost() instanceof b, "Hilt Fragments must be attached to an @AndroidEntryPoint Activity. Found: %s", this.f80248c.getHost().getClass());
        f(this.f80248c);
        return ((a) dagger.hilt.a.a(this.f80248c.getHost(), a.class)).w1().a(this.f80248c).c();
    }

    public static ContextWrapper b(Context context, Fragment fragment) {
        return new ViewComponentManager.FragmentContextWrapper(context, fragment);
    }

    public static ContextWrapper c(LayoutInflater layoutInflater, Fragment fragment) {
        return new ViewComponentManager.FragmentContextWrapper(layoutInflater, fragment);
    }

    public static final Context d(Context context) {
        while ((context instanceof ContextWrapper) && !(context instanceof Activity)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        return context;
    }

    public static final void e(Fragment fragment) {
        d.b(fragment);
        if (fragment.getArguments() == null) {
            fragment.setArguments(new Bundle());
        }
    }

    public Object Q() {
        if (this.f80246a == null) {
            synchronized (this.f80247b) {
                if (this.f80246a == null) {
                    this.f80246a = a();
                }
            }
        }
        return this.f80246a;
    }

    /* access modifiers changed from: protected */
    public void f(Fragment fragment) {
    }
}
