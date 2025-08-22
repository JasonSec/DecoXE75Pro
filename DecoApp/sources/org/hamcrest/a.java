package org.hamcrest;

import java.util.Arrays;
import java.util.Iterator;
import kotlin.text.y;
import org.hamcrest.internal.d;

public abstract class a implements g {
    private g i(String str, String str2, String str3, Iterator<? extends l> it2) {
        h(str);
        boolean z10 = false;
        while (it2.hasNext()) {
            if (z10) {
                h(str2);
            }
            b((l) it2.next());
            z10 = true;
        }
        h(str3);
        return this;
    }

    private <T> g j(String str, String str2, String str3, Iterator<T> it2) {
        return i(str, str2, str3, new d(it2));
    }

    private String k(Object obj) {
        try {
            return String.valueOf(obj);
        } catch (Exception unused) {
            return obj.getClass().getName() + "@" + Integer.toHexString(obj.hashCode());
        }
    }

    private void l(char c10) {
        String str;
        if (c10 == 9) {
            str = "\\t";
        } else if (c10 == 10) {
            str = "\\n";
        } else if (c10 == 13) {
            str = "\\r";
        } else if (c10 != '\"') {
            g(c10);
            return;
        } else {
            str = "\\\"";
        }
        h(str);
    }

    private void m(String str) {
        g('\"');
        for (int i10 = 0; i10 < str.length(); i10++) {
            l(str.charAt(i10));
        }
        g('\"');
    }

    public g a(String str, String str2, String str3, Iterable<? extends l> iterable) {
        return i(str, str2, str3, iterable.iterator());
    }

    public g b(l lVar) {
        lVar.describeTo(this);
        return this;
    }

    public g c(String str) {
        h(str);
        return this;
    }

    public g d(Object obj) {
        String str;
        if (obj == null) {
            str = "null";
        } else {
            if (obj instanceof String) {
                m((String) obj);
            } else if (obj instanceof Character) {
                g('\"');
                l(((Character) obj).charValue());
                g('\"');
            } else if (obj instanceof Short) {
                g(y.f92898e);
                h(k(obj));
                str = "s>";
            } else if (obj instanceof Long) {
                g(y.f92898e);
                h(k(obj));
                str = "L>";
            } else if (obj instanceof Float) {
                g(y.f92898e);
                h(k(obj));
                str = "F>";
            } else if (obj.getClass().isArray()) {
                j("[", ", ", "]", new org.hamcrest.internal.a(obj));
            } else {
                g(y.f92898e);
                h(k(obj));
                g(y.f92899f);
            }
            return this;
        }
        h(str);
        return this;
    }

    public <T> g e(String str, String str2, String str3, T... tArr) {
        return f(str, str2, str3, Arrays.asList(tArr));
    }

    public <T> g f(String str, String str2, String str3, Iterable<T> iterable) {
        return j(str, str2, str3, iterable.iterator());
    }

    /* access modifiers changed from: protected */
    public abstract void g(char c10);

    /* access modifiers changed from: protected */
    public void h(String str) {
        for (int i10 = 0; i10 < str.length(); i10++) {
            g(str.charAt(i10));
        }
    }
}
