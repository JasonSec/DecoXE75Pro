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
import com.tplink.design.button.TPIndeterminateProgressButton;
import t1.c;
import t1.d;

public final class z implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f49481a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPIndeterminateProgressButton f49482b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f49483c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f49484d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f49485e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f49486f;

    private z(@NonNull ConstraintLayout constraintLayout, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.f49481a = constraintLayout;
        this.f49482b = tPIndeterminateProgressButton;
        this.f49483c = textView;
        this.f49484d = imageView;
        this.f49485e = textView2;
        this.f49486f = textView3;
    }

    @NonNull
    public static z a(@NonNull View view) {
        int i10 = c.C0341c.intrusion_prevention_btn;
        TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view, i10);
        if (tPIndeterminateProgressButton != null) {
            i10 = c.C0341c.intrusion_prevention_expired_tv;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.C0341c.intrusion_prevention_iv;
                ImageView imageView = (ImageView) d.a(view, i10);
                if (imageView != null) {
                    i10 = c.C0341c.intrusion_prevention_note_tv;
                    TextView textView2 = (TextView) d.a(view, i10);
                    if (textView2 != null) {
                        i10 = c.C0341c.intrusion_prevention_title_tv;
                        TextView textView3 = (TextView) d.a(view, i10);
                        if (textView3 != null) {
                            return new z((ConstraintLayout) view, tPIndeterminateProgressButton, textView, imageView, textView2, textView3);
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
        View inflate = layoutInflater.inflate(c.d.view_stub_intrusion_prevention_no_effective, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f49481a;
    }
}
