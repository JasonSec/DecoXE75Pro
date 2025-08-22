package j7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.apps.feature.ecomode.advanced.widget.EcoScheduleStatusView;
import com.tplink.apps.feature.ecomode.advanced.widget.ScheduleProgressView;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;
import t1.d;

public final class h implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f33345a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f33346b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f33347c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f33348d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f33349e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f33350f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f33351g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ScheduleProgressView f33352h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPUnderlineButton f33353i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f33354j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f33355k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final EcoScheduleStatusView f33356l;

    private h(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull ScheduleProgressView scheduleProgressView, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TextView textView, @NonNull TextView textView2, @NonNull EcoScheduleStatusView ecoScheduleStatusView) {
        this.f33345a = constraintLayout;
        this.f33346b = tPConstraintCardView;
        this.f33347c = tPTwoLineItemView;
        this.f33348d = tPConstraintCardView2;
        this.f33349e = tPSingleLineItemView;
        this.f33350f = tPConstraintCardView3;
        this.f33351g = tPConstraintCardView4;
        this.f33352h = scheduleProgressView;
        this.f33353i = tPUnderlineButton;
        this.f33354j = textView;
        this.f33355k = textView2;
        this.f33356l = ecoScheduleStatusView;
    }

    @NonNull
    public static h a(@NonNull View view) {
        int i10 = c.e.device_cv;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
        if (tPConstraintCardView != null) {
            i10 = c.e.device_info_item;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, i10);
            if (tPTwoLineItemView != null) {
                i10 = c.e.eco_data_cv;
                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, i10);
                if (tPConstraintCardView2 != null) {
                    i10 = c.e.eco_setting_item;
                    TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, i10);
                    if (tPSingleLineItemView != null) {
                        i10 = c.e.eco_settings_cv;
                        TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view, i10);
                        if (tPConstraintCardView3 != null) {
                            i10 = c.e.eco_status_cv;
                            TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view, i10);
                            if (tPConstraintCardView4 != null) {
                                i10 = c.e.now_progress;
                                ScheduleProgressView scheduleProgressView = (ScheduleProgressView) d.a(view, i10);
                                if (scheduleProgressView != null) {
                                    i10 = c.e.skip_button;
                                    TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, i10);
                                    if (tPUnderlineButton != null) {
                                        i10 = c.e.status_tip;
                                        TextView textView = (TextView) d.a(view, i10);
                                        if (textView != null) {
                                            i10 = c.e.status_title;
                                            TextView textView2 = (TextView) d.a(view, i10);
                                            if (textView2 != null) {
                                                i10 = c.e.status_view;
                                                EcoScheduleStatusView ecoScheduleStatusView = (EcoScheduleStatusView) d.a(view, i10);
                                                if (ecoScheduleStatusView != null) {
                                                    return new h((ConstraintLayout) view, tPConstraintCardView, tPTwoLineItemView, tPConstraintCardView2, tPSingleLineItemView, tPConstraintCardView3, tPConstraintCardView4, scheduleProgressView, tPUnderlineButton, textView, textView2, ecoScheduleStatusView);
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
    public static h c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static h d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_ad_fragment_eco_device_status, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f33345a;
    }
}
