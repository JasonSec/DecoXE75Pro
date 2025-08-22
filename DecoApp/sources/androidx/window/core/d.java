package androidx.window.core;

import androidx.window.core.SpecificationComputer;
import gm.l;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B/\u0012\u0006\u0010\u0010\u001a\u00028\u0000\u0012\u0006\u0010\u0014\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u001b\u001a\u00020\u0017\u0012\u0006\u0010 \u001a\u00020\u001c¢\u0006\u0004\b%\u0010&J/\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0016J\u0011\u0010\u000b\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0010\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\fR\u0017\u0010\u0014\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013R\u0017\u0010\u001b\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010 \u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010$\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\"\u001a\u0004\b\u0015\u0010#¨\u0006'"}, d2 = {"Landroidx/window/core/d;", "", "T", "Landroidx/window/core/SpecificationComputer;", "", "message", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "condition", "c", "a", "()Ljava/lang/Object;", "b", "Ljava/lang/Object;", "h", "value", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "tag", "d", "f", "Landroidx/window/core/e;", "e", "Landroidx/window/core/e;", "()Landroidx/window/core/e;", "logger", "Landroidx/window/core/SpecificationComputer$VerificationMode;", "Landroidx/window/core/SpecificationComputer$VerificationMode;", "i", "()Landroidx/window/core/SpecificationComputer$VerificationMode;", "verificationMode", "Landroidx/window/core/WindowStrictModeException;", "Landroidx/window/core/WindowStrictModeException;", "()Landroidx/window/core/WindowStrictModeException;", "exception", "<init>", "(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Landroidx/window/core/e;Landroidx/window/core/SpecificationComputer$VerificationMode;)V", "window_release"}, k = 1, mv = {1, 6, 0})
final class d<T> extends SpecificationComputer<T> {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final T f15296b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f15297c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final String f15298d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final e f15299e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final SpecificationComputer.VerificationMode f15300f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final WindowStrictModeException f15301g;

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15302a;

        static {
            int[] iArr = new int[SpecificationComputer.VerificationMode.values().length];
            iArr[SpecificationComputer.VerificationMode.STRICT.ordinal()] = 1;
            iArr[SpecificationComputer.VerificationMode.LOG.ordinal()] = 2;
            iArr[SpecificationComputer.VerificationMode.QUIET.ordinal()] = 3;
            f15302a = iArr;
        }
    }

    public d(@NotNull T t10, @NotNull String str, @NotNull String str2, @NotNull e eVar, @NotNull SpecificationComputer.VerificationMode verificationMode) {
        f0.p(t10, "value");
        f0.p(str, "tag");
        f0.p(str2, "message");
        f0.p(eVar, "logger");
        f0.p(verificationMode, "verificationMode");
        this.f15296b = t10;
        this.f15297c = str;
        this.f15298d = str2;
        this.f15299e = eVar;
        this.f15300f = verificationMode;
        WindowStrictModeException windowStrictModeException = new WindowStrictModeException(b(t10, str2));
        StackTraceElement[] stackTrace = windowStrictModeException.getStackTrace();
        f0.o(stackTrace, "stackTrace");
        Object[] array = ArraysKt___ArraysKt.M9(stackTrace, 2).toArray(new StackTraceElement[0]);
        if (array != null) {
            windowStrictModeException.setStackTrace((StackTraceElement[]) array);
            this.f15301g = windowStrictModeException;
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }

    @Nullable
    public T a() {
        int i10 = a.f15302a[this.f15300f.ordinal()];
        if (i10 == 1) {
            throw this.f15301g;
        } else if (i10 == 2) {
            this.f15299e.debug(this.f15297c, b(this.f15296b, this.f15298d));
            return null;
        } else if (i10 == 3) {
            return null;
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    public SpecificationComputer<T> c(@NotNull String str, @NotNull l<? super T, Boolean> lVar) {
        f0.p(str, "message");
        f0.p(lVar, "condition");
        return this;
    }

    @NotNull
    public final WindowStrictModeException d() {
        return this.f15301g;
    }

    @NotNull
    public final e e() {
        return this.f15299e;
    }

    @NotNull
    public final String f() {
        return this.f15298d;
    }

    @NotNull
    public final String g() {
        return this.f15297c;
    }

    @NotNull
    public final T h() {
        return this.f15296b;
    }

    @NotNull
    public final SpecificationComputer.VerificationMode i() {
        return this.f15300f;
    }
}
