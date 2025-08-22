package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.appbar.AppBarLayout;
import com.tplink.design.layout.TPCollapsingToolbarLayout;
import com.tplink.design.text.TPTextView;
import com.tplink.design.topbar.TPMaterialToolBar;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class e8 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final AppBarLayout f81570a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final AppBarLayout f81571b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPCollapsingToolbarLayout f81572c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f81573d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final LinearLayout f81574e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextView f81575f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPMaterialToolBar f81576g;

    private e8(@NonNull AppBarLayout appBarLayout, @NonNull AppBarLayout appBarLayout2, @NonNull TPCollapsingToolbarLayout tPCollapsingToolbarLayout, @NonNull ImageView imageView, @NonNull LinearLayout linearLayout, @NonNull TPTextView tPTextView, @NonNull TPMaterialToolBar tPMaterialToolBar) {
        this.f81570a = appBarLayout;
        this.f81571b = appBarLayout2;
        this.f81572c = tPCollapsingToolbarLayout;
        this.f81573d = imageView;
        this.f81574e = linearLayout;
        this.f81575f = tPTextView;
        this.f81576g = tPMaterialToolBar;
    }

    @NonNull
    public static e8 a(@NonNull View view) {
        AppBarLayout appBarLayout = (AppBarLayout) view;
        int i10 = R.id.collapsing_toolbar;
        TPCollapsingToolbarLayout tPCollapsingToolbarLayout = (TPCollapsingToolbarLayout) d.a(view, R.id.collapsing_toolbar);
        if (tPCollapsingToolbarLayout != null) {
            i10 = R.id.isp_logo_iv;
            ImageView imageView = (ImageView) d.a(view, R.id.isp_logo_iv);
            if (imageView != null) {
                i10 = R.id.isp_logo_ll;
                LinearLayout linearLayout = (LinearLayout) d.a(view, R.id.isp_logo_ll);
                if (linearLayout != null) {
                    i10 = R.id.isp_logo_tv;
                    TPTextView tPTextView = (TPTextView) d.a(view, R.id.isp_logo_tv);
                    if (tPTextView != null) {
                        i10 = R.id.toolbar;
                        TPMaterialToolBar tPMaterialToolBar = (TPMaterialToolBar) d.a(view, R.id.toolbar);
                        if (tPMaterialToolBar != null) {
                            return new e8(appBarLayout, appBarLayout, tPCollapsingToolbarLayout, imageView, linearLayout, tPTextView, tPMaterialToolBar);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static e8 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static e8 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.common_toolbar_dashboard, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public AppBarLayout getRoot() {
        return this.f81570a;
    }
}
