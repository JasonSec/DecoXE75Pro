package k8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class o implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48571a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f48572b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f48573c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f48574d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextView f48575e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPListSectionView f48576f;

    private o(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull TPTextView tPTextView, @NonNull TPListSectionView tPListSectionView) {
        this.f48571a = constraintLayout;
        this.f48572b = button;
        this.f48573c = recyclerView;
        this.f48574d = textView;
        this.f48575e = tPTextView;
        this.f48576f = tPListSectionView;
    }

    @NonNull
    public static o a(@NonNull View view) {
        int i10 = c.C0337c.btn_next;
        Button button = (Button) d.a(view, i10);
        if (button != null) {
            i10 = c.C0337c.scene_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
            if (recyclerView != null) {
                i10 = c.C0337c.scene_select_content;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    i10 = c.C0337c.scene_select_title;
                    TPTextView tPTextView = (TPTextView) d.a(view, i10);
                    if (tPTextView != null) {
                        i10 = c.C0337c.scene_subtitle;
                        TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, i10);
                        if (tPListSectionView != null) {
                            return new o((ConstraintLayout) view, button, recyclerView, textView, tPTextView, tPListSectionView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static o c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static o d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.fragment_qos_scene_select, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48571a;
    }
}
