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

public final class d0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f49294a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f49295b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f49296c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f49297d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f49298e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f49299f;

    private d0(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.f49294a = constraintLayout;
        this.f49295b = imageView;
        this.f49296c = textView;
        this.f49297d = textView2;
        this.f49298e = textView3;
        this.f49299f = textView4;
    }

    @NonNull
    public static d0 a(@NonNull View view) {
        int i10 = c.C0341c.web_protection_arrow_iv;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            i10 = c.C0341c.web_protection_effective_title_tv;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.C0341c.web_protection_no_record_tv;
                TextView textView2 = (TextView) d.a(view, i10);
                if (textView2 != null) {
                    i10 = c.C0341c.web_protection_total_times_tv;
                    TextView textView3 = (TextView) d.a(view, i10);
                    if (textView3 != null) {
                        i10 = c.C0341c.web_protection_total_tv;
                        TextView textView4 = (TextView) d.a(view, i10);
                        if (textView4 != null) {
                            return new d0((ConstraintLayout) view, imageView, textView, textView2, textView3, textView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static d0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static d0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.view_stub_web_protection_effective, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f49294a;
    }
}
