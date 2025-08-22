package q8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.security.norton.c;
import com.tplink.design.card.TPConstraintCardView;
import t1.c;
import t1.d;

public final class o implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f51755a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Barrier f51756b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f51757c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f51758d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f51759e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RecyclerView f51760f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f51761g;

    private o(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull Barrier barrier, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull RecyclerView recyclerView, @NonNull ImageView imageView2) {
        this.f51755a = tPConstraintCardView;
        this.f51756b = barrier;
        this.f51757c = tPConstraintCardView2;
        this.f51758d = imageView;
        this.f51759e = textView;
        this.f51760f = recyclerView;
        this.f51761g = imageView2;
    }

    @NonNull
    public static o a(@NonNull View view) {
        int i10 = c.C0342c.barrier;
        Barrier barrier = (Barrier) d.a(view, i10);
        if (barrier != null) {
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) view;
            i10 = c.C0342c.encryption_iv;
            ImageView imageView = (ImageView) d.a(view, i10);
            if (imageView != null) {
                i10 = c.C0342c.encryption_tv;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    i10 = c.C0342c.indicator_rv;
                    RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
                    if (recyclerView != null) {
                        i10 = c.C0342c.risks_iv;
                        ImageView imageView2 = (ImageView) d.a(view, i10);
                        if (imageView2 != null) {
                            return new o(tPConstraintCardView, barrier, tPConstraintCardView, imageView, textView, recyclerView, imageView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static o c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static o d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_hs_security_norton_item_norton_security_risk_encryption, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f51755a;
    }
}
