package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class tk implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final RelativeLayout f85516a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RelativeLayout f85517b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f85518c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f85519d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f85520e;

    private tk(@NonNull RelativeLayout relativeLayout, @NonNull RelativeLayout relativeLayout2, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f85516a = relativeLayout;
        this.f85517b = relativeLayout2;
        this.f85518c = imageView;
        this.f85519d = textView;
        this.f85520e = textView2;
    }

    @NonNull
    public static tk a(@NonNull View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view;
        int i10 = R.id.time_spent_icon;
        ImageView imageView = (ImageView) d.a(view, R.id.time_spent_icon);
        if (imageView != null) {
            i10 = R.id.time_spent_owner_name;
            TextView textView = (TextView) d.a(view, R.id.time_spent_owner_name);
            if (textView != null) {
                i10 = R.id.time_spent_time_tv_new;
                TextView textView2 = (TextView) d.a(view, R.id.time_spent_time_tv_new);
                if (textView2 != null) {
                    return new tk(relativeLayout, relativeLayout, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static tk c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static tk d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_monthly_report_spend_online, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public RelativeLayout getRoot() {
        return this.f85516a;
    }
}
