package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class wi implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86181a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f86182b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MaterialCardView f86183c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ConstraintLayout f86184d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f86185e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ConstraintLayout f86186f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f86187g;

    private wi(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull MaterialCardView materialCardView, @NonNull ConstraintLayout constraintLayout2, @NonNull RecyclerView recyclerView, @NonNull ConstraintLayout constraintLayout3, @NonNull TextView textView) {
        this.f86181a = constraintLayout;
        this.f86182b = button;
        this.f86183c = materialCardView;
        this.f86184d = constraintLayout2;
        this.f86185e = recyclerView;
        this.f86186f = constraintLayout3;
        this.f86187g = textView;
    }

    @NonNull
    public static wi a(@NonNull View view) {
        int i10 = R.id.button_got_it;
        Button button = (Button) d.a(view, R.id.button_got_it);
        if (button != null) {
            i10 = R.id.random_mac_address_guide_card;
            MaterialCardView materialCardView = (MaterialCardView) d.a(view, R.id.random_mac_address_guide_card);
            if (materialCardView != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i10 = R.id.random_mac_address_guide_rv;
                RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.random_mac_address_guide_rv);
                if (recyclerView != null) {
                    i10 = R.id.random_mac_address_tip_card;
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) d.a(view, R.id.random_mac_address_tip_card);
                    if (constraintLayout2 != null) {
                        i10 = R.id.tv_random_mac_address_tip;
                        TextView textView = (TextView) d.a(view, R.id.tv_random_mac_address_tip);
                        if (textView != null) {
                            return new wi(constraintLayout, button, materialCardView, constraintLayout, recyclerView, constraintLayout2, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static wi c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static wi d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_block_list_blur_helper, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86181a;
    }
}
