package androidx.appsearch.localstorage;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import com.google.android.icing.proto.x;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class h implements n {
    @VisibleForTesting

    /* renamed from: a  reason: collision with root package name */
    static final int f2024a = 1000;
    @VisibleForTesting

    /* renamed from: b  reason: collision with root package name */
    static final int f2025b = 1048576;

    public boolean a(@NonNull x xVar) {
        return xVar.K4() >= 1000 || xVar.J5() >= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
    }
}
