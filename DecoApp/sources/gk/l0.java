package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class l0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83319a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f83320b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f83321c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f83322d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f83323e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f83324f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f83325g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f83326h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPSingleLineItemView f83327i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPConstraintCardView f83328j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPSingleLineItemView f83329k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPConstraintCardView f83330l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPListSectionView f83331m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPListSectionView f83332n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPSingleLineItemView f83333o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final ek f83334p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TPSingleLineItemView f83335q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TPConstraintCardView f83336r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TPSingleLineItemView f83337s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TPSingleLineItemView f83338t;

    private l0(@NonNull ConstraintLayout constraintLayout, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPSingleLineItemView tPSingleLineItemView4, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TPListSectionView tPListSectionView, @NonNull TPListSectionView tPListSectionView2, @NonNull TPSingleLineItemView tPSingleLineItemView5, @NonNull ek ekVar, @NonNull TPSingleLineItemView tPSingleLineItemView6, @NonNull TPConstraintCardView tPConstraintCardView5, @NonNull TPSingleLineItemView tPSingleLineItemView7, @NonNull TPSingleLineItemView tPSingleLineItemView8) {
        this.f83319a = constraintLayout;
        this.f83320b = tPSingleLineItemView;
        this.f83321c = tPConstraintCardView;
        this.f83322d = tPTwoLineItemView;
        this.f83323e = tPSingleLineItemView2;
        this.f83324f = tPConstraintCardView2;
        this.f83325g = tPTwoLineItemView2;
        this.f83326h = tPTwoLineItemView3;
        this.f83327i = tPSingleLineItemView3;
        this.f83328j = tPConstraintCardView3;
        this.f83329k = tPSingleLineItemView4;
        this.f83330l = tPConstraintCardView4;
        this.f83331m = tPListSectionView;
        this.f83332n = tPListSectionView2;
        this.f83333o = tPSingleLineItemView5;
        this.f83334p = ekVar;
        this.f83335q = tPSingleLineItemView6;
        this.f83336r = tPConstraintCardView5;
        this.f83337s = tPSingleLineItemView7;
        this.f83338t = tPSingleLineItemView8;
    }

    @NonNull
    public static l0 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.anonymous_number_sw;
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.anonymous_number_sw);
        if (tPSingleLineItemView != null) {
            i10 = R.id.anonymous_number_sw_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.anonymous_number_sw_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.block_in_designated_number_tv;
                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.block_in_designated_number_tv);
                if (tPTwoLineItemView != null) {
                    i10 = R.id.block_in_specify_number_tv;
                    TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, R.id.block_in_specify_number_tv);
                    if (tPSingleLineItemView2 != null) {
                        i10 = R.id.block_in_specify_number_tv_card;
                        TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.block_in_specify_number_tv_card);
                        if (tPConstraintCardView2 != null) {
                            i10 = R.id.block_out_designated_number_pref_tv;
                            TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.block_out_designated_number_pref_tv);
                            if (tPTwoLineItemView2 != null) {
                                i10 = R.id.block_out_designated_number_tv;
                                TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, R.id.block_out_designated_number_tv);
                                if (tPTwoLineItemView3 != null) {
                                    i10 = R.id.block_out_specify_number_pref_sw;
                                    TPSingleLineItemView tPSingleLineItemView3 = (TPSingleLineItemView) d.a(view2, R.id.block_out_specify_number_pref_sw);
                                    if (tPSingleLineItemView3 != null) {
                                        i10 = R.id.block_out_specify_number_pref_sw_card;
                                        TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.block_out_specify_number_pref_sw_card);
                                        if (tPConstraintCardView3 != null) {
                                            i10 = R.id.block_out_specify_number_sw;
                                            TPSingleLineItemView tPSingleLineItemView4 = (TPSingleLineItemView) d.a(view2, R.id.block_out_specify_number_sw);
                                            if (tPSingleLineItemView4 != null) {
                                                i10 = R.id.block_out_specify_number_sw_card;
                                                TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view2, R.id.block_out_specify_number_sw_card);
                                                if (tPConstraintCardView4 != null) {
                                                    i10 = R.id.call_blocking_block_in_title_tv;
                                                    TPListSectionView tPListSectionView = (TPListSectionView) d.a(view2, R.id.call_blocking_block_in_title_tv);
                                                    if (tPListSectionView != null) {
                                                        i10 = R.id.call_blocking_block_out_title_tv;
                                                        TPListSectionView tPListSectionView2 = (TPListSectionView) d.a(view2, R.id.call_blocking_block_out_title_tv);
                                                        if (tPListSectionView2 != null) {
                                                            i10 = R.id.international_call_sw;
                                                            TPSingleLineItemView tPSingleLineItemView5 = (TPSingleLineItemView) d.a(view2, R.id.international_call_sw);
                                                            if (tPSingleLineItemView5 != null) {
                                                                i10 = R.id.manager_tip_layout;
                                                                View a10 = d.a(view2, R.id.manager_tip_layout);
                                                                if (a10 != null) {
                                                                    ek a11 = ek.a(a10);
                                                                    i10 = R.id.mobile_phone_sw;
                                                                    TPSingleLineItemView tPSingleLineItemView6 = (TPSingleLineItemView) d.a(view2, R.id.mobile_phone_sw);
                                                                    if (tPSingleLineItemView6 != null) {
                                                                        i10 = R.id.outgoing_single_switch_card;
                                                                        TPConstraintCardView tPConstraintCardView5 = (TPConstraintCardView) d.a(view2, R.id.outgoing_single_switch_card);
                                                                        if (tPConstraintCardView5 != null) {
                                                                            i10 = R.id.roaming_sw;
                                                                            TPSingleLineItemView tPSingleLineItemView7 = (TPSingleLineItemView) d.a(view2, R.id.roaming_sw);
                                                                            if (tPSingleLineItemView7 != null) {
                                                                                i10 = R.id.telephone_sw;
                                                                                TPSingleLineItemView tPSingleLineItemView8 = (TPSingleLineItemView) d.a(view2, R.id.telephone_sw);
                                                                                if (tPSingleLineItemView8 != null) {
                                                                                    return new l0((ConstraintLayout) view2, tPSingleLineItemView, tPConstraintCardView, tPTwoLineItemView, tPSingleLineItemView2, tPConstraintCardView2, tPTwoLineItemView2, tPTwoLineItemView3, tPSingleLineItemView3, tPConstraintCardView3, tPSingleLineItemView4, tPConstraintCardView4, tPListSectionView, tPListSectionView2, tPSingleLineItemView5, a11, tPSingleLineItemView6, tPConstraintCardView5, tPSingleLineItemView7, tPSingleLineItemView8);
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
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static l0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static l0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_call_blocking, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83319a;
    }
}
