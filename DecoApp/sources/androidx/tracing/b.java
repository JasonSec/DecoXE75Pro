package androidx.tracing;

import android.annotation.SuppressLint;
import android.os.Trace;
import android.util.Log;
import androidx.annotation.NonNull;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    static final String f14425a = "Trace";

    /* renamed from: b  reason: collision with root package name */
    private static long f14426b;

    /* renamed from: c  reason: collision with root package name */
    private static Method f14427c;

    /* renamed from: d  reason: collision with root package name */
    private static Method f14428d;

    /* renamed from: e  reason: collision with root package name */
    private static Method f14429e;

    /* renamed from: f  reason: collision with root package name */
    private static Method f14430f;

    private b() {
    }

    @SuppressLint({"NewApi"})
    public static void a(@NonNull String str, int i10) {
        try {
            if (f14428d == null) {
                d.a(str, i10);
                return;
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        b(str, i10);
    }

    private static void b(@NonNull String str, int i10) {
        try {
            if (f14428d == null) {
                f14428d = Trace.class.getMethod("asyncTraceBegin", new Class[]{Long.TYPE, String.class, Integer.TYPE});
            }
            f14428d.invoke((Object) null, new Object[]{Long.valueOf(f14426b), str, Integer.valueOf(i10)});
        } catch (Exception e10) {
            g("asyncTraceBegin", e10);
        }
    }

    public static void c(@NonNull String str) {
        c.a(str);
    }

    @SuppressLint({"NewApi"})
    public static void d(@NonNull String str, int i10) {
        try {
            if (f14429e == null) {
                d.b(str, i10);
                return;
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        e(str, i10);
    }

    private static void e(@NonNull String str, int i10) {
        try {
            if (f14429e == null) {
                f14429e = Trace.class.getMethod("asyncTraceEnd", new Class[]{Long.TYPE, String.class, Integer.TYPE});
            }
            f14429e.invoke((Object) null, new Object[]{Long.valueOf(f14426b), str, Integer.valueOf(i10)});
        } catch (Exception e10) {
            g("asyncTraceEnd", e10);
        }
    }

    public static void f() {
        c.b();
    }

    private static void g(@NonNull String str, @NonNull Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new RuntimeException(cause);
        }
        Log.v(f14425a, "Unable to call " + str + " via reflection", exc);
    }

    @SuppressLint({"NewApi"})
    public static boolean h() {
        try {
            if (f14427c == null) {
                return Trace.isEnabled();
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        return i();
    }

    private static boolean i() {
        Class<Trace> cls = Trace.class;
        try {
            if (f14427c == null) {
                f14426b = cls.getField("TRACE_TAG_APP").getLong((Object) null);
                f14427c = cls.getMethod("isTagEnabled", new Class[]{Long.TYPE});
            }
            return ((Boolean) f14427c.invoke((Object) null, new Object[]{Long.valueOf(f14426b)})).booleanValue();
        } catch (Exception e10) {
            g("isTagEnabled", e10);
            return false;
        }
    }

    @SuppressLint({"NewApi"})
    public static void j(@NonNull String str, int i10) {
        try {
            if (f14430f == null) {
                d.c(str, i10);
                return;
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        k(str, i10);
    }

    private static void k(@NonNull String str, int i10) {
        try {
            if (f14430f == null) {
                f14430f = Trace.class.getMethod("traceCounter", new Class[]{Long.TYPE, String.class, Integer.TYPE});
            }
            f14430f.invoke((Object) null, new Object[]{Long.valueOf(f14426b), str, Integer.valueOf(i10)});
        } catch (Exception e10) {
            g("traceCounter", e10);
        }
    }
}
