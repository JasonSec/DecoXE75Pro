package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.tplink.design.webview.TPSecurityWebView;
import com.tplink.lib.networktoolsbox.c;
import t1.c;

public final class d implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f66315a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ProgressBar f66316b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MaterialToolbar f66317c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSecurityWebView f66318d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f66319e;

    private d(@NonNull ConstraintLayout constraintLayout, @NonNull ProgressBar progressBar, @NonNull MaterialToolbar materialToolbar, @NonNull TPSecurityWebView tPSecurityWebView, @NonNull TextView textView) {
        this.f66315a = constraintLayout;
        this.f66316b = progressBar;
        this.f66317c = materialToolbar;
        this.f66318d = tPSecurityWebView;
        this.f66319e = textView;
    }

    @NonNull
    public static d a(@NonNull View view) {
        int i10 = c.i.progressbar;
        ProgressBar progressBar = (ProgressBar) t1.d.a(view, i10);
        if (progressBar != null) {
            i10 = c.i.toolbar;
            MaterialToolbar materialToolbar = (MaterialToolbar) t1.d.a(view, i10);
            if (materialToolbar != null) {
                i10 = c.i.web_view;
                TPSecurityWebView tPSecurityWebView = (TPSecurityWebView) t1.d.a(view, i10);
                if (tPSecurityWebView != null) {
                    i10 = c.i.web_view_error_tv;
                    TextView textView = (TextView) t1.d.a(view, i10);
                    if (textView != null) {
                        return new d((ConstraintLayout) view, progressBar, materialToolbar, tPSecurityWebView, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static d c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static d d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_activity_common_web, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f66315a;
    }
}
