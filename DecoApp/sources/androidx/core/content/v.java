package androidx.core.content;

import android.net.Uri;
import androidx.core.util.x;

public final /* synthetic */ class v implements x {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f8845a;

    public /* synthetic */ v(String str) {
        this.f8845a = str;
    }

    public final boolean test(Object obj) {
        return this.f8845a.equals(((Uri) obj).getAuthority());
    }
}
