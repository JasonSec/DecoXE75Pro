package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class xr implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86493a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f86494b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f86495c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final MaterialDivider f86496d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f86497e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f86498f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final NestedScrollView f86499g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f86500h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTextView f86501i;

    private xr(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull MaterialDivider materialDivider, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull NestedScrollView nestedScrollView, @NonNull TextView textView2, @NonNull TPTextView tPTextView) {
        this.f86493a = constraintLayout;
        this.f86494b = button;
        this.f86495c = tPConstraintCardView;
        this.f86496d = materialDivider;
        this.f86497e = recyclerView;
        this.f86498f = textView;
        this.f86499g = nestedScrollView;
        this.f86500h = textView2;
        this.f86501i = tPTextView;
    }

    @NonNull
    public static xr a(@NonNull View view) {
        int i10 = R.id.qos_done_bt;
        Button button = (Button) d.a(view, R.id.qos_done_bt);
        if (button != null) {
            i10 = R.id.qos_mode_ccv;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.qos_mode_ccv);
            if (tPConstraintCardView != null) {
                i10 = R.id.qos_mode_divider;
                MaterialDivider materialDivider = (MaterialDivider) d.a(view, R.id.qos_mode_divider);
                if (materialDivider != null) {
                    i10 = R.id.qos_mode_rv;
                    RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.qos_mode_rv);
                    if (recyclerView != null) {
                        i10 = R.id.qos_mode_tips_tv;
                        TextView textView = (TextView) d.a(view, R.id.qos_mode_tips_tv);
                        if (textView != null) {
                            i10 = R.id.scroll_view;
                            NestedScrollView nestedScrollView = (NestedScrollView) d.a(view, R.id.scroll_view);
                            if (nestedScrollView != null) {
                                i10 = R.id.set_mode_tip_tv;
                                TextView textView2 = (TextView) d.a(view, R.id.set_mode_tip_tv);
                                if (textView2 != null) {
                                    i10 = R.id.set_mode_title;
                                    TPTextView tPTextView = (TPTextView) d.a(view, R.id.set_mode_title);
                                    if (tPTextView != null) {
                                        return new xr((ConstraintLayout) view, button, tPConstraintCardView, materialDivider, recyclerView, textView, nestedScrollView, textView2, tPTextView);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static xr c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static xr d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_qos_mode_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86493a;
    }
}
