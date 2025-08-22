package androidx.camera.camera2.internal.compat.workaround;

import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.camera2.internal.compat.quirk.b0;
import androidx.camera.camera2.internal.compat.quirk.l;
import androidx.camera.core.impl.utils.i;
import com.tplink.tpm5.component.more.wireless.repository.bo.result.BandwidthType;
import java.util.ArrayList;
import java.util.Comparator;

@RequiresApi(21)
public class q {

    /* renamed from: b  reason: collision with root package name */
    private static final Size f3123b = new Size(BandwidthType.BANDWIDTH320, 240);

    /* renamed from: c  reason: collision with root package name */
    private static final Comparator<Size> f3124c = new i();
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final b0 f3125a = ((b0) l.a(b0.class));

    @NonNull
    public Size[] a(@NonNull Size[] sizeArr) {
        if (this.f3125a == null || !b0.a()) {
            return sizeArr;
        }
        ArrayList arrayList = new ArrayList();
        for (Size size : sizeArr) {
            if (f3124c.compare(size, f3123b) >= 0) {
                arrayList.add(size);
            }
        }
        return (Size[]) arrayList.toArray(new Size[0]);
    }
}
