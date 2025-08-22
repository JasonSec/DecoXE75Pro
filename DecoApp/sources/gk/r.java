package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class r implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84872a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f84873b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f84874c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f84875d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextField f84876e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f84877f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f84878g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPSingleLineItemView f84879h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f84880i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPConstraintCardView f84881j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f84882k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final ek f84883l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final g f84884m;

    private r(@NonNull ConstraintLayout constraintLayout, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPTextField tPTextField, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TextView textView2, @NonNull ek ekVar, @NonNull g gVar) {
        this.f84872a = constraintLayout;
        this.f84873b = tPSingleLineItemView;
        this.f84874c = tPTwoLineItemView;
        this.f84875d = tPSingleLineItemView2;
        this.f84876e = tPTextField;
        this.f84877f = tPConstraintCardView;
        this.f84878g = tPConstraintCardView2;
        this.f84879h = tPSingleLineItemView3;
        this.f84880i = textView;
        this.f84881j = tPConstraintCardView3;
        this.f84882k = textView2;
        this.f84883l = ekVar;
        this.f84884m = gVar;
    }

    @NonNull
    public static r a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.advanced_mac_clone_client;
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.advanced_mac_clone_client);
        if (tPSingleLineItemView != null) {
            i10 = R.id.advanced_mac_clone_client_select;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.advanced_mac_clone_client_select);
            if (tPTwoLineItemView != null) {
                i10 = R.id.advanced_mac_clone_custom;
                TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, R.id.advanced_mac_clone_custom);
                if (tPSingleLineItemView2 != null) {
                    i10 = R.id.advanced_mac_clone_custom_edit;
                    TPTextField tPTextField = (TPTextField) d.a(view2, R.id.advanced_mac_clone_custom_edit);
                    if (tPTextField != null) {
                        i10 = R.id.advanced_mac_clone_detail_card;
                        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.advanced_mac_clone_detail_card);
                        if (tPConstraintCardView != null) {
                            i10 = R.id.advanced_mac_clone_enable_card;
                            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.advanced_mac_clone_enable_card);
                            if (tPConstraintCardView2 != null) {
                                i10 = R.id.advanced_mac_clone_enable_sw;
                                TPSingleLineItemView tPSingleLineItemView3 = (TPSingleLineItemView) d.a(view2, R.id.advanced_mac_clone_enable_sw);
                                if (tPSingleLineItemView3 != null) {
                                    i10 = R.id.advanced_mac_clone_secondary_tip_tv;
                                    TextView textView = (TextView) d.a(view2, R.id.advanced_mac_clone_secondary_tip_tv);
                                    if (textView != null) {
                                        i10 = R.id.advanced_mac_clone_select_card;
                                        TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.advanced_mac_clone_select_card);
                                        if (tPConstraintCardView3 != null) {
                                            i10 = R.id.advanced_mac_clone_tip_tv;
                                            TextView textView2 = (TextView) d.a(view2, R.id.advanced_mac_clone_tip_tv);
                                            if (textView2 != null) {
                                                i10 = R.id.manager_tip_layout;
                                                View a10 = d.a(view2, R.id.manager_tip_layout);
                                                if (a10 != null) {
                                                    ek a11 = ek.a(a10);
                                                    i10 = R.id.toolbar;
                                                    View a12 = d.a(view2, R.id.toolbar);
                                                    if (a12 != null) {
                                                        return new r((ConstraintLayout) view2, tPSingleLineItemView, tPTwoLineItemView, tPSingleLineItemView2, tPTextField, tPConstraintCardView, tPConstraintCardView2, tPSingleLineItemView3, textView, tPConstraintCardView3, textView2, a11, g.a(a12));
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
    public static r c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static r d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_advanced_mac_clone_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84872a;
    }
}
