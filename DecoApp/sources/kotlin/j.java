package kotlin;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.List;
import kotlin.internal.HidesMembers;
import kotlin.internal.InlineOnly;
import kotlin.internal.b;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00006\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\u001a\r\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\b\u001a\u0015\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\b\u001a\u0015\u0010\b\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\b\u001a\f\u0010\n\u001a\u00020\t*\u00020\u0000H\u0007\u001a\u0014\u0010\f\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0000H\u0007\"!\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\r*\u00020\u00008F¢\u0006\f\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010\"$\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00000\u0014*\u00020\u00008FX\u0004¢\u0006\f\u0012\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"", "Lkotlin/d1;", "f", "Ljava/io/PrintWriter;", "writer", "h", "Ljava/io/PrintStream;", "stream", "g", "", "i", "exception", "a", "", "Ljava/lang/StackTraceElement;", "b", "(Ljava/lang/Throwable;)[Ljava/lang/StackTraceElement;", "getStackTrace$annotations", "(Ljava/lang/Throwable;)V", "stackTrace", "", "d", "(Ljava/lang/Throwable;)Ljava/util/List;", "getSuppressedExceptions$annotations", "suppressedExceptions", "kotlin-stdlib"}, k = 5, mv = {1, 7, 1}, xs = "kotlin/ExceptionsKt")
class j {
    @SinceKotlin(version = "1.1")
    @HidesMembers
    public static void a(@NotNull Throwable th2, @NotNull Throwable th3) {
        f0.p(th2, "<this>");
        f0.p(th3, "exception");
        if (th2 != th3) {
            b.f92413a.a(th2, th3);
        }
    }

    @NotNull
    public static final StackTraceElement[] b(@NotNull Throwable th2) {
        f0.p(th2, "<this>");
        StackTraceElement[] stackTrace = th2.getStackTrace();
        f0.m(stackTrace);
        return stackTrace;
    }

    public static /* synthetic */ void c(Throwable th2) {
    }

    @NotNull
    public static final List<Throwable> d(@NotNull Throwable th2) {
        f0.p(th2, "<this>");
        return b.f92413a.d(th2);
    }

    @SinceKotlin(version = "1.4")
    public static /* synthetic */ void e(Throwable th2) {
    }

    @InlineOnly
    private static final void f(Throwable th2) {
        f0.p(th2, "<this>");
        th2.printStackTrace();
    }

    @InlineOnly
    private static final void g(Throwable th2, PrintStream printStream) {
        f0.p(th2, "<this>");
        f0.p(printStream, "stream");
        th2.printStackTrace(printStream);
    }

    @InlineOnly
    private static final void h(Throwable th2, PrintWriter printWriter) {
        f0.p(th2, "<this>");
        f0.p(printWriter, "writer");
        th2.printStackTrace(printWriter);
    }

    @NotNull
    @SinceKotlin(version = "1.4")
    public static final String i(@NotNull Throwable th2) {
        f0.p(th2, "<this>");
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th2.printStackTrace(printWriter);
        printWriter.flush();
        String stringWriter2 = stringWriter.toString();
        f0.o(stringWriter2, "sw.toString()");
        return stringWriter2;
    }
}
