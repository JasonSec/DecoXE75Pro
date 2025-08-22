package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class m0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83617a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f83618b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f83619c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f83620d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ek f83621e;

    private m0(@NonNull ConstraintLayout constraintLayout, @NonNull TPBlankView tPBlankView, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull ek ekVar) {
        this.f83617a = constraintLayout;
        this.f83618b = tPBlankView;
        this.f83619c = recyclerView;
        this.f83620d = textView;
        this.f83621e = ekVar;
    }

    @NonNull
    public static m0 a(@NonNull View view) {
        int i10 = R.id.call_forwarding_empty_tv;
        TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.call_forwarding_empty_tv);
        if (tPBlankView != null) {
            i10 = R.id.call_forwarding_list_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.call_forwarding_list_rv);
            if (recyclerView != null) {
                i10 = R.id.call_forwarding_tips_tv;
                TextView textView = (TextView) d.a(view, R.id.call_forwarding_tips_tv);
                if (textView != null) {
                    i10 = R.id.manager_tip_layout;
                    View a10 = d.a(view, R.id.manager_tip_layout);
                    if (a10 != null) {
                        return new m0((ConstraintLayout) view, tPBlankView, recyclerView, textView, ek.a(a10));
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static m0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static m0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_call_forwarding, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83617a;
    }
}
