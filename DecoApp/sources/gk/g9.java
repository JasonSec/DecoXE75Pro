package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.Group;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class g9 implements c {
    @NonNull
    public final TextView A;
    @NonNull
    public final TextView B;
    @NonNull
    public final TPConstraintCardView C;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f82051a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f82052b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Group f82053c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f82054d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Barrier f82055e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Button f82056f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f82057g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ImageView f82058h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f82059i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f82060j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f82061k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f82062l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final ImageView f82063m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPTextViewDrawable f82064n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f82065o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final Group f82066p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f82067q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TextView f82068r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TextView f82069s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final Group f82070t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TextView f82071u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TextView f82072v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final Group f82073w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final TextView f82074x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final TPConstraintCardView f82075y;
    @NonNull

    /* renamed from: z  reason: collision with root package name */
    public final Group f82076z;

    private g9(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull Group group, @NonNull TextView textView2, @NonNull Barrier barrier, @NonNull Button button, @NonNull TextView textView3, @NonNull ImageView imageView, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull ImageView imageView2, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TextView textView8, @NonNull Group group2, @NonNull TextView textView9, @NonNull TextView textView10, @NonNull TextView textView11, @NonNull Group group3, @NonNull TextView textView12, @NonNull TextView textView13, @NonNull Group group4, @NonNull TextView textView14, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull Group group5, @NonNull TextView textView15, @NonNull TextView textView16, @NonNull TPConstraintCardView tPConstraintCardView3) {
        this.f82051a = tPConstraintCardView;
        this.f82052b = textView;
        this.f82053c = group;
        this.f82054d = textView2;
        this.f82055e = barrier;
        this.f82056f = button;
        this.f82057g = textView3;
        this.f82058h = imageView;
        this.f82059i = textView4;
        this.f82060j = textView5;
        this.f82061k = textView6;
        this.f82062l = textView7;
        this.f82063m = imageView2;
        this.f82064n = tPTextViewDrawable;
        this.f82065o = textView8;
        this.f82066p = group2;
        this.f82067q = textView9;
        this.f82068r = textView10;
        this.f82069s = textView11;
        this.f82070t = group3;
        this.f82071u = textView12;
        this.f82072v = textView13;
        this.f82073w = group4;
        this.f82074x = textView14;
        this.f82075y = tPConstraintCardView2;
        this.f82076z = group5;
        this.A = textView15;
        this.B = textView16;
        this.C = tPConstraintCardView3;
    }

    @NonNull
    public static g9 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.cpu_content;
        TextView textView = (TextView) d.a(view2, R.id.cpu_content);
        if (textView != null) {
            i10 = R.id.cpu_group;
            Group group = (Group) d.a(view2, R.id.cpu_group);
            if (group != null) {
                i10 = R.id.cpu_item;
                TextView textView2 = (TextView) d.a(view2, R.id.cpu_item);
                if (textView2 != null) {
                    i10 = R.id.device_barrier;
                    Barrier barrier = (Barrier) d.a(view2, R.id.device_barrier);
                    if (barrier != null) {
                        i10 = R.id.device_btn;
                        Button button = (Button) d.a(view2, R.id.device_btn);
                        if (button != null) {
                            i10 = R.id.device_firmware_version_tv;
                            TextView textView3 = (TextView) d.a(view2, R.id.device_firmware_version_tv);
                            if (textView3 != null) {
                                i10 = R.id.device_iv;
                                ImageView imageView = (ImageView) d.a(view2, R.id.device_iv);
                                if (imageView != null) {
                                    i10 = R.id.device_mac_tv;
                                    TextView textView4 = (TextView) d.a(view2, R.id.device_mac_tv);
                                    if (textView4 != null) {
                                        i10 = R.id.device_model_tv;
                                        TextView textView5 = (TextView) d.a(view2, R.id.device_model_tv);
                                        if (textView5 != null) {
                                            i10 = R.id.device_name_tv;
                                            TextView textView6 = (TextView) d.a(view2, R.id.device_name_tv);
                                            if (textView6 != null) {
                                                i10 = R.id.device_status_tv;
                                                TextView textView7 = (TextView) d.a(view2, R.id.device_status_tv);
                                                if (textView7 != null) {
                                                    i10 = R.id.device_wifi_off_iv;
                                                    ImageView imageView2 = (ImageView) d.a(view2, R.id.device_wifi_off_iv);
                                                    if (imageView2 != null) {
                                                        i10 = R.id.end_tv;
                                                        TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view2, R.id.end_tv);
                                                        if (tPTextViewDrawable != null) {
                                                            i10 = R.id.last_content;
                                                            TextView textView8 = (TextView) d.a(view2, R.id.last_content);
                                                            if (textView8 != null) {
                                                                i10 = R.id.last_group;
                                                                Group group2 = (Group) d.a(view2, R.id.last_group);
                                                                if (group2 != null) {
                                                                    i10 = R.id.last_item;
                                                                    TextView textView9 = (TextView) d.a(view2, R.id.last_item);
                                                                    if (textView9 != null) {
                                                                        i10 = R.id.main_tag;
                                                                        TextView textView10 = (TextView) d.a(view2, R.id.main_tag);
                                                                        if (textView10 != null) {
                                                                            i10 = R.id.memory_content;
                                                                            TextView textView11 = (TextView) d.a(view2, R.id.memory_content);
                                                                            if (textView11 != null) {
                                                                                i10 = R.id.memory_group;
                                                                                Group group3 = (Group) d.a(view2, R.id.memory_group);
                                                                                if (group3 != null) {
                                                                                    i10 = R.id.memory_item;
                                                                                    TextView textView12 = (TextView) d.a(view2, R.id.memory_item);
                                                                                    if (textView12 != null) {
                                                                                        i10 = R.id.online_content;
                                                                                        TextView textView13 = (TextView) d.a(view2, R.id.online_content);
                                                                                        if (textView13 != null) {
                                                                                            i10 = R.id.online_group;
                                                                                            Group group4 = (Group) d.a(view2, R.id.online_group);
                                                                                            if (group4 != null) {
                                                                                                i10 = R.id.online_item;
                                                                                                TextView textView14 = (TextView) d.a(view2, R.id.online_item);
                                                                                                if (textView14 != null) {
                                                                                                    i10 = R.id.resource_info_cv;
                                                                                                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.resource_info_cv);
                                                                                                    if (tPConstraintCardView != null) {
                                                                                                        i10 = R.id.run_time_group;
                                                                                                        Group group5 = (Group) d.a(view2, R.id.run_time_group);
                                                                                                        if (group5 != null) {
                                                                                                            i10 = R.id.runtime_content;
                                                                                                            TextView textView15 = (TextView) d.a(view2, R.id.runtime_content);
                                                                                                            if (textView15 != null) {
                                                                                                                i10 = R.id.runtime_item;
                                                                                                                TextView textView16 = (TextView) d.a(view2, R.id.runtime_item);
                                                                                                                if (textView16 != null) {
                                                                                                                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) view2;
                                                                                                                    return new g9(tPConstraintCardView2, textView, group, textView2, barrier, button, textView3, imageView, textView4, textView5, textView6, textView7, imageView2, tPTextViewDrawable, textView8, group2, textView9, textView10, textView11, group3, textView12, textView13, group4, textView14, tPConstraintCardView, group5, textView15, textView16, tPConstraintCardView2);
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
    public static g9 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static g9 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_device_info, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f82051a;
    }
}
