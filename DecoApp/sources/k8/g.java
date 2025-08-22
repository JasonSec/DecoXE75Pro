package k8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class g implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48438a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPIndeterminateProgressButton f48439b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f48440c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextView f48441d;

    private g(@NonNull ConstraintLayout constraintLayout, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull RecyclerView recyclerView, @NonNull TPTextView tPTextView) {
        this.f48438a = constraintLayout;
        this.f48439b = tPIndeterminateProgressButton;
        this.f48440c = recyclerView;
        this.f48441d = tPTextView;
    }

    @NonNull
    public static g a(@NonNull View view) {
        int i10 = c.C0337c.btn_add;
        TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view, i10);
        if (tPIndeterminateProgressButton != null) {
            i10 = c.C0337c.client_list_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
            if (recyclerView != null) {
                i10 = c.C0337c.title;
                TPTextView tPTextView = (TPTextView) d.a(view, i10);
                if (tPTextView != null) {
                    return new g((ConstraintLayout) view, tPIndeterminateProgressButton, recyclerView, tPTextView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static g c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static g d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.fragment_dpi_qos_client_init, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48438a;
    }
}
