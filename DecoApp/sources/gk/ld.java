package gk;

import a7.h;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ld implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f83483a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f83484b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f83485c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f83486d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f83487e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f83488f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final h f83489g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final MaterialCardView f83490h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final RecyclerView f83491i;

    private ld(@NonNull CoordinatorLayout coordinatorLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView, @NonNull RecyclerView recyclerView2, @NonNull TextView textView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull h hVar, @NonNull MaterialCardView materialCardView, @NonNull RecyclerView recyclerView3) {
        this.f83483a = coordinatorLayout;
        this.f83484b = tPConstraintCardView;
        this.f83485c = recyclerView;
        this.f83486d = recyclerView2;
        this.f83487e = textView;
        this.f83488f = tPTwoLineItemView;
        this.f83489g = hVar;
        this.f83490h = materialCardView;
        this.f83491i = recyclerView3;
    }

    @NonNull
    public static ld a(@NonNull View view) {
        int i10 = R.id.blocked_filter_cv;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.blocked_filter_cv);
        if (tPConstraintCardView != null) {
            i10 = R.id.blocked_filter_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.blocked_filter_rv);
            if (recyclerView != null) {
                i10 = R.id.default_filter_rv;
                RecyclerView recyclerView2 = (RecyclerView) d.a(view, R.id.default_filter_rv);
                if (recyclerView2 != null) {
                    i10 = R.id.filter_description_tv;
                    TextView textView = (TextView) d.a(view, R.id.filter_description_tv);
                    if (textView != null) {
                        i10 = R.id.filter_level_item;
                        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.filter_level_item);
                        if (tPTwoLineItemView != null) {
                            i10 = R.id.top_bar;
                            View a10 = d.a(view, R.id.top_bar);
                            if (a10 != null) {
                                h a11 = h.a(a10);
                                i10 = R.id.unblocked_filter_cv;
                                MaterialCardView materialCardView = (MaterialCardView) d.a(view, R.id.unblocked_filter_cv);
                                if (materialCardView != null) {
                                    i10 = R.id.unblocked_filter_rv;
                                    RecyclerView recyclerView3 = (RecyclerView) d.a(view, R.id.unblocked_filter_rv);
                                    if (recyclerView3 != null) {
                                        return new ld((CoordinatorLayout) view, tPConstraintCardView, recyclerView, recyclerView2, textView, tPTwoLineItemView, a11, materialCardView, recyclerView3);
                                    }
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
    public static ld c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ld d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_parent_control_tm_filter_content, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f83483a;
    }
}
