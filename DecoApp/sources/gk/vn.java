package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class vn implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86005a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f86006b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f86007c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f86008d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f86009e;

    private vn(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TextView textView2) {
        this.f86005a = constraintLayout;
        this.f86006b = button;
        this.f86007c = textView;
        this.f86008d = imageView;
        this.f86009e = textView2;
    }

    @NonNull
    public static vn a(@NonNull View view) {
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
                    TextView textView2 = (TextView) d.a(view, R.id.guide_title);
                    if (textView2 != null) {
                        return new vn((ConstraintLayout) view, button, textView, imageView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static vn c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static vn d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_connect_wireless, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86005a;
    }
}
