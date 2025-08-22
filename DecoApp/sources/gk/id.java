package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class id implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82659a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f82660b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f82661c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final bl f82662d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final cl f82663e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f82664f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Barrier f82665g;

    private id(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull bl blVar, @NonNull cl clVar, @NonNull TextView textView, @NonNull Barrier barrier) {
        this.f82659a = constraintLayout;
        this.f82660b = imageView;
        this.f82661c = imageView2;
        this.f82662d = blVar;
        this.f82663e = clVar;
        this.f82664f = textView;
        this.f82665g = barrier;
    }

    @NonNull
    public static id a(@NonNull View view) {
        int i10 = R.id.back_iv;
        ImageView imageView = (ImageView) d.a(view, R.id.back_iv);
        if (imageView != null) {
            i10 = R.id.close_iv;
            ImageView imageView2 = (ImageView) d.a(view, R.id.close_iv);
            if (imageView2 != null) {
                i10 = R.id.poe_mounting;
                View a10 = d.a(view, R.id.poe_mounting);
                if (a10 != null) {
                    bl a11 = bl.a(a10);
                    i10 = R.id.poe_mounting_detail;
                    View a12 = d.a(view, R.id.poe_mounting_detail);
                    if (a12 != null) {
                        cl a13 = cl.a(a12);
                        i10 = R.id.skip_tv;
                        TextView textView = (TextView) d.a(view, R.id.skip_tv);
                        if (textView != null) {
                            i10 = R.id.total_barrier;
                            Barrier barrier = (Barrier) d.a(view, R.id.total_barrier);
                            if (barrier != null) {
                                return new id((ConstraintLayout) view, imageView, imageView2, a11, a13, textView, barrier);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static id c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static id d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_onboarding_poe_mounting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82659a;
    }
}
