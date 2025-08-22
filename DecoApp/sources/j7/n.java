package j7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.apps.feature.ecomode.advanced.widget.EcoModePowerSavedView;
import com.tplink.apps.feature.ecomode.advanced.widget.ScheduleProgressView;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import t1.c;
import t1.d;

public final class n implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f33451a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final EcoModePowerSavedView f33452b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f33453c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPUnderlineButton f33454d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f33455e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f33456f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ScheduleProgressView f33457g;

    private n(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull EcoModePowerSavedView ecoModePowerSavedView, @NonNull TextView textView, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull ImageView imageView, @NonNull ScheduleProgressView scheduleProgressView) {
        this.f33451a = tPConstraintCardView;
        this.f33452b = ecoModePowerSavedView;
        this.f33453c = textView;
        this.f33454d = tPUnderlineButton;
        this.f33455e = tPSingleLineItemView;
        this.f33456f = imageView;
        this.f33457g = scheduleProgressView;
    }

    @NonNull
    public static n a(@NonNull View view) {
        int i10 = c.e.dashboard_power_save_view;
        EcoModePowerSavedView ecoModePowerSavedView = (EcoModePowerSavedView) d.a(view, i10);
        if (ecoModePowerSavedView != null) {
            i10 = c.e.eco_mode_tip_tv;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.e.eco_mode_turn_off_tv;
                TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, i10);
                if (tPUnderlineButton != null) {
                    i10 = c.e.eco_mode_v2_dashboard_tip_tv;
                    TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, i10);
                    if (tPSingleLineItemView != null) {
                        i10 = c.e.iv_eco_mode_bulb;
                        ImageView imageView = (ImageView) d.a(view, i10);
                        if (imageView != null) {
                            i10 = c.e.now_progress;
                            ScheduleProgressView scheduleProgressView = (ScheduleProgressView) d.a(view, i10);
                            if (scheduleProgressView != null) {
                                return new n((TPConstraintCardView) view, ecoModePowerSavedView, textView, tPUnderlineButton, tPSingleLineItemView, imageView, scheduleProgressView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static n c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static n d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_ad_fragment_eco_mode_advanced_card, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f33451a;
    }
}
