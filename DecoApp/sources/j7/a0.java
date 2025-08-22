package j7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;
import t1.d;

public final class a0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f33234a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f33235b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f33236c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f33237d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f33238e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f33239f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f33240g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f33241h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTwoLineItemView f33242i;

    private a0(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull TPTwoLineItemView tPTwoLineItemView5, @NonNull TPTwoLineItemView tPTwoLineItemView6, @NonNull TPTwoLineItemView tPTwoLineItemView7) {
        this.f33234a = tPConstraintCardView;
        this.f33235b = tPConstraintCardView2;
        this.f33236c = tPTwoLineItemView;
        this.f33237d = tPTwoLineItemView2;
        this.f33238e = tPTwoLineItemView3;
        this.f33239f = tPTwoLineItemView4;
        this.f33240g = tPTwoLineItemView5;
        this.f33241h = tPTwoLineItemView6;
        this.f33242i = tPTwoLineItemView7;
    }

    @NonNull
    public static a0 a(@NonNull View view) {
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) view;
        int i10 = c.e.friday_item;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, i10);
        if (tPTwoLineItemView != null) {
            i10 = c.e.monday_item;
            TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, i10);
            if (tPTwoLineItemView2 != null) {
                i10 = c.e.saturday_item;
                TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view, i10);
                if (tPTwoLineItemView3 != null) {
                    i10 = c.e.sunday_item;
                    TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) d.a(view, i10);
                    if (tPTwoLineItemView4 != null) {
                        i10 = c.e.thursday_item;
                        TPTwoLineItemView tPTwoLineItemView5 = (TPTwoLineItemView) d.a(view, i10);
                        if (tPTwoLineItemView5 != null) {
                            i10 = c.e.tuesday_item;
                            TPTwoLineItemView tPTwoLineItemView6 = (TPTwoLineItemView) d.a(view, i10);
                            if (tPTwoLineItemView6 != null) {
                                i10 = c.e.wednesday_item;
                                TPTwoLineItemView tPTwoLineItemView7 = (TPTwoLineItemView) d.a(view, i10);
                                if (tPTwoLineItemView7 != null) {
                                    return new a0(tPConstraintCardView, tPConstraintCardView, tPTwoLineItemView, tPTwoLineItemView2, tPTwoLineItemView3, tPTwoLineItemView4, tPTwoLineItemView5, tPTwoLineItemView6, tPTwoLineItemView7);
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
    public static a0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static a0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_ad_layout_parent_control_time_mode_custom, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f33234a;
    }
}
