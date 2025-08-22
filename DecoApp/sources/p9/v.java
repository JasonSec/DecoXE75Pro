package p9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.picker.TPTimePeriodPickerView;
import com.tplink.design.picker.TPWheelView;
import t1.c;
import t1.d;

public final class v implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f51547a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f51548b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f51549c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f51550d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTimePeriodPickerView f51551e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ViewStub f51552f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final MaterialCardView f51553g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f51554h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f51555i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f51556j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTwoLineItemView f51557k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTimePeriodPickerView f51558l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f51559m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPWheelView f51560n;

    private v(@NonNull NestedScrollView nestedScrollView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTimePeriodPickerView tPTimePeriodPickerView, @NonNull ViewStub viewStub, @NonNull MaterialCardView materialCardView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPTimePeriodPickerView tPTimePeriodPickerView2, @NonNull TextView textView3, @NonNull TPWheelView tPWheelView) {
        this.f51547a = nestedScrollView;
        this.f51548b = tPConstraintCardView;
        this.f51549c = textView;
        this.f51550d = tPTwoLineItemView;
        this.f51551e = tPTimePeriodPickerView;
        this.f51552f = viewStub;
        this.f51553g = materialCardView;
        this.f51554h = tPTwoLineItemView2;
        this.f51555i = tPConstraintCardView2;
        this.f51556j = textView2;
        this.f51557k = tPTwoLineItemView3;
        this.f51558l = tPTimePeriodPickerView2;
        this.f51559m = textView3;
        this.f51560n = tPWheelView;
    }

    @NonNull
    public static v a(@NonNull View view) {
        View view2 = view;
        int i10 = c.C0358c.delay_cv;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, i10);
        if (tPConstraintCardView != null) {
            i10 = c.C0358c.delay_describe_tv;
            TextView textView = (TextView) d.a(view2, i10);
            if (textView != null) {
                i10 = c.C0358c.delay_line_item;
                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, i10);
                if (tPTwoLineItemView != null) {
                    i10 = c.C0358c.delay_time_period_picker;
                    TPTimePeriodPickerView tPTimePeriodPickerView = (TPTimePeriodPickerView) d.a(view2, i10);
                    if (tPTimePeriodPickerView != null) {
                        i10 = c.C0358c.detail_view_stub;
                        ViewStub viewStub = (ViewStub) d.a(view2, i10);
                        if (viewStub != null) {
                            i10 = c.C0358c.device_list_cv;
                            MaterialCardView materialCardView = (MaterialCardView) d.a(view2, i10);
                            if (materialCardView != null) {
                                i10 = c.C0358c.device_list_line_item;
                                TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, i10);
                                if (tPTwoLineItemView2 != null) {
                                    i10 = c.C0358c.duration_cv;
                                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, i10);
                                    if (tPConstraintCardView2 != null) {
                                        i10 = c.C0358c.duration_describe_tv;
                                        TextView textView2 = (TextView) d.a(view2, i10);
                                        if (textView2 != null) {
                                            i10 = c.C0358c.duration_line_item;
                                            TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, i10);
                                            if (tPTwoLineItemView3 != null) {
                                                i10 = c.C0358c.duration_time_period_picker;
                                                TPTimePeriodPickerView tPTimePeriodPickerView2 = (TPTimePeriodPickerView) d.a(view2, i10);
                                                if (tPTimePeriodPickerView2 != null) {
                                                    i10 = c.C0358c.manager_tip_tv;
                                                    TextView textView3 = (TextView) d.a(view2, i10);
                                                    if (textView3 != null) {
                                                        i10 = c.C0358c.priority_time_picker;
                                                        TPWheelView tPWheelView = (TPWheelView) d.a(view2, i10);
                                                        if (tPWheelView != null) {
                                                            return new v((NestedScrollView) view2, tPConstraintCardView, textView, tPTwoLineItemView, tPTimePeriodPickerView, viewStub, materialCardView, tPTwoLineItemView2, tPConstraintCardView2, textView2, tPTwoLineItemView3, tPTimePeriodPickerView2, textView3, tPWheelView);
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
    public static v c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static v d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_iot_sheet_smart_action_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f51547a;
    }
}
