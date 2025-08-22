package androidx.window.core;

import androidx.window.core.SpecificationComputer;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B'\u0012\u0006\u0010\u0010\u001a\u00028\u0000\u0012\u0006\u0010\u0014\u001a\u00020\u0004\u0012\u0006\u0010\u001a\u001a\u00020\u0015\u0012\u0006\u0010\u001e\u001a\u00020\u001b¢\u0006\u0004\b\u001f\u0010 J/\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0016J\u000f\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0010\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\fR\u0017\u0010\u0014\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u001a\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001e\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001c\u001a\u0004\b\u0016\u0010\u001d¨\u0006!"}, d2 = {"Landroidx/window/core/f;", "", "T", "Landroidx/window/core/SpecificationComputer;", "", "message", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "condition", "c", "a", "()Ljava/lang/Object;", "b", "Ljava/lang/Object;", "f", "value", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "tag", "Landroidx/window/core/SpecificationComputer$VerificationMode;", "d", "Landroidx/window/core/SpecificationComputer$VerificationMode;", "g", "()Landroidx/window/core/SpecificationComputer$VerificationMode;", "verificationMode", "Landroidx/window/core/e;", "Landroidx/window/core/e;", "()Landroidx/window/core/e;", "logger", "<init>", "(Ljava/lang/Object;Ljava/lang/String;Landroidx/window/core/SpecificationComputer$VerificationMode;Landroidx/window/core/e;)V", "window_release"}, k = 1, mv = {1, 6, 0})
final class f<T> extends SpecificationComputer<T> {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final T f15303b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f15304c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final SpecificationComputer.VerificationMode f15305d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final e f15306e;

    public f(@NotNull T t10, @NotNull String str, @NotNull SpecificationComputer.VerificationMode verificationMode, @NotNull e eVar) {
        f0.p(t10, "value");
        f0.p(str, "tag");
        f0.p(verificationMode, "verificationMode");
        f0.p(eVar, "logger");
        this.f15303b = t10;
        this.f15304c = str;
        this.f15305d = verificationMode;
        this.f15306e = eVar;
    }

    @NotNull
    public T a() {
        return this.f15303b;
    }

    @NotNull
    public SpecificationComputer<T> c(@NotNull String str, @NotNull l<? super T, Boolean> lVar) {
        f0.p(str, "message");
        f0.p(lVar, "condition");
        if (lVar.invoke(this.f15303b).booleanValue()) {
            return this;
        }
        return new d(this.f15303b, this.f15304c, str, this.f15306e, this.f15305d);
    }

    @NotNull
    public final e d() {
        return this.f15306e;
    }

    @NotNull
    public final String e() {
        return this.f15304c;
    }

    @NotNull
    public final T f() {
        return this.f15303b;
    }

    @NotNull
    public final SpecificationComputer.VerificationMode g() {
        return this.f15305d;
    }
}
