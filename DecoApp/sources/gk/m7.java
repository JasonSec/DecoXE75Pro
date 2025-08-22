package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class m7 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83659a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f83660b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f83661c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f83662d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextField f83663e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f83664f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextField f83665g;

    private m7(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TextView textView, @NonNull TPTextField tPTextField, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTextField tPTextField2) {
        this.f83659a = constraintLayout;
        this.f83660b = tPConstraintCardView;
        this.f83661c = tPTwoLineItemView;
        this.f83662d = textView;
        this.f83663e = tPTextField;
        this.f83664f = tPConstraintCardView2;
        this.f83665g = tPTextField2;
    }

    @NonNull
    public static m7 a(@NonNull View view) {
        int i10 = R.id.pppoe_advanced_enable_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.pppoe_advanced_enable_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.pppoe_advanced_enable_item;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.pppoe_advanced_enable_item);
            if (tPTwoLineItemView != null) {
                i10 = R.id.pppoe_advanced_tips_tv;
                TextView textView = (TextView) d.a(view, R.id.pppoe_advanced_tips_tv);
                if (textView != null) {
                    i10 = R.id.pppoe_server_name_input;
                    TPTextField tPTextField = (TPTextField) d.a(view, R.id.pppoe_server_name_input);
                    if (tPTextField != null) {
                        i10 = R.id.pppoe_service_info_card;
                        TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.pppoe_service_info_card);
                        if (tPConstraintCardView2 != null) {
                            i10 = R.id.pppoe_service_name_input;
                            TPTextField tPTextField2 = (TPTextField) d.a(view, R.id.pppoe_service_name_input);
                            if (tPTextField2 != null) {
                                return new m7((ConstraintLayout) view, tPConstraintCardView, tPTwoLineItemView, textView, tPTextField, tPConstraintCardView2, tPTextField2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static m7 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static m7 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_wan_pppoe_advanced, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83659a;
    }
}
