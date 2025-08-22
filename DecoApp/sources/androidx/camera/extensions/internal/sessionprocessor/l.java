package androidx.camera.extensions.internal.sessionprocessor;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.auto.value.AutoValue;
import java.util.List;

@RequiresApi(21)
@AutoValue
public abstract class l implements e {
    static l d(int i10, int i11, @Nullable String str, @NonNull List<e> list, int i12, int i13) {
        return new c(i10, i11, str, list, i12, i13);
    }

    /* access modifiers changed from: package-private */
    public abstract int e();

    /* access modifiers changed from: package-private */
    public abstract int f();
}
