package androidx.webkit.internal;

import android.webkit.ServiceWorkerClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.webkit.f;

@RequiresApi(24)
public class c extends ServiceWorkerClient {

    /* renamed from: a  reason: collision with root package name */
    private final f f15214a;

    public c(@NonNull f fVar) {
        this.f15214a = fVar;
    }

    @Nullable
    public WebResourceResponse shouldInterceptRequest(@NonNull WebResourceRequest webResourceRequest) {
        return this.f15214a.a(webResourceRequest);
    }
}
