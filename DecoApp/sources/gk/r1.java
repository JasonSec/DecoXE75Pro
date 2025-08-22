package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class r1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84902a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f84903b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MaterialCardView f84904c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f84905d;

    private r1(@NonNull ConstraintLayout constraintLayout, @NonNull TPBlankView tPBlankView, @NonNull MaterialCardView materialCardView, @NonNull RecyclerView recyclerView) {
        this.f84902a = constraintLayout;
        this.f84903b = tPBlankView;
        this.f84904c = materialCardView;
        this.f84905d = recyclerView;
    }

    @NonNull
    public static r1 a(@NonNull View view) {
        int i10 = R.id.component_blank_view;
        TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.component_blank_view);
        if (tPBlankView != null) {
            i10 = R.id.component_card;
            MaterialCardView materialCardView = (MaterialCardView) d.a(view, R.id.component_card);
            if (materialCardView != null) {
                i10 = R.id.component_rv;
                RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.component_rv);
                if (recyclerView != null) {
                    return new r1((ConstraintLayout) view, tPBlankView, materialCardView, recyclerView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static r1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static r1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_common_component_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84902a;
    }
}
