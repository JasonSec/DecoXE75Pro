package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ds implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f81416a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextField f81417b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f81418c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f81419d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f81420e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f81421f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f81422g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextField f81423h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ImageView f81424i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f81425j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTextField f81426k;

    private ds(@NonNull NestedScrollView nestedScrollView, @NonNull TPTextField tPTextField, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextField tPTextField2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPTextField tPTextField3, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TPTextField tPTextField4) {
        this.f81416a = nestedScrollView;
        this.f81417b = tPTextField;
        this.f81418c = tPConstraintCardView;
        this.f81419d = tPTextField2;
        this.f81420e = tPConstraintCardView2;
        this.f81421f = tPTwoLineItemView;
        this.f81422g = tPConstraintCardView3;
        this.f81423h = tPTextField3;
        this.f81424i = imageView;
        this.f81425j = textView;
        this.f81426k = tPTextField4;
    }

    @NonNull
    public static ds a(@NonNull View view) {
        int i10 = R.id.default_gateway_tf;
        TPTextField tPTextField = (TPTextField) d.a(view, R.id.default_gateway_tf);
        if (tPTextField != null) {
            i10 = R.id.description_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.description_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.description_tf;
                TPTextField tPTextField2 = (TPTextField) d.a(view, R.id.description_tf);
                if (tPTextField2 != null) {
                    i10 = R.id.interface_card;
                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.interface_card);
                    if (tPConstraintCardView2 != null) {
                        i10 = R.id.interface_tw;
                        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.interface_tw);
                        if (tPTwoLineItemView != null) {
                            i10 = R.id.ip_card;
                            TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view, R.id.ip_card);
                            if (tPConstraintCardView3 != null) {
                                i10 = R.id.network_destination_tf;
                                TPTextField tPTextField3 = (TPTextField) d.a(view, R.id.network_destination_tf);
                                if (tPTextField3 != null) {
                                    i10 = R.id.settings_iv;
                                    ImageView imageView = (ImageView) d.a(view, R.id.settings_iv);
                                    if (imageView != null) {
                                        i10 = R.id.settings_tip;
                                        TextView textView = (TextView) d.a(view, R.id.settings_tip);
                                        if (textView != null) {
                                            i10 = R.id.subnet_mask_tf;
                                            TPTextField tPTextField4 = (TPTextField) d.a(view, R.id.subnet_mask_tf);
                                            if (tPTextField4 != null) {
                                                return new ds((NestedScrollView) view, tPTextField, tPConstraintCardView, tPTextField2, tPConstraintCardView2, tPTwoLineItemView, tPConstraintCardView3, tPTextField3, imageView, textView, tPTextField4);
                                            }
                                        }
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
    public static ds c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ds d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_route_static_add, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f81416a;
    }
}
