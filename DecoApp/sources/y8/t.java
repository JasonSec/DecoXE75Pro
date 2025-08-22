package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.button.TPUnderlineButton;
import t1.c;
import t1.d;

public final class t implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f53220a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f53221b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f53222c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f53223d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPUnderlineButton f53224e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPIndeterminateProgressButton f53225f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPIndeterminateProgressButton f53226g;

    private t(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton2) {
        this.f53220a = constraintLayout;
        this.f53221b = textView;
        this.f53222c = textView2;
        this.f53223d = textView3;
        this.f53224e = tPUnderlineButton;
        this.f53225f = tPIndeterminateProgressButton;
        this.f53226g = tPIndeterminateProgressButton2;
    }

    @NonNull
    public static t a(@NonNull View view) {
        int i10 = c.d.device_inherit_detail_tv;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.d.device_inherit_retention_configuration_tv;
            TextView textView2 = (TextView) d.a(view, i10);
            if (textView2 != null) {
                i10 = c.d.device_inherit_title_tv;
                TextView textView3 = (TextView) d.a(view, i10);
                if (textView3 != null) {
                    i10 = c.d.link_text_button;
                    TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, i10);
                    if (tPUnderlineButton != null) {
                        i10 = c.d.primary_button;
                        TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view, i10);
                        if (tPIndeterminateProgressButton != null) {
                            i10 = c.d.second_button;
                            TPIndeterminateProgressButton tPIndeterminateProgressButton2 = (TPIndeterminateProgressButton) d.a(view, i10);
                            if (tPIndeterminateProgressButton2 != null) {
                                return new t((ConstraintLayout) view, textView, textView2, textView3, tPUnderlineButton, tPIndeterminateProgressButton, tPIndeterminateProgressButton2);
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
        View inflate = layoutInflater.inflate(c.f.mp_iot_fragment_iot_device_inherit, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f53220a;
    }
}
