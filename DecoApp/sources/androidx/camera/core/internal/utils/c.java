package androidx.camera.core.internal.utils;

import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import org.apache.commons.net.nntp.h;

@RequiresApi(21)
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public static final Size f4598a = new Size(0, 0);

    /* renamed from: b  reason: collision with root package name */
    public static final Size f4599b = new Size(640, h.G);

    /* renamed from: c  reason: collision with root package name */
    public static final Size f4600c = new Size(720, h.G);

    /* renamed from: d  reason: collision with root package name */
    public static final Size f4601d = new Size(1920, 1080);

    private c() {
    }

    public static int a(@NonNull Size size) {
        return size.getWidth() * size.getHeight();
    }
}
