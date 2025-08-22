package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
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

public final class v5 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85848a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextField f85849b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f85850c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f85851d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextField f85852e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f85853f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f85854g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f85855h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTextField f85856i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ImageView f85857j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f85858k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTextField f85859l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final g f85860m;

    private v5(@NonNull ConstraintLayout constraintLayout, @NonNull TPTextField tPTextField, @NonNull Button button, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextField tPTextField2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPTextField tPTextField3, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TPTextField tPTextField4, @NonNull g gVar) {
        this.f85848a = constraintLayout;
        this.f85849b = tPTextField;
        this.f85850c = button;
        this.f85851d = tPConstraintCardView;
        this.f85852e = tPTextField2;
        this.f85853f = tPConstraintCardView2;
        this.f85854g = tPTwoLineItemView;
        this.f85855h = tPConstraintCardView3;
        this.f85856i = tPTextField3;
        this.f85857j = imageView;
        this.f85858k = textView;
        this.f85859l = tPTextField4;
        this.f85860m = gVar;
    }

    @NonNull
    public static v5 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.default_gateway_tf;
        TPTextField tPTextField = (TPTextField) d.a(view2, R.id.default_gateway_tf);
        if (tPTextField != null) {
            i10 = R.id.delete_btn;
            Button button = (Button) d.a(view2, R.id.delete_btn);
            if (button != null) {
                i10 = R.id.description_card;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.description_card);
                if (tPConstraintCardView != null) {
                    i10 = R.id.description_tf;
                    TPTextField tPTextField2 = (TPTextField) d.a(view2, R.id.description_tf);
                    if (tPTextField2 != null) {
                        i10 = R.id.interface_card;
                        TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.interface_card);
                        if (tPConstraintCardView2 != null) {
                            i10 = R.id.interface_tw;
                            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.interface_tw);
                            if (tPTwoLineItemView != null) {
                                i10 = R.id.ip_card;
                                TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.ip_card);
                                if (tPConstraintCardView3 != null) {
                                    i10 = R.id.network_destination_tf;
                                    TPTextField tPTextField3 = (TPTextField) d.a(view2, R.id.network_destination_tf);
                                    if (tPTextField3 != null) {
                                        i10 = R.id.settings_iv;
                                        ImageView imageView = (ImageView) d.a(view2, R.id.settings_iv);
                                        if (imageView != null) {
                                            i10 = R.id.settings_tip;
                                            TextView textView = (TextView) d.a(view2, R.id.settings_tip);
                                            if (textView != null) {
                                                i10 = R.id.subnet_mask_tf;
                                                TPTextField tPTextField4 = (TPTextField) d.a(view2, R.id.subnet_mask_tf);
                                                if (tPTextField4 != null) {
                                                    i10 = R.id.toolbar;
                                                    View a10 = d.a(view2, R.id.toolbar);
                                                    if (a10 != null) {
                                                        return new v5((ConstraintLayout) view2, tPTextField, button, tPConstraintCardView, tPTextField2, tPConstraintCardView2, tPTwoLineItemView, tPConstraintCardView3, tPTextField3, imageView, textView, tPTextField4, g.a(a10));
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static v5 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static v5 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_route_static_edit, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85848a;
    }
}
