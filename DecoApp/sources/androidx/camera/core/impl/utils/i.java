package androidx.camera.core.impl.utils;

import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.Comparator;

@RequiresApi(21)
public final class i implements Comparator<Size> {

    /* renamed from: a  reason: collision with root package name */
    private boolean f4467a;

    public i() {
        this(false);
    }

    public i(boolean z10) {
        this.f4467a = z10;
    }

    /* renamed from: a */
    public int compare(@NonNull Size size, @NonNull Size size2) {
        int signum = Long.signum((((long) size.getWidth()) * ((long) size.getHeight())) - (((long) size2.getWidth()) * ((long) size2.getHeight())));
        return this.f4467a ? signum * -1 : signum;
    }
}
