package bd;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.libtpinappmessaging.view.LoadingIndicator;
import t1.c;
import yc.b;

public final class g implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f53626a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f53627b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final LinearLayout f53628c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final LoadingIndicator f53629d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ProgressBar f53630e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f53631f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f53632g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final FrameLayout f53633h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final LinearLayout f53634i;

    private g(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull LinearLayout linearLayout, @NonNull LoadingIndicator loadingIndicator, @NonNull ProgressBar progressBar, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull FrameLayout frameLayout, @NonNull LinearLayout linearLayout2) {
        this.f53626a = constraintLayout;
        this.f53627b = textView;
        this.f53628c = linearLayout;
        this.f53629d = loadingIndicator;
        this.f53630e = progressBar;
        this.f53631f = textView2;
        this.f53632g = textView3;
        this.f53633h = frameLayout;
        this.f53634i = linearLayout2;
    }

    @NonNull
    public static g a(@NonNull View view) {
        int i10 = b.h.content;
        TextView textView = (TextView) view.findViewById(i10);
        if (textView != null) {
            i10 = b.h.ll_network_error;
            LinearLayout linearLayout = (LinearLayout) view.findViewById(i10);
            if (linearLayout != null) {
                i10 = b.h.loading;
                LoadingIndicator loadingIndicator = (LoadingIndicator) view.findViewById(i10);
                if (loadingIndicator != null) {
                    i10 = b.h.f68347pb;
                    ProgressBar progressBar = (ProgressBar) view.findViewById(i10);
                    if (progressBar != null) {
                        i10 = b.h.refresh;
                        TextView textView2 = (TextView) view.findViewById(i10);
                        if (textView2 != null) {
                            i10 = b.h.title;
                            TextView textView3 = (TextView) view.findViewById(i10);
                            if (textView3 != null) {
                                i10 = b.h.web_container;
                                FrameLayout frameLayout = (FrameLayout) view.findViewById(i10);
                                if (frameLayout != null) {
                                    i10 = b.h.web_view;
                                    LinearLayout linearLayout2 = (LinearLayout) view.findViewById(i10);
                                    if (linearLayout2 != null) {
                                        return new g((ConstraintLayout) view, textView, linearLayout, loadingIndicator, progressBar, textView2, textView3, frameLayout, linearLayout2);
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
    public static g c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static g d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(b.k.layout_discover_new, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f53626a;
    }
}
