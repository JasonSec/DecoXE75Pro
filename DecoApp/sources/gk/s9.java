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
import org.libpag.PAGView;
import t1.c;
import t1.d;

public final class s9 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85233a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPIndeterminateProgressButton f85234b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f85235c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f85236d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f85237e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextView f85238f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Group f85239g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final PAGView f85240h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f85241i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f85242j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final Group f85243k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final g f85244l;

    private s9(@NonNull ConstraintLayout constraintLayout, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TPTextView tPTextView, @NonNull Group group, @NonNull PAGView pAGView, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull Group group2, @NonNull g gVar) {
        this.f85233a = constraintLayout;
        this.f85234b = tPIndeterminateProgressButton;
        this.f85235c = textView;
        this.f85236d = textView2;
        this.f85237e = textView3;
        this.f85238f = tPTextView;
        this.f85239g = group;
        this.f85240h = pAGView;
        this.f85241i = textView4;
        this.f85242j = textView5;
        this.f85243k = group2;
        this.f85244l = gVar;
    }

    @NonNull
    public static s9 a(@NonNull View view) {
        int i10 = R.id.easy_mesh_guide_btn;
        TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view, R.id.easy_mesh_guide_btn);
        if (tPIndeterminateProgressButton != null) {
            i10 = R.id.easy_mesh_guide_tip_1_tv;
            TextView textView = (TextView) d.a(view, R.id.easy_mesh_guide_tip_1_tv);
            if (textView != null) {
                i10 = R.id.easy_mesh_guide_tip_2_tv;
                TextView textView2 = (TextView) d.a(view, R.id.easy_mesh_guide_tip_2_tv);
                if (textView2 != null) {
                    i10 = R.id.easy_mesh_guide_tip_3_tv;
                    TextView textView3 = (TextView) d.a(view, R.id.easy_mesh_guide_tip_3_tv);
                    if (textView3 != null) {
                        i10 = R.id.easy_mesh_guide_title_tv;
                        TPTextView tPTextView = (TPTextView) d.a(view, R.id.easy_mesh_guide_title_tv);
                        if (tPTextView != null) {
                            i10 = R.id.guide_group;
                            Group group = (Group) d.a(view, R.id.guide_group);
                            if (group != null) {
                                i10 = R.id.pag_view;
                                PAGView pAGView = (PAGView) d.a(view, R.id.pag_view);
                                if (pAGView != null) {
                                    i10 = R.id.preparing_setup_tips;
                                    TextView textView4 = (TextView) d.a(view, R.id.preparing_setup_tips);
                                    if (textView4 != null) {
                                        i10 = R.id.preparing_setup_title;
                                        TextView textView5 = (TextView) d.a(view, R.id.preparing_setup_title);
                                        if (textView5 != null) {
                                            i10 = R.id.setup_group;
                                            Group group2 = (Group) d.a(view, R.id.setup_group);
                                            if (group2 != null) {
                                                i10 = R.id.toolbar;
                                                View a10 = d.a(view, R.id.toolbar);
                                                if (a10 != null) {
                                                    return new s9((ConstraintLayout) view, tPIndeterminateProgressButton, textView, textView2, textView3, tPTextView, group, pAGView, textView4, textView5, group2, g.a(a10));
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
    public static s9 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static s9 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_easy_mesh_preparing_setup, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85233a;
    }
}
