package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class t0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85392a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f85393b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f85394c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f85395d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f85396e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f85397f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f85398g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final g f85399h;

    private t0(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull g gVar) {
        this.f85392a = constraintLayout;
        this.f85393b = imageView;
        this.f85394c = imageView2;
        this.f85395d = textView;
        this.f85396e = textView2;
        this.f85397f = textView3;
        this.f85398g = textView4;
        this.f85399h = gVar;
    }

    @NonNull
    public static t0 a(@NonNull View view) {
        int i10 = R.id.login_page_background_preview_iv;
        ImageView imageView = (ImageView) d.a(view, R.id.login_page_background_preview_iv);
        if (imageView != null) {
            i10 = R.id.login_page_detail_preview_iv;
            ImageView imageView2 = (ImageView) d.a(view, R.id.login_page_detail_preview_iv);
            if (imageView2 != null) {
                i10 = R.id.login_page_preview_fore;
                TextView textView = (TextView) d.a(view, R.id.login_page_preview_fore);
                if (textView != null) {
                    i10 = R.id.login_page_preview_one;
                    TextView textView2 = (TextView) d.a(view, R.id.login_page_preview_one);
                    if (textView2 != null) {
                        i10 = R.id.login_page_preview_three;
                        TextView textView3 = (TextView) d.a(view, R.id.login_page_preview_three);
                        if (textView3 != null) {
                            i10 = R.id.login_page_preview_two;
                            TextView textView4 = (TextView) d.a(view, R.id.login_page_preview_two);
                            if (textView4 != null) {
                                i10 = R.id.toolbar;
                                View a10 = d.a(view, R.id.toolbar);
                                if (a10 != null) {
                                    return new t0((ConstraintLayout) view, imageView, imageView2, textView, textView2, textView3, textView4, g.a(a10));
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
    public static t0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static t0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_captive_portal_preview, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85392a;
    }
}
