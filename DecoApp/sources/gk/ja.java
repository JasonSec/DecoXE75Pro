package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.tpm5.R;
import org.libpag.PAGView;
import t1.c;
import t1.d;

public final class ja implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f82890a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPIndeterminateProgressButton f82891b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ConstraintLayout f82892c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f82893d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f82894e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f82895f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f82896g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final PAGView f82897h;

    private ja(@NonNull NestedScrollView nestedScrollView, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ImageView imageView, @NonNull TextView textView3, @NonNull PAGView pAGView) {
        this.f82890a = nestedScrollView;
        this.f82891b = tPIndeterminateProgressButton;
        this.f82892c = constraintLayout;
        this.f82893d = textView;
        this.f82894e = textView2;
        this.f82895f = imageView;
        this.f82896g = textView3;
        this.f82897h = pAGView;
    }

    @NonNull
    public static ja a(@NonNull View view) {
        int i10 = R.id.bind_btn;
        TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view, R.id.bind_btn);
        if (tPIndeterminateProgressButton != null) {
            i10 = R.id.content_layout;
            ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view, R.id.content_layout);
            if (constraintLayout != null) {
                i10 = R.id.isp_note_tv;
                TextView textView = (TextView) d.a(view, R.id.isp_note_tv);
                if (textView != null) {
                    i10 = R.id.isp_tv;
                    TextView textView2 = (TextView) d.a(view, R.id.isp_tv);
                    if (textView2 != null) {
                        i10 = R.id.navigation_iv;
                        ImageView imageView = (ImageView) d.a(view, R.id.navigation_iv);
                        if (imageView != null) {
                            i10 = R.id.onboarding_tips;
                            TextView textView3 = (TextView) d.a(view, R.id.onboarding_tips);
                            if (textView3 != null) {
                                i10 = R.id.pag_view;
                                PAGView pAGView = (PAGView) d.a(view, R.id.pag_view);
                                if (pAGView != null) {
                                    return new ja((NestedScrollView) view, tPIndeterminateProgressButton, constraintLayout, textView, textView2, imageView, textView3, pAGView);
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
    public static ja c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ja d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_ap_onboarding_pag_animate_template, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f82890a;
    }
}
