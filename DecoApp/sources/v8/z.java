package v8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.design.divider.MaterialDivider;
import t1.c;
import t1.d;

public final class z implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52576a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialDivider f52577b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f52578c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f52579d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RelativeLayout f52580e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f52581f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f52582g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f52583h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f52584i;

    private z(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialDivider materialDivider, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull RelativeLayout relativeLayout, @NonNull ImageView imageView2, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.f52576a = constraintLayout;
        this.f52577b = materialDivider;
        this.f52578c = textView;
        this.f52579d = imageView;
        this.f52580e = relativeLayout;
        this.f52581f = imageView2;
        this.f52582g = textView2;
        this.f52583h = textView3;
        this.f52584i = textView4;
    }

    @NonNull
    public static z a(@NonNull View view) {
        int i10 = c.e.divider;
        MaterialDivider materialDivider = (MaterialDivider) d.a(view, i10);
        if (materialDivider != null) {
            i10 = c.e.schedule_action_detail;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.e.schedule_client_icon_bottom;
                ImageView imageView = (ImageView) d.a(view, i10);
                if (imageView != null) {
                    i10 = c.e.schedule_client_icon_rl;
                    RelativeLayout relativeLayout = (RelativeLayout) d.a(view, i10);
                    if (relativeLayout != null) {
                        i10 = c.e.schedule_client_icon_up;
                        ImageView imageView2 = (ImageView) d.a(view, i10);
                        if (imageView2 != null) {
                            i10 = c.e.schedule_disabled_tv;
                            TextView textView2 = (TextView) d.a(view, i10);
                            if (textView2 != null) {
                                i10 = c.e.schedule_effect_time_tv;
                                TextView textView3 = (TextView) d.a(view, i10);
                                if (textView3 != null) {
                                    i10 = c.e.schedule_repeat_time_tv;
                                    TextView textView4 = (TextView) d.a(view, i10);
                                    if (textView4 != null) {
                                        return new z((ConstraintLayout) view, materialDivider, textView, imageView, relativeLayout, imageView2, textView2, textView3, textView4);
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
    public static z c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static z d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_item_smart_client_schedule, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52576a;
    }
}
