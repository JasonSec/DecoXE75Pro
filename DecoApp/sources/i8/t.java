package i8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.design.picker.TPTimePickerView;
import com.tplink.design.picker.TPWheelView;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class t implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48141a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f48142b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPWheelView f48143c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTimePickerView f48144d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Layer f48145e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextView f48146f;

    private t(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPWheelView tPWheelView, @NonNull TPTimePickerView tPTimePickerView, @NonNull Layer layer, @NonNull TPTextView tPTextView) {
        this.f48141a = constraintLayout;
        this.f48142b = button;
        this.f48143c = tPWheelView;
        this.f48144d = tPTimePickerView;
        this.f48145e = layer;
        this.f48146f = tPTextView;
    }

    @NonNull
    public static t a(@NonNull View view) {
        int i10 = c.C0331c.btn_confirm;
        Button button = (Button) d.a(view, i10);
        if (button != null) {
            i10 = c.C0331c.loop_day;
            TPWheelView tPWheelView = (TPWheelView) d.a(view, i10);
            if (tPWheelView != null) {
                i10 = c.C0331c.loop_time;
                TPTimePickerView tPTimePickerView = (TPTimePickerView) d.a(view, i10);
                if (tPTimePickerView != null) {
                    i10 = c.C0331c.picker_layer;
                    Layer layer = (Layer) d.a(view, i10);
                    if (layer != null) {
                        i10 = c.C0331c.title_tv;
                        TPTextView tPTextView = (TPTextView) d.a(view, i10);
                        if (tPTextView != null) {
                            return new t((ConstraintLayout) view, button, tPWheelView, tPTimePickerView, layer, tPTextView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static t c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static t d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.sheet_kid_shield_alarm_time, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48141a;
    }
}
