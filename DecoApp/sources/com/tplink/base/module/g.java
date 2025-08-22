package com.tplink.base.module;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

@SuppressLint({"ApplySharedPref"})
public final class g {

    /* renamed from: b  reason: collision with root package name */
    private static final Map<String, g> f45192b = new HashMap();

    /* renamed from: a  reason: collision with root package name */
    private SharedPreferences f45193a;

    private g(String str) {
        this.f45193a = q.c().getSharedPreferences(str, 0);
    }

    private g(String str, int i10) {
        this.f45193a = q.c().getSharedPreferences(str, i10);
    }

    public static g i() {
        return l("", 0);
    }

    public static g j(int i10) {
        return l("", i10);
    }

    public static g k(String str) {
        return l(str, 0);
    }

    public static g l(String str, int i10) {
        if (u(str)) {
            str = "spUtils";
        }
        Map<String, g> map = f45192b;
        g gVar = map.get(str);
        if (gVar == null) {
            synchronized (g.class) {
                gVar = map.get(str);
                if (gVar == null) {
                    gVar = new g(str, i10);
                    map.put(str, gVar);
                }
            }
        }
        return gVar;
    }

    private static boolean u(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (!Character.isWhitespace(str.charAt(i10))) {
                return false;
            }
        }
        return true;
    }

    public void A(@NonNull String str, long j10, boolean z10) {
        if (z10) {
            this.f45193a.edit().putLong(str, j10).commit();
        } else {
            this.f45193a.edit().putLong(str, j10).apply();
        }
    }

    public void B(@NonNull String str, String str2) {
        C(str, str2, false);
    }

    public void C(@NonNull String str, String str2, boolean z10) {
        if (z10) {
            this.f45193a.edit().putString(str, str2).commit();
        } else {
            this.f45193a.edit().putString(str, str2).apply();
        }
    }

    public void D(@NonNull String str, Set<String> set) {
        E(str, set, false);
    }

    public void E(@NonNull String str, Set<String> set, boolean z10) {
        if (z10) {
            this.f45193a.edit().putStringSet(str, set).commit();
        } else {
            this.f45193a.edit().putStringSet(str, set).apply();
        }
    }

    public void F(@NonNull String str, boolean z10) {
        G(str, z10, false);
    }

    public void G(@NonNull String str, boolean z10, boolean z11) {
        if (z11) {
            this.f45193a.edit().putBoolean(str, z10).commit();
        } else {
            this.f45193a.edit().putBoolean(str, z10).apply();
        }
    }

    public void H(@NonNull String str) {
        I(str, false);
    }

    public void I(@NonNull String str, boolean z10) {
        if (z10) {
            this.f45193a.edit().remove(str).commit();
        } else {
            this.f45193a.edit().remove(str).apply();
        }
    }

    public void a() {
        b(false);
    }

    public void b(boolean z10) {
        if (z10) {
            this.f45193a.edit().clear().commit();
        } else {
            this.f45193a.edit().clear().apply();
        }
    }

    public boolean c(@NonNull String str) {
        return this.f45193a.contains(str);
    }

    public Map<String, ?> d() {
        return this.f45193a.getAll();
    }

    public boolean e(@NonNull String str) {
        return f(str, false);
    }

    public boolean f(@NonNull String str, boolean z10) {
        return this.f45193a.getBoolean(str, z10);
    }

    public float g(@NonNull String str) {
        return h(str, -1.0f);
    }

    public float h(@NonNull String str, float f10) {
        return this.f45193a.getFloat(str, f10);
    }

    public int m(@NonNull String str) {
        return n(str, -1);
    }

    public int n(@NonNull String str, int i10) {
        return this.f45193a.getInt(str, i10);
    }

    public long o(@NonNull String str) {
        return p(str, -1);
    }

    public long p(@NonNull String str, long j10) {
        return this.f45193a.getLong(str, j10);
    }

    public String q(@NonNull String str) {
        return r(str, "");
    }

    public String r(@NonNull String str, String str2) {
        return this.f45193a.getString(str, str2);
    }

    public Set<String> s(@NonNull String str) {
        return t(str, Collections.emptySet());
    }

    public Set<String> t(@NonNull String str, Set<String> set) {
        return this.f45193a.getStringSet(str, set);
    }

    public void v(@NonNull String str, float f10) {
        w(str, f10, false);
    }

    public void w(@NonNull String str, float f10, boolean z10) {
        if (z10) {
            this.f45193a.edit().putFloat(str, f10).commit();
        } else {
            this.f45193a.edit().putFloat(str, f10).apply();
        }
    }

    public void x(@NonNull String str, int i10) {
        y(str, i10, false);
    }

    public void y(@NonNull String str, int i10, boolean z10) {
        if (z10) {
            this.f45193a.edit().putInt(str, i10).commit();
        } else {
            this.f45193a.edit().putInt(str, i10).apply();
        }
    }

    public void z(@NonNull String str, long j10) {
        A(str, j10, false);
    }
}
