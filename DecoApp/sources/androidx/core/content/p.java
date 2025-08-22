package androidx.core.content;

import android.net.Uri;
import androidx.core.util.x;

public final /* synthetic */ class p implements x {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f8699a;

    public /* synthetic */ p(String str) {
        this.f8699a = str;
    }

    public final boolean test(Object obj) {
        return this.f8699a.equals(((Uri) obj).getAuthority());
    }
}
