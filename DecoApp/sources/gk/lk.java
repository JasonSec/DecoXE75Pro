package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class lk implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f83524a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f83525b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f83526c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f83527d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextField f83528e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f83529f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f83530g;

    private lk(@NonNull LinearLayout linearLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView2) {
        this.f83524a = linearLayout;
        this.f83525b = tPConstraintCardView;
        this.f83526c = tPSingleLineItemView;
        this.f83527d = tPTextField;
        this.f83528e = tPTextField2;
        this.f83529f = textView;
        this.f83530g = tPConstraintCardView2;
    }

    @NonNull
    public static lk a(@NonNull View view) {
        int i10 = R.id.ipv6_share_ipv4_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.ipv6_share_ipv4_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.ipv6_share_ipv4_item;
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.ipv6_share_ipv4_item);
            if (tPSingleLineItemView != null) {
                i10 = R.id.name_tf;
                TPTextField tPTextField = (TPTextField) d.a(view, R.id.name_tf);
                if (tPTextField != null) {
                    i10 = R.id.password_tf;
                    TPTextField tPTextField2 = (TPTextField) d.a(view, R.id.password_tf);
                    if (tPTextField2 != null) {
                        i10 = R.id.pppoe_account_tip;
                        TextView textView = (TextView) d.a(view, R.id.pppoe_account_tip);
                        if (textView != null) {
                            i10 = R.id.pppoe_content_cv;
                            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.pppoe_content_cv);
                            if (tPConstraintCardView2 != null) {
                                return new lk((LinearLayout) view, tPConstraintCardView, tPSingleLineItemView, tPTextField, tPTextField2, textView, tPConstraintCardView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static lk c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static lk d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_mesh_ap_onboarding_internet_connection_content_pppoe_wan_isp, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f83524a;
    }
}
