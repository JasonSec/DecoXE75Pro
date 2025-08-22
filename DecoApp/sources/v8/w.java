package v8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.design.card.TPConstraintCardView;
import t1.c;
import t1.d;

public final class w implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f52539a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f52540b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f52541c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f52542d;

    private w(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull TextView textView) {
        this.f52539a = tPConstraintCardView;
        this.f52540b = imageView;
        this.f52541c = imageView2;
        this.f52542d = textView;
    }

    @NonNull
    public static w a(@NonNull View view) {
        int i10 = c.e.item_shortcut_iv;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            i10 = c.e.item_shortcut_loading;
            ImageView imageView2 = (ImageView) d.a(view, i10);
            if (imageView2 != null) {
                i10 = c.e.item_shortcut_name_tv;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    return new w((TPConstraintCardView) view, imageView, imageView2, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static w c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static w d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_item_smart_action_main, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f52539a;
    }
}
