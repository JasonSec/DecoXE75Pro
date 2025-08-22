package dagger.hilt.android.internal.managers;

import android.app.Activity;
import android.app.Application;
import androidx.activity.ComponentActivity;
import dagger.hilt.EntryPoint;
import dagger.hilt.InstallIn;
import dl.b;

public class a implements b<Object> {

    /* renamed from: a  reason: collision with root package name */
    private volatile Object f80231a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f80232b = new Object();

    /* renamed from: c  reason: collision with root package name */
    protected final Activity f80233c;

    /* renamed from: d  reason: collision with root package name */
    private final b<yk.b> f80234d;

    @EntryPoint
    @InstallIn({yk.b.class})
    /* renamed from: dagger.hilt.android.internal.managers.a$a  reason: collision with other inner class name */
    public interface C0533a {
        al.a a();
    }

    public a(Activity activity) {
        this.f80233c = activity;
        this.f80234d = new b((ComponentActivity) activity);
    }

    public Object Q() {
        if (this.f80231a == null) {
            synchronized (this.f80232b) {
                if (this.f80231a == null) {
                    this.f80231a = a();
                }
            }
        }
        return this.f80231a;
    }

    /* access modifiers changed from: protected */
    public Object a() {
        String str;
        if (this.f80233c.getApplication() instanceof b) {
            return ((C0533a) dagger.hilt.a.a(this.f80234d, C0533a.class)).a().d(this.f80233c).c();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Hilt Activity must be attached to an @HiltAndroidApp Application. ");
        if (Application.class.equals(this.f80233c.getApplication().getClass())) {
            str = "Did you forget to specify your Application's class name in your manifest's <application />'s android:name attribute?";
        } else {
            str = "Found: " + this.f80233c.getApplication().getClass();
        }
        sb2.append(str);
        throw new IllegalStateException(sb2.toString());
    }
}
