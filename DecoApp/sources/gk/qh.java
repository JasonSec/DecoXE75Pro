package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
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

public final class qh implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84743a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f84744b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f84745c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f84746d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f84747e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextField f84748f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f84749g;

    private qh(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TextView textView2, @NonNull TPTextField tPTextField, @NonNull TPTwoLineItemView tPTwoLineItemView) {
        this.f84743a = constraintLayout;
        this.f84744b = tPConstraintCardView;
        this.f84745c = textView;
        this.f84746d = imageView;
        this.f84747e = textView2;
        this.f84748f = tPTextField;
        this.f84749g = tPTwoLineItemView;
    }

    @NonNull
    public static qh a(@NonNull View view) {
        int i10 = R.id.description_type_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.description_type_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.server_config_tv;
            TextView textView = (TextView) d.a(view, R.id.server_config_tv);
            if (textView != null) {
                i10 = R.id.server_function_iv;
                ImageView imageView = (ImageView) d.a(view, R.id.server_function_iv);
                if (imageView != null) {
                    i10 = R.id.server_function_tv;
                    TextView textView2 = (TextView) d.a(view, R.id.server_function_tv);
                    if (textView2 != null) {
                        i10 = R.id.vpn_description_tf;
                        TPTextField tPTextField = (TPTextField) d.a(view, R.id.vpn_description_tf);
                        if (tPTextField != null) {
                            i10 = R.id.vpn_type_tw;
                            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.vpn_type_tw);
                            if (tPTwoLineItemView != null) {
                                return new qh((ConstraintLayout) view, tPConstraintCardView, textView, imageView, textView2, tPTextField, tPTwoLineItemView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static qh c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static qh d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_third_party_config, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84743a;
    }
}
