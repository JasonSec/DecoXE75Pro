package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.Config;

@RequiresApi(21)
public interface q1 extends Config {
    @Nullable
    <ValueT> ValueT C(@NonNull Config.a<ValueT> aVar);

    <ValueT> void q(@NonNull Config.a<ValueT> aVar, @NonNull Config.OptionPriority optionPriority, @Nullable ValueT valuet);

    <ValueT> void t(@NonNull Config.a<ValueT> aVar, @Nullable ValueT valuet);
}
