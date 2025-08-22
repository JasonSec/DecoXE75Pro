package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class tt implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f85561a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f85562b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f85563c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f85564d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f85565e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f85566f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPSingleLineItemView f85567g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f85568h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPSingleLineItemView f85569i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPConstraintCardView f85570j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPSingleLineItemView f85571k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPConstraintCardView f85572l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPSingleLineItemView f85573m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPConstraintCardView f85574n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPSingleLineItemView f85575o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPConstraintCardView f85576p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TPSingleLineItemView f85577q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TextView f85578r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TPConstraintCardView f85579s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TPSingleLineItemView f85580t;

    private tt(@NonNull NestedScrollView nestedScrollView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TPSingleLineItemView tPSingleLineItemView4, @NonNull TPConstraintCardView tPConstraintCardView5, @NonNull TPSingleLineItemView tPSingleLineItemView5, @NonNull TPConstraintCardView tPConstraintCardView6, @NonNull TPSingleLineItemView tPSingleLineItemView6, @NonNull TPConstraintCardView tPConstraintCardView7, @NonNull TPSingleLineItemView tPSingleLineItemView7, @NonNull TPConstraintCardView tPConstraintCardView8, @NonNull TPSingleLineItemView tPSingleLineItemView8, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView9, @NonNull TPSingleLineItemView tPSingleLineItemView9) {
        this.f85561a = nestedScrollView;
        this.f85562b = tPConstraintCardView;
        this.f85563c = tPSingleLineItemView;
        this.f85564d = tPConstraintCardView2;
        this.f85565e = tPSingleLineItemView2;
        this.f85566f = tPConstraintCardView3;
        this.f85567g = tPSingleLineItemView3;
        this.f85568h = tPConstraintCardView4;
        this.f85569i = tPSingleLineItemView4;
        this.f85570j = tPConstraintCardView5;
        this.f85571k = tPSingleLineItemView5;
        this.f85572l = tPConstraintCardView6;
        this.f85573m = tPSingleLineItemView6;
        this.f85574n = tPConstraintCardView7;
        this.f85575o = tPSingleLineItemView7;
        this.f85576p = tPConstraintCardView8;
        this.f85577q = tPSingleLineItemView8;
        this.f85578r = textView;
        this.f85579s = tPConstraintCardView9;
        this.f85580t = tPSingleLineItemView9;
    }

    @NonNull
    public static tt a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.custom_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.custom_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.custom_item;
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.custom_item);
            if (tPSingleLineItemView != null) {
                i10 = R.id.ipvanish_card;
                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.ipvanish_card);
                if (tPConstraintCardView2 != null) {
                    i10 = R.id.ipvanish_item;
                    TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, R.id.ipvanish_item);
                    if (tPSingleLineItemView2 != null) {
                        i10 = R.id.l2tp_vpn_card;
                        TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.l2tp_vpn_card);
                        if (tPConstraintCardView3 != null) {
                            i10 = R.id.l2tp_vpn_item;
                            TPSingleLineItemView tPSingleLineItemView3 = (TPSingleLineItemView) d.a(view2, R.id.l2tp_vpn_item);
                            if (tPSingleLineItemView3 != null) {
                                i10 = R.id.nord_vpn_card;
                                TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view2, R.id.nord_vpn_card);
                                if (tPConstraintCardView4 != null) {
                                    i10 = R.id.nord_vpn_item;
                                    TPSingleLineItemView tPSingleLineItemView4 = (TPSingleLineItemView) d.a(view2, R.id.nord_vpn_item);
                                    if (tPSingleLineItemView4 != null) {
                                        i10 = R.id.open_vpn_card;
                                        TPConstraintCardView tPConstraintCardView5 = (TPConstraintCardView) d.a(view2, R.id.open_vpn_card);
                                        if (tPConstraintCardView5 != null) {
                                            i10 = R.id.open_vpn_item;
                                            TPSingleLineItemView tPSingleLineItemView5 = (TPSingleLineItemView) d.a(view2, R.id.open_vpn_item);
                                            if (tPSingleLineItemView5 != null) {
                                                i10 = R.id.pptp_vpn_card;
                                                TPConstraintCardView tPConstraintCardView6 = (TPConstraintCardView) d.a(view2, R.id.pptp_vpn_card);
                                                if (tPConstraintCardView6 != null) {
                                                    i10 = R.id.pptp_vpn_item;
                                                    TPSingleLineItemView tPSingleLineItemView6 = (TPSingleLineItemView) d.a(view2, R.id.pptp_vpn_item);
                                                    if (tPSingleLineItemView6 != null) {
                                                        i10 = R.id.pure_vpn_card;
                                                        TPConstraintCardView tPConstraintCardView7 = (TPConstraintCardView) d.a(view2, R.id.pure_vpn_card);
                                                        if (tPConstraintCardView7 != null) {
                                                            i10 = R.id.pure_vpn_item;
                                                            TPSingleLineItemView tPSingleLineItemView7 = (TPSingleLineItemView) d.a(view2, R.id.pure_vpn_item);
                                                            if (tPSingleLineItemView7 != null) {
                                                                i10 = R.id.surf_shark_card;
                                                                TPConstraintCardView tPConstraintCardView8 = (TPConstraintCardView) d.a(view2, R.id.surf_shark_card);
                                                                if (tPConstraintCardView8 != null) {
                                                                    i10 = R.id.surf_shark_item;
                                                                    TPSingleLineItemView tPSingleLineItemView8 = (TPSingleLineItemView) d.a(view2, R.id.surf_shark_item);
                                                                    if (tPSingleLineItemView8 != null) {
                                                                        i10 = R.id.title;
                                                                        TextView textView = (TextView) d.a(view2, R.id.title);
                                                                        if (textView != null) {
                                                                            i10 = R.id.wire_guard_vpn_card;
                                                                            TPConstraintCardView tPConstraintCardView9 = (TPConstraintCardView) d.a(view2, R.id.wire_guard_vpn_card);
                                                                            if (tPConstraintCardView9 != null) {
                                                                                i10 = R.id.wire_guard_vpn_item;
                                                                                TPSingleLineItemView tPSingleLineItemView9 = (TPSingleLineItemView) d.a(view2, R.id.wire_guard_vpn_item);
                                                                                if (tPSingleLineItemView9 != null) {
                                                                                    return new tt((NestedScrollView) view2, tPConstraintCardView, tPSingleLineItemView, tPConstraintCardView2, tPSingleLineItemView2, tPConstraintCardView3, tPSingleLineItemView3, tPConstraintCardView4, tPSingleLineItemView4, tPConstraintCardView5, tPSingleLineItemView5, tPConstraintCardView6, tPSingleLineItemView6, tPConstraintCardView7, tPSingleLineItemView7, tPConstraintCardView8, tPSingleLineItemView8, textView, tPConstraintCardView9, tPSingleLineItemView9);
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
    public static tt c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static tt d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_vpn_server_select, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f85561a;
    }
}
