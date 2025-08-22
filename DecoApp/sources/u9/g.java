package u9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.trafficusage.c;
import t1.c;
import t1.d;

public final class g implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52055a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f52056b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f52057c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f52058d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f52059e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f52060f;

    private g(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ImageView imageView, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.f52055a = constraintLayout;
        this.f52056b = textView;
        this.f52057c = textView2;
        this.f52058d = imageView;
        this.f52059e = textView3;
        this.f52060f = textView4;
    }

    @NonNull
    public static g a(@NonNull View view) {
        int i10 = c.C0364c.download_tv;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.C0364c.percent_tv;
            TextView textView2 = (TextView) d.a(view, i10);
            if (textView2 != null) {
                i10 = c.C0364c.start_icon;
                ImageView imageView = (ImageView) d.a(view, i10);
                if (imageView != null) {
                    i10 = c.C0364c.title;
                    TextView textView3 = (TextView) d.a(view, i10);
                    if (textView3 != null) {
                        i10 = c.C0364c.upload_tv;
                        TextView textView4 = (TextView) d.a(view, i10);
                        if (textView4 != null) {
                            return new g((ConstraintLayout) view, textView, textView2, imageView, textView3, textView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static g c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static g d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_gc_item_traffic_usage_info, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52055a;
    }
}
