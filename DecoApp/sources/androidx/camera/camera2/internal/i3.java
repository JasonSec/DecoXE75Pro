package androidx.camera.camera2.internal;

import android.os.Build;
import androidx.annotation.NonNull;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.a1;
import androidx.camera.core.impl.o2;
import androidx.camera.core.impl.p2;
import androidx.camera.core.impl.y1;
import androidx.camera.core.impl.z0;
import java.util.Collection;

public final class i3 {
    private i3() {
    }

    public static long a(@NonNull Collection<o2<?>> collection, @NonNull Collection<SessionConfig> collection2) {
        if (Build.VERSION.SDK_INT < 33) {
            return -1;
        }
        if (collection.isEmpty()) {
            return 0;
        }
        for (SessionConfig l10 : collection2) {
            if (l10.l() == 5) {
                return 0;
            }
        }
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        for (o2 next : collection) {
            if (next instanceof z0) {
                return 0;
            }
            if (next instanceof y1) {
                z12 = true;
            } else if (next instanceof a1) {
                if (z11) {
                    return 4;
                }
                z10 = true;
            } else if (!(next instanceof p2)) {
                continue;
            } else if (z10) {
                return 4;
            } else {
                z11 = true;
            }
        }
        if (z10) {
            return 2;
        }
        if (z11) {
            return 3;
        }
        return !z12 ? 0 : 1;
    }
}
