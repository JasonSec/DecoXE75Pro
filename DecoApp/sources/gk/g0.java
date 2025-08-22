package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.widget.TPCircleCountDownView;
import t1.c;
import t1.d;

public final class g0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81986a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPCircleCountDownView f81987b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextView f81988c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f81989d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f81990e;

    private g0(@NonNull ConstraintLayout constraintLayout, @NonNull TPCircleCountDownView tPCircleCountDownView, @NonNull TPTextView tPTextView, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f81986a = constraintLayout;
        this.f81987b = tPCircleCountDownView;
        this.f81988c = tPTextView;
        this.f81989d = textView;
        this.f81990e = textView2;
    }

    @NonNull
    public static g0 a(@NonNull View view) {
        int i10 = R.id.count_down_circle;
        TPCircleCountDownView tPCircleCountDownView = (TPCircleCountDownView) d.a(view, R.id.count_down_circle);
        if (tPCircleCountDownView != null) {
            i10 = R.id.count_down_time_tv;
            TPTextView tPTextView = (TPTextView) d.a(view, R.id.count_down_time_tv);
            if (tPTextView != null) {
                i10 = R.id.count_down_tips_tv;
                TextView textView = (TextView) d.a(view, R.id.count_down_tips_tv);
                if (textView != null) {
                    i10 = R.id.count_down_title_tv;
                    TextView textView2 = (TextView) d.a(view, R.id.count_down_title_tv);
                    if (textView2 != null) {
                        return new g0((ConstraintLayout) view, tPCircleCountDownView, tPTextView, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static g0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static g0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_bandwidth_switch_count_down, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81986a;
    }
}
