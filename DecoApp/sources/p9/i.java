package p9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.design.divider.MaterialDivider;
import t1.c;
import t1.d;

public final class i implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f51453a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialDivider f51454b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f51455c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f51456d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RelativeLayout f51457e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f51458f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f51459g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f51460h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f51461i;

    private i(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialDivider materialDivider, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull RelativeLayout relativeLayout, @NonNull ImageView imageView2, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.f51453a = constraintLayout;
        this.f51454b = materialDivider;
        this.f51455c = textView;
        this.f51456d = imageView;
        this.f51457e = relativeLayout;
        this.f51458f = imageView2;
        this.f51459g = textView2;
        this.f51460h = textView3;
        this.f51461i = textView4;
    }

    @NonNull
    public static i a(@NonNull View view) {
        int i10 = c.C0358c.divider;
        MaterialDivider materialDivider = (MaterialDivider) d.a(view, i10);
        if (materialDivider != null) {
            i10 = c.C0358c.schedule_action_detail;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.C0358c.schedule_client_icon_bottom;
                ImageView imageView = (ImageView) d.a(view, i10);
                if (imageView != null) {
                    i10 = c.C0358c.schedule_client_icon_rl;
                    RelativeLayout relativeLayout = (RelativeLayout) d.a(view, i10);
                    if (relativeLayout != null) {
                        i10 = c.C0358c.schedule_client_icon_up;
                        ImageView imageView2 = (ImageView) d.a(view, i10);
                        if (imageView2 != null) {
                            i10 = c.C0358c.schedule_disabled_tv;
                            TextView textView2 = (TextView) d.a(view, i10);
                            if (textView2 != null) {
                                i10 = c.C0358c.schedule_effect_time_tv;
                                TextView textView3 = (TextView) d.a(view, i10);
                                if (textView3 != null) {
                                    i10 = c.C0358c.schedule_repeat_time_tv;
                                    TextView textView4 = (TextView) d.a(view, i10);
                                    if (textView4 != null) {
                                        return new i((ConstraintLayout) view, materialDivider, textView, imageView, relativeLayout, imageView2, textView2, textView3, textView4);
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
    public static i c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static i d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_iot_item_smart_client_schedule, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f51453a;
    }
}
