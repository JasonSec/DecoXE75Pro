package o8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.security.homeshield.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.checkbox.TPCheckbox;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class v implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f49446a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f49447b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f49448c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f49449d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPCheckbox f49450e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextView f49451f;

    private v(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPCheckbox tPCheckbox, @NonNull TPTextView tPTextView) {
        this.f49446a = constraintLayout;
        this.f49447b = button;
        this.f49448c = textView;
        this.f49449d = tPConstraintCardView;
        this.f49450e = tPCheckbox;
        this.f49451f = tPTextView;
    }

    @NonNull
    public static v a(@NonNull View view) {
        int i10 = c.C0341c.btn_continue;
        Button button = (Button) d.a(view, i10);
        if (button != null) {
            i10 = c.C0341c.description_tv;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.C0341c.privacy_policy_card;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
                if (tPConstraintCardView != null) {
                    i10 = c.C0341c.privacy_policy_cb;
                    TPCheckbox tPCheckbox = (TPCheckbox) d.a(view, i10);
                    if (tPCheckbox != null) {
                        i10 = c.C0341c.title_tv;
                        TPTextView tPTextView = (TPTextView) d.a(view, i10);
                        if (tPTextView != null) {
                            return new v((ConstraintLayout) view, button, textView, tPConstraintCardView, tPCheckbox, tPTextView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static v c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static v d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.sheet_secure_pp_update, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f49446a;
    }
}
