package p9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;
import t1.d;

public final class c0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f51366a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialCardView f51367b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f51368c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f51369d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f51370e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f51371f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPListSectionView f51372g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f51373h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPSingleLineItemView f51374i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPConstraintCardView f51375j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPSingleLineItemView f51376k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPListSectionView f51377l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final MaterialCardView f51378m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPTwoLineItemView f51379n;

    private c0(@NonNull LinearLayout linearLayout, @NonNull MaterialCardView materialCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPListSectionView tPListSectionView, @NonNull TextView textView, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPSingleLineItemView tPSingleLineItemView4, @NonNull TPListSectionView tPListSectionView2, @NonNull MaterialCardView materialCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView2) {
        this.f51366a = linearLayout;
        this.f51367b = materialCardView;
        this.f51368c = tPTwoLineItemView;
        this.f51369d = tPSingleLineItemView;
        this.f51370e = tPSingleLineItemView2;
        this.f51371f = tPConstraintCardView;
        this.f51372g = tPListSectionView;
        this.f51373h = textView;
        this.f51374i = tPSingleLineItemView3;
        this.f51375j = tPConstraintCardView2;
        this.f51376k = tPSingleLineItemView4;
        this.f51377l = tPListSectionView2;
        this.f51378m = materialCardView2;
        this.f51379n = tPTwoLineItemView2;
    }

    @NonNull
    public static c0 a(@NonNull View view) {
        View view2 = view;
        int i10 = c.C0358c.device_list_cv;
        MaterialCardView materialCardView = (MaterialCardView) d.a(view2, i10);
        if (materialCardView != null) {
            i10 = c.C0358c.device_list_item;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, i10);
            if (tPTwoLineItemView != null) {
                i10 = c.C0358c.device_off_item_view;
                TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, i10);
                if (tPSingleLineItemView != null) {
                    i10 = c.C0358c.device_on_item_view;
                    TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, i10);
                    if (tPSingleLineItemView2 != null) {
                        i10 = c.C0358c.device_on_off_cv;
                        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, i10);
                        if (tPConstraintCardView != null) {
                            i10 = c.C0358c.device_on_off_tv;
                            TPListSectionView tPListSectionView = (TPListSectionView) d.a(view2, i10);
                            if (tPListSectionView != null) {
                                i10 = c.C0358c.manager_tip_tv;
                                TextView textView = (TextView) d.a(view2, i10);
                                if (textView != null) {
                                    i10 = c.C0358c.select_all_device_item_view;
                                    TPSingleLineItemView tPSingleLineItemView3 = (TPSingleLineItemView) d.a(view2, i10);
                                    if (tPSingleLineItemView3 != null) {
                                        i10 = c.C0358c.select_any_device_cv;
                                        TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, i10);
                                        if (tPConstraintCardView2 != null) {
                                            i10 = c.C0358c.select_any_device_item_view;
                                            TPSingleLineItemView tPSingleLineItemView4 = (TPSingleLineItemView) d.a(view2, i10);
                                            if (tPSingleLineItemView4 != null) {
                                                i10 = c.C0358c.select_any_device_tv;
                                                TPListSectionView tPListSectionView2 = (TPListSectionView) d.a(view2, i10);
                                                if (tPListSectionView2 != null) {
                                                    i10 = c.C0358c.special_time_cv;
                                                    MaterialCardView materialCardView2 = (MaterialCardView) d.a(view2, i10);
                                                    if (materialCardView2 != null) {
                                                        i10 = c.C0358c.special_time_item_view;
                                                        TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, i10);
                                                        if (tPTwoLineItemView2 != null) {
                                                            return new c0((LinearLayout) view2, materialCardView, tPTwoLineItemView, tPSingleLineItemView, tPSingleLineItemView2, tPConstraintCardView, tPListSectionView, textView, tPSingleLineItemView3, tPConstraintCardView2, tPSingleLineItemView4, tPListSectionView2, materialCardView2, tPTwoLineItemView2);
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
    public static c0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static c0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_iot_sheet_smart_trigger_device_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f51366a;
    }
}
