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

public final class pg implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84446a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f84447b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f84448c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f84449d;

    private pg(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TextView textView2) {
        this.f84446a = constraintLayout;
        this.f84447b = textView;
        this.f84448c = imageView;
        this.f84449d = textView2;
    }

    @NonNull
    public static pg a(@NonNull View view) {
        int i10 = R.id.mode_content_tv;
        TextView textView = (TextView) d.a(view, R.id.mode_content_tv);
        if (textView != null) {
            i10 = R.id.mode_iv;
            ImageView imageView = (ImageView) d.a(view, R.id.mode_iv);
            if (imageView != null) {
                i10 = R.id.mode_title_tv;
                TextView textView2 = (TextView) d.a(view, R.id.mode_title_tv);
                if (textView2 != null) {
                    return new pg((ConstraintLayout) view, textView, imageView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static pg c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static pg d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_qos_avira_mode, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84446a;
    }
}
