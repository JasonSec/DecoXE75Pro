package com.tplink.apps.feature.security.homeshield.view;

import android.os.Bundle;
import android.view.View;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.security.homeshield.c;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import o8.x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0016\u0010\b\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002J\u001a\u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014J\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014J\u0012\u0010\u000f\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014R&\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0010j\b\u0012\u0004\u0012\u00020\u0006`\u00118\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001d"}, d2 = {"Lcom/tplink/apps/feature/security/homeshield/view/SecurityScanNoteSheetFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lo8/x;", "Lkotlin/d1;", "u3", "", "", "scanTypes", "t3", "Landroid/view/View;", "container", "Landroid/os/Bundle;", "savedInstanceState", "s3", "L2", "q3", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "V1", "Ljava/util/ArrayList;", "mScanTypes", "", "b2", "Z", "mIsAviraClientScanSupport", "<init>", "()V", "i2", "a", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public final class SecurityScanNoteSheetFragment extends BaseMvvmModalSheet<x> {
    @NotNull

    /* renamed from: i2  reason: collision with root package name */
    public static final a f39311i2 = new a((u) null);
    @NotNull

    /* renamed from: v2  reason: collision with root package name */
    private static final String f39312v2 = "scanTypes";
    @NotNull

    /* renamed from: w2  reason: collision with root package name */
    private static final String f39313w2 = "isScanSupport";
    private ArrayList<String> V1;

    /* renamed from: b2  reason: collision with root package name */
    private boolean f39314b2;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ&\u0010\t\u001a\u00020\b2\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00042\u0006\u0010\u0007\u001a\u00020\u0006R\u0014\u0010\n\u001a\u00020\u00038\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00038\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/tplink/apps/feature/security/homeshield/view/SecurityScanNoteSheetFragment$a;", "", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "scanTypes", "", "isAviraClientScanSupport", "Lcom/tplink/apps/feature/security/homeshield/view/SecurityScanNoteSheetFragment;", "a", "KEY_IS_SCAN_SUPPORT", "Ljava/lang/String;", "KEY_SCAN_TYPES", "<init>", "()V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final SecurityScanNoteSheetFragment a(@NotNull ArrayList<String> arrayList, boolean z10) {
            f0.p(arrayList, SecurityScanNoteSheetFragment.f39312v2);
            Bundle bundle = new Bundle();
            bundle.putSerializable(SecurityScanNoteSheetFragment.f39312v2, arrayList);
            bundle.putBoolean(SecurityScanNoteSheetFragment.f39313w2, z10);
            SecurityScanNoteSheetFragment securityScanNoteSheetFragment = new SecurityScanNoteSheetFragment();
            securityScanNoteSheetFragment.setArguments(bundle);
            return securityScanNoteSheetFragment;
        }
    }

    private final String t3(List<String> list) {
        String string;
        String str;
        if (list.contains("virtual_server")) {
            string = getString(c.f.common_virtual_server);
            str = "getString(R.string.common_virtual_server)";
        } else {
            string = getString(c.k.port_forwarding_title);
            str = "getString(com.tplink.app…ng.port_forwarding_title)";
        }
        f0.o(string, str);
        return string;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0055  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00d6  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00d8  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00dd  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00df  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00f2  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00f5  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00f7  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0107  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x0113  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0115  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0125  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x012f  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0131  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0141  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x014d  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x014f  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x015f  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0169  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x016b  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x017b  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x0187  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x0189  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x0199  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x019d  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x01a4  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x01a6  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x01b6  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x01b8  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x01c9  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void u3() {
        /*
            r10 = this;
            java.util.ArrayList<java.lang.String> r0 = r10.V1
            java.lang.String r1 = "mScanTypes"
            r2 = 0
            if (r0 != 0) goto L_0x000b
            kotlin.jvm.internal.f0.S(r1)
            r0 = r2
        L_0x000b:
            java.lang.String r3 = "port_forwarding"
            boolean r0 = r0.contains(r3)
            if (r0 != 0) goto L_0x0028
            java.util.ArrayList<java.lang.String> r0 = r10.V1
            if (r0 != 0) goto L_0x001b
            kotlin.jvm.internal.f0.S(r1)
            r0 = r2
        L_0x001b:
            java.lang.String r3 = "virtual_server"
            boolean r0 = r0.contains(r3)
            if (r0 == 0) goto L_0x0024
            goto L_0x0028
        L_0x0024:
            java.lang.String r0 = ""
            r3 = r0
            goto L_0x0043
        L_0x0028:
            java.util.ArrayList<java.lang.String> r0 = r10.V1
            if (r0 != 0) goto L_0x0030
            kotlin.jvm.internal.f0.S(r1)
            r0 = r2
        L_0x0030:
            java.lang.String r0 = r10.t3(r0)
            java.util.ArrayList<java.lang.String> r3 = r10.V1
            if (r3 != 0) goto L_0x003c
            kotlin.jvm.internal.f0.S(r1)
            r3 = r2
        L_0x003c:
            java.lang.String r3 = r10.t3(r3)
            r9 = r3
            r3 = r0
            r0 = r9
        L_0x0043:
            java.util.ArrayList<java.lang.String> r4 = r10.V1
            if (r4 != 0) goto L_0x004b
            kotlin.jvm.internal.f0.S(r1)
            r4 = r2
        L_0x004b:
            java.lang.String r5 = "port_trigger"
            boolean r4 = r4.contains(r5)
            r5 = 1
            r6 = 0
            if (r4 == 0) goto L_0x00a8
            java.util.ArrayList<java.lang.String> r4 = r10.V1
            if (r4 != 0) goto L_0x005d
            kotlin.jvm.internal.f0.S(r1)
            r4 = r2
        L_0x005d:
            java.lang.String r7 = "dmz"
            boolean r4 = r4.contains(r7)
            if (r4 == 0) goto L_0x00a8
            r3 = 3
            java.lang.String[] r3 = new java.lang.String[r3]
            java.util.ArrayList<java.lang.String> r4 = r10.V1
            if (r4 != 0) goto L_0x0070
            kotlin.jvm.internal.f0.S(r1)
            r4 = r2
        L_0x0070:
            java.lang.String r4 = r10.t3(r4)
            r3[r6] = r4
            int r4 = com.tplink.apps.design.c.k.common_port_triggering
            java.lang.String r4 = r10.getString(r4)
            java.lang.String r7 = "getString(com.tplink.app…g.common_port_triggering)"
            kotlin.jvm.internal.f0.o(r4, r7)
            r3[r5] = r4
            int r4 = com.tplink.apps.design.c.k.common_dmz
            java.lang.String r4 = r10.getString(r4)
            java.lang.String r7 = "getString(com.tplink.app…sign.R.string.common_dmz)"
            kotlin.jvm.internal.f0.o(r4, r7)
            r7 = 2
            r3[r7] = r4
            java.lang.String r3 = com.tplink.design.util.accessibility.g.u(r3, r2, r7, r2)
            t1.c r4 = r10.Y2()
            o8.x r4 = (o8.x) r4
            android.widget.TextView r4 = r4.f49467j
            int r7 = com.tplink.apps.feature.security.homeshield.c.f.security_scan_note_port_forward_more_tips
            java.lang.Object[] r8 = new java.lang.Object[r5]
            r8[r6] = r0
            java.lang.String r0 = r10.getString(r7, r8)
            goto L_0x00ba
        L_0x00a8:
            t1.c r4 = r10.Y2()
            o8.x r4 = (o8.x) r4
            android.widget.TextView r4 = r4.f49467j
            int r7 = com.tplink.apps.feature.security.homeshield.c.f.security_scan_note_port_forward_tips
            java.lang.Object[] r8 = new java.lang.Object[r5]
            r8[r6] = r0
            java.lang.String r0 = r10.getString(r7, r8)
        L_0x00ba:
            r4.setText(r0)
            t1.c r0 = r10.Y2()
            o8.x r0 = (o8.x) r0
            android.widget.TextView r0 = r0.f49468k
            r0.setText(r3)
            t1.c r0 = r10.Y2()
            o8.x r0 = (o8.x) r0
            android.widget.TextView r0 = r0.f49468k
            int r4 = r3.length()
            if (r4 != 0) goto L_0x00d8
            r4 = r5
            goto L_0x00d9
        L_0x00d8:
            r4 = r6
        L_0x00d9:
            r7 = 8
            if (r4 == 0) goto L_0x00df
            r4 = r7
            goto L_0x00e0
        L_0x00df:
            r4 = r6
        L_0x00e0:
            r0.setVisibility(r4)
            t1.c r0 = r10.Y2()
            o8.x r0 = (o8.x) r0
            android.widget.TextView r0 = r0.f49467j
            int r3 = r3.length()
            if (r3 != 0) goto L_0x00f2
            goto L_0x00f3
        L_0x00f2:
            r5 = r6
        L_0x00f3:
            if (r5 == 0) goto L_0x00f7
            r3 = r7
            goto L_0x00f8
        L_0x00f7:
            r3 = r6
        L_0x00f8:
            r0.setVisibility(r3)
            t1.c r0 = r10.Y2()
            o8.x r0 = (o8.x) r0
            android.widget.TextView r0 = r0.f49471n
            java.util.ArrayList<java.lang.String> r3 = r10.V1
            if (r3 != 0) goto L_0x010b
            kotlin.jvm.internal.f0.S(r1)
            r3 = r2
        L_0x010b:
            java.lang.String r4 = "wireless_encryption"
            boolean r3 = r3.contains(r4)
            if (r3 == 0) goto L_0x0115
            r3 = r6
            goto L_0x0116
        L_0x0115:
            r3 = r7
        L_0x0116:
            r0.setVisibility(r3)
            t1.c r0 = r10.Y2()
            o8.x r0 = (o8.x) r0
            android.widget.TextView r0 = r0.f49470m
            java.util.ArrayList<java.lang.String> r3 = r10.V1
            if (r3 != 0) goto L_0x0129
            kotlin.jvm.internal.f0.S(r1)
            r3 = r2
        L_0x0129:
            boolean r3 = r3.contains(r4)
            if (r3 == 0) goto L_0x0131
            r3 = r6
            goto L_0x0132
        L_0x0131:
            r3 = r7
        L_0x0132:
            r0.setVisibility(r3)
            t1.c r0 = r10.Y2()
            o8.x r0 = (o8.x) r0
            android.widget.TextView r0 = r0.f49464g
            java.util.ArrayList<java.lang.String> r3 = r10.V1
            if (r3 != 0) goto L_0x0145
            kotlin.jvm.internal.f0.S(r1)
            r3 = r2
        L_0x0145:
            java.lang.String r4 = "guest_network"
            boolean r3 = r3.contains(r4)
            if (r3 == 0) goto L_0x014f
            r3 = r6
            goto L_0x0150
        L_0x014f:
            r3 = r7
        L_0x0150:
            r0.setVisibility(r3)
            t1.c r0 = r10.Y2()
            o8.x r0 = (o8.x) r0
            android.widget.TextView r0 = r0.f49463f
            java.util.ArrayList<java.lang.String> r3 = r10.V1
            if (r3 != 0) goto L_0x0163
            kotlin.jvm.internal.f0.S(r1)
            r3 = r2
        L_0x0163:
            boolean r3 = r3.contains(r4)
            if (r3 == 0) goto L_0x016b
            r3 = r6
            goto L_0x016c
        L_0x016b:
            r3 = r7
        L_0x016c:
            r0.setVisibility(r3)
            t1.c r0 = r10.Y2()
            o8.x r0 = (o8.x) r0
            android.widget.TextView r0 = r0.f49466i
            java.util.ArrayList<java.lang.String> r3 = r10.V1
            if (r3 != 0) goto L_0x017f
            kotlin.jvm.internal.f0.S(r1)
            r3 = r2
        L_0x017f:
            java.lang.String r4 = "multi_ssid"
            boolean r3 = r3.contains(r4)
            if (r3 == 0) goto L_0x0189
            r3 = r6
            goto L_0x018a
        L_0x0189:
            r3 = r7
        L_0x018a:
            r0.setVisibility(r3)
            t1.c r0 = r10.Y2()
            o8.x r0 = (o8.x) r0
            android.widget.TextView r0 = r0.f49465h
            java.util.ArrayList<java.lang.String> r3 = r10.V1
            if (r3 != 0) goto L_0x019d
            kotlin.jvm.internal.f0.S(r1)
            goto L_0x019e
        L_0x019d:
            r2 = r3
        L_0x019e:
            boolean r1 = r2.contains(r4)
            if (r1 == 0) goto L_0x01a6
            r1 = r6
            goto L_0x01a7
        L_0x01a6:
            r1 = r7
        L_0x01a7:
            r0.setVisibility(r1)
            t1.c r0 = r10.Y2()
            o8.x r0 = (o8.x) r0
            android.widget.TextView r0 = r0.f49460c
            boolean r1 = r10.f39314b2
            if (r1 == 0) goto L_0x01b8
            r1 = r6
            goto L_0x01b9
        L_0x01b8:
            r1 = r7
        L_0x01b9:
            r0.setVisibility(r1)
            t1.c r0 = r10.Y2()
            o8.x r0 = (o8.x) r0
            android.widget.TextView r0 = r0.f49459b
            boolean r1 = r10.f39314b2
            if (r1 == 0) goto L_0x01c9
            goto L_0x01ca
        L_0x01c9:
            r6 = r7
        L_0x01ca:
            r0.setVisibility(r6)
            t1.c r0 = r10.Y2()
            o8.x r0 = (o8.x) r0
            android.widget.TextView r0 = r0.f49469l
            java.lang.String r1 = "viewBinding.routerSecurityTitle"
            kotlin.jvm.internal.f0.o(r0, r1)
            com.tplink.design.util.accessibility.d r0 = com.tplink.design.util.accessibility.g.g(r0)
            r0.t()
            t1.c r0 = r10.Y2()
            o8.x r0 = (o8.x) r0
            android.widget.TextView r0 = r0.f49474q
            java.lang.String r1 = "viewBinding.wirelessSecurityTitle"
            kotlin.jvm.internal.f0.o(r0, r1)
            com.tplink.design.util.accessibility.d r0 = com.tplink.design.util.accessibility.g.g(r0)
            r0.t()
            t1.c r0 = r10.Y2()
            o8.x r0 = (o8.x) r0
            android.widget.TextView r0 = r0.f49460c
            java.lang.String r1 = "viewBinding.deviceSecurityTitle"
            kotlin.jvm.internal.f0.o(r0, r1)
            com.tplink.design.util.accessibility.d r0 = com.tplink.design.util.accessibility.g.g(r0)
            r0.t()
            t1.c r0 = r10.Y2()
            o8.x r0 = (o8.x) r0
            android.widget.TextView r0 = r0.f49469l
            r10.C0(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.security.homeshield.view.SecurityScanNoteSheetFragment.u3():void");
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        U1(Boolean.FALSE);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        k2(Integer.valueOf(c.f.mp_svg_nav_cross));
        g2(Integer.valueOf(c.k.common_close));
        S1(Integer.valueOf(c.d.sheet_security_scan_note));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable(f39312v2) : null;
        f0.n(serializable, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.String> }");
        this.V1 = (ArrayList) serializable;
        Bundle arguments2 = getArguments();
        this.f39314b2 = arguments2 != null ? arguments2.getBoolean(f39313w2) : false;
        u3();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: s3 */
    public x G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        x a10 = x.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }
}
