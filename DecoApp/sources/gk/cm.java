package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class cm implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81089a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f81090b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f81091c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextView f81092d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Button f81093e;

    private cm(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TPTextView tPTextView, @NonNull Button button) {
        this.f81089a = constraintLayout;
        this.f81090b = textView;
        this.f81091c = textView2;
        this.f81092d = tPTextView;
        this.f81093e = button;
    }

    @NonNull
    public static cm a(@NonNull View view) {
        int i10 = R.id.afc_work_tip1;
        TextView textView = (TextView) d.a(view, R.id.afc_work_tip1);
        if (textView != null) {
            i10 = R.id.afc_work_tip2;
            TextView textView2 = (TextView) d.a(view, R.id.afc_work_tip2);
            if (textView2 != null) {
                i10 = R.id.afc_work_title;
                TPTextView tPTextView = (TPTextView) d.a(view, R.id.afc_work_title);
                if (tPTextView != null) {
                    i10 = R.id.next_btn;
                    Button button = (Button) d.a(view, R.id.next_btn);
                    if (button != null) {
                        return new cm((ConstraintLayout) view, textView, textView2, tPTextView, button);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static cm c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static cm d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_afc_work_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81089a;
    }
}
