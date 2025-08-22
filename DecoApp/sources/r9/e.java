package r9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.subscription.c;
import t1.c;
import t1.d;

public final class e implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f51870a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f51871b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f51872c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f51873d;

    private e(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TextView textView2) {
        this.f51870a = linearLayout;
        this.f51871b = textView;
        this.f51872c = imageView;
        this.f51873d = textView2;
    }

    @NonNull
    public static e a(@NonNull View view) {
        int i10 = c.d.billing_result_introduce_content;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.d.billing_result_introduce_iv;
            ImageView imageView = (ImageView) d.a(view, i10);
            if (imageView != null) {
                i10 = c.d.billing_result_introduce_title;
                TextView textView2 = (TextView) d.a(view, i10);
                if (textView2 != null) {
                    return new e((LinearLayout) view, textView, imageView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static e c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static e d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.fragment_billing_result_introduce, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f51870a;
    }
}
