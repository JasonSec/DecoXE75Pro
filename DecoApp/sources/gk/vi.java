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

public final class vi implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85976a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextViewDrawable f85977b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextViewDrawable f85978c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f85979d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Button f85980e;

    private vi(@NonNull ConstraintLayout constraintLayout, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TextView textView, @NonNull Button button) {
        this.f85976a = constraintLayout;
        this.f85977b = tPTextViewDrawable;
        this.f85978c = tPTextViewDrawable2;
        this.f85979d = textView;
        this.f85980e = button;
    }

    @NonNull
    public static vi a(@NonNull View view) {
        int i10 = R.id.bandwidth_240_tip1;
        TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, R.id.bandwidth_240_tip1);
        if (tPTextViewDrawable != null) {
            i10 = R.id.bandwidth_240_tip2;
            TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view, R.id.bandwidth_240_tip2);
            if (tPTextViewDrawable2 != null) {
                i10 = R.id.bandwidth_240_title;
                TextView textView = (TextView) d.a(view, R.id.bandwidth_240_title);
                if (textView != null) {
                    i10 = R.id.ok_btn;
                    Button button = (Button) d.a(view, R.id.ok_btn);
                    if (button != null) {
                        return new vi((ConstraintLayout) view, tPTextViewDrawable, tPTextViewDrawable2, textView, button);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static vi c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static vi d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_bandwidth_240, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85976a;
    }
}
