package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.webview.TPSecurityWebView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class pp implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84507a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ProgressBar f84508b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSecurityWebView f84509c;

    private pp(@NonNull ConstraintLayout constraintLayout, @NonNull ProgressBar progressBar, @NonNull TPSecurityWebView tPSecurityWebView) {
        this.f84507a = constraintLayout;
        this.f84508b = progressBar;
        this.f84509c = tPSecurityWebView;
    }

    @NonNull
    public static pp a(@NonNull View view) {
        int i10 = R.id.captcha_check_progress_bar;
        ProgressBar progressBar = (ProgressBar) d.a(view, R.id.captcha_check_progress_bar);
        if (progressBar != null) {
            i10 = R.id.captcha_check_web;
            TPSecurityWebView tPSecurityWebView = (TPSecurityWebView) d.a(view, R.id.captcha_check_web);
            if (tPSecurityWebView != null) {
                return new pp((ConstraintLayout) view, progressBar, tPSecurityWebView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static pp c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static pp d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_login_captcha_check, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84507a;
    }
}
