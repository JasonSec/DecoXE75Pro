package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class u5 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85627a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPBlankView f85628b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f85629c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f85630d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPUnderlineButton f85631e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final g f85632f;

    private u5(@NonNull ConstraintLayout constraintLayout, @NonNull TPBlankView tPBlankView, @NonNull TextView textView, @NonNull RecyclerView recyclerView, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull g gVar) {
        this.f85627a = constraintLayout;
        this.f85628b = tPBlankView;
        this.f85629c = textView;
        this.f85630d = recyclerView;
        this.f85631e = tPUnderlineButton;
        this.f85632f = gVar;
    }

    @NonNull
    public static u5 a(@NonNull View view) {
        int i10 = R.id.empty_tv;
        TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.empty_tv);
        if (tPBlankView != null) {
            i10 = R.id.local_managers_disable_hint;
            TextView textView = (TextView) d.a(view, R.id.local_managers_disable_hint);
            if (textView != null) {
                i10 = R.id.static_routes_rv;
                RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.static_routes_rv);
                if (recyclerView != null) {
                    i10 = R.id.system_routes_tv;
                    TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.system_routes_tv);
                    if (tPUnderlineButton != null) {
                        i10 = R.id.toolbar;
                        View a10 = d.a(view, R.id.toolbar);
                        if (a10 != null) {
                            return new u5((ConstraintLayout) view, tPBlankView, textView, recyclerView, tPUnderlineButton, g.a(a10));
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static u5 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static u5 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_route_static, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85627a;
    }
}
