package androidx.camera.extensions;

import android.content.Context;
import android.util.Range;
import android.util.Size;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.impl.utils.futures.f;
import androidx.camera.core.impl.utils.l;
import androidx.camera.core.q;
import androidx.camera.core.y1;
import androidx.camera.extensions.impl.InitializerImpl;
import androidx.camera.extensions.internal.i;
import androidx.camera.extensions.internal.o;
import androidx.camera.extensions.internal.p;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import e3.a;
import java.util.concurrent.ExecutionException;

@RequiresApi(21)
public final class ExtensionsManager {

    /* renamed from: c  reason: collision with root package name */
    private static final String f4981c = "ExtensionsManager";

    /* renamed from: d  reason: collision with root package name */
    private static final Object f4982d = new Object();
    @GuardedBy("EXTENSIONS_LOCK")

    /* renamed from: e  reason: collision with root package name */
    private static a<ExtensionsManager> f4983e;
    @GuardedBy("EXTENSIONS_LOCK")

    /* renamed from: f  reason: collision with root package name */
    private static a<Void> f4984f;
    @GuardedBy("EXTENSIONS_LOCK")

    /* renamed from: g  reason: collision with root package name */
    private static ExtensionsManager f4985g;

    /* renamed from: a  reason: collision with root package name */
    private final ExtensionsAvailability f4986a;

    /* renamed from: b  reason: collision with root package name */
    private final d f4987b;

    enum ExtensionsAvailability {
        LIBRARY_AVAILABLE,
        LIBRARY_UNAVAILABLE_ERROR_LOADING,
        LIBRARY_UNAVAILABLE_MISSING_IMPLEMENTATION,
        NONE
    }

    private ExtensionsManager(@NonNull ExtensionsAvailability extensionsAvailability, @NonNull q qVar) {
        this.f4986a = extensionsAvailability;
        this.f4987b = new d(qVar);
    }

    @NonNull
    public static a<ExtensionsManager> f(@NonNull Context context, @NonNull q qVar) {
        return g(context, qVar, p.a());
    }

    static a<ExtensionsManager> g(@NonNull Context context, @NonNull q qVar, @NonNull p pVar) {
        synchronized (f4982d) {
            a<Void> aVar = f4984f;
            if (aVar != null) {
                if (!aVar.isDone()) {
                    throw new IllegalStateException("Not yet done deinitializing extensions");
                }
            }
            f4984f = null;
            if (i.b() == null) {
                a<ExtensionsManager> h10 = f.h(h(ExtensionsAvailability.NONE, qVar));
                return h10;
            } else if (i.b().compareTo(o.f5068b) < 0) {
                a<ExtensionsManager> h11 = f.h(h(ExtensionsAvailability.LIBRARY_AVAILABLE, qVar));
                return h11;
            } else {
                if (f4983e == null) {
                    f4983e = CallbackToFutureAdapter.a(new e(pVar, context, qVar));
                }
                a<ExtensionsManager> aVar2 = f4983e;
                return aVar2;
            }
        }
    }

    static ExtensionsManager h(@NonNull ExtensionsAvailability extensionsAvailability, @NonNull q qVar) {
        synchronized (f4982d) {
            ExtensionsManager extensionsManager = f4985g;
            if (extensionsManager != null) {
                return extensionsManager;
            }
            ExtensionsManager extensionsManager2 = new ExtensionsManager(extensionsAvailability, qVar);
            f4985g = extensionsManager2;
            return extensionsManager2;
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Object j(p pVar, Context context, final q qVar, final CallbackToFutureAdapter.a aVar) throws Exception {
        ExtensionsAvailability extensionsAvailability;
        try {
            InitializerImpl.init(pVar.c(), l.a(context), new InitializerImpl.OnExtensionsInitializedCallback() {
                public void onFailure(int i10) {
                    y1.c(ExtensionsManager.f4981c, "Failed to initialize extensions");
                    CallbackToFutureAdapter.a.this.c(ExtensionsManager.h(ExtensionsAvailability.LIBRARY_UNAVAILABLE_ERROR_LOADING, qVar));
                }

                public void onSuccess() {
                    y1.a(ExtensionsManager.f4981c, "Successfully initialized extensions");
                    CallbackToFutureAdapter.a.this.c(ExtensionsManager.h(ExtensionsAvailability.LIBRARY_AVAILABLE, qVar));
                }
            }, androidx.camera.core.impl.utils.executor.a.a());
            return "Initialize extensions";
        } catch (AbstractMethodError | NoClassDefFoundError | NoSuchMethodError e10) {
            y1.c(f4981c, "Failed to initialize extensions. Some classes or methods are missed in the vendor library. " + e10);
            extensionsAvailability = ExtensionsAvailability.LIBRARY_UNAVAILABLE_MISSING_IMPLEMENTATION;
        } catch (RuntimeException e11) {
            y1.c(f4981c, "Failed to initialize extensions. Something wents wrong when initializing the vendor library. " + e11);
            extensionsAvailability = ExtensionsAvailability.LIBRARY_UNAVAILABLE_ERROR_LOADING;
        }
        aVar.c(h(extensionsAvailability, qVar));
        return "Initialize extensions";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object k(final CallbackToFutureAdapter.a aVar) throws Exception {
        try {
            InitializerImpl.deinit(new InitializerImpl.OnExtensionsDeinitializedCallback() {
                public void onFailure(int i10) {
                    aVar.f(new Exception("Failed to deinitialize extensions."));
                }

                public void onSuccess() {
                    aVar.c(null);
                }
            }, androidx.camera.core.impl.utils.executor.a.a());
            return null;
        } catch (NoClassDefFoundError | NoSuchMethodError e10) {
            aVar.f(e10);
            return null;
        }
    }

    @Nullable
    public Range<Long> c(@NonNull CameraSelector cameraSelector, int i10) {
        if (i10 != 0 && this.f4986a == ExtensionsAvailability.LIBRARY_AVAILABLE) {
            return this.f4987b.b(cameraSelector, i10, (Size) null);
        }
        throw new IllegalArgumentException("No camera can be found to support the specified extensions mode! isExtensionAvailable should be checked first before calling getEstimatedCaptureLatencyRange.");
    }

    @NonNull
    public CameraSelector d(@NonNull CameraSelector cameraSelector, int i10) {
        if (i10 == 0) {
            return cameraSelector;
        }
        if (this.f4986a == ExtensionsAvailability.LIBRARY_AVAILABLE) {
            return this.f4987b.d(cameraSelector, i10);
        }
        throw new IllegalArgumentException("This device doesn't support extensions function! isExtensionAvailable should be checked first before calling getExtensionEnabledCameraSelector.");
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    @NonNull
    public ExtensionsAvailability e() {
        return this.f4986a;
    }

    public boolean i(@NonNull CameraSelector cameraSelector, int i10) {
        if (i10 == 0) {
            return true;
        }
        if (this.f4986a != ExtensionsAvailability.LIBRARY_AVAILABLE) {
            return false;
        }
        return this.f4987b.i(cameraSelector, i10);
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.TESTS})
    public a<Void> l() {
        synchronized (f4982d) {
            if (i.b() == null) {
                f4983e = null;
                f4985g = null;
                a<Void> h10 = f.h(null);
                return h10;
            }
            a<ExtensionsManager> aVar = f4983e;
            if (aVar == null) {
                a<Void> h11 = f.h(null);
                return h11;
            }
            a<Void> aVar2 = f4984f;
            if (aVar2 != null) {
                return aVar2;
            }
            try {
                aVar.get();
                f4983e = null;
                ExtensionsAvailability extensionsAvailability = f4985g.f4986a;
                f4985g = null;
                f4984f = extensionsAvailability == ExtensionsAvailability.LIBRARY_AVAILABLE ? CallbackToFutureAdapter.a(new f(this)) : f.h(null);
                a<Void> aVar3 = f4984f;
                return aVar3;
            } catch (ExecutionException e10) {
                e = e10;
                a<Void> f10 = f.f(e);
                f4984f = f10;
                return f10;
            } catch (InterruptedException e11) {
                e = e11;
                a<Void> f102 = f.f(e);
                f4984f = f102;
                return f102;
            }
        }
    }
}
