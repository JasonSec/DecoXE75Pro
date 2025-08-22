package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ae implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f80523a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f80524b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f80525c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f80526d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f80527e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final wj f80528f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f80529g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final RecyclerView f80530h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f80531i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f80532j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f80533k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPConstraintCardView f80534l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f80535m;

    private ae(@NonNull LinearLayout linearLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull wj wjVar, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull RecyclerView recyclerView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TextView textView6) {
        this.f80523a = linearLayout;
        this.f80524b = tPConstraintCardView;
        this.f80525c = recyclerView;
        this.f80526d = textView;
        this.f80527e = textView2;
        this.f80528f = wjVar;
        this.f80529g = tPConstraintCardView2;
        this.f80530h = recyclerView2;
        this.f80531i = textView3;
        this.f80532j = textView4;
        this.f80533k = textView5;
        this.f80534l = tPConstraintCardView3;
        this.f80535m = textView6;
    }

    @NonNull
    public static ae a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.new_smart_device_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.new_smart_device_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.new_smart_device_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view2, R.id.new_smart_device_rv);
            if (recyclerView != null) {
                i10 = R.id.new_smart_device_tip;
                TextView textView = (TextView) d.a(view2, R.id.new_smart_device_tip);
                if (textView != null) {
                    i10 = R.id.new_smart_device_title;
                    TextView textView2 = (TextView) d.a(view2, R.id.new_smart_device_title);
                    if (textView2 != null) {
                        i10 = R.id.shortcut_automation_card;
                        View a10 = d.a(view2, R.id.shortcut_automation_card);
                        if (a10 != null) {
                            wj a11 = wj.a(a10);
                            i10 = R.id.smart_device_alert_card;
                            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.smart_device_alert_card);
                            if (tPConstraintCardView2 != null) {
                                i10 = R.id.smart_device_alert_rv;
                                RecyclerView recyclerView2 = (RecyclerView) d.a(view2, R.id.smart_device_alert_rv);
                                if (recyclerView2 != null) {
                                    i10 = R.id.smart_device_alert_tip;
                                    TextView textView3 = (TextView) d.a(view2, R.id.smart_device_alert_tip);
                                    if (textView3 != null) {
                                        i10 = R.id.smart_device_alert_title;
                                        TextView textView4 = (TextView) d.a(view2, R.id.smart_device_alert_title);
                                        if (textView4 != null) {
                                            i10 = R.id.smart_device_tip;
                                            TextView textView5 = (TextView) d.a(view2, R.id.smart_device_tip);
                                            if (textView5 != null) {
                                                i10 = R.id.smart_total_card;
                                                TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.smart_total_card);
                                                if (tPConstraintCardView3 != null) {
                                                    i10 = R.id.tv_title_smart_statistics;
                                                    TextView textView6 = (TextView) d.a(view2, R.id.tv_title_smart_statistics);
                                                    if (textView6 != null) {
                                                        return new ae((LinearLayout) view2, tPConstraintCardView, recyclerView, textView, textView2, a11, tPConstraintCardView2, recyclerView2, textView3, textView4, textView5, tPConstraintCardView3, textView6);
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
    public static ae c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ae d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_tm_smart, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f80523a;
    }
}
