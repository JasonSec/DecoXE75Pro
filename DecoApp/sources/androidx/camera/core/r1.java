package androidx.camera.core;

import androidx.annotation.RequiresApi;
import com.google.auto.value.AutoValue;

@RequiresApi(21)
final class r1 {

    @AutoValue
    static abstract class a {
        a() {
        }

        static a a(int i10, int i11) {
            return new g(i10, i11);
        }

        /* access modifiers changed from: package-private */
        public abstract int b();

        /* access modifiers changed from: package-private */
        public abstract int c();
    }

    private r1() {
    }

    static a a() {
        return a.a(256, 35);
    }
}
