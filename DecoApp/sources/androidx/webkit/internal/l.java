package androidx.webkit.internal;

import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.webkit.f;
import org.chromium.support_lib_boundary.ServiceWorkerClientBoundaryInterface;

public class l implements ServiceWorkerClientBoundaryInterface {

    /* renamed from: a  reason: collision with root package name */
    private final f f15244a;

    public l(@NonNull f fVar) {
        this.f15244a = fVar;
    }

    @NonNull
    public String[] getSupportedFeatures() {
        return new String[]{"SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST"};
    }

    @Nullable
    public WebResourceResponse shouldInterceptRequest(@NonNull WebResourceRequest webResourceRequest) {
        return this.f15244a.a(webResourceRequest);
    }
}
