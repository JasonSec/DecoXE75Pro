package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ho implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82488a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f82489b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextViewDrawable f82490c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextViewDrawable f82491d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextViewDrawable f82492e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f82493f;

    private ho(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TPTextViewDrawable tPTextViewDrawable3, @NonNull TextView textView) {
        this.f82488a = constraintLayout;
        this.f82489b = button;
        this.f82490c = tPTextViewDrawable;
        this.f82491d = tPTextViewDrawable2;
        this.f82492e = tPTextViewDrawable3;
        this.f82493f = textView;
    }

    @NonNull
    public static ho a(@NonNull View view) {
        int i10 = R.id.speed_dismatch_btn;
        Button button = (Button) d.a(view, R.id.speed_dismatch_btn);
        if (button != null) {
            i10 = R.id.speed_dismatch_tips1;
            TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, R.id.speed_dismatch_tips1);
            if (tPTextViewDrawable != null) {
                i10 = R.id.speed_dismatch_tips2;
                TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view, R.id.speed_dismatch_tips2);
                if (tPTextViewDrawable2 != null) {
                    i10 = R.id.speed_dismatch_tips3;
                    TPTextViewDrawable tPTextViewDrawable3 = (TPTextViewDrawable) d.a(view, R.id.speed_dismatch_tips3);
                    if (tPTextViewDrawable3 != null) {
                        i10 = R.id.speed_dismatch_title;
                        TextView textView = (TextView) d.a(view, R.id.speed_dismatch_title);
                        if (textView != null) {
                            return new ho((ConstraintLayout) view, button, tPTextViewDrawable, tPTextViewDrawable2, tPTextViewDrawable3, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ho c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ho d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_device_diagnose_dismatch, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82488a;
    }
}
