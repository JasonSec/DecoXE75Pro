package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextField;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ur implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f85786a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f85787b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f85788c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Group f85789d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f85790e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f85791f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f85792g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextField f85793h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTextField f85794i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final NestedScrollView f85795j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTextView f85796k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPConstraintCardView f85797l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final Group f85798m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f85799n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f85800o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f85801p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f85802q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TPConstraintCardView f85803r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final Group f85804s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TextView f85805t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final ImageView f85806u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TextView f85807v;

    private ur(@NonNull NestedScrollView nestedScrollView, @NonNull Button button, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull Group group, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TextView textView2, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2, @NonNull NestedScrollView nestedScrollView2, @NonNull TPTextView tPTextView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull Group group2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull Group group3, @NonNull TextView textView7, @NonNull ImageView imageView2, @NonNull TextView textView8) {
        this.f85786a = nestedScrollView;
        this.f85787b = button;
        this.f85788c = tPConstraintCardView;
        this.f85789d = group;
        this.f85790e = textView;
        this.f85791f = imageView;
        this.f85792g = textView2;
        this.f85793h = tPTextField;
        this.f85794i = tPTextField2;
        this.f85795j = nestedScrollView2;
        this.f85796k = tPTextView;
        this.f85797l = tPConstraintCardView2;
        this.f85798m = group2;
        this.f85799n = textView3;
        this.f85800o = textView4;
        this.f85801p = textView5;
        this.f85802q = textView6;
        this.f85803r = tPConstraintCardView3;
        this.f85804s = group3;
        this.f85805t = textView7;
        this.f85806u = imageView2;
        this.f85807v = textView8;
    }

    @NonNull
    public static ur a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.bandwidth_bt;
        Button button = (Button) d.a(view2, R.id.bandwidth_bt);
        if (button != null) {
            i10 = R.id.download_bandwidth_manually;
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
                                        NestedScrollView nestedScrollView = (NestedScrollView) view2;
                                        i10 = R.id.set_bandwidth_title;
                                        TPTextView tPTextView = (TPTextView) d.a(view2, R.id.set_bandwidth_title);
                                        if (tPTextView != null) {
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
                                                                                        return new ur(nestedScrollView, button, tPConstraintCardView, group, textView, imageView, textView2, tPTextField, tPTextField2, nestedScrollView, tPTextView, tPConstraintCardView2, group2, textView3, textView4, textView5, textView6, tPConstraintCardView3, group3, textView7, imageView2, textView8);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ur c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ur d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_qos_bandwidth, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f85786a;
    }
}
