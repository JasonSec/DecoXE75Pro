package androidx.webkit;

import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;

public abstract class f {
    @WorkerThread
    @Nullable
    public abstract WebResourceResponse a(@NonNull WebResourceRequest webResourceRequest);
}
