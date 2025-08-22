package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class kq implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83277a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialCardView f83278b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f83279c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f83280d;

    private kq(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialCardView materialCardView, @NonNull RecyclerView recyclerView, @NonNull TextView textView) {
        this.f83277a = constraintLayout;
        this.f83278b = materialCardView;
        this.f83279c = recyclerView;
        this.f83280d = textView;
    }

    @NonNull
    public static kq a(@NonNull View view) {
        int i10 = R.id.location_cv;
        MaterialCardView materialCardView = (MaterialCardView) d.a(view, R.id.location_cv);
        if (materialCardView != null) {
            i10 = R.id.location_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.location_rv);
            if (recyclerView != null) {
                i10 = R.id.tip_tv;
                TextView textView = (TextView) d.a(view, R.id.tip_tv);
                if (textView != null) {
                    return new kq((ConstraintLayout) view, materialCardView, recyclerView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static kq c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static kq d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_mesh_re_onboarding_alias_select, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83277a;
    }
}
