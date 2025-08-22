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

public final class m3 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83641a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialCardView f83642b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f83643c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f83644d;

    private m3(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialCardView materialCardView, @NonNull TextView textView, @NonNull RecyclerView recyclerView) {
        this.f83641a = constraintLayout;
        this.f83642b = materialCardView;
        this.f83643c = textView;
        this.f83644d = recyclerView;
    }

    @NonNull
    public static m3 a(@NonNull View view) {
        int i10 = R.id.iot_network_advance_options_card;
        MaterialCardView materialCardView = (MaterialCardView) d.a(view, R.id.iot_network_advance_options_card);
        if (materialCardView != null) {
            i10 = R.id.iot_network_advance_options_card_tip;
            TextView textView = (TextView) d.a(view, R.id.iot_network_advance_options_card_tip);
            if (textView != null) {
                i10 = R.id.iot_network_advance_options_rv;
                RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.iot_network_advance_options_rv);
                if (recyclerView != null) {
                    return new m3((ConstraintLayout) view, materialCardView, textView, recyclerView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static m3 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static m3 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_iot_advance_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83641a;
    }
}
