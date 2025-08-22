package kotlin.io;

import java.io.InputStream;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.internal.InlineOnly;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000L\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0019\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0013\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\b\u001a\u0011\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0004H\b\u001a\u0011\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0006H\b\u001a\u0011\u0010\t\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\bH\b\u001a\u0011\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\nH\b\u001a\u0011\u0010\r\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\fH\b\u001a\u0011\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u000eH\b\u001a\u0011\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0010H\b\u001a\u0011\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0012H\b\u001a\u0011\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0014H\b\u001a\u0013\u0010\u0016\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\b\u001a\u0011\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0004H\b\u001a\u0011\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0006H\b\u001a\u0011\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\bH\b\u001a\u0011\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\nH\b\u001a\u0011\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\fH\b\u001a\u0011\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u000eH\b\u001a\u0011\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0010H\b\u001a\u0011\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0012H\b\u001a\u0011\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0014H\b\u001a\t\u0010 \u001a\u00020\u0002H\b\u001a\b\u0010\"\u001a\u00020!H\u0007\u001a\n\u0010#\u001a\u0004\u0018\u00010!H\u0007\u001a\b\u0010$\u001a\u0004\u0018\u00010!¨\u0006%"}, d2 = {"", "message", "Lkotlin/d1;", "g", "", "e", "", "f", "", "a", "", "h", "", "b", "", "i", "", "d", "", "c", "", "j", "r", "p", "q", "l", "s", "m", "t", "o", "n", "u", "k", "", "w", "x", "v", "kotlin-stdlib"}, k = 2, mv = {1, 7, 1})
@JvmName(name = "ConsoleKt")
public final class c {
    @InlineOnly
    private static final void a(byte b10) {
        System.out.print(Byte.valueOf(b10));
    }

    @InlineOnly
    private static final void b(char c10) {
        System.out.print(c10);
    }

    @InlineOnly
    private static final void c(double d10) {
        System.out.print(d10);
    }

    @InlineOnly
    private static final void d(float f10) {
        System.out.print(f10);
    }

    @InlineOnly
    private static final void e(int i10) {
        System.out.print(i10);
    }

    @InlineOnly
    private static final void f(long j10) {
        System.out.print(j10);
    }

    @InlineOnly
    private static final void g(Object obj) {
        System.out.print(obj);
    }

    @InlineOnly
    private static final void h(short s10) {
        System.out.print(Short.valueOf(s10));
    }

    @InlineOnly
    private static final void i(boolean z10) {
        System.out.print(z10);
    }

    @InlineOnly
    private static final void j(char[] cArr) {
        f0.p(cArr, "message");
        System.out.print(cArr);
    }

    @InlineOnly
    private static final void k() {
        System.out.println();
    }

    @InlineOnly
    private static final void l(byte b10) {
        System.out.println(Byte.valueOf(b10));
    }

    @InlineOnly
    private static final void m(char c10) {
        System.out.println(c10);
    }

    @InlineOnly
    private static final void n(double d10) {
        System.out.println(d10);
    }

    @InlineOnly
    private static final void o(float f10) {
        System.out.println(f10);
    }

    @InlineOnly
    private static final void p(int i10) {
        System.out.println(i10);
    }

    @InlineOnly
    private static final void q(long j10) {
        System.out.println(j10);
    }

    @InlineOnly
    private static final void r(Object obj) {
        System.out.println(obj);
    }

    @InlineOnly
    private static final void s(short s10) {
        System.out.println(Short.valueOf(s10));
    }

    @InlineOnly
    private static final void t(boolean z10) {
        System.out.println(z10);
    }

    @InlineOnly
    private static final void u(char[] cArr) {
        f0.p(cArr, "message");
        System.out.println(cArr);
    }

    @Nullable
    public static final String v() {
        l lVar = l.f92449a;
        InputStream inputStream = System.in;
        f0.o(inputStream, "`in`");
        Charset defaultCharset = Charset.defaultCharset();
        f0.o(defaultCharset, "defaultCharset()");
        return lVar.d(inputStream, defaultCharset);
    }

    @NotNull
    @SinceKotlin(version = "1.6")
    public static final String w() {
        String x10 = x();
        if (x10 != null) {
            return x10;
        }
        throw new ReadAfterEOFException("EOF has already been reached");
    }

    @SinceKotlin(version = "1.6")
    @Nullable
    public static final String x() {
        return v();
    }
}
