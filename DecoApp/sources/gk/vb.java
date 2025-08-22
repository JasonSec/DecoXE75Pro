package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class vb implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85911a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Barrier f85912b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MaterialCardView f85913c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f85914d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f85915e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Group f85916f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f85917g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f85918h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f85919i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final Group f85920j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final MaterialCardView f85921k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final RecyclerView f85922l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPTextView f85923m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final LinearLayout f85924n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final ImageView f85925o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPUnderlineButton f85926p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final g f85927q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final Button f85928r;

    private vb(@NonNull ConstraintLayout constraintLayout, @NonNull Barrier barrier, @NonNull MaterialCardView materialCardView, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull Group group, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull Group group2, @NonNull MaterialCardView materialCardView2, @NonNull RecyclerView recyclerView2, @NonNull TPTextView tPTextView, @NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull g gVar, @NonNull Button button) {
        this.f85911a = constraintLayout;
        this.f85912b = barrier;
        this.f85913c = materialCardView;
        this.f85914d = recyclerView;
        this.f85915e = textView;
        this.f85916f = group;
        this.f85917g = textView2;
        this.f85918h = textView3;
        this.f85919i = textView4;
        this.f85920j = group2;
        this.f85921k = materialCardView2;
        this.f85922l = recyclerView2;
        this.f85923m = tPTextView;
        this.f85924n = linearLayout;
        this.f85925o = imageView;
        this.f85926p = tPUnderlineButton;
        this.f85927q = gVar;
        this.f85928r = button;
    }

    @NonNull
    public static vb a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.add_device_fail_note;
        Barrier barrier = (Barrier) d.a(view2, R.id.add_device_fail_note);
        if (barrier != null) {
            i10 = R.id.add_fail_cv;
            MaterialCardView materialCardView = (MaterialCardView) d.a(view2, R.id.add_fail_cv);
            if (materialCardView != null) {
                i10 = R.id.add_fail_rv;
                RecyclerView recyclerView = (RecyclerView) d.a(view2, R.id.add_fail_rv);
                if (recyclerView != null) {
                    i10 = R.id.add_multi_device_fail_note;
                    TextView textView = (TextView) d.a(view2, R.id.add_multi_device_fail_note);
                    if (textView != null) {
                        i10 = R.id.add_multi_group;
                        Group group = (Group) d.a(view2, R.id.add_multi_group);
                        if (group != null) {
                            i10 = R.id.add_single_device_fail_note;
                            TextView textView2 = (TextView) d.a(view2, R.id.add_single_device_fail_note);
                            if (textView2 != null) {
                                i10 = R.id.add_single_device_fail_note_first;
                                TextView textView3 = (TextView) d.a(view2, R.id.add_single_device_fail_note_first);
                                if (textView3 != null) {
                                    i10 = R.id.add_single_device_fail_note_second;
                                    TextView textView4 = (TextView) d.a(view2, R.id.add_single_device_fail_note_second);
                                    if (textView4 != null) {
                                        i10 = R.id.add_single_group;
                                        Group group2 = (Group) d.a(view2, R.id.add_single_group);
                                        if (group2 != null) {
                                            i10 = R.id.add_success_cv;
                                            MaterialCardView materialCardView2 = (MaterialCardView) d.a(view2, R.id.add_success_cv);
                                            if (materialCardView2 != null) {
                                                i10 = R.id.add_success_rv;
                                                RecyclerView recyclerView2 = (RecyclerView) d.a(view2, R.id.add_success_rv);
                                                if (recyclerView2 != null) {
                                                    i10 = R.id.add_title_tv;
                                                    TPTextView tPTextView = (TPTextView) d.a(view2, R.id.add_title_tv);
                                                    if (tPTextView != null) {
                                                        i10 = R.id.content_image_ll;
                                                        LinearLayout linearLayout = (LinearLayout) d.a(view2, R.id.content_image_ll);
                                                        if (linearLayout != null) {
                                                            i10 = R.id.content_iv;
                                                            ImageView imageView = (ImageView) d.a(view2, R.id.content_iv);
                                                            if (imageView != null) {
                                                                i10 = R.id.help_link_text_button;
                                                                TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view2, R.id.help_link_text_button);
                                                                if (tPUnderlineButton != null) {
                                                                    i10 = R.id.toolbar;
                                                                    View a10 = d.a(view2, R.id.toolbar);
                                                                    if (a10 != null) {
                                                                        g a11 = g.a(a10);
                                                                        i10 = R.id.try_again_btn;
                                                                        Button button = (Button) d.a(view2, R.id.try_again_btn);
                                                                        if (button != null) {
                                                                            return new vb((ConstraintLayout) view2, barrier, materialCardView, recyclerView, textView, group, textView2, textView3, textView4, group2, materialCardView2, recyclerView2, tPTextView, linearLayout, imageView, tPUnderlineButton, a11, button);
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
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static vb c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static vb d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_re_onboarding_add_fail, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85911a;
    }
}
