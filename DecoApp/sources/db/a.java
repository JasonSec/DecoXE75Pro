package db;

import android.app.Activity;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Stack;

public class a {

    /* renamed from: b  reason: collision with root package name */
    private static a f47060b;

    /* renamed from: a  reason: collision with root package name */
    private Stack<Activity> f47061a = new Stack<>();

    public static a c() {
        if (f47060b == null) {
            synchronized (a.class) {
                if (f47060b == null) {
                    f47060b = new a();
                }
            }
        }
        return f47060b;
    }

    public void a(Activity activity) {
        if (this.f47061a == null) {
            this.f47061a = new Stack<>();
        }
        if (this.f47061a.search(activity) == -1) {
            this.f47061a.push(activity);
        }
    }

    public void b() {
        Iterator<Activity> it2 = this.f47061a.iterator();
        while (it2.hasNext()) {
            Activity next = it2.next();
            if (next != null) {
                next.finish();
            }
        }
    }

    public Activity d() {
        WeakReference weakReference = this.f47061a.size() > 0 ? new WeakReference(this.f47061a.peek()) : null;
        if (weakReference != null) {
            return (Activity) weakReference.get();
        }
        return null;
    }

    public void e(Activity activity) {
        if (this.f47061a.size() > 0) {
            this.f47061a.remove(activity);
        }
    }
}
