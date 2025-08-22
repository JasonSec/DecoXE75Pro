package com.tplink.apps.feature.advanced.more.afc.adapter;

import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.advanced.more.c;
import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.d;
import com.tplink.design.util.accessibility.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.c;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00010B\u0017\u0012\u0006\u00102\u001a\u00020\u000e\u0012\u0006\u00104\u001a\u00020\u000e¢\u0006\u0004\bJ\u0010KJ(\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002J\u0018\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J \u0010\u0015\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u000eH\u0002J\u0018\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000eH\u0016J\u0018\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u000eH\u0016J\b\u0010\u001c\u001a\u00020\u000eH\u0016J\u0010\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u000eH\u0016J\u0016\u0010!\u001a\u00020\t2\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001fJ\u000e\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020\u000eJ\u000e\u0010&\u001a\u00020\t2\u0006\u0010%\u001a\u00020#J\u0006\u0010'\u001a\u00020#J\u0006\u0010(\u001a\u00020#J\u0006\u0010)\u001a\u00020#J\u0006\u0010*\u001a\u00020\u001dJ\u0006\u0010+\u001a\u00020\u000eJ\u0006\u0010,\u001a\u00020\u000eJ\u000e\u0010/\u001a\u00020\t2\u0006\u0010.\u001a\u00020-R\u0014\u00102\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00104\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b3\u00101R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020\u00040\u001f8\u0002X\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00109\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00101R\u0016\u0010<\u001a\u00020\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010>\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u00101R\u0016\u0010?\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\n\u00101R\u0016\u0010B\u001a\u00020#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010C\u001a\u00020#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010AR\u0016\u0010E\u001a\u00020#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bD\u0010AR\u0016\u0010F\u001a\u00020#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010AR\u0016\u0010G\u001a\u00020#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010AR\u0018\u0010I\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010H¨\u0006L"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/afc/adapter/AfcAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/design/list/e;", "holder", "Lcom/tplink/apps/data/advanced/more/afc/model/a;", "afcDevice", "", "labelDescription", "statusDescription", "Lkotlin/d1;", "g", "Landroid/content/Context;", "context", "k", "", "n", "", "l", "w", "res", "Landroid/text/SpannableString;", "i", "Landroid/view/ViewGroup;", "parent", "viewType", "v", "position", "u", "getItemCount", "", "getItemId", "", "afcDevices", "y", "channel", "", "t", "loading", "z", "q", "r", "s", "p", "m", "o", "Lcom/tplink/apps/feature/advanced/more/afc/adapter/AfcAdapter$a;", "listener", "x", "a", "I", "textColorLink", "b", "textColorLinkVariant", "c", "Ljava/util/List;", "afcDeviceItems", "d", "currentEffectChannel", "e", "J", "updateTimeStamp", "f", "successDevices", "failedDevices", "h", "Z", "loadingViews", "noNeedImprove", "j", "network6gOffError", "nonAfcRegionError", "nonAfcChannelError", "Lcom/tplink/apps/feature/advanced/more/afc/adapter/AfcAdapter$a;", "retryListener", "<init>", "(II)V", "more_release"}, k = 1, mv = {1, 7, 1})
public final class AfcAdapter extends RecyclerView.Adapter<e> {

    /* renamed from: n  reason: collision with root package name */
    private static c f29869n;

    /* renamed from: a  reason: collision with root package name */
    private final int f29870a;

    /* renamed from: b  reason: collision with root package name */
    private final int f29871b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final List<com.tplink.apps.data.advanced.more.afc.model.a> f29872c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private int f29873d = -1;

    /* renamed from: e  reason: collision with root package name */
    private long f29874e;

    /* renamed from: f  reason: collision with root package name */
    private int f29875f;

    /* renamed from: g  reason: collision with root package name */
    private int f29876g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f29877h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f29878i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f29879j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f29880k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f29881l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private a f29882m;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/advanced/more/afc/adapter/AfcAdapter$a;", "", "", "deviceId", "Lkotlin/d1;", "a", "more_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(@NotNull String str);
    }

    public AfcAdapter(int i10, int i11) {
        this.f29870a = i10;
        this.f29871b = i11;
    }

    private final void g(e eVar, com.tplink.apps.data.advanced.more.afc.model.a aVar, String str, String str2) {
        Context context = eVar.T().getContext();
        boolean z10 = false;
        if (!q() && !f0.g(str2, context.getString(c.k.talkback_refreshing)) && str2.length() > 0) {
            z10 = true;
        }
        g.g(eVar.T()).r(new AfcAdapter$bindAccessibility$1(aVar, str, str2)).h(new AfcAdapter$bindAccessibility$2(z10, context));
        f0.o(context, "context");
        if (!g.q(context)) {
            eVar.T().getContent().setMovementMethod(com.tplink.apps.extensions.spannable.a.f29779a.I());
        } else if (z10) {
            eVar.T().setOnClickListener(new b(this, aVar));
            g.g(eVar.T()).g();
        } else {
            eVar.T().setOnClickListener((View.OnClickListener) null);
            d g10 = g.g(eVar.T());
            String name = View.class.getName();
            f0.o(name, "View::class.java.name");
            g10.n(name);
        }
    }

    /* access modifiers changed from: private */
    public static final void h(AfcAdapter afcAdapter, com.tplink.apps.data.advanced.more.afc.model.a aVar, View view) {
        if (f29869n == null) {
            f29869n = new sb.c();
        }
        if (!f29869n.b(sb.d.b("com/tplink/apps/feature/advanced/more/afc/adapter/AfcAdapter", "bindAccessibility$lambda$0", new Object[]{view}))) {
            f0.p(afcAdapter, "this$0");
            f0.p(aVar, "$afcDevice");
            afcAdapter.w(aVar);
        }
    }

    private final SpannableString i(Context context, com.tplink.apps.data.advanced.more.afc.model.a aVar, int i10) {
        com.tplink.apps.extensions.spannable.a aVar2 = com.tplink.apps.extensions.spannable.a.f29779a;
        String string = context.getString(c.g.mp_ad_afc_retry);
        f0.o(string, "context.getString(R.string.mp_ad_afc_retry)");
        return aVar2.r(context, i10, string, true, this.f29870a, this.f29871b, new a(this, aVar));
    }

    /* access modifiers changed from: private */
    public static final void j(AfcAdapter afcAdapter, com.tplink.apps.data.advanced.more.afc.model.a aVar, View view) {
        f0.p(afcAdapter, "this$0");
        f0.p(aVar, "$afcDevice");
        afcAdapter.w(aVar);
    }

    private final String k(Context context, com.tplink.apps.data.advanced.more.afc.model.a aVar) {
        String str;
        int s10 = aVar.s();
        String str2 = "";
        if (s10 != -1) {
            switch (s10) {
                case 1002:
                    str2 = context.getString(c.g.mp_ad_afc_error_detail_1, new Object[]{str2});
                    str = "{\n                contex…tail_1, \"\")\n            }";
                    break;
                case 1003:
                case 1006:
                    str2 = context.getString(c.g.mp_ad_afc_error_detail_4, new Object[]{str2});
                    str = "{\n                contex…tail_4, \"\")\n            }";
                    break;
                case 1004:
                    str2 = context.getString(c.g.mp_ad_afc_error_detail_2, new Object[]{str2});
                    str = "{\n                contex…tail_2, \"\")\n            }";
                    break;
                case 1005:
                    str2 = context.getString(c.g.mp_ad_afc_error_detail_3, new Object[]{str2});
                    str = "{\n                contex…tail_3, \"\")\n            }";
                    break;
                case 1007:
                    str2 = context.getString(c.g.mp_ad_afc_error_detail_5, new Object[]{str2});
                    str = "{\n                contex…tail_5, \"\")\n            }";
                    break;
            }
        } else {
            str2 = context.getString(c.g.mp_ad_afc_error_detail_6, new Object[]{str2});
            str = "{\n                contex…tail_6, \"\")\n            }";
        }
        f0.o(str2, str);
        return str2;
    }

    private final CharSequence l(Context context, com.tplink.apps.data.advanced.more.afc.model.a aVar) {
        int i10;
        String str;
        String str2;
        int s10 = aVar.s();
        if (s10 != -1) {
            switch (s10) {
                case 1002:
                    if (!q()) {
                        i10 = c.g.mp_ad_afc_error_detail_1;
                        break;
                    } else {
                        str2 = context.getString(c.g.mp_ad_afc_error_detail_1, new Object[]{""});
                        str = "{\n                    co…_1, \"\")\n                }";
                        break;
                    }
                case 1003:
                case 1006:
                    if (!q()) {
                        i10 = c.g.mp_ad_afc_error_detail_4;
                        break;
                    } else {
                        str2 = context.getString(c.g.mp_ad_afc_error_detail_4, new Object[]{""});
                        str = "{\n                    co…_4, \"\")\n                }";
                        break;
                    }
                case 1004:
                    if (!q()) {
                        i10 = c.g.mp_ad_afc_error_detail_2;
                        break;
                    } else {
                        str2 = context.getString(c.g.mp_ad_afc_error_detail_2, new Object[]{""});
                        str = "{\n                    co…_2, \"\")\n                }";
                        break;
                    }
                case 1005:
                    if (!q()) {
                        i10 = c.g.mp_ad_afc_error_detail_3;
                        break;
                    } else {
                        str2 = context.getString(c.g.mp_ad_afc_error_detail_3, new Object[]{""});
                        str = "{\n                    co…_3, \"\")\n                }";
                        break;
                    }
                case 1007:
                    if (!q()) {
                        i10 = c.g.mp_ad_afc_error_detail_5;
                        break;
                    } else {
                        str2 = context.getString(c.g.mp_ad_afc_error_detail_5, new Object[]{""});
                        str = "{\n                    co…_5, \"\")\n                }";
                        break;
                    }
                default:
                    return "";
            }
        } else if (q()) {
            str2 = context.getString(c.g.mp_ad_afc_error_detail_6, new Object[]{""});
            str = "{\n                    co…_6, \"\")\n                }";
        } else {
            i10 = c.g.mp_ad_afc_error_detail_6;
            return i(context, aVar, i10);
        }
        f0.o(str2, str);
        return str2;
    }

    private final int n(com.tplink.apps.data.advanced.more.afc.model.a aVar) {
        if (aVar.s() == 1001 || aVar.s() == 1000 || aVar.s() == 1008) {
            return 0;
        }
        return c.f.mp_svg_warning_circle_error;
    }

    private final void w(com.tplink.apps.data.advanced.more.afc.model.a aVar) {
        a aVar2 = this.f29882m;
        if (aVar2 != null) {
            String u10 = aVar.u();
            if (u10 == null) {
                u10 = "";
            }
            aVar2.a(u10);
        }
        aVar.B(1001);
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.f29872c.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public final int m() {
        return this.f29873d;
    }

    public final int o() {
        if (this.f29881l) {
            return 1002;
        }
        if (this.f29879j) {
            return 1004;
        }
        return this.f29880k ? 1005 : -1;
    }

    public final long p() {
        return this.f29874e;
    }

    public final boolean q() {
        return this.f29875f == 0 && this.f29876g > 0;
    }

    public final boolean r() {
        return this.f29876g <= 0 && !this.f29878i && this.f29875f == 0;
    }

    public final boolean s() {
        if (this.f29875f > 0 || this.f29876g > 0) {
            return false;
        }
        return this.f29878i;
    }

    /* JADX WARNING: Removed duplicated region for block: B:6:0x0010  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean t(int r4) {
        /*
            r3 = this;
            r0 = 0
            if (r4 >= 0) goto L_0x0004
            return r0
        L_0x0004:
            java.util.List<com.tplink.apps.data.advanced.more.afc.model.a> r1 = r3.f29872c
            java.util.Iterator r1 = r1.iterator()
        L_0x000a:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0025
            java.lang.Object r2 = r1.next()
            com.tplink.apps.data.advanced.more.afc.model.a r2 = (com.tplink.apps.data.advanced.more.afc.model.a) r2
            java.lang.Integer r2 = r2.t()
            if (r2 != 0) goto L_0x001d
            goto L_0x0023
        L_0x001d:
            int r2 = r2.intValue()
            if (r2 == r4) goto L_0x000a
        L_0x0023:
            r4 = 1
            return r4
        L_0x0025:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.advanced.more.afc.adapter.AfcAdapter.t(int):boolean");
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x00c7  */
    /* renamed from: u */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onBindViewHolder(@org.jetbrains.annotations.NotNull com.tplink.design.list.e r14, int r15) {
        /*
            r13 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.f0.p(r14, r0)
            com.tplink.design.list.TPTwoLineItemView r0 = r14.T()
            android.content.Context r0 = r0.getContext()
            java.util.List<com.tplink.apps.data.advanced.more.afc.model.a> r1 = r13.f29872c
            java.lang.Object r1 = r1.get(r15)
            com.tplink.apps.data.advanced.more.afc.model.a r1 = (com.tplink.apps.data.advanced.more.afc.model.a) r1
            com.tplink.design.list.TPTwoLineItemView r2 = r14.T()
            int r3 = r1.w()
            r2.setStartIcon((int) r3)
            com.tplink.design.list.TPTwoLineItemView r2 = r14.T()
            java.lang.String r3 = r1.v()
            r2.setTitleText((java.lang.String) r3)
            boolean r2 = r1.A()
            r3 = 0
            if (r2 == 0) goto L_0x0047
            com.tplink.design.list.TPTwoLineItemView r2 = r14.T()
            int r4 = com.tplink.apps.design.c.k.common_main_deco
            r2.setLabelText((int) r4)
            int r2 = com.tplink.apps.feature.advanced.more.c.g.mp_ad_ada_main_device_label
            java.lang.String r2 = r0.getString(r2)
            java.lang.String r4 = "context.getString(R.stri…ad_ada_main_device_label)"
            kotlin.jvm.internal.f0.o(r2, r4)
            goto L_0x0050
        L_0x0047:
            com.tplink.design.list.TPTwoLineItemView r2 = r14.T()
            r2.setLabelText((java.lang.String) r3)
            java.lang.String r2 = ""
        L_0x0050:
            boolean r4 = r13.f29877h
            java.lang.String r5 = "context.getString(com.tp…ring.talkback_refreshing)"
            r6 = 0
            if (r4 == 0) goto L_0x007a
            com.tplink.design.list.TPTwoLineItemView r4 = r14.T()
            r4.setEndIcon((android.graphics.drawable.Drawable) r3)
            com.tplink.design.list.TPTwoLineItemView r4 = r14.T()
            r4.setContentText((java.lang.String) r3)
        L_0x0065:
            com.tplink.design.list.TPTwoLineItemView r3 = r14.T()
            com.tplink.design.indicator.TPLoadingIndicator r3 = r3.getActionLoading()
            r3.setVisibility(r6)
            int r3 = com.tplink.apps.design.c.k.talkback_refreshing
            java.lang.String r0 = r0.getString(r3)
            kotlin.jvm.internal.f0.o(r0, r5)
            goto L_0x00af
        L_0x007a:
            com.tplink.design.list.TPTwoLineItemView r3 = r14.T()
            int r4 = r13.n(r1)
            r3.setEndIcon((int) r4)
            com.tplink.design.list.TPTwoLineItemView r3 = r14.T()
            java.lang.String r4 = "context"
            kotlin.jvm.internal.f0.o(r0, r4)
            java.lang.CharSequence r4 = r13.l(r0, r1)
            r3.setContentText((java.lang.CharSequence) r4)
            int r3 = r1.s()
            r4 = 1001(0x3e9, float:1.403E-42)
            if (r3 != r4) goto L_0x009e
            goto L_0x0065
        L_0x009e:
            com.tplink.design.list.TPTwoLineItemView r3 = r14.T()
            com.tplink.design.indicator.TPLoadingIndicator r3 = r3.getActionLoading()
            r4 = 8
            r3.setVisibility(r4)
            java.lang.String r0 = r13.k(r0, r1)
        L_0x00af:
            int r9 = r13.getItemCount()
            r10 = 0
            r11 = 4
            r12 = 0
            r7 = r14
            r8 = r15
            b7.a.p(r7, r8, r9, r10, r11, r12)
            com.tplink.design.list.TPTwoLineItemView r3 = r14.T()
            r4 = 1
            int r15 = r15 + r4
            int r5 = r13.getItemCount()
            if (r15 >= r5) goto L_0x00c8
            r6 = r4
        L_0x00c8:
            r3.K(r6)
            r13.g(r14, r1, r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.advanced.more.afc.adapter.AfcAdapter.onBindViewHolder(com.tplink.design.list.e, int):void");
    }

    @NotNull
    /* renamed from: v */
    public e onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
        f0.p(viewGroup, "parent");
        e a10 = e.J.a(viewGroup);
        a10.T().getContent().setTextColor(ContextCompat.getColor(viewGroup.getContext(), e7.c.c(viewGroup.getContext(), b.c.colorError)));
        return a10;
    }

    public final void x(@NotNull a aVar) {
        f0.p(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f29882m = aVar;
    }

    public final void y(@Nullable List<com.tplink.apps.data.advanced.more.afc.model.a> list) {
        Collection collection = list;
        if (!(collection == null || collection.isEmpty())) {
            this.f29876g = 0;
            this.f29875f = 0;
            this.f29874e = 0;
            Integer t10 = list.get(0).t();
            this.f29873d = t10 != null ? t10.intValue() : -1;
            this.f29878i = false;
            this.f29879j = false;
            this.f29880k = false;
            this.f29881l = false;
            this.f29872c.clear();
            for (com.tplink.apps.data.advanced.more.afc.model.a next : list) {
                if (next.s() == 1000) {
                    this.f29875f++;
                } else if (next.s() != 1001) {
                    if (next.s() == 1008) {
                        this.f29878i = true;
                    } else {
                        this.f29876g++;
                        int s10 = next.s();
                        if (s10 == 1002) {
                            this.f29881l = true;
                        } else if (s10 == 1004) {
                            this.f29879j = true;
                        } else if (s10 == 1005) {
                            this.f29880k = true;
                        }
                    }
                }
                Long z10 = next.z();
                if (z10 != null) {
                    long longValue = z10.longValue();
                    if (longValue > this.f29874e) {
                        this.f29874e = longValue;
                    }
                }
                Integer t11 = next.t();
                if (!(t11 == null || t11.intValue() == this.f29873d)) {
                    this.f29873d = -1;
                }
                this.f29872c.add(next);
            }
            z(false);
        }
    }

    public final void z(boolean z10) {
        this.f29877h = z10;
        notifyDataSetChanged();
    }
}
