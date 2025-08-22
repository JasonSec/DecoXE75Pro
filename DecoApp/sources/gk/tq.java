package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class tq implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f85547a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f85548b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f85549c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f85550d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Button f85551e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextView f85552f;

    private tq(@NonNull NestedScrollView nestedScrollView, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull Button button, @NonNull TPTextView tPTextView) {
        this.f85547a = nestedScrollView;
        this.f85548b = imageView;
        this.f85549c = textView;
        this.f85550d = textView2;
        this.f85551e = button;
        this.f85552f = tPTextView;
    }

    @NonNull
    public static tq a(@NonNull View view) {
        int i10 = R.id.guide_cv;
        ImageView imageView = (ImageView) d.a(view, R.id.guide_cv);
        if (imageView != null) {
            i10 = R.id.guide_description1;
            TextView textView = (TextView) d.a(view, R.id.guide_description1);
            if (textView != null) {
                i10 = R.id.guide_description2;
                TextView textView2 = (TextView) d.a(view, R.id.guide_description2);
                if (textView2 != null) {
                    i10 = R.id.guide_done;
                    Button button = (Button) d.a(view, R.id.guide_done);
                    if (button != null) {
                        i10 = R.id.guide_title_tv;
                        TPTextView tPTextView = (TPTextView) d.a(view, R.id.guide_title_tv);
                        if (tPTextView != null) {
                            return new tq((NestedScrollView) view, imageView, textView, textView2, button, tPTextView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static tq c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static tq d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_network_mlo_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f85547a;
    }
}
