package androidx.core.content;

import android.content.UriMatcher;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.core.util.x;

public class u0 {
    private u0() {
    }

    @NonNull
    public static x<Uri> b(@NonNull UriMatcher uriMatcher) {
        return new t0(uriMatcher);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean c(UriMatcher uriMatcher, Uri uri) {
        return uriMatcher.match(uri) != -1;
    }
}
