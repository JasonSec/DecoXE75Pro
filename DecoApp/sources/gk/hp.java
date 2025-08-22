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

public final class hp implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f82494a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f82495b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f82496c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f82497d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextView f82498e;

    private hp(@NonNull NestedScrollView nestedScrollView, @NonNull Button button, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TPTextView tPTextView) {
        this.f82494a = nestedScrollView;
        this.f82495b = button;
        this.f82496c = textView;
        this.f82497d = imageView;
        this.f82498e = tPTextView;
    }

    @NonNull
    public static hp a(@NonNull View view) {
        int i10 = R.id.btn_done;
        Button button = (Button) d.a(view, R.id.btn_done);
        if (button != null) {
            i10 = R.id.guide_content;
            TextView textView = (TextView) d.a(view, R.id.guide_content);
            if (textView != null) {
                i10 = R.id.guide_image;
                ImageView imageView = (ImageView) d.a(view, R.id.guide_image);
                if (imageView != null) {
                    i10 = R.id.guide_title;
                    TPTextView tPTextView = (TPTextView) d.a(view, R.id.guide_title);
                    if (tPTextView != null) {
                        return new hp((NestedScrollView) view, button, textView, imageView, tPTextView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static hp c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static hp d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_identify_each_deco, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f82494a;
    }
}
