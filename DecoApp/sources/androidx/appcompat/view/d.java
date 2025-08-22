package androidx.appcompat.view;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.StyleRes;
import d.a;

public class d extends ContextWrapper {

    /* renamed from: f  reason: collision with root package name */
    private static Configuration f595f;

    /* renamed from: a  reason: collision with root package name */
    private int f596a;

    /* renamed from: b  reason: collision with root package name */
    private Resources.Theme f597b;

    /* renamed from: c  reason: collision with root package name */
    private LayoutInflater f598c;

    /* renamed from: d  reason: collision with root package name */
    private Configuration f599d;

    /* renamed from: e  reason: collision with root package name */
    private Resources f600e;

    @RequiresApi(17)
    static class a {
        private a() {
        }

        @DoNotInline
        static Context a(d dVar, Configuration configuration) {
            return dVar.createConfigurationContext(configuration);
        }
    }

    public d() {
        super((Context) null);
    }

    public d(Context context, @StyleRes int i10) {
        super(context);
        this.f596a = i10;
    }

    public d(Context context, Resources.Theme theme) {
        super(context);
        this.f597b = theme;
    }

    private Resources b() {
        if (this.f600e == null) {
            Configuration configuration = this.f599d;
            this.f600e = (configuration == null || (Build.VERSION.SDK_INT >= 26 && e(configuration))) ? super.getResources() : a.a(this, this.f599d).getResources();
        }
        return this.f600e;
    }

    private void d() {
        boolean z10 = this.f597b == null;
        if (z10) {
            this.f597b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f597b.setTo(theme);
            }
        }
        f(this.f597b, this.f596a, z10);
    }

    @RequiresApi(26)
    private static boolean e(Configuration configuration) {
        if (configuration == null) {
            return true;
        }
        if (f595f == null) {
            Configuration configuration2 = new Configuration();
            configuration2.fontScale = 0.0f;
            f595f = configuration2;
        }
        return configuration.equals(f595f);
    }

    public void a(Configuration configuration) {
        if (this.f600e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        } else if (this.f599d == null) {
            this.f599d = new Configuration(configuration);
        } else {
            throw new IllegalStateException("Override configuration has already been set");
        }
    }

    /* access modifiers changed from: protected */
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public int c() {
        return this.f596a;
    }

    /* access modifiers changed from: protected */
    public void f(Resources.Theme theme, int i10, boolean z10) {
        theme.applyStyle(i10, true);
    }

    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    public Resources getResources() {
        return b();
    }

    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f598c == null) {
            this.f598c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f598c;
    }

    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f597b;
        if (theme != null) {
            return theme;
        }
        if (this.f596a == 0) {
            this.f596a = a.l.Theme_AppCompat_Light;
        }
        d();
        return this.f597b;
    }

    public void setTheme(int i10) {
        if (this.f596a != i10) {
            this.f596a = i10;
            d();
        }
    }
}
