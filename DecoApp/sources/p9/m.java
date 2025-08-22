package p9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.indicator.TPLoadingIndicator;
import t1.c;
import t1.d;

public final class m implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f51490a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f51491b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f51492c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPLoadingIndicator f51493d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f51494e;

    private m(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull TextView textView) {
        this.f51490a = tPConstraintCardView;
        this.f51491b = imageView;
        this.f51492c = imageView2;
        this.f51493d = tPLoadingIndicator;
        this.f51494e = textView;
    }

    @NonNull
    public static m a(@NonNull View view) {
        int i10 = c.C0358c.shortcut_edit_icon_iv;
        ImageView imageView = (ImageView) d.a(view, i10);
        if (imageView != null) {
            i10 = c.C0358c.shortcut_icon_iv;
            ImageView imageView2 = (ImageView) d.a(view, i10);
            if (imageView2 != null) {
                i10 = c.C0358c.shortcut_loading;
                TPLoadingIndicator tPLoadingIndicator = (TPLoadingIndicator) d.a(view, i10);
                if (tPLoadingIndicator != null) {
                    i10 = c.C0358c.shortcut_name_tv;
                    TextView textView = (TextView) d.a(view, i10);
                    if (textView != null) {
                        return new m((TPConstraintCardView) view, imageView, imageView2, tPLoadingIndicator, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static m c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static m d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_iot_item_smart_shortcut_main, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f51490a;
    }
}
