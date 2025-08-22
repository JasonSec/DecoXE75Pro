package com.orhanobut.logger;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;

public class l implements f {

    /* renamed from: f  reason: collision with root package name */
    private static final int f27794f = 4000;

    /* renamed from: g  reason: collision with root package name */
    private static final int f27795g = 5;

    /* renamed from: h  reason: collision with root package name */
    private static final char f27796h = '┌';

    /* renamed from: i  reason: collision with root package name */
    private static final char f27797i = '└';

    /* renamed from: j  reason: collision with root package name */
    private static final char f27798j = '├';

    /* renamed from: k  reason: collision with root package name */
    private static final char f27799k = '│';

    /* renamed from: l  reason: collision with root package name */
    private static final String f27800l = "────────────────────────────────────────────────────────";

    /* renamed from: m  reason: collision with root package name */
    private static final String f27801m = "┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄";

    /* renamed from: n  reason: collision with root package name */
    private static final String f27802n = "┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────";

    /* renamed from: o  reason: collision with root package name */
    private static final String f27803o = "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────";

    /* renamed from: p  reason: collision with root package name */
    private static final String f27804p = "├┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄";

    /* renamed from: a  reason: collision with root package name */
    private final int f27805a;

    /* renamed from: b  reason: collision with root package name */
    private final int f27806b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f27807c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private final h f27808d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private final String f27809e;

    public static class b {

        /* renamed from: a  reason: collision with root package name */
        int f27810a;

        /* renamed from: b  reason: collision with root package name */
        int f27811b;

        /* renamed from: c  reason: collision with root package name */
        boolean f27812c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        h f27813d;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        String f27814e;

        private b() {
            this.f27810a = 2;
            this.f27811b = 0;
            this.f27812c = true;
            this.f27814e = "PRETTY_LOGGER";
        }

        @NonNull
        public l a() {
            if (this.f27813d == null) {
                this.f27813d = new i();
            }
            return new l(this);
        }

        @NonNull
        public b b(@Nullable h hVar) {
            this.f27813d = hVar;
            return this;
        }

        @NonNull
        public b c(int i10) {
            this.f27810a = i10;
            return this;
        }

        @NonNull
        public b d(int i10) {
            this.f27811b = i10;
            return this;
        }

        @NonNull
        public b e(boolean z10) {
            this.f27812c = z10;
            return this;
        }

        @NonNull
        public b f(@Nullable String str) {
            this.f27814e = str;
            return this;
        }
    }

    private l(@NonNull b bVar) {
        o.a(bVar);
        this.f27805a = bVar.f27810a;
        this.f27806b = bVar.f27811b;
        this.f27807c = bVar.f27812c;
        this.f27808d = bVar.f27813d;
        this.f27809e = bVar.f27814e;
    }

    @Nullable
    private String b(@Nullable String str) {
        if (o.d(str) || o.b(this.f27809e, str)) {
            return this.f27809e;
        }
        return this.f27809e + "-" + str;
    }

    private String c(@NonNull String str) {
        o.a(str);
        return str.substring(str.lastIndexOf(com.alibaba.android.arouter.utils.b.f17338h) + 1);
    }

    private int d(@NonNull StackTraceElement[] stackTraceElementArr) {
        o.a(stackTraceElementArr);
        for (int i10 = 5; i10 < stackTraceElementArr.length; i10++) {
            String className = stackTraceElementArr[i10].getClassName();
            if (!className.equals(k.class.getName()) && !className.equals(j.class.getName())) {
                return i10 - 1;
            }
        }
        return -1;
    }

    private void e(int i10, @Nullable String str) {
        f(i10, str, f27803o);
    }

    private void f(int i10, @Nullable String str, @NonNull String str2) {
        o.a(str2);
        this.f27808d.a(i10, str, str2);
    }

    private void g(int i10, @Nullable String str, @NonNull String str2) {
        o.a(str2);
        for (String str3 : str2.split(System.getProperty("line.separator"))) {
            f(i10, str, "│ " + str3);
        }
    }

    private void h(int i10, @Nullable String str) {
        f(i10, str, f27804p);
    }

    private void i(int i10, @Nullable String str, int i11) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (this.f27807c) {
            f(i10, str, "│ Thread: " + Thread.currentThread().getName());
            h(i10, str);
        }
        int d10 = d(stackTrace) + this.f27806b;
        if (i11 + d10 > stackTrace.length) {
            i11 = (stackTrace.length - d10) - 1;
        }
        String str2 = "";
        while (i11 > 0) {
            int i12 = i11 + d10;
            if (i12 < stackTrace.length) {
                str2 = str2 + "   ";
                f(i10, str, f27799k + ' ' + str2 + c(stackTrace[i12].getClassName()) + com.alibaba.android.arouter.utils.b.f17338h + stackTrace[i12].getMethodName() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + " (" + stackTrace[i12].getFileName() + ":" + stackTrace[i12].getLineNumber() + ")");
            }
            i11--;
        }
    }

    private void j(int i10, @Nullable String str) {
        f(i10, str, f27802n);
    }

    @NonNull
    public static b k() {
        return new b();
    }

    public void a(int i10, @Nullable String str, @NonNull String str2) {
        o.a(str2);
        String b10 = b(str);
        j(i10, b10);
        i(i10, b10, this.f27805a);
        byte[] bytes = str2.getBytes();
        int length = bytes.length;
        if (length <= 4000) {
            if (this.f27805a > 0) {
                h(i10, b10);
            }
            g(i10, b10, str2);
            e(i10, b10);
            return;
        }
        if (this.f27805a > 0) {
            h(i10, b10);
        }
        for (int i11 = 0; i11 < length; i11 += 4000) {
            g(i10, b10, new String(bytes, i11, Math.min(length - i11, 4000)));
        }
        e(i10, b10);
    }
}
