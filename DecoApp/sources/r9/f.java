package r9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.subscription.c;
import com.tplink.design.webview.TPSecurityWebView;
import t1.c;
import t1.d;

public final class f implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f51874a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ConstraintLayout f51875b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f51876c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f51877d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ProgressBar f51878e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Button f51879f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPSecurityWebView f51880g;

    private f(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ProgressBar progressBar, @NonNull Button button, @NonNull TPSecurityWebView tPSecurityWebView) {
        this.f51874a = constraintLayout;
        this.f51875b = constraintLayout2;
        this.f51876c = textView;
        this.f51877d = textView2;
        this.f51878e = progressBar;
        this.f51879f = button;
        this.f51880g = tPSecurityWebView;
    }

    @NonNull
    public static f a(@NonNull View view) {
        int i10 = c.d.billing_network_error_cl;
        ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view, i10);
        if (constraintLayout != null) {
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
                        Button button = (Button) d.a(view, i10);
                        if (button != null) {
                            i10 = c.d.billing_wv;
                            TPSecurityWebView tPSecurityWebView = (TPSecurityWebView) d.a(view, i10);
                            if (tPSecurityWebView != null) {
                                return new f((ConstraintLayout) view, constraintLayout, textView, textView2, progressBar, button, tPSecurityWebView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static f c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static f d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.fragment_promotion_code, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f51874a;
    }
}
