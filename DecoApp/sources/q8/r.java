package q8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import com.tplink.apps.feature.security.norton.c;
import com.tplink.design.card.TPConstraintCardView;
import t1.c;
import t1.d;

public final class r implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f51775a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Barrier f51776b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ProgressBar f51777c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f51778d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f51779e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f51780f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f51781g;

    private r(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull Barrier barrier, @NonNull ProgressBar progressBar, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TextView textView2) {
        this.f51775a = tPConstraintCardView;
        this.f51776b = barrier;
        this.f51777c = progressBar;
        this.f51778d = tPConstraintCardView2;
        this.f51779e = textView;
        this.f51780f = imageView;
        this.f51781g = textView2;
    }

    @NonNull
    public static r a(@NonNull View view) {
        int i10 = c.C0342c.barrier;
        Barrier barrier = (Barrier) d.a(view, i10);
        if (barrier != null) {
            i10 = c.C0342c.indicator_progress_bar;
            ProgressBar progressBar = (ProgressBar) d.a(view, i10);
            if (progressBar != null) {
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) view;
                i10 = c.C0342c.psw_indicator_content_tv;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    i10 = c.C0342c.psw_indicator_next;
                    ImageView imageView = (ImageView) d.a(view, i10);
                    if (imageView != null) {
                        i10 = c.C0342c.psw_indicator_tv;
                        TextView textView2 = (TextView) d.a(view, i10);
                        if (textView2 != null) {
                            return new r(tPConstraintCardView, barrier, progressBar, tPConstraintCardView, textView, imageView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static r c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static r d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_hs_security_norton_item_norton_security_risk_psw_indicator, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f51775a;
    }
}
