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

public final class c6 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80950a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialCardView f80951b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f80952c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f80953d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ek f80954e;

    private c6(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialCardView materialCardView, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull ek ekVar) {
        this.f80950a = constraintLayout;
        this.f80951b = materialCardView;
        this.f80952c = recyclerView;
        this.f80953d = textView;
        this.f80954e = ekVar;
    }

    @NonNull
    public static c6 a(@NonNull View view) {
        int i10 = R.id.coverage_type_card;
        MaterialCardView materialCardView = (MaterialCardView) d.a(view, R.id.coverage_type_card);
        if (materialCardView != null) {
            i10 = R.id.coverage_type_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.coverage_type_rv);
            if (recyclerView != null) {
                i10 = R.id.coverage_type_tv;
                TextView textView = (TextView) d.a(view, R.id.coverage_type_tv);
                if (textView != null) {
                    i10 = R.id.manager_tip_layout;
                    View a10 = d.a(view, R.id.manager_tip_layout);
                    if (a10 != null) {
                        return new c6((ConstraintLayout) view, materialCardView, recyclerView, textView, ek.a(a10));
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static c6 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static c6 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_smart_antenna, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80950a;
    }
}
