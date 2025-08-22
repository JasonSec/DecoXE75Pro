package g7;

import java.lang.Thread;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0007J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000b¨\u0006\u0011"}, d2 = {"Lg7/a;", "Ljava/lang/Thread$UncaughtExceptionHandler;", "customCrashHandler", "Lkotlin/d1;", "a", "Ljava/lang/Thread;", "t", "", "throwable", "uncaughtException", "b", "Ljava/lang/Thread$UncaughtExceptionHandler;", "mDefaultExceptionHandler", "c", "mCustomExceptionHandler", "<init>", "()V", "extensions_release"}, k = 1, mv = {1, 7, 1})
public final class a implements Thread.UncaughtExceptionHandler {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f33143a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private static Thread.UncaughtExceptionHandler f33144b = Thread.getDefaultUncaughtExceptionHandler();
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private static Thread.UncaughtExceptionHandler f33145c;

    static {
        a aVar = new a();
        f33143a = aVar;
        if (Thread.getDefaultUncaughtExceptionHandler() != aVar) {
        }
        Thread.setDefaultUncaughtExceptionHandler(aVar);
    }

    private a() {
    }

    @JvmStatic
    public static final void a(@Nullable Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        f33145c = uncaughtExceptionHandler;
    }

    public void uncaughtException(@NotNull Thread thread, @NotNull Throwable th2) {
        f0.p(thread, "t");
        f0.p(th2, "throwable");
        try {
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = f33145c;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th2);
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = f33144b;
            if (uncaughtExceptionHandler2 != null) {
                uncaughtExceptionHandler2.uncaughtException(thread, th2);
            }
            Thread.sleep(1000);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
        System.exit(0);
        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }
}
