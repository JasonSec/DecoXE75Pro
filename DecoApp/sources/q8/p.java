package q8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import com.tplink.apps.feature.security.norton.c;
import com.tplink.design.card.TPConstraintCardView;
import t1.c;
import t1.d;

public final class p implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f51762a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Barrier f51763b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f51764c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f51765d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f51766e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f51767f;

    private p(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull Barrier barrier, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TextView textView2) {
        this.f51762a = tPConstraintCardView;
        this.f51763b = barrier;
        this.f51764c = tPConstraintCardView2;
        this.f51765d = textView;
        this.f51766e = imageView;
        this.f51767f = textView2;
    }

    @NonNull
    public static p a(@NonNull View view) {
        int i10 = c.C0342c.barrier;
        Barrier barrier = (Barrier) d.a(view, i10);
        if (barrier != null) {
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) view;
            i10 = c.C0342c.encryption_indicator_content_tv;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.C0342c.encryption_indicator_next;
                ImageView imageView = (ImageView) d.a(view, i10);
                if (imageView != null) {
                    i10 = c.C0342c.encryption_indicator_tv;
                    TextView textView2 = (TextView) d.a(view, i10);
                    if (textView2 != null) {
                        return new p(tPConstraintCardView, barrier, tPConstraintCardView, textView, imageView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static p c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static p d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_hs_security_norton_item_norton_security_risk_encryption_indicator, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f51762a;
    }
}
