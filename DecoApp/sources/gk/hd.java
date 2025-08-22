package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.widget.TPDanceProgressBar;
import org.libpag.PAGView;
import t1.c;
import t1.d;

public final class hd implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82404a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPIndeterminateProgressButton f82405b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f82406c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f82407d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextView f82408e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f82409f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final PAGView f82410g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPDanceProgressBar f82411h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final View f82412i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final Group f82413j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f82414k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final g f82415l;

    private hd(@NonNull ConstraintLayout constraintLayout, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TPTextView tPTextView, @NonNull TextView textView3, @NonNull PAGView pAGView, @NonNull TPDanceProgressBar tPDanceProgressBar, @NonNull View view, @NonNull Group group, @NonNull TextView textView4, @NonNull g gVar) {
        this.f82404a = constraintLayout;
        this.f82405b = tPIndeterminateProgressButton;
        this.f82406c = textView;
        this.f82407d = textView2;
        this.f82408e = tPTextView;
        this.f82409f = textView3;
        this.f82410g = pAGView;
        this.f82411h = tPDanceProgressBar;
        this.f82412i = view;
        this.f82413j = group;
        this.f82414k = textView4;
        this.f82415l = gVar;
    }

    @NonNull
    public static hd a(@NonNull View view) {
        int i10 = R.id.bind_btn;
        TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view, R.id.bind_btn);
        if (tPIndeterminateProgressButton != null) {
            i10 = R.id.isp_note_tv;
            TextView textView = (TextView) d.a(view, R.id.isp_note_tv);
            if (textView != null) {
                i10 = R.id.isp_tv;
                TextView textView2 = (TextView) d.a(view, R.id.isp_tv);
                if (textView2 != null) {
                    i10 = R.id.onboarding_tips;
                    TPTextView tPTextView = (TPTextView) d.a(view, R.id.onboarding_tips);
                    if (tPTextView != null) {
                        i10 = R.id.onboarding_wifi_tips;
                        TextView textView3 = (TextView) d.a(view, R.id.onboarding_wifi_tips);
                        if (textView3 != null) {
                            i10 = R.id.pag_view;
                            PAGView pAGView = (PAGView) d.a(view, R.id.pag_view);
                            if (pAGView != null) {
                                i10 = R.id.progress_bar;
                                TPDanceProgressBar tPDanceProgressBar = (TPDanceProgressBar) d.a(view, R.id.progress_bar);
                                if (tPDanceProgressBar != null) {
                                    i10 = R.id.progress_bar_view;
                                    View a10 = d.a(view, R.id.progress_bar_view);
                                    if (a10 != null) {
                                        i10 = R.id.progress_group;
                                        Group group = (Group) d.a(view, R.id.progress_group);
                                        if (group != null) {
                                            i10 = R.id.ssid_tv;
                                            TextView textView4 = (TextView) d.a(view, R.id.ssid_tv);
                                            if (textView4 != null) {
                                                i10 = R.id.toolbar;
                                                View a11 = d.a(view, R.id.toolbar);
                                                if (a11 != null) {
                                                    return new hd((ConstraintLayout) view, tPIndeterminateProgressButton, textView, textView2, tPTextView, textView3, pAGView, tPDanceProgressBar, a10, group, textView4, g.a(a11));
                                                }
                                            }
                                        }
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
    public static hd c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static hd d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_onboarding_optimize_pag_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82404a;
    }
}
