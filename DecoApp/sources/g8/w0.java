package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import t1.c;
import t1.d;

public final class w0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f47693a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f47694b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f47695c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f47696d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f47697e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f47698f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f47699g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f47700h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f47701i;

    private w0(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TextView textView8) {
        this.f47693a = linearLayout;
        this.f47694b = textView;
        this.f47695c = textView2;
        this.f47696d = textView3;
        this.f47697e = textView4;
        this.f47698f = textView5;
        this.f47699g = textView6;
        this.f47700h = textView7;
        this.f47701i = textView8;
    }

    @NonNull
    public static w0 a(@NonNull View view) {
        int i10 = c.d.time_divider_hour_tv;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.d.time_divider_min_tv;
            TextView textView2 = (TextView) d.a(view, i10);
            if (textView2 != null) {
                i10 = c.d.time_hour_first_tv;
                TextView textView3 = (TextView) d.a(view, i10);
                if (textView3 != null) {
                    i10 = c.d.time_hour_second_tv;
                    TextView textView4 = (TextView) d.a(view, i10);
                    if (textView4 != null) {
                        i10 = c.d.time_min_first_tv;
                        TextView textView5 = (TextView) d.a(view, i10);
                        if (textView5 != null) {
                            i10 = c.d.time_min_second_tv;
                            TextView textView6 = (TextView) d.a(view, i10);
                            if (textView6 != null) {
                                i10 = c.d.time_second_first_tv;
                                TextView textView7 = (TextView) d.a(view, i10);
                                if (textView7 != null) {
                                    i10 = c.d.time_second_second_tv;
                                    TextView textView8 = (TextView) d.a(view, i10);
                                    if (textView8 != null) {
                                        return new w0((LinearLayout) view, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8);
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
    public static w0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static w0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.layout_parent_control_family_count_down, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f47693a;
    }
}
