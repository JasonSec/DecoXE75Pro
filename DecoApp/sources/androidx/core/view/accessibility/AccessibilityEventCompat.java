package androidx.core.view.accessibility;

import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityRecord;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public final class AccessibilityEventCompat {
    public static final int A = 128;
    public static final int B = 256;
    public static final int C = 512;
    public static final int D = -1;
    @Deprecated

    /* renamed from: a  reason: collision with root package name */
    public static final int f9650a = 128;
    @Deprecated

    /* renamed from: b  reason: collision with root package name */
    public static final int f9651b = 256;
    @Deprecated

    /* renamed from: c  reason: collision with root package name */
    public static final int f9652c = 512;
    @Deprecated

    /* renamed from: d  reason: collision with root package name */
    public static final int f9653d = 1024;
    @Deprecated

    /* renamed from: e  reason: collision with root package name */
    public static final int f9654e = 2048;
    @Deprecated

    /* renamed from: f  reason: collision with root package name */
    public static final int f9655f = 4096;
    @Deprecated

    /* renamed from: g  reason: collision with root package name */
    public static final int f9656g = 8192;

    /* renamed from: h  reason: collision with root package name */
    public static final int f9657h = 16384;

    /* renamed from: i  reason: collision with root package name */
    public static final int f9658i = 32768;

    /* renamed from: j  reason: collision with root package name */
    public static final int f9659j = 65536;

    /* renamed from: k  reason: collision with root package name */
    public static final int f9660k = 131072;

    /* renamed from: l  reason: collision with root package name */
    public static final int f9661l = 262144;

    /* renamed from: m  reason: collision with root package name */
    public static final int f9662m = 524288;

    /* renamed from: n  reason: collision with root package name */
    public static final int f9663n = 1048576;

    /* renamed from: o  reason: collision with root package name */
    public static final int f9664o = 2097152;

    /* renamed from: p  reason: collision with root package name */
    public static final int f9665p = 4194304;

    /* renamed from: q  reason: collision with root package name */
    public static final int f9666q = 8388608;

    /* renamed from: r  reason: collision with root package name */
    public static final int f9667r = 16777216;

    /* renamed from: s  reason: collision with root package name */
    public static final int f9668s = 0;

    /* renamed from: t  reason: collision with root package name */
    public static final int f9669t = 1;

    /* renamed from: u  reason: collision with root package name */
    public static final int f9670u = 2;

    /* renamed from: v  reason: collision with root package name */
    public static final int f9671v = 4;

    /* renamed from: w  reason: collision with root package name */
    public static final int f9672w = 8;

    /* renamed from: x  reason: collision with root package name */
    public static final int f9673x = 16;

    /* renamed from: y  reason: collision with root package name */
    public static final int f9674y = 32;

    /* renamed from: z  reason: collision with root package name */
    public static final int f9675z = 64;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface ContentChangeType {
    }

    @RequiresApi(16)
    static class a {
        private a() {
        }

        @DoNotInline
        static int a(AccessibilityEvent accessibilityEvent) {
            return accessibilityEvent.getAction();
        }

        @DoNotInline
        static int b(AccessibilityEvent accessibilityEvent) {
            return accessibilityEvent.getMovementGranularity();
        }

        @DoNotInline
        static void c(AccessibilityEvent accessibilityEvent, int i10) {
            accessibilityEvent.setAction(i10);
        }

        @DoNotInline
        static void d(AccessibilityEvent accessibilityEvent, int i10) {
            accessibilityEvent.setMovementGranularity(i10);
        }
    }

    @RequiresApi(19)
    static class b {
        private b() {
        }

        @DoNotInline
        static int a(AccessibilityEvent accessibilityEvent) {
            return accessibilityEvent.getContentChangeTypes();
        }

        @DoNotInline
        static void b(AccessibilityEvent accessibilityEvent, int i10) {
            accessibilityEvent.setContentChangeTypes(i10);
        }
    }

    private AccessibilityEventCompat() {
    }

    @Deprecated
    public static void a(AccessibilityEvent accessibilityEvent, l0 l0Var) {
        accessibilityEvent.appendRecord((AccessibilityRecord) l0Var.g());
    }

    @Deprecated
    public static l0 b(AccessibilityEvent accessibilityEvent) {
        return new l0(accessibilityEvent);
    }

    public static int c(@NonNull AccessibilityEvent accessibilityEvent) {
        return a.a(accessibilityEvent);
    }

    public static int d(@NonNull AccessibilityEvent accessibilityEvent) {
        return b.a(accessibilityEvent);
    }

    public static int e(@NonNull AccessibilityEvent accessibilityEvent) {
        return a.b(accessibilityEvent);
    }

    @Deprecated
    public static l0 f(AccessibilityEvent accessibilityEvent, int i10) {
        return new l0(accessibilityEvent.getRecord(i10));
    }

    @Deprecated
    public static int g(AccessibilityEvent accessibilityEvent) {
        return accessibilityEvent.getRecordCount();
    }

    public static void h(@NonNull AccessibilityEvent accessibilityEvent, int i10) {
        a.c(accessibilityEvent, i10);
    }

    public static void i(@NonNull AccessibilityEvent accessibilityEvent, int i10) {
        b.b(accessibilityEvent, i10);
    }

    public static void j(@NonNull AccessibilityEvent accessibilityEvent, int i10) {
        a.d(accessibilityEvent, i10);
    }
}
