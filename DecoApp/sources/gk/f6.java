package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.button.MaterialButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class f6 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f81809a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialButton f81810b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f81811c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f81812d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f81813e;

    private f6(@NonNull LinearLayout linearLayout, @NonNull MaterialButton materialButton, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f81809a = linearLayout;
        this.f81810b = materialButton;
        this.f81811c = tPConstraintCardView;
        this.f81812d = textView;
        this.f81813e = textView2;
    }

    @NonNull
    public static f6 a(@NonNull View view) {
        int i10 = R.id.new_message_button;
        MaterialButton materialButton = (MaterialButton) d.a(view, R.id.new_message_button);
        if (materialButton != null) {
            i10 = R.id.sms_detail_cv;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.sms_detail_cv);
            if (tPConstraintCardView != null) {
                i10 = R.id.sms_detail_date;
                TextView textView = (TextView) d.a(view, R.id.sms_detail_date);
                if (textView != null) {
                    i10 = R.id.sms_detail_tv;
                    TextView textView2 = (TextView) d.a(view, R.id.sms_detail_tv);
                    if (textView2 != null) {
                        return new f6((LinearLayout) view, materialButton, tPConstraintCardView, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static f6 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static f6 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_sms_detail, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f81809a;
    }
}
