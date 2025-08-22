package androidx.camera.core;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.util.r;
import java.util.ArrayList;
import java.util.List;

@RequiresApi(21)
public final class l3 {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final ViewPort f4633a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final List<UseCase> f4634b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final List<CameraEffect> f4635c;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private ViewPort f4636a;

        /* renamed from: b  reason: collision with root package name */
        private final List<UseCase> f4637b = new ArrayList();

        /* renamed from: c  reason: collision with root package name */
        private final List<CameraEffect> f4638c = new ArrayList();

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public a a(@NonNull CameraEffect cameraEffect) {
            this.f4638c.add(cameraEffect);
            return this;
        }

        @NonNull
        public a b(@NonNull UseCase useCase) {
            this.f4637b.add(useCase);
            return this;
        }

        @NonNull
        public l3 c() {
            r.b(!this.f4637b.isEmpty(), "UseCase must not be empty.");
            return new l3(this.f4636a, this.f4637b, this.f4638c);
        }

        @NonNull
        public a d(@NonNull ViewPort viewPort) {
            this.f4636a = viewPort;
            return this;
        }
    }

    l3(@Nullable ViewPort viewPort, @NonNull List<UseCase> list, @NonNull List<CameraEffect> list2) {
        this.f4633a = viewPort;
        this.f4634b = list;
        this.f4635c = list2;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public List<CameraEffect> a() {
        return this.f4635c;
    }

    @NonNull
    public List<UseCase> b() {
        return this.f4634b;
    }

    @Nullable
    public ViewPort c() {
        return this.f4633a;
    }
}
