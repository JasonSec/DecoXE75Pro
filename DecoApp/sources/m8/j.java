package m8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.report.c;
import t1.c;
import t1.d;

public final class j implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f48724a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f48725b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f48726c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f48727d;

    private j(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f48724a = linearLayout;
        this.f48725b = imageView;
        this.f48726c = textView;
        this.f48727d = textView2;
    }

    @NonNull
    public static j a(@NonNull View view) {
        int i10 = c.e.iv_circle_dot;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            i10 = c.e.tv_type_count;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.e.tv_type_name;
                TextView textView2 = (TextView) d.a(view, i10);
                if (textView2 != null) {
                    return new j((LinearLayout) view, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static j c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static j d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.item_homecare_avira_reprot_connected_device_legend, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f48724a;
    }
}
