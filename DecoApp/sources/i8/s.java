package i8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.indicator.TPLoadingIndicator;
import t1.c;
import t1.d;

public final class s implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48126a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f48127b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f48128c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPUnderlineButton f48129d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPUnderlineButton f48130e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f48131f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f48132g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPUnderlineButton f48133h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f48134i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final Group f48135j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPLoadingIndicator f48136k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final ConstraintLayout f48137l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f48138m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final ProgressBar f48139n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f48140o;

    private s(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TPUnderlineButton tPUnderlineButton2, @NonNull ImageView imageView3, @NonNull TextView textView, @NonNull TPUnderlineButton tPUnderlineButton3, @NonNull TextView textView2, @NonNull Group group, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView3, @NonNull ProgressBar progressBar, @NonNull TextView textView4) {
        this.f48126a = constraintLayout;
        this.f48127b = imageView;
        this.f48128c = imageView2;
        this.f48129d = tPUnderlineButton;
        this.f48130e = tPUnderlineButton2;
        this.f48131f = imageView3;
        this.f48132g = textView;
        this.f48133h = tPUnderlineButton3;
        this.f48134i = textView2;
        this.f48135j = group;
        this.f48136k = tPLoadingIndicator;
        this.f48137l = constraintLayout2;
        this.f48138m = textView3;
        this.f48139n = progressBar;
        this.f48140o = textView4;
    }

    @NonNull
    public static s a(@NonNull View view) {
        View view2 = view;
        int i10 = c.C0331c.avatar_iv;
        ImageView imageView = (ImageView) d.a(view2, i10);
        if (imageView != null) {
            i10 = c.C0331c.avatar_status_iv;
            ImageView imageView2 = (ImageView) d.a(view2, i10);
            if (imageView2 != null) {
                i10 = c.C0331c.btn_adjust_time;
                TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view2, i10);
                if (tPUnderlineButton != null) {
                    i10 = c.C0331c.btn_device_lock_unlock;
                    TPUnderlineButton tPUnderlineButton2 = (TPUnderlineButton) d.a(view2, i10);
                    if (tPUnderlineButton2 != null) {
                        i10 = c.C0331c.btn_edit;
                        ImageView imageView3 = (ImageView) d.a(view2, i10);
                        if (imageView3 != null) {
                            i10 = c.C0331c.btn_profile_remove;
                            TextView textView = (TextView) d.a(view2, i10);
                            if (textView != null) {
                                i10 = c.C0331c.btn_request_location;
                                TPUnderlineButton tPUnderlineButton3 = (TPUnderlineButton) d.a(view2, i10);
                                if (tPUnderlineButton3 != null) {
                                    i10 = c.C0331c.editing_tv;
                                    TextView textView2 = (TextView) d.a(view2, i10);
                                    if (textView2 != null) {
                                        i10 = c.C0331c.group_editing;
                                        Group group = (Group) d.a(view2, i10);
                                        if (group != null) {
                                            i10 = c.C0331c.indicator;
                                            TPLoadingIndicator tPLoadingIndicator = (TPLoadingIndicator) d.a(view2, i10);
                                            if (tPLoadingIndicator != null) {
                                                i10 = c.C0331c.profile_info_view;
                                                ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, i10);
                                                if (constraintLayout != null) {
                                                    i10 = c.C0331c.status_tv;
                                                    TextView textView3 = (TextView) d.a(view2, i10);
                                                    if (textView3 != null) {
                                                        i10 = c.C0331c.time_usage_bar;
                                                        ProgressBar progressBar = (ProgressBar) d.a(view2, i10);
                                                        if (progressBar != null) {
                                                            i10 = c.C0331c.title;
                                                            TextView textView4 = (TextView) d.a(view2, i10);
                                                            if (textView4 != null) {
                                                                return new s((ConstraintLayout) view2, imageView, imageView2, tPUnderlineButton, tPUnderlineButton2, imageView3, textView, tPUnderlineButton3, textView2, group, tPLoadingIndicator, constraintLayout, textView3, progressBar, textView4);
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
    public static s c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static s d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.sheet_kid_profile_manage, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48126a;
    }
}
