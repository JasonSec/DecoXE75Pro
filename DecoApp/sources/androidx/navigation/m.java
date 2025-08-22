package androidx.navigation;

import android.os.Bundle;
import androidx.navigation.l;
import gm.a;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B#\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0005\u001a\u00020\u0004H\u0016R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0018\u0010\u0011\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00028\u00008VX\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0012¨\u0006\u0016"}, d2 = {"Landroidx/navigation/m;", "Landroidx/navigation/l;", "Args", "Lkotlin/p;", "", "isInitialized", "Lkotlin/reflect/d;", "a", "Lkotlin/reflect/d;", "navArgsClass", "Lkotlin/Function0;", "Landroid/os/Bundle;", "b", "Lgm/a;", "argumentProducer", "c", "Landroidx/navigation/l;", "cached", "()Landroidx/navigation/l;", "value", "<init>", "(Lkotlin/reflect/d;Lgm/a;)V", "navigation-common_release"}, k = 1, mv = {1, 6, 0})
public final class m<Args extends l> implements p<Args> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final d<Args> f12700a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final a<Bundle> f12701b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private Args f12702c;

    public m(@NotNull d<Args> dVar, @NotNull a<Bundle> aVar) {
        f0.p(dVar, "navArgsClass");
        f0.p(aVar, "argumentProducer");
        this.f12700a = dVar;
        this.f12701b = aVar;
    }

    @NotNull
    /* renamed from: a */
    public Args getValue() {
        Args args = this.f12702c;
        if (args != null) {
            return args;
        }
        Bundle invoke = this.f12701b.invoke();
        Method method = n.a().get(this.f12700a);
        if (method == null) {
            Class<Args> e10 = fm.a.e(this.f12700a);
            Class[] b10 = n.b();
            method = e10.getMethod("fromBundle", (Class[]) Arrays.copyOf(b10, b10.length));
            n.a().put(this.f12700a, method);
            f0.o(method, "navArgsClass.java.getMet…hod\n                    }");
        }
        Args invoke2 = method.invoke((Object) null, new Object[]{invoke});
        if (invoke2 != null) {
            Args args2 = (l) invoke2;
            this.f12702c = args2;
            return args2;
        }
        throw new NullPointerException("null cannot be cast to non-null type Args of androidx.navigation.NavArgsLazy");
    }

    public boolean isInitialized() {
        return this.f12702c != null;
    }
}
