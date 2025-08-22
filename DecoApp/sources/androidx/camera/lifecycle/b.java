package androidx.camera.lifecycle;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.UseCase;
import androidx.camera.core.q;

@RequiresApi(21)
interface b extends q {
    void a();

    boolean b(@NonNull UseCase useCase);

    void e(@NonNull UseCase... useCaseArr);
}
