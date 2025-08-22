package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.text.TPTextView;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class oo implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84250a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f84251b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextViewDrawable f84252c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextViewDrawable f84253d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextView f84254e;

    private oo(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TPTextView tPTextView) {
        this.f84250a = constraintLayout;
        this.f84251b = button;
        this.f84252c = tPTextViewDrawable;
        this.f84253d = tPTextViewDrawable2;
        this.f84254e = tPTextView;
    }

    @NonNull
    public static oo a(@NonNull View view) {
        int i10 = R.id.easy_mesh_guide_btn;
        Button button = (Button) d.a(view, R.id.easy_mesh_guide_btn);
        if (button != null) {
            i10 = R.id.easy_mesh_guide_tip1;
            TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, R.id.easy_mesh_guide_tip1);
            if (tPTextViewDrawable != null) {
                i10 = R.id.easy_mesh_guide_tip2;
                TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view, R.id.easy_mesh_guide_tip2);
                if (tPTextViewDrawable2 != null) {
                    i10 = R.id.easy_mesh_guide_title;
                    TPTextView tPTextView = (TPTextView) d.a(view, R.id.easy_mesh_guide_title);
                    if (tPTextView != null) {
                        return new oo((ConstraintLayout) view, button, tPTextViewDrawable, tPTextViewDrawable2, tPTextView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static oo c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static oo d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_easy_mesh_link_device_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84250a;
    }
}
