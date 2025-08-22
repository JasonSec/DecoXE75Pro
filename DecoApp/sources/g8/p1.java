package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class p1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f47501a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f47502b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f47503c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final MaterialCardView f47504d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f47505e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextView f47506f;

    private p1(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull Button button, @NonNull MaterialCardView materialCardView, @NonNull RecyclerView recyclerView, @NonNull TPTextView tPTextView) {
        this.f47501a = constraintLayout;
        this.f47502b = textView;
        this.f47503c = button;
        this.f47504d = materialCardView;
        this.f47505e = recyclerView;
        this.f47506f = tPTextView;
    }

    @NonNull
    public static p1 a(@NonNull View view) {
        int i10 = c.d.client_rebind_content;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.d.client_rebind_done;
            Button button = (Button) d.a(view, i10);
            if (button != null) {
                i10 = c.d.client_rebind_list_cv;
                MaterialCardView materialCardView = (MaterialCardView) d.a(view, i10);
                if (materialCardView != null) {
                    i10 = c.d.client_rebind_list_rv;
                    RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
                    if (recyclerView != null) {
                        i10 = c.d.client_rebind_title;
                        TPTextView tPTextView = (TPTextView) d.a(view, i10);
                        if (tPTextView != null) {
                            return new p1((ConstraintLayout) view, textView, button, materialCardView, recyclerView, tPTextView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static p1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static p1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.sheet_parent_control_client_rebind, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f47501a;
    }
}
