package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.card.MaterialCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class hg implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final MaterialCardView f82439a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f82440b;

    private hg(@NonNull MaterialCardView materialCardView, @NonNull TPTwoLineItemView tPTwoLineItemView) {
        this.f82439a = materialCardView;
        this.f82440b = tPTwoLineItemView;
    }

    @NonNull
    public static hg a(@NonNull View view) {
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.network_item);
        if (tPTwoLineItemView != null) {
            return new hg((MaterialCardView) view, tPTwoLineItemView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.network_item)));
    }

    @NonNull
    public static hg c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static hg d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_network_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public MaterialCardView getRoot() {
        return this.f82439a;
    }
}
