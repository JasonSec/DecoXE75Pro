package r8;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0018\u0010\u0004\u001a\u00020\u0003*\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¨\u0006\u0005"}, d2 = {"Landroid/content/Context;", "", "fontScale", "", "b", "norton_release"}, k = 2, mv = {1, 7, 1})
public final class b {
    @JvmOverloads
    public static final boolean a(@Nullable Context context) {
        return c(context, 0.0f, 1, (Object) null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0008, code lost:
        r0 = (r0 = r0.getResources()).getConfiguration();
     */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean b(@org.jetbrains.annotations.Nullable android.content.Context r0, float r1) {
        /*
            if (r0 == 0) goto L_0x0011
            android.content.res.Resources r0 = r0.getResources()
            if (r0 == 0) goto L_0x0011
            android.content.res.Configuration r0 = r0.getConfiguration()
            if (r0 == 0) goto L_0x0011
            float r0 = r0.fontScale
            goto L_0x0013
        L_0x0011:
            r0 = 1065353216(0x3f800000, float:1.0)
        L_0x0013:
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto L_0x0019
            r0 = 1
            goto L_0x001a
        L_0x0019:
            r0 = 0
        L_0x001a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: r8.b.b(android.content.Context, float):boolean");
    }

    public static /* synthetic */ boolean c(Context context, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = 1.4f;
        }
        return b(context, f10);
    }
}
