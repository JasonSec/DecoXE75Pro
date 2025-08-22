package androidx.core.content;

import android.net.Uri;
import androidx.core.util.x;

public final /* synthetic */ class w implements x {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f8846a;

    public /* synthetic */ w(String str) {
        this.f8846a = str;
    }

    public final boolean test(Object obj) {
        return this.f8846a.equals(((Uri) obj).getAuthority());
    }
}
