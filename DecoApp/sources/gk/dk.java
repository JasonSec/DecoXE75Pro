package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.picker.TPTimePickerView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class dk implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f81357a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f81358b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f81359c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f81360d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f81361e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPListSectionView f81362f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTimePickerView f81363g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f81364h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f81365i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTimePickerView f81366j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTwoLineItemView f81367k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final Group f81368l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f81369m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPListSectionView f81370n;

    private dk(@NonNull NestedScrollView nestedScrollView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPListSectionView tPListSectionView, @NonNull TPTimePickerView tPTimePickerView, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTimePickerView tPTimePickerView2, @NonNull TPTwoLineItemView tPTwoLineItemView5, @NonNull Group group, @NonNull TextView textView, @NonNull TPListSectionView tPListSectionView2) {
        this.f81357a = nestedScrollView;
        this.f81358b = tPConstraintCardView;
        this.f81359c = tPTwoLineItemView;
        this.f81360d = tPTwoLineItemView2;
        this.f81361e = tPTwoLineItemView3;
        this.f81362f = tPListSectionView;
        this.f81363g = tPTimePickerView;
        this.f81364h = tPTwoLineItemView4;
        this.f81365i = tPConstraintCardView2;
        this.f81366j = tPTimePickerView2;
        this.f81367k = tPTwoLineItemView5;
        this.f81368l = group;
        this.f81369m = textView;
        this.f81370n = tPListSectionView2;
    }

    @NonNull
    public static dk a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.led_mode_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.led_mode_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.led_mode_off;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.led_mode_off);
            if (tPTwoLineItemView != null) {
                i10 = R.id.led_mode_on;
                TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.led_mode_on);
                if (tPTwoLineItemView2 != null) {
                    i10 = R.id.led_mode_schedule;
                    TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, R.id.led_mode_schedule);
                    if (tPTwoLineItemView3 != null) {
                        i10 = R.id.led_mode_title;
                        TPListSectionView tPListSectionView = (TPListSectionView) d.a(view2, R.id.led_mode_title);
                        if (tPListSectionView != null) {
                            i10 = R.id.led_schedule_begin_picker;
                            TPTimePickerView tPTimePickerView = (TPTimePickerView) d.a(view2, R.id.led_schedule_begin_picker);
                            if (tPTimePickerView != null) {
                                i10 = R.id.led_schedule_begin_time;
                                TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) d.a(view2, R.id.led_schedule_begin_time);
                                if (tPTwoLineItemView4 != null) {
                                    i10 = R.id.led_schedule_card;
                                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.led_schedule_card);
                                    if (tPConstraintCardView2 != null) {
                                        i10 = R.id.led_schedule_end_picker;
                                        TPTimePickerView tPTimePickerView2 = (TPTimePickerView) d.a(view2, R.id.led_schedule_end_picker);
                                        if (tPTimePickerView2 != null) {
                                            i10 = R.id.led_schedule_end_time;
                                            TPTwoLineItemView tPTwoLineItemView5 = (TPTwoLineItemView) d.a(view2, R.id.led_schedule_end_time);
                                            if (tPTwoLineItemView5 != null) {
                                                i10 = R.id.led_schedule_time_group;
                                                Group group = (Group) d.a(view2, R.id.led_schedule_time_group);
                                                if (group != null) {
                                                    i10 = R.id.led_schedule_tip_tv;
                                                    TextView textView = (TextView) d.a(view2, R.id.led_schedule_tip_tv);
                                                    if (textView != null) {
                                                        i10 = R.id.led_schedule_title;
                                                        TPListSectionView tPListSectionView2 = (TPListSectionView) d.a(view2, R.id.led_schedule_title);
                                                        if (tPListSectionView2 != null) {
                                                            return new dk((NestedScrollView) view2, tPConstraintCardView, tPTwoLineItemView, tPTwoLineItemView2, tPTwoLineItemView3, tPListSectionView, tPTimePickerView, tPTwoLineItemView4, tPConstraintCardView2, tPTimePickerView2, tPTwoLineItemView5, group, textView, tPListSectionView2);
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
    public static dk c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static dk d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_led_schedule_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f81357a;
    }
}
