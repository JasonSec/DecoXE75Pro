package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class d0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81164a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextViewDrawable f81165b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextViewDrawable f81166c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f81167d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f81168e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f81169f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPUnderlineButton f81170g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f81171h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ek f81172i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f81173j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPConstraintCardView f81174k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f81175l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final g f81176m;

    private d0(@NonNull ConstraintLayout constraintLayout, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TextView textView, @NonNull ek ekVar, @NonNull TextView textView2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView3, @NonNull g gVar) {
        this.f81164a = constraintLayout;
        this.f81165b = tPTextViewDrawable;
        this.f81166c = tPTextViewDrawable2;
        this.f81167d = tPTwoLineItemView;
        this.f81168e = tPTwoLineItemView2;
        this.f81169f = tPTwoLineItemView3;
        this.f81170g = tPUnderlineButton;
        this.f81171h = textView;
        this.f81172i = ekVar;
        this.f81173j = textView2;
        this.f81174k = tPConstraintCardView;
        this.f81175l = textView3;
        this.f81176m = gVar;
    }

    @NonNull
    public static d0 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.backhaul_tip1;
        TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view2, R.id.backhaul_tip1);
        if (tPTextViewDrawable != null) {
            i10 = R.id.backhaul_tip_2;
            TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view2, R.id.backhaul_tip_2);
            if (tPTextViewDrawable2 != null) {
                i10 = R.id.backhual_optimization_auto;
                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.backhual_optimization_auto);
                if (tPTwoLineItemView != null) {
                    i10 = R.id.backhual_optimization_link_down;
                    TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.backhual_optimization_link_down);
                    if (tPTwoLineItemView2 != null) {
                        i10 = R.id.backhual_optimization_link_up;
                        TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, R.id.backhual_optimization_link_up);
                        if (tPTwoLineItemView3 != null) {
                            i10 = R.id.eco_common_jump_tv;
                            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view2, R.id.eco_common_jump_tv);
                            if (tPUnderlineButton != null) {
                                i10 = R.id.eco_common_tip;
                                TextView textView = (TextView) d.a(view2, R.id.eco_common_tip);
                                if (textView != null) {
                                    i10 = R.id.manager_tip_layout;
                                    View a10 = d.a(view2, R.id.manager_tip_layout);
                                    if (a10 != null) {
                                        ek a11 = ek.a(a10);
                                        i10 = R.id.mode_no_editable_tip;
                                        TextView textView2 = (TextView) d.a(view2, R.id.mode_no_editable_tip);
                                        if (textView2 != null) {
                                            i10 = R.id.mode_select_card;
                                            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.mode_select_card);
                                            if (tPConstraintCardView != null) {
                                                i10 = R.id.note_tv;
                                                TextView textView3 = (TextView) d.a(view2, R.id.note_tv);
                                                if (textView3 != null) {
                                                    i10 = R.id.toolbar;
                                                    View a12 = d.a(view2, R.id.toolbar);
                                                    if (a12 != null) {
                                                        return new d0((ConstraintLayout) view2, tPTextViewDrawable, tPTextViewDrawable2, tPTwoLineItemView, tPTwoLineItemView2, tPTwoLineItemView3, tPUnderlineButton, textView, a11, textView2, tPConstraintCardView, textView3, g.a(a12));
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
    public static d0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static d0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_backhaul_optimization, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81164a;
    }
}
