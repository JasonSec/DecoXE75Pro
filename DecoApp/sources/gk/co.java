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
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class co implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81100a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f81101b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextViewDrawable f81102c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextViewDrawable f81103d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextViewDrawable f81104e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextViewDrawable f81105f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextViewDrawable f81106g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f81107h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTextView f81108i;

    private co(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TPTextViewDrawable tPTextViewDrawable3, @NonNull TPTextViewDrawable tPTextViewDrawable4, @NonNull TPTextViewDrawable tPTextViewDrawable5, @NonNull TextView textView, @NonNull TPTextView tPTextView) {
        this.f81100a = constraintLayout;
        this.f81101b = button;
        this.f81102c = tPTextViewDrawable;
        this.f81103d = tPTextViewDrawable2;
        this.f81104e = tPTextViewDrawable3;
        this.f81105f = tPTextViewDrawable4;
        this.f81106g = tPTextViewDrawable5;
        this.f81107h = textView;
        this.f81108i = tPTextView;
    }

    @NonNull
    public static co a(@NonNull View view) {
        int i10 = R.id.done_btn;
        Button button = (Button) d.a(view, R.id.done_btn);
        if (button != null) {
            i10 = R.id.tip_1_tv;
            TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, R.id.tip_1_tv);
            if (tPTextViewDrawable != null) {
                i10 = R.id.tip_2_tv;
                TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view, R.id.tip_2_tv);
                if (tPTextViewDrawable2 != null) {
                    i10 = R.id.tip_3_tv;
                    TPTextViewDrawable tPTextViewDrawable3 = (TPTextViewDrawable) d.a(view, R.id.tip_3_tv);
                    if (tPTextViewDrawable3 != null) {
                        i10 = R.id.tip_4_tv;
                        TPTextViewDrawable tPTextViewDrawable4 = (TPTextViewDrawable) d.a(view, R.id.tip_4_tv);
                        if (tPTextViewDrawable4 != null) {
                            i10 = R.id.tip_5_tv;
                            TPTextViewDrawable tPTextViewDrawable5 = (TPTextViewDrawable) d.a(view, R.id.tip_5_tv);
                            if (tPTextViewDrawable5 != null) {
                                i10 = R.id.tip_subtitle_tv;
                                TextView textView = (TextView) d.a(view, R.id.tip_subtitle_tv);
                                if (textView != null) {
                                    i10 = R.id.tip_title_tv;
                                    TPTextView tPTextView = (TPTextView) d.a(view, R.id.tip_title_tv);
                                    if (tPTextView != null) {
                                        return new co((ConstraintLayout) view, button, tPTextViewDrawable, tPTextViewDrawable2, tPTextViewDrawable3, tPTextViewDrawable4, tPTextViewDrawable5, textView, tPTextView);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static co c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static co d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_dashboard_error_tip, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81100a;
    }
}
