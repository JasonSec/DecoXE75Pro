package o8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.security.homeshield.c;
import t1.c;
import t1.d;

public final class y implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f49475a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f49476b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f49477c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f49478d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f49479e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f49480f;

    private y(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.f49475a = constraintLayout;
        this.f49476b = imageView;
        this.f49477c = textView;
        this.f49478d = textView2;
        this.f49479e = textView3;
        this.f49480f = textView4;
    }

    @NonNull
    public static y a(@NonNull View view) {
        int i10 = c.C0341c.intrusion_prevention_arrow_iv;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            i10 = c.C0341c.intrusion_prevention_effective_title_tv;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.C0341c.intrusion_prevention_no_record_tv;
                TextView textView2 = (TextView) d.a(view, i10);
                if (textView2 != null) {
                    i10 = c.C0341c.intrusion_prevention_total_times_tv;
                    TextView textView3 = (TextView) d.a(view, i10);
                    if (textView3 != null) {
                        i10 = c.C0341c.intrusion_prevention_total_tv;
                        TextView textView4 = (TextView) d.a(view, i10);
                        if (textView4 != null) {
                            return new y((ConstraintLayout) view, imageView, textView, textView2, textView3, textView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static y c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static y d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.view_stub_intrusion_prevention_effective, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f49475a;
    }
}
