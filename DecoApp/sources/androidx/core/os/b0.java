package androidx.core.os;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Method;

@Deprecated
public final class b0 {

    /* renamed from: a  reason: collision with root package name */
    private static final String f9161a = "TraceCompat";

    /* renamed from: b  reason: collision with root package name */
    private static long f9162b;

    /* renamed from: c  reason: collision with root package name */
    private static Method f9163c;

    /* renamed from: d  reason: collision with root package name */
    private static Method f9164d;

    /* renamed from: e  reason: collision with root package name */
    private static Method f9165e;

    /* renamed from: f  reason: collision with root package name */
    private static Method f9166f;

    @RequiresApi(18)
    static class a {
        private a() {
        }

        @DoNotInline
        static void a(String str) {
            Trace.beginSection(str);
        }

        @DoNotInline
        static void b() {
            Trace.endSection();
        }
    }

    @RequiresApi(29)
    static class b {
        private b() {
        }

        @DoNotInline
        static void a(String str, int i10) {
            Trace.beginAsyncSection(str, i10);
        }

        @DoNotInline
        static void b(String str, int i10) {
            Trace.endAsyncSection(str, i10);
        }

        @DoNotInline
        static boolean c() {
            return Trace.isEnabled();
        }

        @DoNotInline
        static void d(String str, long j10) {
            Trace.setCounter(str, j10);
        }
    }

    static {
        Class<String> cls = String.class;
        Class<Trace> cls2 = Trace.class;
        if (Build.VERSION.SDK_INT < 29) {
            try {
                f9162b = cls2.getField("TRACE_TAG_APP").getLong((Object) null);
                Class cls3 = Long.TYPE;
                f9163c = cls2.getMethod("isTagEnabled", new Class[]{cls3});
                Class cls4 = Integer.TYPE;
                f9164d = cls2.getMethod("asyncTraceBegin", new Class[]{cls3, cls, cls4});
                f9165e = cls2.getMethod("asyncTraceEnd", new Class[]{cls3, cls, cls4});
                f9166f = cls2.getMethod("traceCounter", new Class[]{cls3, cls, cls4});
            } catch (Exception e10) {
                Log.i(f9161a, "Unable to initialize via reflection.", e10);
            }
        }
    }

    private b0() {
    }

    public static void a(@NonNull String str, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            b.a(str, i10);
            return;
        }
        try {
            f9164d.invoke((Object) null, new Object[]{Long.valueOf(f9162b), str, Integer.valueOf(i10)});
        } catch (Exception unused) {
            Log.v(f9161a, "Unable to invoke asyncTraceBegin() via reflection.");
        }
    }

    public static void b(@NonNull String str) {
        a.a(str);
    }

    public static void c(@NonNull String str, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            b.b(str, i10);
            return;
        }
        try {
            f9165e.invoke((Object) null, new Object[]{Long.valueOf(f9162b), str, Integer.valueOf(i10)});
        } catch (Exception unused) {
            Log.v(f9161a, "Unable to invoke endAsyncSection() via reflection.");
        }
    }

    public static void d() {
        a.b();
    }

    public static boolean e() {
        if (Build.VERSION.SDK_INT >= 29) {
            return b.c();
        }
        try {
            return ((Boolean) f9163c.invoke((Object) null, new Object[]{Long.valueOf(f9162b)})).booleanValue();
        } catch (Exception unused) {
            Log.v(f9161a, "Unable to invoke isTagEnabled() via reflection.");
            return false;
        }
    }

    public static void f(@NonNull String str, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            b.d(str, (long) i10);
            return;
        }
        try {
            f9166f.invoke((Object) null, new Object[]{Long.valueOf(f9162b), str, Integer.valueOf(i10)});
        } catch (Exception unused) {
            Log.v(f9161a, "Unable to invoke traceCounter() via reflection.");
        }
    }
}
