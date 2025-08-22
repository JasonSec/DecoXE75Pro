package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class e7 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81558a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPSingleLineItemView f81559b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f81560c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f81561d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f81562e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ek f81563f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPListSectionView f81564g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final RecyclerView f81565h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f81566i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTwoLineItemView f81567j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPConstraintCardView f81568k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPListSectionView f81569l;

    private e7(@NonNull ConstraintLayout constraintLayout, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull RecyclerView recyclerView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TextView textView, @NonNull ek ekVar, @NonNull TPListSectionView tPListSectionView, @NonNull RecyclerView recyclerView2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPListSectionView tPListSectionView2) {
        this.f81558a = constraintLayout;
        this.f81559b = tPSingleLineItemView;
        this.f81560c = recyclerView;
        this.f81561d = tPSingleLineItemView2;
        this.f81562e = textView;
        this.f81563f = ekVar;
        this.f81564g = tPListSectionView;
        this.f81565h = recyclerView2;
        this.f81566i = tPConstraintCardView;
        this.f81567j = tPTwoLineItemView;
        this.f81568k = tPConstraintCardView2;
        this.f81569l = tPListSectionView2;
    }

    @NonNull
    public static e7 a(@NonNull View view) {
        int i10 = R.id.add_dect_tv;
        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.add_dect_tv);
        if (tPSingleLineItemView != null) {
            i10 = R.id.dect_recycle_view;
            RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.dect_recycle_view);
            if (recyclerView != null) {
                i10 = R.id.dect_sw;
                TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view, R.id.dect_sw);
                if (tPSingleLineItemView2 != null) {
                    i10 = R.id.dect_sw_tip;
                    TextView textView = (TextView) d.a(view, R.id.dect_sw_tip);
                    if (textView != null) {
                        i10 = R.id.manager_tip_layout;
                        View a10 = d.a(view, R.id.manager_tip_layout);
                        if (a10 != null) {
                            ek a11 = ek.a(a10);
                            i10 = R.id.my_dect_tv;
                            TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, R.id.my_dect_tv);
                            if (tPListSectionView != null) {
                                i10 = R.id.phone_device_recycle_view;
                                RecyclerView recyclerView2 = (RecyclerView) d.a(view, R.id.phone_device_recycle_view);
                                if (recyclerView2 != null) {
                                    i10 = R.id.phone_device_recycle_view_card;
                                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.phone_device_recycle_view_card);
                                    if (tPConstraintCardView != null) {
                                        i10 = R.id.pin;
                                        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.pin);
                                        if (tPTwoLineItemView != null) {
                                            i10 = R.id.pin_sw_card;
                                            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.pin_sw_card);
                                            if (tPConstraintCardView2 != null) {
                                                i10 = R.id.telephony_device_title_tv;
                                                TPListSectionView tPListSectionView2 = (TPListSectionView) d.a(view, R.id.telephony_device_title_tv);
                                                if (tPListSectionView2 != null) {
                                                    return new e7((ConstraintLayout) view, tPSingleLineItemView, recyclerView, tPSingleLineItemView2, textView, a11, tPListSectionView, recyclerView2, tPConstraintCardView, tPTwoLineItemView, tPConstraintCardView2, tPListSectionView2);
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
    public static e7 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static e7 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_voip_telephony_device, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81558a;
    }
}
