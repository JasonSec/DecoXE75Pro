package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class k7 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83139a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f83140b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f83141c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f83142d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f83143e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextField f83144f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextField f83145g;

    private k7(@NonNull ConstraintLayout constraintLayout, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2) {
        this.f83139a = constraintLayout;
        this.f83140b = tPSingleLineItemView;
        this.f83141c = tPConstraintCardView;
        this.f83142d = tPSingleLineItemView2;
        this.f83143e = tPConstraintCardView2;
        this.f83144f = tPTextField;
        this.f83145g = tPTextField2;
    }

    @NonNull
    public static k7 a(@NonNull View view) {
        int i10 = R.id.dns_address_auto_item;
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.dns_address_auto_item);
        if (tPSingleLineItemView != null) {
            i10 = R.id.dns_address_manual_input_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.dns_address_manual_input_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.dns_address_manual_item;
                TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view, R.id.dns_address_manual_item);
                if (tPSingleLineItemView2 != null) {
                    i10 = R.id.dns_address_type_card;
                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.dns_address_type_card);
                    if (tPConstraintCardView2 != null) {
                        i10 = R.id.primary_dns_input;
                        TPTextField tPTextField = (TPTextField) d.a(view, R.id.primary_dns_input);
                        if (tPTextField != null) {
                            i10 = R.id.second_dns_input;
                            TPTextField tPTextField2 = (TPTextField) d.a(view, R.id.second_dns_input);
                            if (tPTextField2 != null) {
                                return new k7((ConstraintLayout) view, tPSingleLineItemView, tPConstraintCardView, tPSingleLineItemView2, tPConstraintCardView2, tPTextField, tPTextField2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static k7 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static k7 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_wan_dns_address, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83139a;
    }
}
