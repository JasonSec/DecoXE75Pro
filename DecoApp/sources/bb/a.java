package bb;

import android.app.Application;
import android.content.Context;

public class a extends Application {

    /* renamed from: a  reason: collision with root package name */
    private static Context f35576a;

    public static Context a() {
        return f35576a;
    }

    private void b() {
    }

    public void onCreate() {
        super.onCreate();
        f35576a = getApplicationContext();
        b();
    }
}
