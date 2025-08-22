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

public final class i implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52063a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f52064b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f52065c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f52066d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ConstraintLayout f52067e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f52068f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f52069g;

    private i(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TextView textView2, @NonNull ConstraintLayout constraintLayout2, @NonNull ImageView imageView2, @NonNull TextView textView3) {
        this.f52063a = constraintLayout;
        this.f52064b = textView;
        this.f52065c = imageView;
        this.f52066d = textView2;
        this.f52067e = constraintLayout2;
        this.f52068f = imageView2;
        this.f52069g = textView3;
    }

    @NonNull
    public static i a(@NonNull View view) {
        int i10 = c.C0364c.date_tv;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.C0364c.download_detail_iv;
            ImageView imageView = (ImageView) d.a(view, i10);
            if (imageView != null) {
                i10 = c.C0364c.download_detail_tv;
                TextView textView2 = (TextView) d.a(view, i10);
                if (textView2 != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    i10 = c.C0364c.upload_detail_iv;
                    ImageView imageView2 = (ImageView) d.a(view, i10);
                    if (imageView2 != null) {
                        i10 = c.C0364c.upload_detail_tv;
                        TextView textView3 = (TextView) d.a(view, i10);
                        if (textView3 != null) {
                            return new i(constraintLayout, textView, imageView, textView2, constraintLayout, imageView2, textView3);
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
        View inflate = layoutInflater.inflate(c.d.mp_gc_layout_traffic_usage_mark_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52063a;
    }
}
