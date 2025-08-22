package androidx.core.content;

import android.net.Uri;
import androidx.core.util.x;

public final /* synthetic */ class r implements x {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f8754a;

    public /* synthetic */ r(String str) {
        this.f8754a = str;
    }

    public final boolean test(Object obj) {
        return this.f8754a.equals(((Uri) obj).getAuthority());
    }
}
