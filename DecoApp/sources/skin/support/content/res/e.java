package skin.support.content.res;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import androidx.annotation.AnyRes;
import androidx.appcompat.view.d;
import androidx.appcompat.widget.w0;
import androidx.core.content.res.h;
import e.a;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import skin.support.c;

public class e {

    /* renamed from: h  reason: collision with root package name */
    private static volatile e f103963h;

    /* renamed from: a  reason: collision with root package name */
    private Resources f103964a;

    /* renamed from: b  reason: collision with root package name */
    private String f103965b = "";

    /* renamed from: c  reason: collision with root package name */
    private String f103966c = "";

    /* renamed from: d  reason: collision with root package name */
    private c.C0744c f103967d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f103968e = true;

    /* renamed from: f  reason: collision with root package name */
    private final List<l> f103969f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    private final Map<Context, Resources.Theme> f103970g = new WeakHashMap();

    private e() {
    }

    private void A(Context context) {
        this.f103970g.remove(context);
    }

    public static void B(Context context) {
        h().A(context);
    }

    private void b(Context context, Resources.Theme theme) {
        if (context instanceof d) {
            b(((d) context).getBaseContext(), theme);
        } else {
            c(context, theme);
        }
    }

    private void c(Context context, Resources.Theme theme) {
        int v10;
        int v11;
        if (context instanceof d) {
            int c10 = ((d) context).c();
            hq.d.b("getSkinTheme androidx.appcompat.view.ContextThemeWrapper");
            if (c10 != 0 && (v11 = v(context, c10)) != 0) {
                theme.applyStyle(v11, true);
                return;
            }
            return;
        }
        try {
            Method method = ContextThemeWrapper.class.getMethod("getThemeResId", new Class[0]);
            method.setAccessible(true);
            Integer num = (Integer) method.invoke(context, new Object[0]);
            hq.d.b("applySkinTheme ContextThemeWrapper");
            if (num != null && num.intValue() != 0 && (v10 = v(context, num.intValue())) != 0) {
                theme.applyStyle(v10, true);
            }
        } catch (IllegalAccessException | IllegalArgumentException | NoSuchMethodException | NullPointerException | InvocationTargetException e10) {
            hq.d.a("applySkinTheme ContextThemeWrapper Failed to get theme resource ID", e10);
        }
    }

    public static boolean d(Context context, int i10) {
        return h().i(context, i10);
    }

    public static int e(Context context, int i10) {
        return h().j(context, i10);
    }

    public static ColorStateList f(Context context, int i10) {
        return h().k(context, i10);
    }

    public static Drawable g(Context context, int i10) {
        return h().l(context, i10);
    }

    public static e h() {
        if (f103963h == null) {
            synchronized (e.class) {
                if (f103963h == null) {
                    f103963h = new e();
                }
            }
        }
        return f103963h;
    }

    private boolean i(Context context, int i10) {
        int v10;
        if (!this.f103968e && (v10 = v(context, i10)) != 0) {
            try {
                return this.f103964a.getBoolean(v10);
            } catch (Exception unused) {
            }
        }
        return context.getResources().getBoolean(i10);
    }

    private int j(Context context, int i10) {
        int v10;
        ColorStateList e10;
        ColorStateList s10;
        if (!j.n().x() && (s10 = j.n().s(i10)) != null) {
            return s10.getDefaultColor();
        }
        c.C0744c cVar = this.f103967d;
        if (cVar != null && (e10 = cVar.e(context, this.f103966c, i10)) != null) {
            return e10.getDefaultColor();
        }
        if (!this.f103968e && (v10 = v(context, i10)) != 0) {
            try {
                return h.e(this.f103964a, v10, p(context));
            } catch (Exception unused) {
            }
        }
        return h.e(context.getResources(), i10, context.getTheme());
    }

    private ColorStateList k(Context context, int i10) {
        ColorStateList f10;
        ColorStateList s10;
        if (!j.n().x() && (s10 = j.n().s(i10)) != null) {
            return s10;
        }
        c.C0744c cVar = this.f103967d;
        if (cVar != null && (f10 = cVar.f(context, this.f103966c, i10)) != null) {
            return f10;
        }
        if (this.f103968e) {
            return h.f(context.getResources(), i10, context.getTheme());
        }
        int v10 = v(context, i10);
        if (v10 != 0) {
            try {
                return h.f(this.f103964a, v10, p(context));
            } catch (Exception unused) {
            }
        }
        return m.c(context, context.getResources(), i10, context.getTheme());
    }

    private Drawable l(Context context, int i10) {
        Drawable a10;
        Drawable t10;
        ColorStateList s10;
        if (!j.n().x() && (s10 = j.n().s(i10)) != null) {
            return new ColorDrawable(s10.getDefaultColor());
        }
        if (!j.n().y() && (t10 = j.n().t(i10)) != null) {
            return t10;
        }
        c.C0744c cVar = this.f103967d;
        if (cVar != null && (a10 = cVar.a(context, this.f103966c, i10)) != null) {
            return a10;
        }
        if (!this.f103968e) {
            int v10 = v(context, i10);
            if (v10 != 0) {
                try {
                    return h.g(this.f103964a, v10, p(context));
                } catch (Exception unused) {
                }
            }
            return w0.c().g(context, i10);
        }
        try {
            return h.g(context.getResources(), i10, context.getTheme());
        } catch (Exception unused2) {
            return a.b(context, i10);
        }
    }

    private String o(Context context, int i10) {
        int v10;
        if (this.f103968e || (v10 = v(context, i10)) == 0) {
            return context.getString(i10);
        }
        try {
            this.f103964a.updateConfiguration(context.getResources().getConfiguration(), context.getResources().getDisplayMetrics());
            return this.f103964a.getString(v10);
        } catch (Resources.NotFoundException unused) {
            return context.getString(i10);
        }
    }

    private Resources.Theme p(Context context) {
        Context baseContext = context instanceof d ? ((d) context).getBaseContext() : context;
        Resources.Theme theme = this.f103970g.get(baseContext);
        if (theme != null) {
            return theme;
        }
        Resources.Theme newTheme = this.f103964a.newTheme();
        newTheme.setTo(context.getTheme());
        b(context, newTheme);
        this.f103970g.put(baseContext, newTheme);
        return newTheme;
    }

    private void q(Context context, @AnyRes int i10, TypedValue typedValue, boolean z10) {
        int v10;
        if (!this.f103968e && (v10 = v(context, i10)) != 0) {
            try {
                this.f103964a.getValue(v10, typedValue, z10);
                return;
            } catch (Exception unused) {
            }
        }
        context.getResources().getValue(i10, typedValue, z10);
    }

    private XmlResourceParser r(Context context, int i10) {
        int v10;
        if (!this.f103968e && (v10 = v(context, i10)) != 0) {
            try {
                return this.f103964a.getXml(v10);
            } catch (Exception unused) {
            }
        }
        return context.getResources().getXml(i10);
    }

    public static String u(Context context, int i10) {
        return h().o(context, i10);
    }

    public static void w(Context context, @AnyRes int i10, TypedValue typedValue, boolean z10) {
        h().q(context, i10, typedValue, z10);
    }

    public static XmlResourceParser x(Context context, int i10) {
        return h().r(context, i10);
    }

    public void C(Context context, Resources resources, String str, String str2, c.C0744c cVar) {
        if (resources == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            cVar.d(context);
            return;
        }
        this.f103964a = resources;
        this.f103965b = str;
        this.f103966c = str2;
        this.f103967d = cVar;
        this.f103968e = false;
        j.n().i();
        for (l clear : this.f103969f) {
            clear.clear();
        }
        this.f103970g.clear();
    }

    /* access modifiers changed from: package-private */
    public void a(l lVar) {
        this.f103969f.add(lVar);
    }

    public String m() {
        return this.f103965b;
    }

    public Resources n() {
        return this.f103964a;
    }

    public c.C0744c s() {
        return this.f103967d;
    }

    /* access modifiers changed from: package-private */
    public Drawable t(Context context, int i10) {
        c.C0744c cVar = this.f103967d;
        if (cVar != null) {
            return cVar.a(context, this.f103966c, i10);
        }
        return null;
    }

    public int v(Context context, int i10) {
        try {
            c.C0744c cVar = this.f103967d;
            String c10 = cVar != null ? cVar.c(context, this.f103966c, i10) : null;
            if (TextUtils.isEmpty(c10)) {
                c10 = context.getResources().getResourceEntryName(i10);
            }
            return this.f103964a.getIdentifier(c10, context.getResources().getResourceTypeName(i10), this.f103965b);
        } catch (Exception unused) {
            return 0;
        }
    }

    public boolean y() {
        return this.f103968e;
    }

    public void z(Context context, c.C0744c cVar) {
        this.f103964a = context.getResources();
        this.f103965b = "";
        this.f103966c = "";
        this.f103967d = cVar;
        this.f103968e = true;
        j.n().i();
        for (l clear : this.f103969f) {
            clear.clear();
        }
        this.f103970g.clear();
    }
}
