package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.webview.TPSecurityWebView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class s1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f85166a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ProgressBar f85167b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final g f85168c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSecurityWebView f85169d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f85170e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f85171f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ConstraintLayout f85172g;

    private s1(@NonNull LinearLayout linearLayout, @NonNull ProgressBar progressBar, @NonNull g gVar, @NonNull TPSecurityWebView tPSecurityWebView, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull ConstraintLayout constraintLayout) {
        this.f85166a = linearLayout;
        this.f85167b = progressBar;
        this.f85168c = gVar;
        this.f85169d = tPSecurityWebView;
        this.f85170e = imageView;
        this.f85171f = textView;
        this.f85172g = constraintLayout;
    }

    @NonNull
    public static s1 a(@NonNull View view) {
        int i10 = R.id.progressbar;
        ProgressBar progressBar = (ProgressBar) d.a(view, R.id.progressbar);
        if (progressBar != null) {
            i10 = R.id.toolbar;
            View a10 = d.a(view, R.id.toolbar);
            if (a10 != null) {
                g a11 = g.a(a10);
                i10 = R.id.webview;
                TPSecurityWebView tPSecurityWebView = (TPSecurityWebView) d.a(view, R.id.webview);
                if (tPSecurityWebView != null) {
                    i10 = R.id.webview_flash_iv;
                    ImageView imageView = (ImageView) d.a(view, R.id.webview_flash_iv);
                    if (imageView != null) {
                        i10 = R.id.webview_flash_tv;
                        TextView textView = (TextView) d.a(view, R.id.webview_flash_tv);
                        if (textView != null) {
                            i10 = R.id.webview_load_failed_layout;
                            ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view, R.id.webview_load_failed_layout);
                            if (constraintLayout != null) {
                                return new s1((LinearLayout) view, progressBar, a11, tPSecurityWebView, imageView, textView, constraintLayout);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static s1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static s1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_common_web, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f85166a;
    }
}
