package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class h9 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f82380a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f82381b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f82382c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f82383d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f82384e;

    private h9(@NonNull NestedScrollView nestedScrollView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull RecyclerView recyclerView) {
        this.f82380a = nestedScrollView;
        this.f82381b = tPConstraintCardView;
        this.f82382c = tPSingleLineItemView;
        this.f82383d = tPConstraintCardView2;
        this.f82384e = recyclerView;
    }

    @NonNull
    public static h9 a(@NonNull View view) {
        int i10 = R.id.custom_location_ccv;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.custom_location_ccv);
        if (tPConstraintCardView != null) {
            i10 = R.id.custom_name_lv;
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.custom_name_lv);
            if (tPSingleLineItemView != null) {
                i10 = R.id.location_list_ccv;
                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.location_list_ccv);
                if (tPConstraintCardView2 != null) {
                    i10 = R.id.location_list_rv;
                    RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.location_list_rv);
                    if (recyclerView != null) {
                        return new h9((NestedScrollView) view, tPConstraintCardView, tPSingleLineItemView, tPConstraintCardView2, recyclerView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static h9 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static h9 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_device_location, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f82380a;
    }
}
