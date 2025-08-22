package o8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.security.homeshield.c;
import t1.c;
import t1.d;

public final class t implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f49429a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f49430b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f49431c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f49432d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f49433e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f49434f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f49435g;

    private t(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.f49429a = constraintLayout;
        this.f49430b = button;
        this.f49431c = imageView;
        this.f49432d = textView;
        this.f49433e = textView2;
        this.f49434f = textView3;
        this.f49435g = textView4;
    }

    @NonNull
    public static t a(@NonNull View view) {
        int i10 = c.C0341c.btn_got_it;
        Button button = (Button) d.a(view, i10);
        if (button != null) {
            i10 = c.C0341c.image_attention;
            ImageView imageView = (ImageView) d.a(view, i10);
            if (imageView != null) {
                i10 = c.C0341c.tip1_tv;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    i10 = c.C0341c.tip2_tv;
                    TextView textView2 = (TextView) d.a(view, i10);
                    if (textView2 != null) {
                        i10 = c.C0341c.tip3_tv;
                        TextView textView3 = (TextView) d.a(view, i10);
                        if (textView3 != null) {
                            i10 = c.C0341c.title_tv;
                            TextView textView4 = (TextView) d.a(view, i10);
                            if (textView4 != null) {
                                return new t((ConstraintLayout) view, button, imageView, textView, textView2, textView3, textView4);
                            }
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
        View inflate = layoutInflater.inflate(c.d.sheet_avira_service_unavailable, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f49429a;
    }
}
