package androidx.camera.camera2.internal.compat.params;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.InputConfiguration;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

@RequiresApi(21)
public final class SessionConfigurationCompat {

    /* renamed from: b  reason: collision with root package name */
    public static final int f3028b = 0;

    /* renamed from: c  reason: collision with root package name */
    public static final int f3029c = 1;

    /* renamed from: a  reason: collision with root package name */
    private final c f3030a;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface SessionMode {
    }

    @RequiresApi(28)
    private static final class a implements c {

        /* renamed from: a  reason: collision with root package name */
        private final SessionConfiguration f3031a;

        /* renamed from: b  reason: collision with root package name */
        private final List<c> f3032b;

        a(int i10, @NonNull List<c> list, @NonNull Executor executor, @NonNull CameraCaptureSession.StateCallback stateCallback) {
            this(new SessionConfiguration(i10, SessionConfigurationCompat.i(list), executor, stateCallback));
        }

        a(@NonNull Object obj) {
            SessionConfiguration sessionConfiguration = (SessionConfiguration) obj;
            this.f3031a = sessionConfiguration;
            this.f3032b = Collections.unmodifiableList(SessionConfigurationCompat.j(sessionConfiguration.getOutputConfigurations()));
        }

        @NonNull
        public Executor a() {
            return this.f3031a.getExecutor();
        }

        public CaptureRequest b() {
            return this.f3031a.getSessionParameters();
        }

        public a c() {
            return a.f(this.f3031a.getInputConfiguration());
        }

        public void d(@NonNull a aVar) {
            this.f3031a.setInputConfiguration((InputConfiguration) aVar.e());
        }

        @NonNull
        public List<c> e() {
            return this.f3032b;
        }

        public boolean equals(@Nullable Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            return Objects.equals(this.f3031a, ((a) obj).f3031a);
        }

        @Nullable
        public Object f() {
            return this.f3031a;
        }

        public int g() {
            return this.f3031a.getSessionType();
        }

        @NonNull
        public CameraCaptureSession.StateCallback h() {
            return this.f3031a.getStateCallback();
        }

        public int hashCode() {
            return this.f3031a.hashCode();
        }

        public void i(@NonNull CaptureRequest captureRequest) {
            this.f3031a.setSessionParameters(captureRequest);
        }
    }

    @RequiresApi(21)
    private static final class b implements c {

        /* renamed from: a  reason: collision with root package name */
        private final List<c> f3033a;

        /* renamed from: b  reason: collision with root package name */
        private final CameraCaptureSession.StateCallback f3034b;

        /* renamed from: c  reason: collision with root package name */
        private final Executor f3035c;

        /* renamed from: d  reason: collision with root package name */
        private final int f3036d;

        /* renamed from: e  reason: collision with root package name */
        private a f3037e = null;

        /* renamed from: f  reason: collision with root package name */
        private CaptureRequest f3038f = null;

        b(int i10, @NonNull List<c> list, @NonNull Executor executor, @NonNull CameraCaptureSession.StateCallback stateCallback) {
            this.f3036d = i10;
            this.f3033a = Collections.unmodifiableList(new ArrayList(list));
            this.f3034b = stateCallback;
            this.f3035c = executor;
        }

        @NonNull
        public Executor a() {
            return this.f3035c;
        }

        public CaptureRequest b() {
            return this.f3038f;
        }

        @Nullable
        public a c() {
            return this.f3037e;
        }

        public void d(@NonNull a aVar) {
            if (this.f3036d != 1) {
                this.f3037e = aVar;
                return;
            }
            throw new UnsupportedOperationException("Method not supported for high speed session types");
        }

        @NonNull
        public List<c> e() {
            return this.f3033a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (Objects.equals(this.f3037e, bVar.f3037e) && this.f3036d == bVar.f3036d && this.f3033a.size() == bVar.f3033a.size()) {
                    for (int i10 = 0; i10 < this.f3033a.size(); i10++) {
                        if (!this.f3033a.get(i10).equals(bVar.f3033a.get(i10))) {
                            return false;
                        }
                    }
                    return true;
                }
            }
            return false;
        }

        @Nullable
        public Object f() {
            return null;
        }

        public int g() {
            return this.f3036d;
        }

        @NonNull
        public CameraCaptureSession.StateCallback h() {
            return this.f3034b;
        }

        public int hashCode() {
            int hashCode = this.f3033a.hashCode() ^ 31;
            int i10 = (hashCode << 5) - hashCode;
            a aVar = this.f3037e;
            int hashCode2 = (aVar == null ? 0 : aVar.hashCode()) ^ i10;
            return this.f3036d ^ ((hashCode2 << 5) - hashCode2);
        }

        public void i(@NonNull CaptureRequest captureRequest) {
            this.f3038f = captureRequest;
        }
    }

    private interface c {
        @NonNull
        Executor a();

        @Nullable
        CaptureRequest b();

        @Nullable
        a c();

        void d(@NonNull a aVar);

        @NonNull
        List<c> e();

        @Nullable
        Object f();

        int g();

        @NonNull
        CameraCaptureSession.StateCallback h();

        void i(@NonNull CaptureRequest captureRequest);
    }

    public SessionConfigurationCompat(int i10, @NonNull List<c> list, @NonNull Executor executor, @NonNull CameraCaptureSession.StateCallback stateCallback) {
        this.f3030a = Build.VERSION.SDK_INT < 28 ? new b(i10, list, executor, stateCallback) : new a(i10, list, executor, stateCallback);
    }

    private SessionConfigurationCompat(@NonNull c cVar) {
        this.f3030a = cVar;
    }

    @RequiresApi(24)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @NonNull
    public static List<OutputConfiguration> i(@NonNull List<c> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (c l10 : list) {
            arrayList.add((OutputConfiguration) l10.l());
        }
        return arrayList;
    }

    @RequiresApi(24)
    static List<c> j(@NonNull List<OutputConfiguration> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (OutputConfiguration m10 : list) {
            arrayList.add(c.m(m10));
        }
        return arrayList;
    }

    @Nullable
    public static SessionConfigurationCompat l(@Nullable Object obj) {
        if (obj != null && Build.VERSION.SDK_INT >= 28) {
            return new SessionConfigurationCompat(new a(obj));
        }
        return null;
    }

    @NonNull
    public Executor a() {
        return this.f3030a.a();
    }

    @Nullable
    public a b() {
        return this.f3030a.c();
    }

    @NonNull
    public List<c> c() {
        return this.f3030a.e();
    }

    @Nullable
    public CaptureRequest d() {
        return this.f3030a.b();
    }

    public int e() {
        return this.f3030a.g();
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof SessionConfigurationCompat)) {
            return false;
        }
        return this.f3030a.equals(((SessionConfigurationCompat) obj).f3030a);
    }

    @NonNull
    public CameraCaptureSession.StateCallback f() {
        return this.f3030a.h();
    }

    public void g(@NonNull a aVar) {
        this.f3030a.d(aVar);
    }

    public void h(@NonNull CaptureRequest captureRequest) {
        this.f3030a.i(captureRequest);
    }

    public int hashCode() {
        return this.f3030a.hashCode();
    }

    @Nullable
    public Object k() {
        return this.f3030a.f();
    }
}
