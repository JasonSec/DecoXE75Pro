package dagger.hilt.android.internal.managers;

import al.d;
import android.app.Application;
import android.app.Service;
import dagger.hilt.EntryPoint;
import dagger.hilt.InstallIn;
import dl.b;

public final class k implements b<Object> {

    /* renamed from: a  reason: collision with root package name */
    private final Service f80249a;

    /* renamed from: b  reason: collision with root package name */
    private Object f80250b;

    @EntryPoint
    @InstallIn({cl.a.class})
    public interface a {
        d c();
    }

    public k(Service service) {
        this.f80249a = service;
    }

    private Object a() {
        Application application = this.f80249a.getApplication();
        dl.d.d(application instanceof b, "Hilt service must be attached to an @HiltAndroidApp Application. Found: %s", application.getClass());
        return ((a) dagger.hilt.a.a(application, a.class)).c().a(this.f80249a).c();
    }

    public Object Q() {
        if (this.f80250b == null) {
            this.f80250b = a();
        }
        return this.f80250b;
    }
}
