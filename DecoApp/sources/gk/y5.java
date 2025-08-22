package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.layout.TPRefreshLayout;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class y5 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86587a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f86588b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f86589c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f86590d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f86591e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPLoadingIndicator f86592f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final RelativeLayout f86593g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final RelativeLayout f86594h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPUnderlineButton f86595i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPLoadingIndicator f86596j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f86597k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPRefreshLayout f86598l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final ImageView f86599m;

    private y5(@NonNull ConstraintLayout constraintLayout, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull RelativeLayout relativeLayout, @NonNull RelativeLayout relativeLayout2, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TPLoadingIndicator tPLoadingIndicator2, @NonNull TextView textView, @NonNull TPRefreshLayout tPRefreshLayout, @NonNull ImageView imageView) {
        this.f86587a = constraintLayout;
        this.f86588b = tPTwoLineItemView;
        this.f86589c = tPTwoLineItemView2;
        this.f86590d = tPConstraintCardView;
        this.f86591e = tPTwoLineItemView3;
        this.f86592f = tPLoadingIndicator;
        this.f86593g = relativeLayout;
        this.f86594h = relativeLayout2;
        this.f86595i = tPUnderlineButton;
        this.f86596j = tPLoadingIndicator2;
        this.f86597k = textView;
        this.f86598l = tPRefreshLayout;
        this.f86599m = imageView;
    }

    @NonNull
    public static y5 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.block_lv;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.block_lv);
        if (tPTwoLineItemView != null) {
            i10 = R.id.defense_lv;
            TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.defense_lv);
            if (tPTwoLineItemView2 != null) {
                i10 = R.id.interception_ccv;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.interception_ccv);
                if (tPConstraintCardView != null) {
                    i10 = R.id.interception_lv;
                    TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, R.id.interception_lv);
                    if (tPTwoLineItemView3 != null) {
                        i10 = R.id.loading_indicator;
                        TPLoadingIndicator tPLoadingIndicator = (TPLoadingIndicator) d.a(view2, R.id.loading_indicator);
                        if (tPLoadingIndicator != null) {
                            i10 = R.id.security_bottom;
                            RelativeLayout relativeLayout = (RelativeLayout) d.a(view2, R.id.security_bottom);
                            if (relativeLayout != null) {
                                i10 = R.id.security_database_update;
                                RelativeLayout relativeLayout2 = (RelativeLayout) d.a(view2, R.id.security_database_update);
                                if (relativeLayout2 != null) {
                                    i10 = R.id.security_database_update_action;
                                    TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view2, R.id.security_database_update_action);
                                    if (tPUnderlineButton != null) {
                                        i10 = R.id.security_database_update_loading;
                                        TPLoadingIndicator tPLoadingIndicator2 = (TPLoadingIndicator) d.a(view2, R.id.security_database_update_loading);
                                        if (tPLoadingIndicator2 != null) {
                                            i10 = R.id.security_database_update_tip;
                                            TextView textView = (TextView) d.a(view2, R.id.security_database_update_tip);
                                            if (textView != null) {
                                                i10 = R.id.security_refresh_layout;
                                                TPRefreshLayout tPRefreshLayout = (TPRefreshLayout) d.a(view2, R.id.security_refresh_layout);
                                                if (tPRefreshLayout != null) {
                                                    i10 = R.id.security_technology_support;
                                                    ImageView imageView = (ImageView) d.a(view2, R.id.security_technology_support);
                                                    if (imageView != null) {
                                                        return new y5((ConstraintLayout) view2, tPTwoLineItemView, tPTwoLineItemView2, tPConstraintCardView, tPTwoLineItemView3, tPLoadingIndicator, relativeLayout, relativeLayout2, tPUnderlineButton, tPLoadingIndicator2, textView, tPRefreshLayout, imageView);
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
    public static y5 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static y5 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_security_info_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86587a;
    }
}
