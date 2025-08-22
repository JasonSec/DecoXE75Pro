package androidx.webkit.internal;

import org.chromium.support_lib_boundary.WebResourceRequestBoundaryInterface;

public class d0 {

    /* renamed from: a  reason: collision with root package name */
    private final WebResourceRequestBoundaryInterface f15219a;

    public d0(WebResourceRequestBoundaryInterface webResourceRequestBoundaryInterface) {
        this.f15219a = webResourceRequestBoundaryInterface;
    }

    public boolean a() {
        return this.f15219a.isRedirect();
    }
}
