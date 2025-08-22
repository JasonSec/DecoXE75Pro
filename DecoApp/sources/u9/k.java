package u9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.trafficusage.c;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class k implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52076a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPUnderlineButton f52077b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f52078c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextView f52079d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Button f52080e;

    private k(@NonNull ConstraintLayout constraintLayout, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TextView textView, @NonNull TPTextView tPTextView, @NonNull Button button) {
        this.f52076a = constraintLayout;
        this.f52077b = tPUnderlineButton;
        this.f52078c = textView;
        this.f52079d = tPTextView;
        this.f52080e = button;
    }

    @NonNull
    public static k a(@NonNull View view) {
        int i10 = c.C0364c.add_to_profile_btn;
        TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, i10);
        if (tPUnderlineButton != null) {
            i10 = c.C0364c.guide_content_tv;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.C0364c.guide_title_tv;
                TPTextView tPTextView = (TPTextView) d.a(view, i10);
                if (tPTextView != null) {
                    i10 = c.C0364c.set_up_profile_btn;
                    Button button = (Button) d.a(view, i10);
                    if (button != null) {
                        return new k((ConstraintLayout) view, tPUnderlineButton, textView, tPTextView, button);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static k c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static k d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_gc_sheet_parent_control_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52076a;
    }
}
