package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.picker.TPWheelView;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class c2 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f47192a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f47193b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f47194c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPWheelView f47195d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f47196e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextView f47197f;

    private c2(@NonNull NestedScrollView nestedScrollView, @NonNull Button button, @NonNull TextView textView, @NonNull TPWheelView tPWheelView, @NonNull TextView textView2, @NonNull TPTextView tPTextView) {
        this.f47192a = nestedScrollView;
        this.f47193b = button;
        this.f47194c = textView;
        this.f47195d = tPWheelView;
        this.f47196e = textView2;
        this.f47197f = tPTextView;
    }

    @NonNull
    public static c2 a(@NonNull View view) {
        int i10 = c.d.confirm_btn;
        Button button = (Button) d.a(view, i10);
        if (button != null) {
            i10 = c.d.remaining_time_tv;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.d.times_picker;
                TPWheelView tPWheelView = (TPWheelView) d.a(view, i10);
                if (tPWheelView != null) {
                    i10 = c.d.tips_tv;
                    TextView textView2 = (TextView) d.a(view, i10);
                    if (textView2 != null) {
                        i10 = c.d.title_tv;
                        TPTextView tPTextView = (TPTextView) d.a(view, i10);
                        if (tPTextView != null) {
                            return new c2((NestedScrollView) view, button, textView, tPWheelView, textView2, tPTextView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static c2 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static c2 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.sheet_parental_control_reward, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f47192a;
    }
}
