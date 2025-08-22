package k8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class l implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48529a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPIndeterminateProgressButton f48530b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f48531c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f48532d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f48533e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextView f48534f;

    private l(@NonNull ConstraintLayout constraintLayout, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull RecyclerView recyclerView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TPTextView tPTextView) {
        this.f48529a = constraintLayout;
        this.f48530b = tPIndeterminateProgressButton;
        this.f48531c = recyclerView;
        this.f48532d = tPConstraintCardView;
        this.f48533e = textView;
        this.f48534f = tPTextView;
    }

    @NonNull
    public static l a(@NonNull View view) {
        int i10 = c.C0337c.btn_complete;
        TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view, i10);
        if (tPIndeterminateProgressButton != null) {
            i10 = c.C0337c.scene_mode_list;
            RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
            if (recyclerView != null) {
                i10 = c.C0337c.scene_mode_list_card;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
                if (tPConstraintCardView != null) {
                    i10 = c.C0337c.total_bandwidth_content;
                    TextView textView = (TextView) d.a(view, i10);
                    if (textView != null) {
                        i10 = c.C0337c.total_bandwidth_title;
                        TPTextView tPTextView = (TPTextView) d.a(view, i10);
                        if (tPTextView != null) {
                            return new l((ConstraintLayout) view, tPIndeterminateProgressButton, recyclerView, tPConstraintCardView, textView, tPTextView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static l c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static l d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.fragment_dpi_qos_scene_priority, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48529a;
    }
}
