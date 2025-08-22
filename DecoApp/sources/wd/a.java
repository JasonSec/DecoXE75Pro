package wd;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@SuppressLint({"CommitPrefEdits"})
public class a {

    /* renamed from: a  reason: collision with root package name */
    private SharedPreferences f68248a;

    /* renamed from: b  reason: collision with root package name */
    private SharedPreferences.Editor f68249b;

    public a(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
        this.f68248a = sharedPreferences;
        this.f68249b = sharedPreferences.edit();
    }

    public static File h(Context context, String str) {
        File parentFile;
        File filesDir = context.getFilesDir();
        if (filesDir == null || !filesDir.exists() || (parentFile = filesDir.getParentFile()) == null || !parentFile.exists()) {
            return null;
        }
        return new File(parentFile, "/shared_prefs/" + str + ".xml");
    }

    public static boolean k(Context context, String str) {
        File h10 = h(context, str);
        return h10 != null && h10.exists();
    }

    public void a() {
        this.f68249b.clear().commit();
    }

    public boolean b(String str) {
        return this.f68248a.contains(str);
    }

    public Map<String, ?> c() {
        return this.f68248a.getAll();
    }

    public boolean d(String str, boolean z10) {
        return this.f68248a.getBoolean(str, z10);
    }

    public float e(String str, float f10) {
        return this.f68248a.getFloat(str, f10);
    }

    public int f(String str, int i10) {
        return this.f68248a.getInt(str, i10);
    }

    public long g(String str, long j10) {
        return this.f68248a.getLong(str, j10);
    }

    public String i(String str, String str2) {
        return this.f68248a.getString(str, str2);
    }

    public Set<String> j(String str) {
        try {
            HashSet hashSet = (HashSet) this.f68248a.getStringSet(str, (Set) null);
            if (hashSet != null) {
                return new HashSet(hashSet);
            }
        } catch (ClassCastException e10) {
            td.a.f(e10.toString());
        }
        return null;
    }

    public void l(String str, boolean z10) {
        this.f68249b.putBoolean(str, z10);
        this.f68249b.commit();
    }

    public void m(String str, float f10) {
        this.f68249b.putFloat(str, f10);
        this.f68249b.commit();
    }

    public void n(String str, int i10) {
        this.f68249b.putInt(str, i10);
        this.f68249b.commit();
    }

    public void o(String str, long j10) {
        this.f68249b.putLong(str, j10);
        this.f68249b.commit();
    }

    public void p(String str, String str2) {
        this.f68249b.putString(str, str2);
        this.f68249b.commit();
    }

    public void q(Map<String, String> map) {
        for (Map.Entry next : map.entrySet()) {
            this.f68249b.putString((String) next.getKey(), (String) next.getValue());
        }
        this.f68249b.commit();
    }

    public void r(String str, Set<String> set) {
        if (set != null && set.size() != 0) {
            this.f68249b.putStringSet(str, set);
            this.f68249b.commit();
        }
    }

    public void s(String str) {
        this.f68249b.remove(str);
        this.f68249b.commit();
    }

    public void t(List<String> list) {
        for (String remove : list) {
            this.f68249b.remove(remove);
        }
        this.f68249b.commit();
    }
}
