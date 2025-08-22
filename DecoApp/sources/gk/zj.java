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

public final class zj implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final RelativeLayout f86913a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f86914b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f86915c;

    private zj(@NonNull RelativeLayout relativeLayout, @NonNull ImageView imageView, @NonNull TextView textView) {
        this.f86913a = relativeLayout;
        this.f86914b = imageView;
        this.f86915c = textView;
    }

    @NonNull
    public static zj a(@NonNull View view) {
        int i10 = R.id.image_device;
        ImageView imageView = (ImageView) d.a(view, R.id.image_device);
        if (imageView != null) {
            i10 = R.id.tv_device;
            TextView textView = (TextView) d.a(view, R.id.tv_device);
            if (textView != null) {
                return new zj((RelativeLayout) view, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static zj c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static zj d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_item_deco_introduce, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public RelativeLayout getRoot() {
        return this.f86913a;
    }
}
