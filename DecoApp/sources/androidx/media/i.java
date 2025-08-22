package androidx.media;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.media.h;

@RequiresApi(21)
class i extends p {
    i(Context context) {
        super(context);
        this.f12394a = context;
    }

    private boolean d(@NonNull h.c cVar) {
        return getContext().checkPermission("android.permission.MEDIA_CONTENT_CONTROL", cVar.a(), cVar.getUid()) == 0;
    }

    public boolean a(@NonNull h.c cVar) {
        return d(cVar) || super.a(cVar);
    }
}
