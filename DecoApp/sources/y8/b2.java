package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.smart.onboarding.c;
import t1.c;
import t1.d;

public final class b2 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52754a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f52755b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f52756c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f52757d;

    private b2(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f52754a = constraintLayout;
        this.f52755b = imageView;
        this.f52756c = textView;
        this.f52757d = textView2;
    }

    @NonNull
    public static b2 a(@NonNull View view) {
        int i10 = c.d.description_iv;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            i10 = c.d.description_tips_tv;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.d.description_title_tv;
                TextView textView2 = (TextView) d.a(view, i10);
                if (textView2 != null) {
                    return new b2((ConstraintLayout) view, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static b2 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static b2 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_layout_top_image_dlg, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52754a;
    }
}
