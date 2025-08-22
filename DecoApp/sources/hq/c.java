package hq;

import android.content.Context;
import android.content.SharedPreferences;

public class c {

    /* renamed from: c  reason: collision with root package name */
    private static final String f98772c = "skin-meta-data";

    /* renamed from: d  reason: collision with root package name */
    private static final String f98773d = "skin-name";

    /* renamed from: e  reason: collision with root package name */
    private static final String f98774e = "skin-strategy";

    /* renamed from: f  reason: collision with root package name */
    private static final String f98775f = "skin-user-theme-json";

    /* renamed from: g  reason: collision with root package name */
    private static volatile c f98776g;

    /* renamed from: a  reason: collision with root package name */
    private final SharedPreferences f98777a;

    /* renamed from: b  reason: collision with root package name */
    private final SharedPreferences.Editor f98778b;

    private c(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(f98772c, 0);
        this.f98777a = sharedPreferences;
        this.f98778b = sharedPreferences.edit();
    }

    public static c b() {
        return f98776g;
    }

    public static void f(Context context) {
        if (f98776g == null) {
            synchronized (c.class) {
                if (f98776g == null) {
                    f98776g = new c(context.getApplicationContext());
                }
            }
        }
    }

    public void a() {
        this.f98778b.apply();
    }

    public String c() {
        return this.f98777a.getString(f98773d, "");
    }

    public int d() {
        return this.f98777a.getInt(f98774e, -1);
    }

    public String e() {
        return this.f98777a.getString(f98775f, "");
    }

    public c g(String str) {
        this.f98778b.putString(f98773d, str);
        return this;
    }

    public c h(int i10) {
        this.f98778b.putInt(f98774e, i10);
        return this;
    }

    public c i(String str) {
        this.f98778b.putString(f98775f, str);
        return this;
    }
}
