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

public final class q implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f51768a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Barrier f51769b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f51770c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f51771d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f51772e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f51773f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageView f51774g;

    private q(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull Barrier barrier, @NonNull RecyclerView recyclerView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull ImageView imageView2) {
        this.f51768a = tPConstraintCardView;
        this.f51769b = barrier;
        this.f51770c = recyclerView;
        this.f51771d = tPConstraintCardView2;
        this.f51772e = imageView;
        this.f51773f = textView;
        this.f51774g = imageView2;
    }

    @NonNull
    public static q a(@NonNull View view) {
        int i10 = c.C0342c.barrier;
        Barrier barrier = (Barrier) d.a(view, i10);
        if (barrier != null) {
            i10 = c.C0342c.indicator_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
            if (recyclerView != null) {
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) view;
                i10 = c.C0342c.psw_iv;
                ImageView imageView = (ImageView) d.a(view, i10);
                if (imageView != null) {
                    i10 = c.C0342c.psw_tv;
                    TextView textView = (TextView) d.a(view, i10);
                    if (textView != null) {
                        i10 = c.C0342c.risks_iv;
                        ImageView imageView2 = (ImageView) d.a(view, i10);
                        if (imageView2 != null) {
                            return new q(tPConstraintCardView, barrier, recyclerView, tPConstraintCardView, imageView, textView, imageView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static q c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static q d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_hs_security_norton_item_norton_security_risk_psw, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f51768a;
    }
}
