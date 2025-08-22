package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import org.libpag.PAGView;
import t1.c;
import t1.d;

public final class uc implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85702a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f85703b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final PAGView f85704c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPUnderlineButton f85705d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final g f85706e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ConstraintLayout f85707f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f85708g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextView f85709h;

    private uc(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull PAGView pAGView, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull g gVar, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView, @NonNull TPTextView tPTextView) {
        this.f85702a = constraintLayout;
        this.f85703b = button;
        this.f85704c = pAGView;
        this.f85705d = tPUnderlineButton;
        this.f85706e = gVar;
        this.f85707f = constraintLayout2;
        this.f85708g = textView;
        this.f85709h = tPTextView;
    }

    @NonNull
    public static uc a(@NonNull View view) {
        int i10 = R.id.btn_begin;
        Button button = (Button) d.a(view, R.id.btn_begin);
        if (button != null) {
            i10 = R.id.guide_pag;
            PAGView pAGView = (PAGView) d.a(view, R.id.guide_pag);
            if (pAGView != null) {
                i10 = R.id.link_tv;
                TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, R.id.link_tv);
                if (tPUnderlineButton != null) {
                    i10 = R.id.network_top_bar;
                    View a10 = d.a(view, R.id.network_top_bar);
                    if (a10 != null) {
                        g a11 = g.a(a10);
                        ConstraintLayout constraintLayout = (ConstraintLayout) view;
                        i10 = R.id.tip_tv;
                        TextView textView = (TextView) d.a(view, R.id.tip_tv);
                        if (textView != null) {
                            i10 = R.id.title_tv;
                            TPTextView tPTextView = (TPTextView) d.a(view, R.id.title_tv);
                            if (tPTextView != null) {
                                return new uc(constraintLayout, button, pAGView, tPUnderlineButton, a11, constraintLayout, textView, tPTextView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static uc c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static uc d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_network_none, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85702a;
    }
}
