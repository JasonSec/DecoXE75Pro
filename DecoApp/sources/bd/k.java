package bd;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import t1.c;
import yc.b;

public final class k implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f53645a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final LinearLayout f53646b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final LinearLayout f53647c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ProgressBar f53648d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f53649e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f53650f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f53651g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final WebView f53652h;

    private k(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull LinearLayout linearLayout3, @NonNull ProgressBar progressBar, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull WebView webView) {
        this.f53645a = linearLayout;
        this.f53646b = linearLayout2;
        this.f53647c = linearLayout3;
        this.f53648d = progressBar;
        this.f53649e = textView;
        this.f53650f = textView2;
        this.f53651g = textView3;
        this.f53652h = webView;
    }

    @NonNull
    public static k a(@NonNull View view) {
        int i10 = b.h.ll_dialog_title;
        LinearLayout linearLayout = (LinearLayout) view.findViewById(i10);
        if (linearLayout != null) {
            i10 = b.h.ll_network_error;
            LinearLayout linearLayout2 = (LinearLayout) view.findViewById(i10);
            if (linearLayout2 != null) {
                i10 = b.h.f68347pb;
                ProgressBar progressBar = (ProgressBar) view.findViewById(i10);
                if (progressBar != null) {
                    i10 = b.h.tv_dialog_back;
                    TextView textView = (TextView) view.findViewById(i10);
                    if (textView != null) {
                        i10 = b.h.tv_dialog_close;
                        TextView textView2 = (TextView) view.findViewById(i10);
                        if (textView2 != null) {
                            i10 = b.h.tv_dialog_title;
                            TextView textView3 = (TextView) view.findViewById(i10);
                            if (textView3 != null) {
                                i10 = b.h.web_view;
                                WebView webView = (WebView) view.findViewById(i10);
                                if (webView != null) {
                                    return new k((LinearLayout) view, linearLayout, linearLayout2, progressBar, textView, textView2, textView3, webView);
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
    public static k c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static k d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(b.k.layout_web, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f53645a;
    }
}
