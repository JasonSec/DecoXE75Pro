package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.text.TPTextView;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class l9 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83429a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f83430b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextViewDrawable f83431c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextViewDrawable f83432d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextViewDrawable f83433e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextViewDrawable f83434f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextView f83435g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f83436h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTextViewDrawable f83437i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTextViewDrawable f83438j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f83439k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final Button f83440l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final ImageView f83441m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final ConstraintLayout f83442n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final Button f83443o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final g f83444p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final Button f83445q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final Group f83446r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final NestedScrollView f83447s;

    private l9(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TPTextViewDrawable tPTextViewDrawable3, @NonNull TPTextViewDrawable tPTextViewDrawable4, @NonNull TPTextView tPTextView, @NonNull TextView textView2, @NonNull TPTextViewDrawable tPTextViewDrawable5, @NonNull TPTextViewDrawable tPTextViewDrawable6, @NonNull TextView textView3, @NonNull Button button, @NonNull ImageView imageView, @NonNull ConstraintLayout constraintLayout2, @NonNull Button button2, @NonNull g gVar, @NonNull Button button3, @NonNull Group group, @NonNull NestedScrollView nestedScrollView) {
        this.f83429a = constraintLayout;
        this.f83430b = textView;
        this.f83431c = tPTextViewDrawable;
        this.f83432d = tPTextViewDrawable2;
        this.f83433e = tPTextViewDrawable3;
        this.f83434f = tPTextViewDrawable4;
        this.f83435g = tPTextView;
        this.f83436h = textView2;
        this.f83437i = tPTextViewDrawable5;
        this.f83438j = tPTextViewDrawable6;
        this.f83439k = textView3;
        this.f83440l = button;
        this.f83441m = imageView;
        this.f83442n = constraintLayout2;
        this.f83443o = button2;
        this.f83444p = gVar;
        this.f83445q = button3;
        this.f83446r = group;
        this.f83447s = nestedScrollView;
    }

    @NonNull
    public static l9 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.easy_mesh_fail_subtitle;
        TextView textView = (TextView) d.a(view2, R.id.easy_mesh_fail_subtitle);
        if (textView != null) {
            i10 = R.id.easy_mesh_fail_tip1;
            TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view2, R.id.easy_mesh_fail_tip1);
            if (tPTextViewDrawable != null) {
                i10 = R.id.easy_mesh_fail_tip2;
                TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view2, R.id.easy_mesh_fail_tip2);
                if (tPTextViewDrawable2 != null) {
                    i10 = R.id.easy_mesh_fail_tip3;
                    TPTextViewDrawable tPTextViewDrawable3 = (TPTextViewDrawable) d.a(view2, R.id.easy_mesh_fail_tip3);
                    if (tPTextViewDrawable3 != null) {
                        i10 = R.id.easy_mesh_fail_tip4;
                        TPTextViewDrawable tPTextViewDrawable4 = (TPTextViewDrawable) d.a(view2, R.id.easy_mesh_fail_tip4);
                        if (tPTextViewDrawable4 != null) {
                            i10 = R.id.easy_mesh_fail_title;
                            TPTextView tPTextView = (TPTextView) d.a(view2, R.id.easy_mesh_fail_title);
                            if (tPTextView != null) {
                                i10 = R.id.easy_mesh_not_support_subtitle;
                                TextView textView2 = (TextView) d.a(view2, R.id.easy_mesh_not_support_subtitle);
                                if (textView2 != null) {
                                    i10 = R.id.easy_mesh_not_support_tip1;
                                    TPTextViewDrawable tPTextViewDrawable5 = (TPTextViewDrawable) d.a(view2, R.id.easy_mesh_not_support_tip1);
                                    if (tPTextViewDrawable5 != null) {
                                        i10 = R.id.easy_mesh_not_support_tip2;
                                        TPTextViewDrawable tPTextViewDrawable6 = (TPTextViewDrawable) d.a(view2, R.id.easy_mesh_not_support_tip2);
                                        if (tPTextViewDrawable6 != null) {
                                            i10 = R.id.easy_mesh_not_support_title;
                                            TextView textView3 = (TextView) d.a(view2, R.id.easy_mesh_not_support_title);
                                            if (textView3 != null) {
                                                i10 = R.id.exit_btn;
                                                Button button = (Button) d.a(view2, R.id.exit_btn);
                                                if (button != null) {
                                                    i10 = R.id.not_found_device_iv;
                                                    ImageView imageView = (ImageView) d.a(view2, R.id.not_found_device_iv);
                                                    if (imageView != null) {
                                                        i10 = R.id.not_support_easy_mesh_view;
                                                        ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, R.id.not_support_easy_mesh_view);
                                                        if (constraintLayout != null) {
                                                            i10 = R.id.retry_btn;
                                                            Button button2 = (Button) d.a(view2, R.id.retry_btn);
                                                            if (button2 != null) {
                                                                i10 = R.id.toolbar;
                                                                View a10 = d.a(view2, R.id.toolbar);
                                                                if (a10 != null) {
                                                                    g a11 = g.a(a10);
                                                                    i10 = R.id.try_again_btn;
                                                                    Button button3 = (Button) d.a(view2, R.id.try_again_btn);
                                                                    if (button3 != null) {
                                                                        i10 = R.id.wps_fail_group;
                                                                        Group group = (Group) d.a(view2, R.id.wps_fail_group);
                                                                        if (group != null) {
                                                                            i10 = R.id.wps_fail_view;
                                                                            NestedScrollView nestedScrollView = (NestedScrollView) d.a(view2, R.id.wps_fail_view);
                                                                            if (nestedScrollView != null) {
                                                                                return new l9((ConstraintLayout) view2, textView, tPTextViewDrawable, tPTextViewDrawable2, tPTextViewDrawable3, tPTextViewDrawable4, tPTextView, textView2, tPTextViewDrawable5, tPTextViewDrawable6, textView3, button, imageView, constraintLayout, button2, a11, button3, group, nestedScrollView);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static l9 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static l9 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_easy_mesh_access_failed, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83429a;
    }
}
