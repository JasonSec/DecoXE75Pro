package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class na implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83873a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialCardView f83874b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f83875c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final MaterialCardView f83876d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f83877e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ik f83878f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final jk f83879g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final Button f83880h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final kk f83881i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPUnderlineButton f83882j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final mk f83883k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final nk f83884l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f83885m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPTextView f83886n;

    private na(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialCardView materialCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull MaterialCardView materialCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull ik ikVar, @NonNull jk jkVar, @NonNull Button button, @NonNull kk kkVar, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull mk mkVar, @NonNull nk nkVar, @NonNull TextView textView, @NonNull TPTextView tPTextView) {
        this.f83873a = constraintLayout;
        this.f83874b = materialCardView;
        this.f83875c = tPSingleLineItemView;
        this.f83876d = materialCardView2;
        this.f83877e = tPTwoLineItemView;
        this.f83878f = ikVar;
        this.f83879g = jkVar;
        this.f83880h = button;
        this.f83881i = kkVar;
        this.f83882j = tPUnderlineButton;
        this.f83883k = mkVar;
        this.f83884l = nkVar;
        this.f83885m = textView;
        this.f83886n = tPTextView;
    }

    @NonNull
    public static na a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.advanced_setting_cv;
        MaterialCardView materialCardView = (MaterialCardView) d.a(view2, R.id.advanced_setting_cv);
        if (materialCardView != null) {
            i10 = R.id.advanced_setting_item;
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.advanced_setting_item);
            if (tPSingleLineItemView != null) {
                i10 = R.id.connection_type_cv;
                MaterialCardView materialCardView2 = (MaterialCardView) d.a(view2, R.id.connection_type_cv);
                if (materialCardView2 != null) {
                    i10 = R.id.connection_type_item;
                    TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.connection_type_item);
                    if (tPTwoLineItemView != null) {
                        i10 = R.id.dslite_content_layout;
                        View a10 = d.a(view2, R.id.dslite_content_layout);
                        if (a10 != null) {
                            ik a11 = ik.a(a10);
                            i10 = R.id.l2tp_content_layout;
                            View a12 = d.a(view2, R.id.l2tp_content_layout);
                            if (a12 != null) {
                                jk a13 = jk.a(a12);
                                i10 = R.id.next_btn;
                                Button button = (Button) d.a(view2, R.id.next_btn);
                                if (button != null) {
                                    i10 = R.id.pppoe_content_layout;
                                    View a14 = d.a(view2, R.id.pppoe_content_layout);
                                    if (a14 != null) {
                                        kk a15 = kk.a(a14);
                                        i10 = R.id.pppoe_link_tv;
                                        TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view2, R.id.pppoe_link_tv);
                                        if (tPUnderlineButton != null) {
                                            i10 = R.id.pptp_content_layout;
                                            View a16 = d.a(view2, R.id.pptp_content_layout);
                                            if (a16 != null) {
                                                mk a17 = mk.a(a16);
                                                i10 = R.id.static_content_layout;
                                                View a18 = d.a(view2, R.id.static_content_layout);
                                                if (a18 != null) {
                                                    nk a19 = nk.a(a18);
                                                    i10 = R.id.tips_tv;
                                                    TextView textView = (TextView) d.a(view2, R.id.tips_tv);
                                                    if (textView != null) {
                                                        i10 = R.id.title_tv;
                                                        TPTextView tPTextView = (TPTextView) d.a(view2, R.id.title_tv);
                                                        if (tPTextView != null) {
                                                            return new na((ConstraintLayout) view2, materialCardView, tPSingleLineItemView, materialCardView2, tPTwoLineItemView, a11, a13, button, a15, tPUnderlineButton, a17, a19, textView, tPTextView);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static na c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static na d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_ap_onboarding_wan_setting_router, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83873a;
    }
}
