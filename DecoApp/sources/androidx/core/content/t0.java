package androidx.core.content;

import android.content.UriMatcher;
import android.net.Uri;
import androidx.core.util.x;

public final /* synthetic */ class t0 implements x {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ UriMatcher f8843a;

    public /* synthetic */ t0(UriMatcher uriMatcher) {
        this.f8843a = uriMatcher;
    }

    public final boolean test(Object obj) {
        return u0.c(this.f8843a, (Uri) obj);
    }
}
