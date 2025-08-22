package androidx.activity.result;

import androidx.annotation.NonNull;
import b.a;

public interface b {
    @NonNull
    <I, O> g<I> registerForActivityResult(@NonNull a<I, O> aVar, @NonNull ActivityResultRegistry activityResultRegistry, @NonNull a<O> aVar2);

    @NonNull
    <I, O> g<I> registerForActivityResult(@NonNull a<I, O> aVar, @NonNull a<O> aVar2);
}
