package p9;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.smart.smartaction.c;
import com.tplink.design.blank.TPBlankView;
import t1.c;
import t1.d;

public final class p implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f51502a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f51503b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPBlankView f51504c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f51505d;

    private p(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPBlankView tPBlankView, @NonNull Button button2) {
        this.f51502a = constraintLayout;
        this.f51503b = button;
        this.f51504c = tPBlankView;
        this.f51505d = button2;
    }

    @NonNull
    public static p a(@NonNull View view) {
        int i10 = c.C0358c.smart_add_btn;
        Button button = (Button) d.a(view, i10);
        if (button != null) {
            i10 = c.C0358c.smart_blank_view;
            TPBlankView tPBlankView = (TPBlankView) d.a(view, i10);
            if (tPBlankView != null) {
                i10 = c.C0358c.smart_history_btn;
                Button button2 = (Button) d.a(view, i10);
                if (button2 != null) {
                    return new p((ConstraintLayout) view, button, tPBlankView, button2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static p c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static p d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_iot_layout_smart_empty, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f51502a;
    }
}
