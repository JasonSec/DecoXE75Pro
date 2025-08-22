package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.picker.TPTimePickerView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class r5 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84932a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f84933b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f84934c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f84935d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f84936e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f84937f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f84938g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f84939h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTimePickerView f84940i;

    private r5(@NonNull ConstraintLayout constraintLayout, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView2, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTimePickerView tPTimePickerView) {
        this.f84932a = constraintLayout;
        this.f84933b = tPTwoLineItemView;
        this.f84934c = tPSingleLineItemView;
        this.f84935d = tPConstraintCardView;
        this.f84936e = textView;
        this.f84937f = tPConstraintCardView2;
        this.f84938g = textView2;
        this.f84939h = tPTwoLineItemView2;
        this.f84940i = tPTimePickerView;
    }

    @NonNull
    public static r5 a(@NonNull View view) {
        int i10 = R.id.reboot_repeat_setting;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.reboot_repeat_setting);
        if (tPTwoLineItemView != null) {
            i10 = R.id.reboot_schedule_enable;
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.reboot_schedule_enable);
            if (tPSingleLineItemView != null) {
                i10 = R.id.reboot_schedule_enable_card;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.reboot_schedule_enable_card);
                if (tPConstraintCardView != null) {
                    i10 = R.id.reboot_schedule_enable_tip;
                    TextView textView = (TextView) d.a(view, R.id.reboot_schedule_enable_tip);
                    if (textView != null) {
                        i10 = R.id.reboot_setting_card;
                        TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.reboot_setting_card);
                        if (tPConstraintCardView2 != null) {
                            i10 = R.id.reboot_time_illusion_tv;
                            TextView textView2 = (TextView) d.a(view, R.id.reboot_time_illusion_tv);
                            if (textView2 != null) {
                                i10 = R.id.reboot_time_setting;
                                TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.reboot_time_setting);
                                if (tPTwoLineItemView2 != null) {
                                    i10 = R.id.time_picker;
                                    TPTimePickerView tPTimePickerView = (TPTimePickerView) d.a(view, R.id.time_picker);
                                    if (tPTimePickerView != null) {
                                        return new r5((ConstraintLayout) view, tPTwoLineItemView, tPSingleLineItemView, tPConstraintCardView, textView, tPConstraintCardView2, textView2, tPTwoLineItemView2, tPTimePickerView);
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
    public static r5 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static r5 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_reboot_schedule_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84932a;
    }
}
