package androidx.navigation;

import androidx.lifecycle.u0;
import androidx.lifecycle.w0;
import androidx.lifecycle.z0;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00102\u00020\u00012\u00020\u0002:\u0001\u0010B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003J\b\u0010\u0007\u001a\u00020\u0005H\u0014J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016R \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\f¨\u0006\u0011"}, d2 = {"Landroidx/navigation/s;", "Landroidx/lifecycle/u0;", "Landroidx/navigation/k0;", "", "backStackEntryId", "Lkotlin/d1;", "c", "onCleared", "Landroidx/lifecycle/z0;", "a", "toString", "", "Ljava/util/Map;", "viewModelStores", "<init>", "()V", "b", "navigation-runtime_release"}, k = 1, mv = {1, 6, 0})
public final class s extends u0 implements k0 {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final b f12731b = new b((u) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final w0.b f12732c = new a();
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, z0> f12733a = new LinkedHashMap();

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"androidx/navigation/s$a", "Landroidx/lifecycle/w0$b;", "Landroidx/lifecycle/u0;", "T", "Ljava/lang/Class;", "modelClass", "a", "(Ljava/lang/Class;)Landroidx/lifecycle/u0;", "navigation-runtime_release"}, k = 1, mv = {1, 6, 0})
    public static final class a implements w0.b {
        a() {
        }

        @NotNull
        public <T extends u0> T a(@NotNull Class<T> cls) {
            f0.p(cls, "modelClass");
            return new s();
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Landroidx/navigation/s$b;", "", "Landroidx/lifecycle/z0;", "viewModelStore", "Landroidx/navigation/s;", "a", "Landroidx/lifecycle/w0$b;", "FACTORY", "Landroidx/lifecycle/w0$b;", "<init>", "()V", "navigation-runtime_release"}, k = 1, mv = {1, 6, 0})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(u uVar) {
            this();
        }

        @JvmStatic
        @NotNull
        public final s a(@NotNull z0 z0Var) {
            f0.p(z0Var, "viewModelStore");
            return (s) new w0(z0Var, s.f12732c, (y0.a) null, 4, (u) null).a(s.class);
        }
    }

    @JvmStatic
    @NotNull
    public static final s d(@NotNull z0 z0Var) {
        return f12731b.a(z0Var);
    }

    @NotNull
    public z0 a(@NotNull String str) {
        f0.p(str, "backStackEntryId");
        z0 z0Var = this.f12733a.get(str);
        if (z0Var != null) {
            return z0Var;
        }
        z0 z0Var2 = new z0();
        this.f12733a.put(str, z0Var2);
        return z0Var2;
    }

    public final void c(@NotNull String str) {
        f0.p(str, "backStackEntryId");
        z0 remove = this.f12733a.remove(str);
        if (remove != null) {
            remove.a();
        }
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        for (z0 a10 : this.f12733a.values()) {
            a10.a();
        }
        this.f12733a.clear();
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("NavControllerViewModel{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("} ViewModelStores (");
        Iterator<String> it2 = this.f12733a.keySet().iterator();
        while (it2.hasNext()) {
            sb2.append(it2.next());
            if (it2.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(')');
        String sb3 = sb2.toString();
        f0.o(sb3, "sb.toString()");
        return sb3;
    }
}
