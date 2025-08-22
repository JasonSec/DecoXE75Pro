package com.tplink.tpm5.component.more.vpn.view.server.config;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.more.vpn.repository.bo.IpSecBean;
import com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean;
import com.tplink.tpm5.component.more.vpn.viewmodel.VPNServerViewModel;
import gm.l;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t1.c;
import x2.b;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\b&\u0018\u0000 >*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001?B\u0007¢\u0006\u0004\b<\u0010=J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\b\u0010\r\u001a\u00020\u0004H\u0014J\b\u0010\u000e\u001a\u00020\u0004H\u0004J\u0012\u0010\u000f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u0010\u001a\u00020\u0004H\u0016J\b\u0010\u0011\u001a\u00020\u0004H\u0016J\u0012\u0010\u0012\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\b\u0010\u0013\u001a\u00020\u0004H\u0014J\b\u0010\u0014\u001a\u00020\u0004H\u0014J\b\u0010\u0016\u001a\u00020\u0015H\u0014J\b\u0010\u0017\u001a\u00020\u0004H\u0004J\b\u0010\u0018\u001a\u00020\u0004H\u0004J\u0010\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0019H\u0004J\u0010\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001cH\u0004J\u0010\u0010 \u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u0019H\u0004J\u0010\u0010\"\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u0019H\u0004J\u0010\u0010$\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\u0019H\u0004J\u0010\u0010&\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u0019H\u0004J\b\u0010'\u001a\u00020\u0004H$J\b\u0010(\u001a\u00020\u0015H$J\b\u0010*\u001a\u00020)H$J\b\u0010+\u001a\u00020\u0004H$J\b\u0010,\u001a\u00020\u0004H$J\u0010\u0010.\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u0015H$R\"\u00105\u001a\u00020)8\u0004@\u0004X.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001b\u0010;\u001a\u0002068DX\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:¨\u0006@"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/server/config/VPNBaseFragment;", "Lt1/c;", "T", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lkotlin/d1;", "c4", "", "errorCode", "E3", "(Ljava/lang/Integer;)V", "Landroid/os/Bundle;", "savedInstanceState", "L2", "F3", "T3", "onCreate", "onPause", "onDestroyView", "q3", "H3", "f4", "", "I3", "Z3", "W3", "", "name", "N3", "", "description", "L3", "port", "O3", "subnet", "Q3", "mask", "M3", "clientIP", "J3", "P3", "K3", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/VPNServerBean;", "B3", "R3", "S3", "readOnly", "U3", "V1", "Lcom/tplink/tpm5/component/more/vpn/repository/bo/VPNServerBean;", "D3", "()Lcom/tplink/tpm5/component/more/vpn/repository/bo/VPNServerBean;", "V3", "(Lcom/tplink/tpm5/component/more/vpn/repository/bo/VPNServerBean;)V", "vpnServer", "Lcom/tplink/tpm5/component/more/vpn/viewmodel/VPNServerViewModel;", "b2", "Lkotlin/p;", "C3", "()Lcom/tplink/tpm5/component/more/vpn/viewmodel/VPNServerViewModel;", "viewModel", "<init>", "()V", "i2", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public abstract class VPNBaseFragment<T extends c> extends BaseMvvmModalSheet<T> {
    @NotNull
    private static final String O2 = "^[a-zA-Z0-9`%\\-~!#$^()_'{} @&]{1,64}$";
    @NotNull

    /* renamed from: i2  reason: collision with root package name */
    public static final a f69858i2 = new a((u) null);

    /* renamed from: v2  reason: collision with root package name */
    private static final int f69859v2 = 1;

    /* renamed from: w2  reason: collision with root package name */
    private static final int f69860w2 = 64;

    /* renamed from: x2  reason: collision with root package name */
    private static final int f69861x2 = 1024;

    /* renamed from: y2  reason: collision with root package name */
    private static final int f69862y2 = 65535;
    protected VPNServerBean V1;
    @NotNull

    /* renamed from: b2  reason: collision with root package name */
    private final p f69863b2 = r.a(new VPNBaseFragment$viewModel$2(this));

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\t\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/server/config/VPNBaseFragment$a;", "", "", "MAX_NAME_LENGTH", "I", "MAX_PORT", "MIN_NAME_LENGTH", "MIN_PORT", "", "REX_VPN_NAME", "Ljava/lang/String;", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0047, code lost:
        if (r1 != null) goto L_0x0049;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0069, code lost:
        if (r1 != null) goto L_0x0049;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0083, code lost:
        if (r1 != null) goto L_0x0049;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x009d, code lost:
        if (r1 != null) goto L_0x0049;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00b7, code lost:
        if (r1 != null) goto L_0x0049;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00d1, code lost:
        if (r1 != null) goto L_0x0049;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00ec, code lost:
        if (r1 != null) goto L_0x0049;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x0107, code lost:
        if (r1 != null) goto L_0x0049;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0122, code lost:
        if (r1 != null) goto L_0x0049;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x013d, code lost:
        if (r1 != null) goto L_0x0049;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0158, code lost:
        if (r1 != null) goto L_0x0049;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x0173, code lost:
        if (r1 != null) goto L_0x0049;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x018e, code lost:
        if (r1 != null) goto L_0x0049;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x01a9, code lost:
        if (r1 != null) goto L_0x0049;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x01c4, code lost:
        if (r1 != null) goto L_0x0049;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x01d7, code lost:
        if (r1 != null) goto L_0x0049;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void E3(java.lang.Integer r5) {
        /*
            r4 = this;
            com.tplink.design.topbar.TPTopBar r0 = r4.W0()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0010
            if (r5 != 0) goto L_0x000c
            r3 = r1
            goto L_0x000d
        L_0x000c:
            r3 = r2
        L_0x000d:
            r0.setEndOptionLoadingIndicatorVisible(r3)
        L_0x0010:
            if (r5 != 0) goto L_0x0014
            r0 = r1
            goto L_0x0015
        L_0x0014:
            r0 = r2
        L_0x0015:
            r4.U3(r0)
            if (r5 != 0) goto L_0x0025
            com.tplink.design.topbar.TPTopBar r5 = r4.W0()
            if (r5 == 0) goto L_0x01db
            r5.setEndOptionLoadingIndicatorVisible(r1)
            goto L_0x01db
        L_0x0025:
            int r0 = r5.intValue()
            if (r0 != 0) goto L_0x0030
            r4.dismiss()
            goto L_0x01db
        L_0x0030:
            r0 = -5401(0xffffffffffffeae7, float:NaN)
            int r1 = r5.intValue()
            if (r1 != r0) goto L_0x0052
            android.app.Dialog r5 = r4.getDialog()
            r0 = 2131960671(0x7f13235f, float:1.9558017E38)
            java.lang.String r0 = r4.getString(r0)
            com.tplink.design.topbar.TPTopBar r1 = r4.W0()
            if (r1 == 0) goto L_0x004d
        L_0x0049:
            int r2 = r1.getMeasuredHeight()
        L_0x004d:
            nk.b.B(r5, r0, r2)
            goto L_0x01db
        L_0x0052:
            r0 = -5402(0xffffffffffffeae6, float:NaN)
            int r1 = r5.intValue()
            if (r1 != r0) goto L_0x006c
            android.app.Dialog r5 = r4.getDialog()
            r0 = 2131960922(0x7f13245a, float:1.9558526E38)
            java.lang.String r0 = r4.getString(r0)
            com.tplink.design.topbar.TPTopBar r1 = r4.W0()
            if (r1 == 0) goto L_0x004d
            goto L_0x0049
        L_0x006c:
            r0 = -5403(0xffffffffffffeae5, float:NaN)
            int r1 = r5.intValue()
            if (r1 != r0) goto L_0x0086
            android.app.Dialog r5 = r4.getDialog()
            r0 = 2131960916(0x7f132454, float:1.9558514E38)
            java.lang.String r0 = r4.getString(r0)
            com.tplink.design.topbar.TPTopBar r1 = r4.W0()
            if (r1 == 0) goto L_0x004d
            goto L_0x0049
        L_0x0086:
            r0 = -5406(0xffffffffffffeae2, float:NaN)
            int r1 = r5.intValue()
            if (r1 != r0) goto L_0x00a0
            android.app.Dialog r5 = r4.getDialog()
            r0 = 2131960880(0x7f132430, float:1.9558441E38)
            java.lang.String r0 = r4.getString(r0)
            com.tplink.design.topbar.TPTopBar r1 = r4.W0()
            if (r1 == 0) goto L_0x004d
            goto L_0x0049
        L_0x00a0:
            r0 = -5407(0xffffffffffffeae1, float:NaN)
            int r1 = r5.intValue()
            if (r1 != r0) goto L_0x00ba
            android.app.Dialog r5 = r4.getDialog()
            r0 = 2131960878(0x7f13242e, float:1.9558437E38)
            java.lang.String r0 = r4.getString(r0)
            com.tplink.design.topbar.TPTopBar r1 = r4.W0()
            if (r1 == 0) goto L_0x004d
            goto L_0x0049
        L_0x00ba:
            r0 = -5408(0xffffffffffffeae0, float:NaN)
            int r1 = r5.intValue()
            if (r1 != r0) goto L_0x00d5
            android.app.Dialog r5 = r4.getDialog()
            r0 = 2131960879(0x7f13242f, float:1.955844E38)
            java.lang.String r0 = r4.getString(r0)
            com.tplink.design.topbar.TPTopBar r1 = r4.W0()
            if (r1 == 0) goto L_0x004d
            goto L_0x0049
        L_0x00d5:
            r0 = -5409(0xffffffffffffeadf, float:NaN)
            int r1 = r5.intValue()
            if (r1 != r0) goto L_0x00f0
            android.app.Dialog r5 = r4.getDialog()
            r0 = 2131960877(0x7f13242d, float:1.9558435E38)
            java.lang.String r0 = r4.getString(r0)
            com.tplink.design.topbar.TPTopBar r1 = r4.W0()
            if (r1 == 0) goto L_0x004d
            goto L_0x0049
        L_0x00f0:
            r0 = -5410(0xffffffffffffeade, float:NaN)
            int r1 = r5.intValue()
            if (r1 != r0) goto L_0x010b
            android.app.Dialog r5 = r4.getDialog()
            r0 = 2131960939(0x7f13246b, float:1.955856E38)
            java.lang.String r0 = r4.getString(r0)
            com.tplink.design.topbar.TPTopBar r1 = r4.W0()
            if (r1 == 0) goto L_0x004d
            goto L_0x0049
        L_0x010b:
            r0 = -5411(0xffffffffffffeadd, float:NaN)
            int r1 = r5.intValue()
            if (r1 != r0) goto L_0x0126
            android.app.Dialog r5 = r4.getDialog()
            r0 = 2131960935(0x7f132467, float:1.9558553E38)
            java.lang.String r0 = r4.getString(r0)
            com.tplink.design.topbar.TPTopBar r1 = r4.W0()
            if (r1 == 0) goto L_0x004d
            goto L_0x0049
        L_0x0126:
            r0 = -5412(0xffffffffffffeadc, float:NaN)
            int r1 = r5.intValue()
            if (r1 != r0) goto L_0x0141
            android.app.Dialog r5 = r4.getDialog()
            r0 = 2131960936(0x7f132468, float:1.9558555E38)
            java.lang.String r0 = r4.getString(r0)
            com.tplink.design.topbar.TPTopBar r1 = r4.W0()
            if (r1 == 0) goto L_0x004d
            goto L_0x0049
        L_0x0141:
            r0 = -5413(0xffffffffffffeadb, float:NaN)
            int r1 = r5.intValue()
            if (r1 != r0) goto L_0x015c
            android.app.Dialog r5 = r4.getDialog()
            r0 = 2131960933(0x7f132465, float:1.9558549E38)
            java.lang.String r0 = r4.getString(r0)
            com.tplink.design.topbar.TPTopBar r1 = r4.W0()
            if (r1 == 0) goto L_0x004d
            goto L_0x0049
        L_0x015c:
            r0 = -5415(0xffffffffffffead9, float:NaN)
            int r1 = r5.intValue()
            if (r1 != r0) goto L_0x0177
            android.app.Dialog r5 = r4.getDialog()
            r0 = 2131960937(0x7f132469, float:1.9558557E38)
            java.lang.String r0 = r4.getString(r0)
            com.tplink.design.topbar.TPTopBar r1 = r4.W0()
            if (r1 == 0) goto L_0x004d
            goto L_0x0049
        L_0x0177:
            r0 = -5414(0xffffffffffffeada, float:NaN)
            int r1 = r5.intValue()
            if (r1 != r0) goto L_0x0192
            android.app.Dialog r5 = r4.getDialog()
            r0 = 2131960932(0x7f132464, float:1.9558547E38)
            java.lang.String r0 = r4.getString(r0)
            com.tplink.design.topbar.TPTopBar r1 = r4.W0()
            if (r1 == 0) goto L_0x004d
            goto L_0x0049
        L_0x0192:
            r0 = -5416(0xffffffffffffead8, float:NaN)
            int r1 = r5.intValue()
            if (r1 != r0) goto L_0x01ad
            android.app.Dialog r5 = r4.getDialog()
            r0 = 2131960938(0x7f13246a, float:1.9558559E38)
            java.lang.String r0 = r4.getString(r0)
            com.tplink.design.topbar.TPTopBar r1 = r4.W0()
            if (r1 == 0) goto L_0x004d
            goto L_0x0049
        L_0x01ad:
            r0 = -5417(0xffffffffffffead7, float:NaN)
            int r5 = r5.intValue()
            if (r5 != r0) goto L_0x01c8
            android.app.Dialog r5 = r4.getDialog()
            r0 = 2131960934(0x7f132466, float:1.955855E38)
            java.lang.String r0 = r4.getString(r0)
            com.tplink.design.topbar.TPTopBar r1 = r4.W0()
            if (r1 == 0) goto L_0x004d
            goto L_0x0049
        L_0x01c8:
            android.app.Dialog r5 = r4.getDialog()
            r0 = 2131953247(0x7f13065f, float:1.954296E38)
            java.lang.String r0 = r4.getString(r0)
            com.tplink.design.topbar.TPTopBar r1 = r4.W0()
            if (r1 == 0) goto L_0x004d
            goto L_0x0049
        L_0x01db:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.vpn.view.server.config.VPNBaseFragment.E3(java.lang.Integer):void");
    }

    /* access modifiers changed from: private */
    public static final void G3(VPNBaseFragment vPNBaseFragment, TPModalBottomSheet tPModalBottomSheet) {
        f0.p(vPNBaseFragment, "this$0");
        f0.p(tPModalBottomSheet, "it");
        vPNBaseFragment.T3();
    }

    /* access modifiers changed from: private */
    public static final void X3(VPNBaseFragment vPNBaseFragment, DialogInterface dialogInterface, int i10) {
        f0.p(vPNBaseFragment, "this$0");
        vPNBaseFragment.S3();
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void Y3(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void a4(VPNBaseFragment vPNBaseFragment, DialogInterface dialogInterface, int i10) {
        f0.p(vPNBaseFragment, "this$0");
        vPNBaseFragment.S3();
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void b4(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    private final void c4() {
        b bVar = new b(requireContext());
        bVar.J(R.string.vpn_server_update_title);
        bVar.m(R.string.vpn_server_update_message);
        bVar.B(R.string.update, new p0(this));
        bVar.s(getString(R.string.common_cancel), new q0());
        bVar.O();
    }

    /* access modifiers changed from: private */
    public static final void d4(VPNBaseFragment vPNBaseFragment, DialogInterface dialogInterface, int i10) {
        f0.p(vPNBaseFragment, "this$0");
        vPNBaseFragment.R3();
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void e4(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void g4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract VPNServerBean B3();

    /* access modifiers changed from: protected */
    @NotNull
    public final VPNServerViewModel C3() {
        return (VPNServerViewModel) this.f69863b2.getValue();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final VPNServerBean D3() {
        VPNServerBean vPNServerBean = this.V1;
        if (vPNServerBean != null) {
            return vPNServerBean;
        }
        f0.S(a.c.A0);
        return null;
    }

    /* access modifiers changed from: protected */
    public void F3() {
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.common_close));
        o2(Integer.valueOf(R.string.common_save));
        h2(Boolean.FALSE);
        V1(new m0(this));
    }

    /* access modifiers changed from: protected */
    public void H3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            VPNServerBean vPNServerBean = (VPNServerBean) arguments.getParcelable("vpn_server");
            if (vPNServerBean == null) {
                vPNServerBean = new VPNServerBean((String) null, (String) null, (Boolean) null, (List) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (IpSecBean) null, (String) null, (List) null, (String) null, (Integer) null, (Boolean) null, (Integer) null, (String) null, (String) null, 1048575, (u) null);
            }
            V3(vPNServerBean);
            return;
        }
    }

    /* access modifiers changed from: protected */
    public boolean I3() {
        return D3().getName() == null;
    }

    /* access modifiers changed from: protected */
    public final boolean J3(@NotNull String str) {
        f0.p(str, "clientIP");
        return !f0.g(str, "");
    }

    /* access modifiers changed from: protected */
    public abstract boolean K3();

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        F3();
    }

    /* access modifiers changed from: protected */
    public final boolean L3(@NotNull CharSequence charSequence) {
        f0.p(charSequence, "description");
        return Pattern.compile(O2).matcher(charSequence).matches();
    }

    /* access modifiers changed from: protected */
    public final boolean M3(@NotNull String str) {
        f0.p(str, "mask");
        return !f0.g(str, "") && vd.b.s(str);
    }

    /* access modifiers changed from: protected */
    public final boolean N3(@NotNull String str) {
        f0.p(str, "name");
        boolean z10 = true;
        if (f0.g(str, "")) {
            return true;
        }
        int length = str.length();
        if (1 > length || length >= 65) {
            z10 = false;
        }
        if (z10) {
            return L3(str);
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public final boolean O3(@NotNull String str) {
        f0.p(str, "port");
        if (f0.g(str, "") || str.length() > 5) {
            return false;
        }
        int parseInt = Integer.parseInt(str);
        return 1024 <= parseInt && parseInt < 65536;
    }

    /* access modifiers changed from: protected */
    public abstract void P3();

    /* access modifiers changed from: protected */
    public final boolean Q3(@NotNull String str) {
        f0.p(str, "subnet");
        return !f0.g(str, "") && vd.b.j(str);
    }

    /* access modifiers changed from: protected */
    public abstract void R3();

    /* access modifiers changed from: protected */
    public abstract void S3();

    /* access modifiers changed from: protected */
    public final void T3() {
        if (I3()) {
            C3().q0(B3());
        } else if (f0.g(D3().getEnable(), Boolean.TRUE)) {
            c4();
        } else {
            R3();
        }
        com.tplink.libtputility.platform.a.m(requireActivity());
    }

    /* access modifiers changed from: protected */
    public abstract void U3(boolean z10);

    /* access modifiers changed from: protected */
    public final void V3(@NotNull VPNServerBean vPNServerBean) {
        f0.p(vPNServerBean, "<set-?>");
        this.V1 = vPNServerBean;
    }

    /* access modifiers changed from: protected */
    public final void W3() {
        b bVar = new b(requireContext(), 2132017987);
        bVar.d(false);
        bVar.n(getString(R.string.vpn_server_delete_title, D3().getName()));
        bVar.B(R.string.common_delete, new k0(this));
        bVar.s(getString(R.string.common_cancel), new l0());
        bVar.O();
    }

    /* access modifiers changed from: protected */
    public final void Z3() {
        b bVar = new b(requireContext(), 2132017987);
        bVar.d(false);
        bVar.K(getString(R.string.vpn_server_delete_title, D3().getName()));
        bVar.n(getString(R.string.vpn_server_disconnect_delete_message, D3().getName()));
        bVar.B(R.string.vpn_server_disconnect_delete, new n0(this));
        bVar.s(getString(R.string.common_cancel), new o0());
        bVar.O();
    }

    /* access modifiers changed from: protected */
    public void f4() {
        C3().R0().j(getViewLifecycleOwner(), new j0(new VPNBaseFragment$subscribeToViewModel$1(this)));
    }

    public void onCreate(@Nullable Bundle bundle) {
        requireActivity().getWindow().addFlags(8192);
        super.onCreate(bundle);
    }

    public void onDestroyView() {
        requireActivity().getWindow().clearFlags(8192);
        super.onDestroyView();
    }

    public void onPause() {
        FragmentActivity requireActivity = requireActivity();
        Dialog dialog = getDialog();
        Dialog dialog2 = getDialog();
        nk.b.x(requireActivity, dialog, dialog2 != null ? dialog2.getCurrentFocus() : null);
        super.onPause();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        H3();
        f4();
    }
}
