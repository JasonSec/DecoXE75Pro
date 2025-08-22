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

public final class jj implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82972a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f82973b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f82974c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f82975d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f82976e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f82977f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextField f82978g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f82979h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTwoLineItemView f82980i;

    private jj(@NonNull ConstraintLayout constraintLayout, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTextField tPTextField, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextField tPTextField2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView3) {
        this.f82972a = constraintLayout;
        this.f82973b = tPTwoLineItemView;
        this.f82974c = tPTextField;
        this.f82975d = tPTwoLineItemView2;
        this.f82976e = textView;
        this.f82977f = tPConstraintCardView;
        this.f82978g = tPTextField2;
        this.f82979h = tPConstraintCardView2;
        this.f82980i = tPTwoLineItemView3;
    }

    @NonNull
    public static jj a(@NonNull View view) {
        int i10 = R.id.internal_ip_item;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.internal_ip_item);
        if (tPTwoLineItemView != null) {
            i10 = R.id.port_input;
            TPTextField tPTextField = (TPTextField) d.a(view, R.id.port_input);
            if (tPTextField != null) {
                i10 = R.id.protocol_item;
                TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.protocol_item);
                if (tPTwoLineItemView2 != null) {
                    i10 = R.id.service_config_tv;
                    TextView textView = (TextView) d.a(view, R.id.service_config_tv);
                    if (textView != null) {
                        i10 = R.id.service_detail_card;
                        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.service_detail_card);
                        if (tPConstraintCardView != null) {
                            i10 = R.id.service_name_input;
                            TPTextField tPTextField2 = (TPTextField) d.a(view, R.id.service_name_input);
                            if (tPTextField2 != null) {
                                i10 = R.id.service_type_card;
                                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.service_type_card);
                                if (tPConstraintCardView2 != null) {
                                    i10 = R.id.service_type_item;
                                    TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view, R.id.service_type_item);
                                    if (tPTwoLineItemView3 != null) {
                                        return new jj((ConstraintLayout) view, tPTwoLineItemView, tPTextField, tPTwoLineItemView2, textView, tPConstraintCardView, tPTextField2, tPConstraintCardView2, tPTwoLineItemView3);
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
    public static jj c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static jj d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_firewall_rule_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82972a;
    }
}
