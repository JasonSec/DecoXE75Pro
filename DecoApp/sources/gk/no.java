package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class no implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83952a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f83953b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f83954c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextView f83955d;

    private no(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TextView textView, @NonNull TPTextView tPTextView) {
        this.f83952a = constraintLayout;
        this.f83953b = button;
        this.f83954c = textView;
        this.f83955d = tPTextView;
    }

    @NonNull
    public static no a(@NonNull View view) {
        int i10 = R.id.easy_mesh_guide_btn;
        Button button = (Button) d.a(view, R.id.easy_mesh_guide_btn);
        if (button != null) {
            i10 = R.id.easy_mesh_guide_tip;
            TextView textView = (TextView) d.a(view, R.id.easy_mesh_guide_tip);
            if (textView != null) {
                i10 = R.id.easy_mesh_guide_title;
                TPTextView tPTextView = (TPTextView) d.a(view, R.id.easy_mesh_guide_title);
                if (tPTextView != null) {
                    return new no((ConstraintLayout) view, button, textView, tPTextView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static no c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static no d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_easy_mesh_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83952a;
    }
}
