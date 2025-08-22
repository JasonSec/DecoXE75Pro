package androidx.camera.core;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.camera.core.impl.i0;
import androidx.camera.core.impl.l0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@RequiresApi(21)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class y {

    static final class a implements i0 {

        /* renamed from: a  reason: collision with root package name */
        final List<l0> f4950a;

        a(List<l0> list) {
            if (list == null || list.isEmpty()) {
                throw new IllegalArgumentException("Cannot set an empty CaptureStage list.");
            }
            this.f4950a = Collections.unmodifiableList(new ArrayList(list));
        }

        public List<l0> c() {
            return this.f4950a;
        }
    }

    private y() {
    }

    @NonNull
    static i0 a(@NonNull List<l0> list) {
        return new a(list);
    }

    @NonNull
    static i0 b(@NonNull l0... l0VarArr) {
        return new a(Arrays.asList(l0VarArr));
    }

    @NonNull
    public static i0 c() {
        return b(new l0.a());
    }
}
