package androidx.databinding;

import android.util.Log;
import android.view.View;
import androidx.annotation.RestrictTo;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

@RestrictTo({RestrictTo.Scope.LIBRARY})
public class MergedDataBinderMapper extends e {

    /* renamed from: d  reason: collision with root package name */
    private static final String f10206d = "MergedDataBinderMapper";

    /* renamed from: a  reason: collision with root package name */
    private Set<Class<? extends e>> f10207a = new HashSet();

    /* renamed from: b  reason: collision with root package name */
    private List<e> f10208b = new CopyOnWriteArrayList();

    /* renamed from: c  reason: collision with root package name */
    private List<String> f10209c = new CopyOnWriteArrayList();

    private boolean h() {
        StringBuilder sb2;
        boolean z10 = false;
        for (String next : this.f10209c) {
            try {
                Class<?> cls = Class.forName(next);
                if (e.class.isAssignableFrom(cls)) {
                    f((e) cls.newInstance());
                    this.f10209c.remove(next);
                    z10 = true;
                }
            } catch (ClassNotFoundException unused) {
            } catch (IllegalAccessException e10) {
                e = e10;
                sb2 = new StringBuilder();
                sb2.append("unable to add feature mapper for ");
                sb2.append(next);
                Log.e(f10206d, sb2.toString(), e);
            } catch (InstantiationException e11) {
                e = e11;
                sb2 = new StringBuilder();
                sb2.append("unable to add feature mapper for ");
                sb2.append(next);
                Log.e(f10206d, sb2.toString(), e);
            }
        }
        return z10;
    }

    public String b(int i10) {
        for (e b10 : this.f10208b) {
            String b11 = b10.b(i10);
            if (b11 != null) {
                return b11;
            }
        }
        if (h()) {
            return b(i10);
        }
        return null;
    }

    public ViewDataBinding c(f fVar, View view, int i10) {
        for (e c10 : this.f10208b) {
            ViewDataBinding c11 = c10.c(fVar, view, i10);
            if (c11 != null) {
                return c11;
            }
        }
        if (h()) {
            return c(fVar, view, i10);
        }
        return null;
    }

    public ViewDataBinding d(f fVar, View[] viewArr, int i10) {
        for (e d10 : this.f10208b) {
            ViewDataBinding d11 = d10.d(fVar, viewArr, i10);
            if (d11 != null) {
                return d11;
            }
        }
        if (h()) {
            return d(fVar, viewArr, i10);
        }
        return null;
    }

    public int e(String str) {
        for (e e10 : this.f10208b) {
            int e11 = e10.e(str);
            if (e11 != 0) {
                return e11;
            }
        }
        if (h()) {
            return e(str);
        }
        return 0;
    }

    public void f(e eVar) {
        if (this.f10207a.add(eVar.getClass())) {
            this.f10208b.add(eVar);
            for (e f10 : eVar.a()) {
                f(f10);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void g(String str) {
        List<String> list = this.f10209c;
        list.add(str + ".DataBinderMapperImpl");
    }
}
