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
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class po implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84502a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f84503b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f84504c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f84505d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextView f84506e;

    private po(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TPTextView tPTextView) {
        this.f84502a = constraintLayout;
        this.f84503b = button;
        this.f84504c = imageView;
        this.f84505d = textView;
        this.f84506e = tPTextView;
    }

    @NonNull
    public static po a(@NonNull View view) {
        int i10 = R.id.easy_mesh_guide_btn;
        Button button = (Button) d.a(view, R.id.easy_mesh_guide_btn);
        if (button != null) {
            i10 = R.id.easy_mesh_guide_iv;
            ImageView imageView = (ImageView) d.a(view, R.id.easy_mesh_guide_iv);
            if (imageView != null) {
                i10 = R.id.easy_mesh_guide_tip;
                TextView textView = (TextView) d.a(view, R.id.easy_mesh_guide_tip);
                if (textView != null) {
                    i10 = R.id.easy_mesh_guide_title;
                    TPTextView tPTextView = (TPTextView) d.a(view, R.id.easy_mesh_guide_title);
                    if (tPTextView != null) {
                        return new po((ConstraintLayout) view, button, imageView, textView, tPTextView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static po c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static po d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_easy_mesh_wired_connect_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84502a;
    }
}
