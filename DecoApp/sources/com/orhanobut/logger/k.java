package com.orhanobut.logger;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

class k implements m {

    /* renamed from: c  reason: collision with root package name */
    private static final int f27791c = 2;

    /* renamed from: a  reason: collision with root package name */
    private final ThreadLocal<String> f27792a = new ThreadLocal<>();

    /* renamed from: b  reason: collision with root package name */
    private final List<g> f27793b = new ArrayList();

    k() {
    }

    @NonNull
    private String a(@NonNull String str, @Nullable Object... objArr) {
        return (objArr == null || objArr.length == 0) ? str : String.format(str, objArr);
    }

    @Nullable
    private String b() {
        String str = this.f27792a.get();
        if (str == null) {
            return null;
        }
        this.f27792a.remove();
        return str;
    }

    private synchronized void e(int i10, @Nullable Throwable th2, @NonNull String str, @Nullable Object... objArr) {
        o.a(str);
        j(i10, b(), a(str, objArr), th2);
    }

    public void c(@Nullable String str) {
        if (o.d(str)) {
            d("Empty/Null json content");
            return;
        }
        try {
            String trim = str.trim();
            if (trim.startsWith("{")) {
                d(new JSONObject(trim).toString(2));
            } else if (trim.startsWith("[")) {
                d(new JSONArray(trim).toString(2));
            } else {
                p("Invalid Json", new Object[0]);
            }
        } catch (JSONException unused) {
            p("Invalid Json", new Object[0]);
        }
    }

    public void d(@Nullable Object obj) {
        e(3, (Throwable) null, o.f(obj), new Object[0]);
    }

    public void f(@Nullable String str) {
        if (o.d(str)) {
            d("Empty/Null xml content");
            return;
        }
        try {
            StreamSource streamSource = new StreamSource(new StringReader(str));
            StreamResult streamResult = new StreamResult(new StringWriter());
            Transformer newTransformer = TransformerFactory.newInstance().newTransformer();
            newTransformer.setOutputProperty("indent", "yes");
            newTransformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
            newTransformer.transform(streamSource, streamResult);
            d(streamResult.getWriter().toString().replaceFirst(">", ">\n"));
        } catch (TransformerException unused) {
            p("Invalid xml", new Object[0]);
        }
    }

    public void h(@Nullable Throwable th2, @NonNull String str, @Nullable Object... objArr) {
        e(6, th2, str, objArr);
    }

    public void i(@NonNull String str, @Nullable Object... objArr) {
        e(7, (Throwable) null, str, objArr);
    }

    public synchronized void j(int i10, @Nullable String str, @Nullable String str2, @Nullable Throwable th2) {
        if (!(th2 == null || str2 == null)) {
            str2 = str2 + " : " + o.c(th2);
        }
        if (th2 != null && str2 == null) {
            str2 = o.c(th2);
        }
        if (o.d(str2)) {
            str2 = "Empty/NULL log message";
        }
        for (g next : this.f27793b) {
            if (next.b(i10, str)) {
                next.a(i10, str, str2);
            }
        }
    }

    public void k() {
        this.f27793b.clear();
    }

    public void l(@NonNull String str, @Nullable Object... objArr) {
        e(4, (Throwable) null, str, objArr);
    }

    public void m(@NonNull String str, @Nullable Object... objArr) {
        e(3, (Throwable) null, str, objArr);
    }

    public m n(String str) {
        if (str != null) {
            this.f27792a.set(str);
        }
        return this;
    }

    public void o(@NonNull String str, @Nullable Object... objArr) {
        e(2, (Throwable) null, str, objArr);
    }

    public void p(@NonNull String str, @Nullable Object... objArr) {
        h((Throwable) null, str, objArr);
    }

    public void q(@NonNull g gVar) {
        this.f27793b.add(o.a(gVar));
    }

    public void r(@NonNull String str, @Nullable Object... objArr) {
        e(5, (Throwable) null, str, objArr);
    }
}
