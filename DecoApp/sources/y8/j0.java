package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.webview.TPSecurityWebView;
import t1.c;
import t1.d;

public final class j0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52980a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f52981b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSecurityWebView f52982c;

    private j0(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TPSecurityWebView tPSecurityWebView) {
        this.f52980a = constraintLayout;
        this.f52981b = imageView;
        this.f52982c = tPSecurityWebView;
    }

    @NonNull
    public static j0 a(@NonNull View view) {
        int i10 = c.d.iot_onboarding_back_image;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            i10 = c.d.iot_onboarding_webview;
            TPSecurityWebView tPSecurityWebView = (TPSecurityWebView) d.a(view, i10);
            if (tPSecurityWebView != null) {
                return new j0((ConstraintLayout) view, imageView, tPSecurityWebView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static j0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static j0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_fragment_iot_onboarding_web_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52980a;
    }
}
