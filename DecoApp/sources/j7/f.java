package j7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.advanced.ecomode.c;
import com.tplink.design.button.TPIndeterminateProgressButton;
import t1.c;
import t1.d;

public final class f implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f33315a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f33316b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f33317c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f33318d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPIndeterminateProgressButton f33319e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f33320f;

    private f(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ImageView imageView, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull TextView textView3) {
        this.f33315a = constraintLayout;
        this.f33316b = textView;
        this.f33317c = textView2;
        this.f33318d = imageView;
        this.f33319e = tPIndeterminateProgressButton;
        this.f33320f = textView3;
    }

    @NonNull
    public static f a(@NonNull View view) {
        int i10 = c.e.eco_auto_guide_title;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.e.eco_smart_introduce;
            TextView textView2 = (TextView) d.a(view, i10);
            if (textView2 != null) {
                i10 = c.e.iv_eco_mode_guide;
                ImageView imageView = (ImageView) d.a(view, i10);
                if (imageView != null) {
                    i10 = c.e.start_smart_btn;
                    TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view, i10);
                    if (tPIndeterminateProgressButton != null) {
                        i10 = c.e.stay_btn;
                        TextView textView3 = (TextView) d.a(view, i10);
                        if (textView3 != null) {
                            return new f((ConstraintLayout) view, textView, textView2, imageView, tPIndeterminateProgressButton, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static f c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static f d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_ad_fragment_eco_auto_guide_sheet, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f33315a;
    }
}
