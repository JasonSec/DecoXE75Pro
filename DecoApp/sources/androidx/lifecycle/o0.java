package androidx.lifecycle;

import android.annotation.SuppressLint;
import android.app.Application;
import android.os.Bundle;
import androidx.annotation.RestrictTo;
import androidx.lifecycle.w0;
import androidx.savedstate.c;
import androidx.savedstate.e;
import java.lang.reflect.Constructor;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y0.a;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0016¢\u0006\u0004\b$\u0010%B\u001b\b\u0016\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b$\u0010(B%\b\u0017\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010'\u001a\u00020&\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b$\u0010)J/\u0010\t\u001a\u00028\u0000\"\b\b\u0000\u0010\u0004*\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ-\u0010\r\u001a\u00028\u0000\"\b\b\u0000\u0010\u0004*\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u000f\u001a\u00028\u0000\"\b\b\u0000\u0010\u0004*\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0003H\u0017R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001eR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006*"}, d2 = {"Landroidx/lifecycle/o0;", "Landroidx/lifecycle/w0$d;", "Landroidx/lifecycle/w0$b;", "Landroidx/lifecycle/u0;", "T", "Ljava/lang/Class;", "modelClass", "Ly0/a;", "extras", "b", "(Ljava/lang/Class;Ly0/a;)Landroidx/lifecycle/u0;", "", "key", "e", "(Ljava/lang/String;Ljava/lang/Class;)Landroidx/lifecycle/u0;", "a", "(Ljava/lang/Class;)Landroidx/lifecycle/u0;", "viewModel", "Lkotlin/d1;", "d", "Landroid/app/Application;", "Landroid/app/Application;", "application", "c", "Landroidx/lifecycle/w0$b;", "factory", "Landroid/os/Bundle;", "Landroid/os/Bundle;", "defaultArgs", "Landroidx/lifecycle/Lifecycle;", "Landroidx/lifecycle/Lifecycle;", "lifecycle", "Landroidx/savedstate/c;", "f", "Landroidx/savedstate/c;", "savedStateRegistry", "<init>", "()V", "Landroidx/savedstate/e;", "owner", "(Landroid/app/Application;Landroidx/savedstate/e;)V", "(Landroid/app/Application;Landroidx/savedstate/e;Landroid/os/Bundle;)V", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {1, 6, 0})
public final class o0 extends w0.d implements w0.b {
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private Application f12022b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final w0.b f12023c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private Bundle f12024d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private Lifecycle f12025e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private c f12026f;

    public o0() {
        this.f12023c = new w0.a();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public o0(@Nullable Application application, @NotNull e eVar) {
        this(application, eVar, (Bundle) null);
        f0.p(eVar, "owner");
    }

    @SuppressLint({"LambdaLast"})
    public o0(@Nullable Application application, @NotNull e eVar, @Nullable Bundle bundle) {
        f0.p(eVar, "owner");
        this.f12026f = eVar.getSavedStateRegistry();
        this.f12025e = eVar.getLifecycle();
        this.f12024d = bundle;
        this.f12022b = application;
        this.f12023c = application != null ? w0.a.f12056f.b(application) : new w0.a();
    }

    @NotNull
    public <T extends u0> T a(@NotNull Class<T> cls) {
        f0.p(cls, "modelClass");
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return e(canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @NotNull
    public <T extends u0> T b(@NotNull Class<T> cls, @NotNull a aVar) {
        f0.p(cls, "modelClass");
        f0.p(aVar, "extras");
        String str = (String) aVar.a(w0.c.f12066d);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        } else if (aVar.a(SavedStateHandleSupport.f11932c) != null && aVar.a(SavedStateHandleSupport.f11933d) != null) {
            Application application = (Application) aVar.a(w0.a.f12059i);
            boolean isAssignableFrom = b.class.isAssignableFrom(cls);
            Constructor<T> c10 = p0.c(cls, (!isAssignableFrom || application == null) ? p0.f12028b : p0.f12027a);
            if (c10 == null) {
                return this.f12023c.b(cls, aVar);
            }
            if (!isAssignableFrom || application == null) {
                return p0.d(cls, c10, SavedStateHandleSupport.b(aVar));
            }
            return p0.d(cls, c10, application, SavedStateHandleSupport.b(aVar));
        } else if (this.f12025e != null) {
            return e(str, cls);
        } else {
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void d(@NotNull u0 u0Var) {
        f0.p(u0Var, "viewModel");
        Lifecycle lifecycle = this.f12025e;
        if (lifecycle != null) {
            LegacySavedStateHandleController.a(u0Var, this.f12026f, lifecycle);
        }
    }

    @NotNull
    public final <T extends u0> T e(@NotNull String str, @NotNull Class<T> cls) {
        T t10;
        Application application;
        f0.p(str, "key");
        f0.p(cls, "modelClass");
        if (this.f12025e != null) {
            boolean isAssignableFrom = b.class.isAssignableFrom(cls);
            Constructor<T> c10 = p0.c(cls, (!isAssignableFrom || this.f12022b == null) ? p0.f12028b : p0.f12027a);
            if (c10 == null) {
                return this.f12022b != null ? this.f12023c.a(cls) : w0.c.f12064b.a().a(cls);
            }
            SavedStateHandleController b10 = LegacySavedStateHandleController.b(this.f12026f, this.f12025e, str, this.f12024d);
            if (!isAssignableFrom || (application = this.f12022b) == null) {
                m0 c11 = b10.c();
                f0.o(c11, "controller.handle");
                t10 = p0.d(cls, c10, c11);
            } else {
                f0.m(application);
                m0 c12 = b10.c();
                f0.o(c12, "controller.handle");
                t10 = p0.d(cls, c10, application, c12);
            }
            t10.setTagIfAbsent("androidx.lifecycle.savedstate.vm.tag", b10);
            return t10;
        }
        throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
    }
}
