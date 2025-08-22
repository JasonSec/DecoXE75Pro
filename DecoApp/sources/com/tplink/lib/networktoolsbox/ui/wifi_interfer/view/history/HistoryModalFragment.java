package com.tplink.lib.networktoolsbox.ui.wifi_interfer.view.history;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.HistoryStep;
import com.tplink.lib.networktoolsbox.ui.wifi_interfer.model.ApTestResult;
import ic.h0;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b'\u0010(J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0018\u0010\n\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J\u001a\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J\u0012\u0010\u0012\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016J\u0010\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0016H\u0016R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001b\u0010&\u001a\u00020!8BX\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006)"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/view/history/HistoryModalFragment;", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet;", "Llc/a;", "Lkotlin/d1;", "I2", "J2", "Landroidx/fragment/app/Fragment;", "fragment", "", "tag", "G2", "targetFragment", "K2", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "L1", "onCreate", "Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/HistoryStep;", "step", "d0", "Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/model/ApTestResult;", "result", "C", "Lic/h0;", "X", "Lic/h0;", "mBinding", "Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/view/history/WifiInterferHistoryApTestFragment;", "Y", "Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/view/history/WifiInterferHistoryApTestFragment;", "apHistoryDetail", "Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/view/history/HistoryListShareFragment;", "Z", "Lkotlin/p;", "H2", "()Lcom/tplink/lib/networktoolsbox/ui/wifi_interfer/view/history/HistoryListShareFragment;", "historyListFragment", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class HistoryModalFragment extends TPModalBottomSheet implements lc.a {
    private h0 X;
    private WifiInterferHistoryApTestFragment Y;
    @NotNull
    private final p Z = r.a(HistoryModalFragment$historyListFragment$2.f54881a);

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f54880a;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        static {
            /*
                com.tplink.lib.networktoolsbox.ui.wifi_interfer.HistoryStep[] r0 = com.tplink.lib.networktoolsbox.ui.wifi_interfer.HistoryStep.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.lib.networktoolsbox.ui.wifi_interfer.HistoryStep r1 = com.tplink.lib.networktoolsbox.ui.wifi_interfer.HistoryStep.HISTORY_LIST     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.tplink.lib.networktoolsbox.ui.wifi_interfer.HistoryStep r1 = com.tplink.lib.networktoolsbox.ui.wifi_interfer.HistoryStep.AP_HISTORY_DETAIL     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f54880a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.wifi_interfer.view.history.HistoryModalFragment.a.<clinit>():void");
        }
    }

    private final void G2(Fragment fragment, String str) {
        getChildFragmentManager().u().g(c.i.fragment_ly, fragment, str).r();
    }

    private final HistoryListShareFragment H2() {
        return (HistoryListShareFragment) this.Z.getValue();
    }

    private final void I2() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        Z1(Integer.valueOf(c.s.ThemeOverlay_NetworkTools_BottomSheetDialog));
        X1(false);
        S1(Integer.valueOf(c.l.tools_fragment_modal_base));
    }

    private final void J2() {
        HistoryListShareFragment H2 = H2();
        String name = H2().getClass().getName();
        f0.o(name, "historyListFragment.javaClass.name");
        G2(H2, name);
    }

    private final void K2(Fragment fragment, String str) {
        getChildFragmentManager().u().D(c.i.fragment_ly, fragment, str).o((String) null).r();
    }

    public void C(@NotNull ApTestResult apTestResult) {
        f0.p(apTestResult, "result");
        WifiInterferHistoryApTestFragment a10 = WifiInterferHistoryApTestFragment.f54882m.a(0, apTestResult);
        this.Y = a10;
        WifiInterferHistoryApTestFragment wifiInterferHistoryApTestFragment = null;
        if (a10 == null) {
            f0.S("apHistoryDetail");
            a10 = null;
        }
        WifiInterferHistoryApTestFragment wifiInterferHistoryApTestFragment2 = this.Y;
        if (wifiInterferHistoryApTestFragment2 == null) {
            f0.S("apHistoryDetail");
        } else {
            wifiInterferHistoryApTestFragment = wifiInterferHistoryApTestFragment2;
        }
        String name = wifiInterferHistoryApTestFragment.getClass().getName();
        f0.o(name, "apHistoryDetail.javaClass.name");
        K2(a10, name);
    }

    public void L1(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "view");
        super.L1(view, bundle);
        h0 a10 = h0.a(view);
        f0.o(a10, "bind(view)");
        this.X = a10;
        J2();
    }

    public void d0(@NotNull HistoryStep historyStep) {
        f0.p(historyStep, "step");
        int i10 = a.f54880a[historyStep.ordinal()];
        if (i10 == 1) {
            dismiss();
        } else if (i10 == 2) {
            HistoryListShareFragment H2 = H2();
            String name = H2().getClass().getName();
            f0.o(name, "historyListFragment.javaClass.name");
            K2(H2, name);
        }
    }

    public void onCreate(@Nullable Bundle bundle) {
        I2();
        super.onCreate(bundle);
    }
}
