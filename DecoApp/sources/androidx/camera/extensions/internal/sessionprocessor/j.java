package androidx.camera.extensions.internal.sessionprocessor;

import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.auto.value.AutoValue;
import java.util.List;

@RequiresApi(21)
@AutoValue
public abstract class j implements e {
    static j d(int i10, int i11, @Nullable String str, @NonNull List<e> list, @NonNull Size size, int i12, int i13) {
        return new b(i10, i11, str, list, size, i12, i13);
    }

    /* access modifiers changed from: package-private */
    public abstract int e();

    /* access modifiers changed from: package-private */
    public abstract int f();

    /* access modifiers changed from: package-private */
    @NonNull
    public abstract Size g();
}
