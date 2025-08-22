package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.j0;

@RequiresApi(21)
public interface l0 {

    public static final class a implements l0 {

        /* renamed from: a  reason: collision with root package name */
        private final j0 f4292a = new j0.a().h();

        @NonNull
        public j0 a() {
            return this.f4292a;
        }

        public int getId() {
            return 0;
        }
    }

    @NonNull
    j0 a();

    int getId();
}
