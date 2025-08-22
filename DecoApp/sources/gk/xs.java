package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class xs implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f86502a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f86503b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f86504c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f86505d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f86506e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextField f86507f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f86508g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f86509h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTwoLineItemView f86510i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTwoLineItemView f86511j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPSingleLineItemView f86512k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTwoLineItemView f86513l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPSingleLineItemView f86514m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPConstraintCardView f86515n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPConstraintCardView f86516o;

    private xs(@NonNull NestedScrollView nestedScrollView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextField tPTextField, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull TPTwoLineItemView tPTwoLineItemView5, @NonNull TPTwoLineItemView tPTwoLineItemView6, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView7, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPConstraintCardView tPConstraintCardView3) {
        this.f86502a = nestedScrollView;
        this.f86503b = tPTwoLineItemView;
        this.f86504c = tPTwoLineItemView2;
        this.f86505d = tPSingleLineItemView;
        this.f86506e = tPConstraintCardView;
        this.f86507f = tPTextField;
        this.f86508g = tPTwoLineItemView3;
        this.f86509h = tPTwoLineItemView4;
        this.f86510i = tPTwoLineItemView5;
        this.f86511j = tPTwoLineItemView6;
        this.f86512k = tPSingleLineItemView2;
        this.f86513l = tPTwoLineItemView7;
        this.f86514m = tPSingleLineItemView3;
        this.f86515n = tPConstraintCardView2;
        this.f86516o = tPConstraintCardView3;
    }

    @NonNull
    public static xs a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.band_iv;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.band_iv);
        if (tPTwoLineItemView != null) {
            i10 = R.id.carrier_iv;
            TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.carrier_iv);
            if (tPTwoLineItemView2 != null) {
                i10 = R.id.delete_location_iv;
                TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.delete_location_iv);
                if (tPSingleLineItemView != null) {
                    i10 = R.id.location_cv;
                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.location_cv);
                    if (tPConstraintCardView != null) {
                        i10 = R.id.location_et;
                        TPTextField tPTextField = (TPTextField) d.a(view2, R.id.location_et);
                        if (tPTextField != null) {
                            i10 = R.id.network_type_iv;
                            TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, R.id.network_type_iv);
                            if (tPTwoLineItemView3 != null) {
                                i10 = R.id.phone_number_iv;
                                TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) d.a(view2, R.id.phone_number_iv);
                                if (tPTwoLineItemView4 != null) {
                                    i10 = R.id.rsrp_iv;
                                    TPTwoLineItemView tPTwoLineItemView5 = (TPTwoLineItemView) d.a(view2, R.id.rsrp_iv);
                                    if (tPTwoLineItemView5 != null) {
                                        i10 = R.id.rsrq_iv;
                                        TPTwoLineItemView tPTwoLineItemView6 = (TPTwoLineItemView) d.a(view2, R.id.rsrq_iv);
                                        if (tPTwoLineItemView6 != null) {
                                            i10 = R.id.save_location_iv;
                                            TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, R.id.save_location_iv);
                                            if (tPSingleLineItemView2 != null) {
                                                i10 = R.id.snr_iv;
                                                TPTwoLineItemView tPTwoLineItemView7 = (TPTwoLineItemView) d.a(view2, R.id.snr_iv);
                                                if (tPTwoLineItemView7 != null) {
                                                    i10 = R.id.test_iv;
                                                    TPSingleLineItemView tPSingleLineItemView3 = (TPSingleLineItemView) d.a(view2, R.id.test_iv);
                                                    if (tPSingleLineItemView3 != null) {
                                                        i10 = R.id.test_result_cv;
                                                        TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.test_result_cv);
                                                        if (tPConstraintCardView2 != null) {
                                                            i10 = R.id.test_save_cv;
                                                            TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.test_save_cv);
                                                            if (tPConstraintCardView3 != null) {
                                                                return new xs((NestedScrollView) view2, tPTwoLineItemView, tPTwoLineItemView2, tPSingleLineItemView, tPConstraintCardView, tPTextField, tPTwoLineItemView3, tPTwoLineItemView4, tPTwoLineItemView5, tPTwoLineItemView6, tPSingleLineItemView2, tPTwoLineItemView7, tPSingleLineItemView3, tPConstraintCardView2, tPConstraintCardView3);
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
    public static xs c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static xs d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_test_signal_strength, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f86502a;
    }
}
