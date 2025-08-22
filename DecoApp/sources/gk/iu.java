package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class iu implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82758a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final View f82759b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final View f82760c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final View f82761d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f82762e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f82763f;

    private iu(@NonNull ConstraintLayout constraintLayout, @NonNull View view, @NonNull View view2, @NonNull View view3, @NonNull TextView textView, @NonNull ImageView imageView) {
        this.f82758a = constraintLayout;
        this.f82759b = view;
        this.f82760c = view2;
        this.f82761d = view3;
        this.f82762e = textView;
        this.f82763f = imageView;
    }

    @NonNull
    public static iu a(@NonNull View view) {
        int i10 = R.id.barrier1;
        View a10 = d.a(view, R.id.barrier1);
        if (a10 != null) {
            i10 = R.id.barrier2;
            View a11 = d.a(view, R.id.barrier2);
            if (a11 != null) {
                i10 = R.id.barrier3;
                View a12 = d.a(view, R.id.barrier3);
                if (a12 != null) {
                    i10 = R.id.current_tv;
                    TextView textView = (TextView) d.a(view, R.id.current_tv);
                    if (textView != null) {
                        i10 = R.id.replace_deco_iv;
                        ImageView imageView = (ImageView) d.a(view, R.id.replace_deco_iv);
                        if (imageView != null) {
                            return new iu((ConstraintLayout) view, a10, a11, a12, textView, imageView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static iu c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static iu d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.view_stub_fast_switch_need, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82758a;
    }
}
