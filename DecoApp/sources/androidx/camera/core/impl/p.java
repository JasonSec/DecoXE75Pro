package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RequiresApi(21)
public final class p {

    public static final class a extends o {

        /* renamed from: a  reason: collision with root package name */
        private final List<o> f4329a = new ArrayList();

        a(@NonNull List<o> list) {
            for (o next : list) {
                if (!(next instanceof b)) {
                    this.f4329a.add(next);
                }
            }
        }

        public void a() {
            for (o a10 : this.f4329a) {
                a10.a();
            }
        }

        public void b(@NonNull q qVar) {
            for (o b10 : this.f4329a) {
                b10.b(qVar);
            }
        }

        public void c(@NonNull CameraCaptureFailure cameraCaptureFailure) {
            for (o c10 : this.f4329a) {
                c10.c(cameraCaptureFailure);
            }
        }

        @NonNull
        public List<o> d() {
            return this.f4329a;
        }
    }

    static final class b extends o {
        b() {
        }

        public void b(@NonNull q qVar) {
        }

        public void c(@NonNull CameraCaptureFailure cameraCaptureFailure) {
        }
    }

    private p() {
    }

    @NonNull
    static o a(@NonNull List<o> list) {
        return list.isEmpty() ? c() : list.size() == 1 ? list.get(0) : new a(list);
    }

    @NonNull
    public static o b(@NonNull o... oVarArr) {
        return a(Arrays.asList(oVarArr));
    }

    @NonNull
    public static o c() {
        return new b();
    }
}
