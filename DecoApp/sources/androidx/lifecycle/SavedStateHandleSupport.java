package androidx.lifecycle;

import android.os.Bundle;
import androidx.annotation.MainThread;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.w0;
import androidx.savedstate.c;
import androidx.savedstate.e;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import org.jetbrains.annotations.NotNull;
import y0.a;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0004\u001a\u00020\u0003\"\f\b\u0000\u0010\u0002*\u00020\u0000*\u00020\u0001*\u00028\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a*\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002\u001a\f\u0010\u000f\u001a\u00020\f*\u00020\u000eH\u0007\"\u0014\u0010\u0011\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\r\u0010\u0010\"\u0014\u0010\u0012\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\"\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00000\u00138\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0014\"\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u00138\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014\"\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u00138\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0014\"\u0018\u0010\u001c\u001a\u00020\u001a*\u00020\u00018@X\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u001b\"\u0018\u0010\u001f\u001a\u00020\u001d*\u00020\u00008@X\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u001e¨\u0006 "}, d2 = {"Landroidx/savedstate/e;", "Landroidx/lifecycle/a1;", "T", "Lkotlin/d1;", "c", "(Landroidx/savedstate/e;)V", "savedStateRegistryOwner", "viewModelStoreOwner", "", "key", "Landroid/os/Bundle;", "defaultArgs", "Landroidx/lifecycle/m0;", "a", "Ly0/a;", "b", "Ljava/lang/String;", "VIEWMODEL_KEY", "SAVED_STATE_KEY", "Ly0/a$b;", "Ly0/a$b;", "SAVED_STATE_REGISTRY_OWNER_KEY", "d", "VIEW_MODEL_STORE_OWNER_KEY", "e", "DEFAULT_ARGS_KEY", "Landroidx/lifecycle/n0;", "(Landroidx/lifecycle/a1;)Landroidx/lifecycle/n0;", "savedStateHandlesVM", "Landroidx/lifecycle/SavedStateHandlesProvider;", "(Landroidx/savedstate/e;)Landroidx/lifecycle/SavedStateHandlesProvider;", "savedStateHandlesProvider", "lifecycle-viewmodel-savedstate_release"}, k = 2, mv = {1, 6, 0})
@JvmName(name = "SavedStateHandleSupport")
public final class SavedStateHandleSupport {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static final String f11930a = "androidx.lifecycle.internal.SavedStateHandlesVM";
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final String f11931b = "androidx.lifecycle.internal.SavedStateHandlesProvider";
    @NotNull
    @JvmField

    /* renamed from: c  reason: collision with root package name */
    public static final a.b<e> f11932c = new b();
    @NotNull
    @JvmField

    /* renamed from: d  reason: collision with root package name */
    public static final a.b<a1> f11933d = new c();
    @NotNull
    @JvmField

    /* renamed from: e  reason: collision with root package name */
    public static final a.b<Bundle> f11934e = new a();

    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"androidx/lifecycle/SavedStateHandleSupport$a", "Ly0/a$b;", "Landroid/os/Bundle;", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {1, 6, 0})
    public static final class a implements a.b<Bundle> {
        a() {
        }
    }

    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"androidx/lifecycle/SavedStateHandleSupport$b", "Ly0/a$b;", "Landroidx/savedstate/e;", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {1, 6, 0})
    public static final class b implements a.b<e> {
        b() {
        }
    }

    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"androidx/lifecycle/SavedStateHandleSupport$c", "Ly0/a$b;", "Landroidx/lifecycle/a1;", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {1, 6, 0})
    public static final class c implements a.b<a1> {
        c() {
        }
    }

    private static final m0 a(e eVar, a1 a1Var, String str, Bundle bundle) {
        SavedStateHandlesProvider d10 = d(eVar);
        n0 e10 = e(a1Var);
        m0 m0Var = e10.b().get(str);
        if (m0Var != null) {
            return m0Var;
        }
        m0 a10 = m0.f12010f.a(d10.b(str), bundle);
        e10.b().put(str, a10);
        return a10;
    }

    @NotNull
    @MainThread
    public static final m0 b(@NotNull y0.a aVar) {
        f0.p(aVar, "<this>");
        e eVar = (e) aVar.a(f11932c);
        if (eVar != null) {
            a1 a1Var = (a1) aVar.a(f11933d);
            if (a1Var != null) {
                Bundle bundle = (Bundle) aVar.a(f11934e);
                String str = (String) aVar.a(w0.c.f12066d);
                if (str != null) {
                    return a(eVar, a1Var, str, bundle);
                }
                throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            }
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
    }

    @MainThread
    public static final <T extends e & a1> void c(@NotNull T t10) {
        f0.p(t10, "<this>");
        Lifecycle.State b10 = t10.getLifecycle().b();
        f0.o(b10, "lifecycle.currentState");
        if (!(b10 == Lifecycle.State.INITIALIZED || b10 == Lifecycle.State.CREATED)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        } else if (t10.getSavedStateRegistry().c(f11931b) == null) {
            SavedStateHandlesProvider savedStateHandlesProvider = new SavedStateHandlesProvider(t10.getSavedStateRegistry(), (a1) t10);
            t10.getSavedStateRegistry().j(f11931b, savedStateHandlesProvider);
            t10.getLifecycle().a(new SavedStateHandleAttacher(savedStateHandlesProvider));
        }
    }

    @NotNull
    public static final SavedStateHandlesProvider d(@NotNull e eVar) {
        f0.p(eVar, "<this>");
        c.C0137c c10 = eVar.getSavedStateRegistry().c(f11931b);
        SavedStateHandlesProvider savedStateHandlesProvider = c10 instanceof SavedStateHandlesProvider ? (SavedStateHandlesProvider) c10 : null;
        if (savedStateHandlesProvider != null) {
            return savedStateHandlesProvider;
        }
        throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
    }

    @NotNull
    public static final n0 e(@NotNull a1 a1Var) {
        f0.p(a1Var, "<this>");
        y0.c cVar = new y0.c();
        Class cls = n0.class;
        cVar.a(n0.d(cls), SavedStateHandleSupport$savedStateHandlesVM$1$1.f11935a);
        return (n0) new w0(a1Var, cVar.b()).b(f11930a, cls);
    }
}
