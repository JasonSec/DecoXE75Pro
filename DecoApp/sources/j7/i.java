package j7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.design.picker.TPWeekdayPickerView;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class i implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f33368a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Barrier f33369b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f33370c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f33371d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPWeekdayPickerView f33372e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextView f33373f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f33374g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f33375h;

    private i(@NonNull ConstraintLayout constraintLayout, @NonNull Barrier barrier, @NonNull Button button, @NonNull TextView textView, @NonNull TPWeekdayPickerView tPWeekdayPickerView, @NonNull TPTextView tPTextView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.f33368a = constraintLayout;
        this.f33369b = barrier;
        this.f33370c = button;
        this.f33371d = textView;
        this.f33372e = tPWeekdayPickerView;
        this.f33373f = tPTextView;
        this.f33374g = textView2;
        this.f33375h = textView3;
    }

    @NonNull
    public static i a(@NonNull View view) {
        int i10 = c.e.barrier;
        Barrier barrier = (Barrier) d.a(view, i10);
        if (barrier != null) {
            i10 = c.e.done_btn;
            Button button = (Button) d.a(view, i10);
            if (button != null) {
                i10 = c.e.sync_tv;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    i10 = c.e.weekday_picker;
                    TPWeekdayPickerView tPWeekdayPickerView = (TPWeekdayPickerView) d.a(view, i10);
                    if (tPWeekdayPickerView != null) {
                        i10 = c.e.workday_edit_title;
                        TPTextView tPTextView = (TPTextView) d.a(view, i10);
                        if (tPTextView != null) {
                            i10 = c.e.workday_edit_weekdays_tv;
                            TextView textView2 = (TextView) d.a(view, i10);
                            if (textView2 != null) {
                                i10 = c.e.workday_edit_weekend_tv;
                                TextView textView3 = (TextView) d.a(view, i10);
                                if (textView3 != null) {
                                    return new i((ConstraintLayout) view, barrier, button, textView, tPWeekdayPickerView, tPTextView, textView2, textView3);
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
    public static i c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static i d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_ad_fragment_eco_guide_advanced_workday_edit, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f33368a;
    }
}
