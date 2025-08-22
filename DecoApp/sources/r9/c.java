package r9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.subscription.c;
import com.tplink.design.text.TPTextView;
import com.tplink.design.webview.TPSecurityWebView;
import t1.d;

public final class c implements t1.c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f51843a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f51844b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ConstraintLayout f51845c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ConstraintLayout f51846d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f51847e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f51848f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ProgressBar f51849g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f51850h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ImageView f51851i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPSecurityWebView f51852j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTextView f51853k;

    private c(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull ConstraintLayout constraintLayout2, @NonNull ConstraintLayout constraintLayout3, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ProgressBar progressBar, @NonNull TextView textView3, @NonNull ImageView imageView2, @NonNull TPSecurityWebView tPSecurityWebView, @NonNull TPTextView tPTextView) {
        this.f51843a = constraintLayout;
        this.f51844b = imageView;
        this.f51845c = constraintLayout2;
        this.f51846d = constraintLayout3;
        this.f51847e = textView;
        this.f51848f = textView2;
        this.f51849g = progressBar;
        this.f51850h = textView3;
        this.f51851i = imageView2;
        this.f51852j = tPSecurityWebView;
        this.f51853k = tPTextView;
    }

    @NonNull
    public static c a(@NonNull View view) {
        int i10 = c.d.billing_back_iv;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i10 = c.d.billing_network_error_cl;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) d.a(view, i10);
            if (constraintLayout2 != null) {
                i10 = c.d.billing_network_error_tip_tv;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    i10 = c.d.billing_network_error_tv;
                    TextView textView2 = (TextView) d.a(view, i10);
                    if (textView2 != null) {
                        i10 = c.d.billing_pb;
                        ProgressBar progressBar = (ProgressBar) d.a(view, i10);
                        if (progressBar != null) {
                            i10 = c.d.billing_retry_tv;
                            TextView textView3 = (TextView) d.a(view, i10);
                            if (textView3 != null) {
                                i10 = c.d.billing_shopping_cart_iv;
                                ImageView imageView2 = (ImageView) d.a(view, i10);
                                if (imageView2 != null) {
                                    i10 = c.d.billing_wv;
                                    TPSecurityWebView tPSecurityWebView = (TPSecurityWebView) d.a(view, i10);
                                    if (tPSecurityWebView != null) {
                                        i10 = c.d.toolbar_title;
                                        TPTextView tPTextView = (TPTextView) d.a(view, i10);
                                        if (tPTextView != null) {
                                            return new c(constraintLayout, imageView, constraintLayout, constraintLayout2, textView, textView2, progressBar, textView3, imageView2, tPSecurityWebView, tPTextView);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static c c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static c d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.fragment_billing, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f51843a;
    }
}
