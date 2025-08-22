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
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class cl implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81083a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextView f81084b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Button f81085c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f81086d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f81087e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final NestedScrollView f81088f;

    private cl(@NonNull ConstraintLayout constraintLayout, @NonNull TPTextView tPTextView, @NonNull Button button, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull NestedScrollView nestedScrollView) {
        this.f81083a = constraintLayout;
        this.f81084b = tPTextView;
        this.f81085c = button;
        this.f81086d = recyclerView;
        this.f81087e = textView;
        this.f81088f = nestedScrollView;
    }

    @NonNull
    public static cl a(@NonNull View view) {
        int i10 = R.id.detail_title_tv;
        TPTextView tPTextView = (TPTextView) d.a(view, R.id.detail_title_tv);
        if (tPTextView != null) {
            i10 = R.id.done_btn;
            Button button = (Button) d.a(view, R.id.done_btn);
            if (button != null) {
                i10 = R.id.mounting_detail_rv;
                RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.mounting_detail_rv);
                if (recyclerView != null) {
                    i10 = R.id.note_tv;
                    TextView textView = (TextView) d.a(view, R.id.note_tv);
                    if (textView != null) {
                        i10 = R.id.scroll_view;
                        NestedScrollView nestedScrollView = (NestedScrollView) d.a(view, R.id.scroll_view);
                        if (nestedScrollView != null) {
                            return new cl((ConstraintLayout) view, tPTextView, button, recyclerView, textView, nestedScrollView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static cl c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static cl d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_poe_mounting_detail, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81083a;
    }
}
