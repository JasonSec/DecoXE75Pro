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

public final class ju implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83061a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final View f83062b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f83063c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f83064d;

    private ju(@NonNull ConstraintLayout constraintLayout, @NonNull View view, @NonNull TextView textView, @NonNull ImageView imageView) {
        this.f83061a = constraintLayout;
        this.f83062b = view;
        this.f83063c = textView;
        this.f83064d = imageView;
    }

    @NonNull
    public static ju a(@NonNull View view) {
        int i10 = R.id.barrier1;
        View a10 = d.a(view, R.id.barrier1);
        if (a10 != null) {
            i10 = R.id.current_tv;
            TextView textView = (TextView) d.a(view, R.id.current_tv);
            if (textView != null) {
                i10 = R.id.replace_deco_iv;
                ImageView imageView = (ImageView) d.a(view, R.id.replace_deco_iv);
                if (imageView != null) {
                    return new ju((ConstraintLayout) view, a10, textView, imageView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ju c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ju d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.view_stub_fast_switch_need_no_internet, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83061a;
    }
}
