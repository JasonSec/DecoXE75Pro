package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class e1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f81479a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f81480b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f81481c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f81482d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f81483e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f81484f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f81485g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f81486h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTwoLineItemView f81487i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPConstraintCardView f81488j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTwoLineItemView f81489k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTwoLineItemView f81490l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPTwoLineItemView f81491m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPConstraintCardView f81492n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPTwoLineItemView f81493o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPTwoLineItemView f81494p;

    private e1(@NonNull NestedScrollView nestedScrollView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull TPTwoLineItemView tPTwoLineItemView5, @NonNull TPTwoLineItemView tPTwoLineItemView6, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPTwoLineItemView tPTwoLineItemView7, @NonNull TPTwoLineItemView tPTwoLineItemView8, @NonNull TPTwoLineItemView tPTwoLineItemView9, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TPTwoLineItemView tPTwoLineItemView10, @NonNull TPTwoLineItemView tPTwoLineItemView11) {
        this.f81479a = nestedScrollView;
        this.f81480b = tPConstraintCardView;
        this.f81481c = tPTwoLineItemView;
        this.f81482d = tPConstraintCardView2;
        this.f81483e = tPTwoLineItemView2;
        this.f81484f = tPTwoLineItemView3;
        this.f81485g = tPTwoLineItemView4;
        this.f81486h = tPTwoLineItemView5;
        this.f81487i = tPTwoLineItemView6;
        this.f81488j = tPConstraintCardView3;
        this.f81489k = tPTwoLineItemView7;
        this.f81490l = tPTwoLineItemView8;
        this.f81491m = tPTwoLineItemView9;
        this.f81492n = tPConstraintCardView4;
        this.f81493o = tPTwoLineItemView10;
        this.f81494p = tPTwoLineItemView11;
    }

    @NonNull
    public static e1 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.client_address_ccv;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.client_address_ccv);
        if (tPConstraintCardView != null) {
            i10 = R.id.client_fing_brand;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.client_fing_brand);
            if (tPTwoLineItemView != null) {
                i10 = R.id.client_fing_info_cv;
                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.client_fing_info_cv);
                if (tPConstraintCardView2 != null) {
                    i10 = R.id.client_fing_model;
                    TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.client_fing_model);
                    if (tPTwoLineItemView2 != null) {
                        i10 = R.id.client_fing_system;
                        TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, R.id.client_fing_system);
                        if (tPTwoLineItemView3 != null) {
                            i10 = R.id.client_ip_address;
                            TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) d.a(view2, R.id.client_ip_address);
                            if (tPTwoLineItemView4 != null) {
                                i10 = R.id.client_mac_address;
                                TPTwoLineItemView tPTwoLineItemView5 = (TPTwoLineItemView) d.a(view2, R.id.client_mac_address);
                                if (tPTwoLineItemView5 != null) {
                                    i10 = R.id.client_name_lv;
                                    TPTwoLineItemView tPTwoLineItemView6 = (TPTwoLineItemView) d.a(view2, R.id.client_name_lv);
                                    if (tPTwoLineItemView6 != null) {
                                        i10 = R.id.client_type_ccv;
                                        TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.client_type_ccv);
                                        if (tPConstraintCardView3 != null) {
                                            i10 = R.id.client_type_lv;
                                            TPTwoLineItemView tPTwoLineItemView7 = (TPTwoLineItemView) d.a(view2, R.id.client_type_lv);
                                            if (tPTwoLineItemView7 != null) {
                                                i10 = R.id.client_wifi_bandwidth;
                                                TPTwoLineItemView tPTwoLineItemView8 = (TPTwoLineItemView) d.a(view2, R.id.client_wifi_bandwidth);
                                                if (tPTwoLineItemView8 != null) {
                                                    i10 = R.id.client_wifi_encryption;
                                                    TPTwoLineItemView tPTwoLineItemView9 = (TPTwoLineItemView) d.a(view2, R.id.client_wifi_encryption);
                                                    if (tPTwoLineItemView9 != null) {
                                                        i10 = R.id.client_wifi_info_ccv;
                                                        TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view2, R.id.client_wifi_info_ccv);
                                                        if (tPConstraintCardView4 != null) {
                                                            i10 = R.id.client_wifi_mimo;
                                                            TPTwoLineItemView tPTwoLineItemView10 = (TPTwoLineItemView) d.a(view2, R.id.client_wifi_mimo);
                                                            if (tPTwoLineItemView10 != null) {
                                                                i10 = R.id.client_wifi_standard;
                                                                TPTwoLineItemView tPTwoLineItemView11 = (TPTwoLineItemView) d.a(view2, R.id.client_wifi_standard);
                                                                if (tPTwoLineItemView11 != null) {
                                                                    return new e1((NestedScrollView) view2, tPConstraintCardView, tPTwoLineItemView, tPConstraintCardView2, tPTwoLineItemView2, tPTwoLineItemView3, tPTwoLineItemView4, tPTwoLineItemView5, tPTwoLineItemView6, tPConstraintCardView3, tPTwoLineItemView7, tPTwoLineItemView8, tPTwoLineItemView9, tPConstraintCardView4, tPTwoLineItemView10, tPTwoLineItemView11);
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
    public static e1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static e1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_client_info_edit, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f81479a;
    }
}
