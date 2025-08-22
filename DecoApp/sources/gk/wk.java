package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class wk implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f86207a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f86208b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f86209c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f86210d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f86211e;

    private wk(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.f86207a = linearLayout;
        this.f86208b = imageView;
        this.f86209c = textView;
        this.f86210d = textView2;
        this.f86211e = textView3;
    }

    @NonNull
    public static wk a(@NonNull View view) {
        int i10 = R.id.new_device_iv;
        ImageView imageView = (ImageView) d.a(view, R.id.new_device_iv);
        if (imageView != null) {
            i10 = R.id.new_device_mac_tv;
            TextView textView = (TextView) d.a(view, R.id.new_device_mac_tv);
            if (textView != null) {
                i10 = R.id.new_device_name_tv;
                TextView textView2 = (TextView) d.a(view, R.id.new_device_name_tv);
                if (textView2 != null) {
                    i10 = R.id.new_device_tv;
                    TextView textView3 = (TextView) d.a(view, R.id.new_device_tv);
                    if (textView3 != null) {
                        return new wk((LinearLayout) view, imageView, textView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static wk c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static wk d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_new_device_joined, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f86207a;
    }
}
