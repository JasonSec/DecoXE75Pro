package androidx.camera.extensions.internal.sessionprocessor;

import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.auto.value.AutoValue;
import java.util.List;

@RequiresApi(21)
@AutoValue
public abstract class p implements e {
    static p d(int i10, int i11, @Nullable String str, @NonNull List<e> list, @NonNull Surface surface) {
        return new d(i10, i11, str, list, surface);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public abstract Surface e();
}
