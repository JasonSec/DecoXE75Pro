package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class l5 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f83395a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f83396b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Group f83397c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f83398d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f83399e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f83400f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextField f83401g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextField f83402h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final LinearLayout f83403i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final NestedScrollView f83404j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPConstraintCardView f83405k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final Group f83406l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f83407m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f83408n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f83409o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f83410p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TPConstraintCardView f83411q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final Group f83412r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TextView f83413s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final ImageView f83414t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TextView f83415u;

    private l5(@NonNull LinearLayout linearLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull Group group, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TextView textView2, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2, @NonNull LinearLayout linearLayout2, @NonNull NestedScrollView nestedScrollView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull Group group2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull Group group3, @NonNull TextView textView7, @NonNull ImageView imageView2, @NonNull TextView textView8) {
        this.f83395a = linearLayout;
        this.f83396b = tPConstraintCardView;
        this.f83397c = group;
        this.f83398d = textView;
        this.f83399e = imageView;
        this.f83400f = textView2;
        this.f83401g = tPTextField;
        this.f83402h = tPTextField2;
        this.f83403i = linearLayout2;
        this.f83404j = nestedScrollView;
        this.f83405k = tPConstraintCardView2;
        this.f83406l = group2;
        this.f83407m = textView3;
        this.f83408n = textView4;
        this.f83409o = textView5;
        this.f83410p = textView6;
        this.f83411q = tPConstraintCardView3;
        this.f83412r = group3;
        this.f83413s = textView7;
        this.f83414t = imageView2;
        this.f83415u = textView8;
    }

    @NonNull
    public static l5 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.download_bandwidth_manually;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.download_bandwidth_manually);
        if (tPConstraintCardView != null) {
            i10 = R.id.download_bandwidth_min_group;
            Group group = (Group) d.a(view2, R.id.download_bandwidth_min_group);
            if (group != null) {
                i10 = R.id.download_bandwidth_min_tip_tv;
                TextView textView = (TextView) d.a(view2, R.id.download_bandwidth_min_tip_tv);
                if (textView != null) {
                    i10 = R.id.download_bandwidth_warming;
                    ImageView imageView = (ImageView) d.a(view2, R.id.download_bandwidth_warming);
                    if (imageView != null) {
                        i10 = R.id.download_speed_test_tip;
                        TextView textView2 = (TextView) d.a(view2, R.id.download_speed_test_tip);
                        if (textView2 != null) {
                            i10 = R.id.manually_download;
                            TPTextField tPTextField = (TPTextField) d.a(view2, R.id.manually_download);
                            if (tPTextField != null) {
                                i10 = R.id.manually_upload;
                                TPTextField tPTextField2 = (TPTextField) d.a(view2, R.id.manually_upload);
                                if (tPTextField2 != null) {
                                    LinearLayout linearLayout = (LinearLayout) view2;
                                    i10 = R.id.qos_avira_bandwidth_set;
                                    NestedScrollView nestedScrollView = (NestedScrollView) d.a(view2, R.id.qos_avira_bandwidth_set);
                                    if (nestedScrollView != null) {
                                        i10 = R.id.speed_test_ccv;
                                        TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.speed_test_ccv);
                                        if (tPConstraintCardView2 != null) {
                                            i10 = R.id.speed_test_group;
                                            Group group2 = (Group) d.a(view2, R.id.speed_test_group);
                                            if (group2 != null) {
                                                i10 = R.id.speed_test_tips_tv;
                                                TextView textView3 = (TextView) d.a(view2, R.id.speed_test_tips_tv);
                                                if (textView3 != null) {
                                                    i10 = R.id.speed_test_tv;
                                                    TextView textView4 = (TextView) d.a(view2, R.id.speed_test_tv);
                                                    if (textView4 != null) {
                                                        i10 = R.id.total_bandwidth_set_tv;
                                                        TextView textView5 = (TextView) d.a(view2, R.id.total_bandwidth_set_tv);
                                                        if (textView5 != null) {
                                                            i10 = R.id.total_bandwidth_tip_tv;
                                                            TextView textView6 = (TextView) d.a(view2, R.id.total_bandwidth_tip_tv);
                                                            if (textView6 != null) {
                                                                i10 = R.id.upload_bandwidth_manually;
                                                                TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.upload_bandwidth_manually);
                                                                if (tPConstraintCardView3 != null) {
                                                                    i10 = R.id.upload_bandwidth_min_group;
                                                                    Group group3 = (Group) d.a(view2, R.id.upload_bandwidth_min_group);
                                                                    if (group3 != null) {
                                                                        i10 = R.id.upload_bandwidth_min_tip_tv;
                                                                        TextView textView7 = (TextView) d.a(view2, R.id.upload_bandwidth_min_tip_tv);
                                                                        if (textView7 != null) {
                                                                            i10 = R.id.upload_bandwidth_warming;
                                                                            ImageView imageView2 = (ImageView) d.a(view2, R.id.upload_bandwidth_warming);
                                                                            if (imageView2 != null) {
                                                                                i10 = R.id.upload_speed_test_tip;
                                                                                TextView textView8 = (TextView) d.a(view2, R.id.upload_speed_test_tip);
                                                                                if (textView8 != null) {
                                                                                    return new l5(linearLayout, tPConstraintCardView, group, textView, imageView, textView2, tPTextField, tPTextField2, linearLayout, nestedScrollView, tPConstraintCardView2, group2, textView3, textView4, textView5, textView6, tPConstraintCardView3, group3, textView7, imageView2, textView8);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static l5 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static l5 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_qos_bandwidth_set, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f83395a;
    }
}
