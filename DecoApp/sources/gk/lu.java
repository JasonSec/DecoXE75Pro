package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class lu implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83607a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f83608b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f83609c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f83610d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f83611e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RelativeLayout f83612f;

    private lu(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull TextView textView, @NonNull RelativeLayout relativeLayout) {
        this.f83607a = constraintLayout;
        this.f83608b = tPConstraintCardView;
        this.f83609c = imageView;
        this.f83610d = imageView2;
        this.f83611e = textView;
        this.f83612f = relativeLayout;
    }

    @NonNull
    public static lu a(@NonNull View view) {
        int i10 = R.id.floor_change_sv;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.floor_change_sv);
        if (tPConstraintCardView != null) {
            i10 = R.id.floor_decrease_image_view;
            ImageView imageView = (ImageView) d.a(view, R.id.floor_decrease_image_view);
            if (imageView != null) {
                i10 = R.id.floor_increase_image_view;
                ImageView imageView2 = (ImageView) d.a(view, R.id.floor_increase_image_view);
                if (imageView2 != null) {
                    i10 = R.id.floor_text_view;
                    TextView textView = (TextView) d.a(view, R.id.floor_text_view);
                    if (textView != null) {
                        i10 = R.id.test_pag_view;
                        RelativeLayout relativeLayout = (RelativeLayout) d.a(view, R.id.test_pag_view);
                        if (relativeLayout != null) {
                            return new lu((ConstraintLayout) view, tPConstraintCardView, imageView, imageView2, textView, relativeLayout);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static lu c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static lu d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.view_stub_onboarding_guide_floor, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83607a;
    }
}
