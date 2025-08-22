package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ko implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83268a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f83269b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f83270c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f83271d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f83272e;

    private ko(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull Button button, @NonNull TextView textView3) {
        this.f83268a = constraintLayout;
        this.f83269b = textView;
        this.f83270c = textView2;
        this.f83271d = button;
        this.f83272e = textView3;
    }

    @NonNull
    public static ko a(@NonNull View view) {
        int i10 = R.id.guide_description2_tv;
        TextView textView = (TextView) d.a(view, R.id.guide_description2_tv);
        if (textView != null) {
            i10 = R.id.guide_tip_description1_tv;
            TextView textView2 = (TextView) d.a(view, R.id.guide_tip_description1_tv);
            if (textView2 != null) {
                i10 = R.id.guide_tip_got_btn;
                Button button = (Button) d.a(view, R.id.guide_tip_got_btn);
                if (button != null) {
                    i10 = R.id.guide_tip_title_tv;
                    TextView textView3 = (TextView) d.a(view, R.id.guide_tip_title_tv);
                    if (textView3 != null) {
                        return new ko((ConstraintLayout) view, textView, textView2, button, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ko c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ko d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_diff_mode_tip, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83268a;
    }
}
