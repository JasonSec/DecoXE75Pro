package androidx.lifecycle;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.lifecycle.w0;
import androidx.savedstate.c;
import androidx.savedstate.e;

public abstract class a extends w0.d implements w0.b {

    /* renamed from: e  reason: collision with root package name */
    static final String f11955e = "androidx.lifecycle.savedstate.vm.tag";

    /* renamed from: b  reason: collision with root package name */
    private c f11956b;

    /* renamed from: c  reason: collision with root package name */
    private Lifecycle f11957c;

    /* renamed from: d  reason: collision with root package name */
    private Bundle f11958d;

    public a() {
    }

    @SuppressLint({"LambdaLast"})
    public a(@NonNull e eVar, @Nullable Bundle bundle) {
        this.f11956b = eVar.getSavedStateRegistry();
        this.f11957c = eVar.getLifecycle();
        this.f11958d = bundle;
    }

    @NonNull
    private <T extends u0> T e(@NonNull String str, @NonNull Class<T> cls) {
        SavedStateHandleController b10 = LegacySavedStateHandleController.b(this.f11956b, this.f11957c, str, this.f11958d);
        T f10 = f(str, cls, b10.c());
        f10.setTagIfAbsent(f11955e, b10);
        return f10;
    }

    @NonNull
    public final <T extends u0> T a(@NonNull Class<T> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        } else if (this.f11957c != null) {
            return e(canonicalName, cls);
        } else {
            throw new UnsupportedOperationException("AbstractSavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
    }

    @NonNull
    public final <T extends u0> T b(@NonNull Class<T> cls, @NonNull y0.a aVar) {
        String str = (String) aVar.a(w0.c.f12066d);
        if (str != null) {
            return this.f11956b != null ? e(str, cls) : f(str, cls, SavedStateHandleSupport.b(aVar));
        }
        throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void d(@NonNull u0 u0Var) {
        c cVar = this.f11956b;
        if (cVar != null) {
            LegacySavedStateHandleController.a(u0Var, cVar, this.f11957c);
        }
    }

    /* access modifiers changed from: protected */
    @NonNull
    public abstract <T extends u0> T f(@NonNull String str, @NonNull Class<T> cls, @NonNull m0 m0Var);
}
