package androidx.camera.extensions.internal.sessionprocessor;

import android.hardware.camera2.CaptureRequest;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RequiresApi(21)
class h {

    /* renamed from: a  reason: collision with root package name */
    private int f5104a = 1;

    /* renamed from: b  reason: collision with root package name */
    private Map<CaptureRequest.Key<?>, Object> f5105b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private List<e> f5106c = new ArrayList();

    private static class a implements g {

        /* renamed from: a  reason: collision with root package name */
        private final int f5107a;

        /* renamed from: b  reason: collision with root package name */
        private final Map<CaptureRequest.Key<?>, Object> f5108b;

        /* renamed from: c  reason: collision with root package name */
        private final List<e> f5109c;

        a(int i10, Map<CaptureRequest.Key<?>, Object> map, List<e> list) {
            this.f5107a = i10;
            this.f5108b = map;
            this.f5109c = list;
        }

        public int a() {
            return this.f5107a;
        }

        @NonNull
        public Map<CaptureRequest.Key<?>, Object> b() {
            return this.f5108b;
        }

        @NonNull
        public List<e> c() {
            return this.f5109c;
        }
    }

    h() {
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public h a(@NonNull e eVar) {
        this.f5106c.add(eVar);
        return this;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public <T> h b(@NonNull CaptureRequest.Key<T> key, @Nullable T t10) {
        this.f5105b.put(key, t10);
        return this;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public g c() {
        return new a(this.f5104a, this.f5105b, this.f5106c);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public List<e> d() {
        return this.f5106c;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Map<CaptureRequest.Key<?>, Object> e() {
        return this.f5105b;
    }

    /* access modifiers changed from: package-private */
    public int f() {
        return this.f5104a;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public h g(int i10) {
        this.f5104a = i10;
        return this;
    }
}
