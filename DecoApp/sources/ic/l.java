package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.text.TPTextView;
import com.tplink.design.topbar.TPMaterialToolBar;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.ui.pingTest.view.FlowViewGroup;
import com.tplink.lib.networktoolsbox.ui.pingTest.view.PingTestShowView;
import t1.c;
import t1.d;

public final class l implements c {
    @NonNull
    public final TextView A;
    @NonNull
    public final TextView B;
    @NonNull
    public final TextView C;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f66509a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Layer f66510b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Layer f66511c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Layer f66512d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Layer f66513e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final MaterialDivider f66514f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final MaterialDivider f66515g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextView f66516h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f66517i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final Group f66518j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPConstraintCardView f66519k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final FlowViewGroup f66520l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPConstraintCardView f66521m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final Group f66522n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPConstraintCardView f66523o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final FlowViewGroup f66524p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TPTextView f66525q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final ConstraintLayout f66526r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final PingTestShowView f66527s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final PingTestShowView f66528t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TPMaterialToolBar f66529u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TextView f66530v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final TextView f66531w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final TextView f66532x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final TextView f66533y;
    @NonNull

    /* renamed from: z  reason: collision with root package name */
    public final TextView f66534z;

    private l(@NonNull NestedScrollView nestedScrollView, @NonNull Layer layer, @NonNull Layer layer2, @NonNull Layer layer3, @NonNull Layer layer4, @NonNull MaterialDivider materialDivider, @NonNull MaterialDivider materialDivider2, @NonNull TPTextView tPTextView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull Group group, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull FlowViewGroup flowViewGroup, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull Group group2, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull FlowViewGroup flowViewGroup2, @NonNull TPTextView tPTextView2, @NonNull ConstraintLayout constraintLayout, @NonNull PingTestShowView pingTestShowView, @NonNull PingTestShowView pingTestShowView2, @NonNull TPMaterialToolBar tPMaterialToolBar, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TextView textView8) {
        this.f66509a = nestedScrollView;
        this.f66510b = layer;
        this.f66511c = layer2;
        this.f66512d = layer3;
        this.f66513e = layer4;
        this.f66514f = materialDivider;
        this.f66515g = materialDivider2;
        this.f66516h = tPTextView;
        this.f66517i = tPConstraintCardView;
        this.f66518j = group;
        this.f66519k = tPConstraintCardView2;
        this.f66520l = flowViewGroup;
        this.f66521m = tPConstraintCardView3;
        this.f66522n = group2;
        this.f66523o = tPConstraintCardView4;
        this.f66524p = flowViewGroup2;
        this.f66525q = tPTextView2;
        this.f66526r = constraintLayout;
        this.f66527s = pingTestShowView;
        this.f66528t = pingTestShowView2;
        this.f66529u = tPMaterialToolBar;
        this.f66530v = textView;
        this.f66531w = textView2;
        this.f66532x = textView3;
        this.f66533y = textView4;
        this.f66534z = textView5;
        this.A = textView6;
        this.B = textView7;
        this.C = textView8;
    }

    @NonNull
    public static l a(@NonNull View view) {
        View view2 = view;
        int i10 = c.i.cl_average_ipv6_ping;
        Layer layer = (Layer) d.a(view2, i10);
        if (layer != null) {
            i10 = c.i.cl_average_ping;
            Layer layer2 = (Layer) d.a(view2, i10);
            if (layer2 != null) {
                i10 = c.i.cl_ipv6_packet_lost;
                Layer layer3 = (Layer) d.a(view2, i10);
                if (layer3 != null) {
                    i10 = c.i.cl_packet_lost;
                    Layer layer4 = (Layer) d.a(view2, i10);
                    if (layer4 != null) {
                        i10 = c.i.divider_average_ipv6_ping;
                        MaterialDivider materialDivider = (MaterialDivider) d.a(view2, i10);
                        if (materialDivider != null) {
                            i10 = c.i.divider_average_ping;
                            MaterialDivider materialDivider2 = (MaterialDivider) d.a(view2, i10);
                            if (materialDivider2 != null) {
                                i10 = c.i.ip_title;
                                TPTextView tPTextView = (TPTextView) d.a(view2, i10);
                                if (tPTextView != null) {
                                    i10 = c.i.ipv4_chart_cv;
                                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, i10);
                                    if (tPConstraintCardView != null) {
                                        i10 = c.i.ipv4_group;
                                        Group group = (Group) d.a(view2, i10);
                                        if (group != null) {
                                            i10 = c.i.ipv4_packet_cv;
                                            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, i10);
                                            if (tPConstraintCardView2 != null) {
                                                i10 = c.i.ipv4_tag_flow_view;
                                                FlowViewGroup flowViewGroup = (FlowViewGroup) d.a(view2, i10);
                                                if (flowViewGroup != null) {
                                                    i10 = c.i.ipv6_chart_cv;
                                                    TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, i10);
                                                    if (tPConstraintCardView3 != null) {
                                                        i10 = c.i.ipv6_group;
                                                        Group group2 = (Group) d.a(view2, i10);
                                                        if (group2 != null) {
                                                            i10 = c.i.ipv6_packet_cv;
                                                            TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view2, i10);
                                                            if (tPConstraintCardView4 != null) {
                                                                i10 = c.i.ipv6_tag_flow_view;
                                                                FlowViewGroup flowViewGroup2 = (FlowViewGroup) d.a(view2, i10);
                                                                if (flowViewGroup2 != null) {
                                                                    i10 = c.i.ipv6_title;
                                                                    TPTextView tPTextView2 = (TPTextView) d.a(view2, i10);
                                                                    if (tPTextView2 != null) {
                                                                        i10 = c.i.root_view;
                                                                        ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, i10);
                                                                        if (constraintLayout != null) {
                                                                            i10 = c.i.showIPv6View;
                                                                            PingTestShowView pingTestShowView = (PingTestShowView) d.a(view2, i10);
                                                                            if (pingTestShowView != null) {
                                                                                i10 = c.i.showView;
                                                                                PingTestShowView pingTestShowView2 = (PingTestShowView) d.a(view2, i10);
                                                                                if (pingTestShowView2 != null) {
                                                                                    i10 = c.i.toolbar;
                                                                                    TPMaterialToolBar tPMaterialToolBar = (TPMaterialToolBar) d.a(view2, i10);
                                                                                    if (tPMaterialToolBar != null) {
                                                                                        i10 = c.i.tv_average_ipv6_ping_content;
                                                                                        TextView textView = (TextView) d.a(view2, i10);
                                                                                        if (textView != null) {
                                                                                            i10 = c.i.tv_average_ipv6_ping_title;
                                                                                            TextView textView2 = (TextView) d.a(view2, i10);
                                                                                            if (textView2 != null) {
                                                                                                i10 = c.i.tv_average_ping_content;
                                                                                                TextView textView3 = (TextView) d.a(view2, i10);
                                                                                                if (textView3 != null) {
                                                                                                    i10 = c.i.tv_average_ping_title;
                                                                                                    TextView textView4 = (TextView) d.a(view2, i10);
                                                                                                    if (textView4 != null) {
                                                                                                        i10 = c.i.tv_ipv6_packet_lost_content;
                                                                                                        TextView textView5 = (TextView) d.a(view2, i10);
                                                                                                        if (textView5 != null) {
                                                                                                            i10 = c.i.tv_ipv6_packet_lost_title;
                                                                                                            TextView textView6 = (TextView) d.a(view2, i10);
                                                                                                            if (textView6 != null) {
                                                                                                                i10 = c.i.tv_packet_lost_content;
                                                                                                                TextView textView7 = (TextView) d.a(view2, i10);
                                                                                                                if (textView7 != null) {
                                                                                                                    i10 = c.i.tv_packet_lost_title;
                                                                                                                    TextView textView8 = (TextView) d.a(view2, i10);
                                                                                                                    if (textView8 != null) {
                                                                                                                        return new l((NestedScrollView) view2, layer, layer2, layer3, layer4, materialDivider, materialDivider2, tPTextView, tPConstraintCardView, group, tPConstraintCardView2, flowViewGroup, tPConstraintCardView3, group2, tPConstraintCardView4, flowViewGroup2, tPTextView2, constraintLayout, pingTestShowView, pingTestShowView2, tPMaterialToolBar, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static l c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static l d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_activity_ping_situation, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f66509a;
    }
}
