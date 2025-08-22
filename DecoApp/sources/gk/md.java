package gk;

import a7.h;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.card.MaterialCardView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.picker.TPTimePeriodPickerView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class md implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f83698a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f83699b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final h f83700c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f83701d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f83702e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTimePeriodPickerView f83703f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final MaterialCardView f83704g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f83705h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTimePeriodPickerView f83706i;

    private md(@NonNull CoordinatorLayout coordinatorLayout, @NonNull TextView textView, @NonNull h hVar, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTimePeriodPickerView tPTimePeriodPickerView, @NonNull MaterialCardView materialCardView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTimePeriodPickerView tPTimePeriodPickerView2) {
        this.f83698a = coordinatorLayout;
        this.f83699b = textView;
        this.f83700c = hVar;
        this.f83701d = tPConstraintCardView;
        this.f83702e = tPTwoLineItemView;
        this.f83703f = tPTimePeriodPickerView;
        this.f83704g = materialCardView;
        this.f83705h = tPTwoLineItemView2;
        this.f83706i = tPTimePeriodPickerView2;
    }

    @NonNull
    public static md a(@NonNull View view) {
        int i10 = R.id.bedtime_description_tv;
        TextView textView = (TextView) d.a(view, R.id.bedtime_description_tv);
        if (textView != null) {
            i10 = R.id.top_bar;
            View a10 = d.a(view, R.id.top_bar);
            if (a10 != null) {
                h a11 = h.a(a10);
                i10 = R.id.weekday_content_cv;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.weekday_content_cv);
                if (tPConstraintCardView != null) {
                    i10 = R.id.weekday_content_item;
                    TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.weekday_content_item);
                    if (tPTwoLineItemView != null) {
                        i10 = R.id.weekday_content_picker_view;
                        TPTimePeriodPickerView tPTimePeriodPickerView = (TPTimePeriodPickerView) d.a(view, R.id.weekday_content_picker_view);
                        if (tPTimePeriodPickerView != null) {
                            i10 = R.id.weekday_set_cv;
                            MaterialCardView materialCardView = (MaterialCardView) d.a(view, R.id.weekday_set_cv);
                            if (materialCardView != null) {
                                i10 = R.id.weekend_content_item;
                                TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.weekend_content_item);
                                if (tPTwoLineItemView2 != null) {
                                    i10 = R.id.weekend_content_picker_view;
                                    TPTimePeriodPickerView tPTimePeriodPickerView2 = (TPTimePeriodPickerView) d.a(view, R.id.weekend_content_picker_view);
                                    if (tPTimePeriodPickerView2 != null) {
                                        return new md((CoordinatorLayout) view, textView, a11, tPConstraintCardView, tPTwoLineItemView, tPTimePeriodPickerView, materialCardView, tPTwoLineItemView2, tPTimePeriodPickerView2);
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
    public static md c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static md d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_parent_control_tm_time_limit, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f83698a;
    }
}
