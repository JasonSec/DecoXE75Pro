package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class cd implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81008a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f81009b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ConstraintLayout f81010c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final LinearProgressIndicator f81011d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f81012e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f81013f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ConstraintLayout f81014g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f81015h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f81016i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final MaterialDivider f81017j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final MaterialDivider f81018k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final Button f81019l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final Group f81020m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f81021n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final ConstraintLayout f81022o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f81023p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f81024q;

    private cd(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull ConstraintLayout constraintLayout2, @NonNull LinearProgressIndicator linearProgressIndicator, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull ConstraintLayout constraintLayout3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull MaterialDivider materialDivider, @NonNull MaterialDivider materialDivider2, @NonNull Button button, @NonNull Group group, @NonNull TextView textView6, @NonNull ConstraintLayout constraintLayout4, @NonNull TextView textView7, @NonNull TextView textView8) {
        this.f81008a = constraintLayout;
        this.f81009b = textView;
        this.f81010c = constraintLayout2;
        this.f81011d = linearProgressIndicator;
        this.f81012e = textView2;
        this.f81013f = textView3;
        this.f81014g = constraintLayout3;
        this.f81015h = textView4;
        this.f81016i = textView5;
        this.f81017j = materialDivider;
        this.f81018k = materialDivider2;
        this.f81019l = button;
        this.f81020m = group;
        this.f81021n = textView6;
        this.f81022o = constraintLayout4;
        this.f81023p = textView7;
        this.f81024q = textView8;
    }

    @NonNull
    public static cd a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.client_number_tv;
        TextView textView = (TextView) d.a(view2, R.id.client_number_tv);
        if (textView != null) {
            i10 = R.id.data_usage_cl;
            ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, R.id.data_usage_cl);
            if (constraintLayout != null) {
                i10 = R.id.data_usage_indicator;
                LinearProgressIndicator linearProgressIndicator = (LinearProgressIndicator) d.a(view2, R.id.data_usage_indicator);
                if (linearProgressIndicator != null) {
                    i10 = R.id.data_usage_tv;
                    TextView textView2 = (TextView) d.a(view2, R.id.data_usage_tv);
                    if (textView2 != null) {
                        i10 = R.id.data_use_num_tv;
                        TextView textView3 = (TextView) d.a(view2, R.id.data_use_num_tv);
                        if (textView3 != null) {
                            i10 = R.id.download_cl;
                            ConstraintLayout constraintLayout2 = (ConstraintLayout) d.a(view2, R.id.download_cl);
                            if (constraintLayout2 != null) {
                                i10 = R.id.download_speed_tv;
                                TextView textView4 = (TextView) d.a(view2, R.id.download_speed_tv);
                                if (textView4 != null) {
                                    i10 = R.id.download_tv;
                                    TextView textView5 = (TextView) d.a(view2, R.id.download_tv);
                                    if (textView5 != null) {
                                        i10 = R.id.network_title_divider;
                                        MaterialDivider materialDivider = (MaterialDivider) d.a(view2, R.id.network_title_divider);
                                        if (materialDivider != null) {
                                            i10 = R.id.network_unstable_connection_divider;
                                            MaterialDivider materialDivider2 = (MaterialDivider) d.a(view2, R.id.network_unstable_connection_divider);
                                            if (materialDivider2 != null) {
                                                i10 = R.id.speed_diagnose_btn;
                                                Button button = (Button) d.a(view2, R.id.speed_diagnose_btn);
                                                if (button != null) {
                                                    i10 = R.id.speed_diagnose_group;
                                                    Group group = (Group) d.a(view2, R.id.speed_diagnose_group);
                                                    if (group != null) {
                                                        i10 = R.id.speed_diagnose_tv;
                                                        TextView textView6 = (TextView) d.a(view2, R.id.speed_diagnose_tv);
                                                        if (textView6 != null) {
                                                            i10 = R.id.upload_cl;
                                                            ConstraintLayout constraintLayout3 = (ConstraintLayout) d.a(view2, R.id.upload_cl);
                                                            if (constraintLayout3 != null) {
                                                                i10 = R.id.upload_speed_tv;
                                                                TextView textView7 = (TextView) d.a(view2, R.id.upload_speed_tv);
                                                                if (textView7 != null) {
                                                                    i10 = R.id.upload_tv;
                                                                    TextView textView8 = (TextView) d.a(view2, R.id.upload_tv);
                                                                    if (textView8 != null) {
                                                                        return new cd((ConstraintLayout) view2, textView, constraintLayout, linearProgressIndicator, textView2, textView3, constraintLayout2, textView4, textView5, materialDivider, materialDivider2, button, group, textView6, constraintLayout3, textView7, textView8);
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
    public static cd c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static cd d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_network_speed, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81008a;
    }
}
