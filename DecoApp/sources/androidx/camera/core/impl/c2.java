package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.List;

@RequiresApi(21)
public interface c2 {

    public interface a {
        void a(int i10);

        void b(int i10, long j10);

        void c(@NonNull b bVar, @NonNull q qVar);

        void d(@NonNull b bVar, long j10, int i10);

        void e(@NonNull b bVar, long j10, long j11);

        void f(@NonNull b bVar, @NonNull CameraCaptureFailure cameraCaptureFailure);

        void g(@NonNull b bVar, @NonNull q qVar);
    }

    public interface b {
        int a();

        @NonNull
        List<Integer> b();

        @NonNull
        Config getParameters();
    }

    int a(@NonNull b bVar, @NonNull a aVar);

    void b();

    void c();

    int d(@NonNull List<b> list, @NonNull a aVar);

    int e(@NonNull b bVar, @NonNull a aVar);
}
