package wa;

import chip.devicecontroller.ChipDeviceController;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.matter.exception.MatterActionException;
import com.tplink.matter.b;
import io.reactivex.g0;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import va.c;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\u0010'\u001a\u0010\u0012\f\b\u0000\u0012\b\u0012\u0004\u0012\u00020$0#0\"¢\u0006\u0004\b2\u00103J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\n\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004H\u0016J@\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000fH\u0016J\"\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\t\u001a\u00020\u0004H\u0016J\b\u0010\u0018\u001a\u00020\u0002H\u0016J\u0010\u0010\u0019\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0004H\u0016J\u0010\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u000fH\u0016J\u0010\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0004H\u0016J\b\u0010\u001e\u001a\u00020\u0002H\u0016J\u0012\u0010!\u001a\u00020\u00022\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016R\"\u0010'\u001a\u0010\u0012\f\b\u0000\u0012\b\u0012\u0004\u0012\u00020$0#0\"8\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010*\u001a\u0004\u0018\u00010\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010,\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010)R\u0016\u0010/\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00101\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u0010.¨\u00064"}, d2 = {"Lwa/a;", "Lchip/devicecontroller/ChipDeviceController$CompletionListener;", "Lkotlin/d1;", "onConnectDeviceComplete", "", "status", "onStatusUpdate", "", "nodeId", "errorCode", "onCommissioningComplete", "vendorId", "productId", "wifiEndPoint", "threadEndPoint", "", "vendorNameByteArray", "productNameByteArray", "partNumberByteArray", "onReadCommissioningInfo", "p0", "", "stage", "onCommissioningStatusUpdate", "onNotifyChipConnectionClosed", "onPairingComplete", "csr", "onOpCSRGenerationComplete", "code", "onPairingDeleted", "onCloseBleComplete", "", "error", "onError", "Lio/reactivex/g0;", "Lcom/tplink/apps/extensions/resource/k;", "Lva/c;", "a", "Lio/reactivex/g0;", "mObserver", "b", "Ljava/lang/String;", "TAG", "c", "mLastErrorStage", "d", "I", "mWifiEndPoint", "e", "mThreadEndPoint", "<init>", "(Lio/reactivex/g0;)V", "matter_release"}, k = 1, mv = {1, 7, 1})
public final class a implements ChipDeviceController.CompletionListener {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final g0<? super k<c>> f52669a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final String f52670b = n0.d(a.class).t();
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private String f52671c;

    /* renamed from: d  reason: collision with root package name */
    private int f52672d = 65535;

    /* renamed from: e  reason: collision with root package name */
    private int f52673e = 65535;

    public a(@NotNull g0<? super k<c>> g0Var) {
        f0.p(g0Var, "mObserver");
        this.f52669a = g0Var;
    }

    public void onCloseBleComplete() {
        td.a.e(this.f52670b, "ConnectionCallback:onCloseBleComplete");
    }

    public void onCommissioningComplete(long j10, int i10) {
        MatterActionException matterActionException;
        g0<? super k<c>> g0Var;
        g0<? super k<c>> g0Var2;
        MatterActionException matterActionException2;
        String str = this.f52670b;
        td.a.e(str, j10 + " onCommissioningComplete: " + i10 + ' ');
        if (i10 == b.f57331a.l()) {
            td.a.l(this.f52670b, "onCommissioningComplete:start notify deco commission to send commission-complete");
            this.f52669a.onNext(k.f29754e.g(new c(0)));
            this.f52669a.onComplete();
            return;
        }
        if (i10 != 47) {
            if (i10 != 241) {
                String str2 = this.f52671c;
                if (f0.g(str2, b.f57347q) ? true : f0.g(str2, b.f57348r)) {
                    td.a.g(this.f52670b, "onCommissioningComplete:iot connect network fail 2");
                    g0Var2 = this.f52669a;
                    matterActionException2 = new MatterActionException(1004, "connect to Wi-Fi fail");
                } else {
                    td.a.g(this.f52670b, "onCommissioningComplete:other fail");
                    g0Var = this.f52669a;
                    matterActionException = new MatterActionException(1005, "unknown fail");
                    g0Var.onError(matterActionException);
                    return;
                }
            } else {
                td.a.g(this.f52670b, "onCommissioningComplete:iot connect network fail 1");
                g0Var2 = this.f52669a;
                matterActionException2 = new MatterActionException(1004, "connect to Wi-Fi fail");
            }
        } else if (this.f52672d != 65535 || this.f52673e == 65535) {
            g0Var = this.f52669a;
            matterActionException = new MatterActionException(1005, "unknown fail");
            g0Var.onError(matterActionException);
            return;
        } else {
            g0Var2 = this.f52669a;
            matterActionException2 = new MatterActionException(1015, "only support thread protocol");
        }
        g0Var2.onError(matterActionException2);
    }

    public void onCommissioningStatusUpdate(long j10, @Nullable String str, int i10) {
        if (i10 != b.f57331a.l()) {
            this.f52671c = str;
            String str2 = this.f52670b;
            td.a.g(str2, "onCommissioningStatusUpdate:error stage: " + this.f52671c);
        }
    }

    public void onConnectDeviceComplete() {
        td.a.e(this.f52670b, "onConnectDeviceComplete");
    }

    public void onError(@Nullable Throwable th2) {
        String str = this.f52670b;
        td.a.g(str, "ConnectionCallback:onError: " + th2);
        this.f52669a.onError(th2 == null ? new MatterActionException(1005, "ConnectionCallback error") : new MatterActionException(1005, "ConnectionCallback error", th2));
    }

    public void onNotifyChipConnectionClosed() {
    }

    public void onOpCSRGenerationComplete(@NotNull byte[] bArr) {
        f0.p(bArr, "csr");
        td.a.e(this.f52670b, "ConnectionCallback:onOpCSRGenerationComplete");
    }

    public void onPairingComplete(int i10) {
        String str = this.f52670b;
        td.a.e(str, "ConnectionCallback:onPairingComplete: " + i10);
        if (i10 != b.f57331a.l()) {
            td.a.g(this.f52670b, "onPairingComplete:fail");
            g0<? super k<c>> g0Var = this.f52669a;
            g0Var.onError(new MatterActionException(1006, "create PASE session fail : " + i10));
        }
    }

    public void onPairingDeleted(int i10) {
        String str = this.f52670b;
        td.a.e(str, "ConnectionCallback:onPairingDeleted: " + i10);
    }

    public void onReadCommissioningInfo(int i10, int i11, int i12, int i13, @NotNull byte[] bArr, @NotNull byte[] bArr2, @NotNull byte[] bArr3) {
        String str;
        String str2;
        f0.p(bArr, "vendorNameByteArray");
        f0.p(bArr2, "productNameByteArray");
        f0.p(bArr3, "partNumberByteArray");
        String str3 = this.f52670b;
        td.a.l(str3, "onReadCommissioningInfo: " + i10 + ' ' + i11 + ' ' + bArr + ' ' + bArr2);
        this.f52672d = i12;
        this.f52673e = i13;
        String str4 = "";
        try {
            Charset charset = StandardCharsets.UTF_8;
            f0.o(charset, "UTF_8");
            str = new String(bArr, charset);
        } catch (Throwable unused) {
            td.a.g(this.f52670b, "onReadCommissioningInfo: parse vendor name fail");
            str = str4;
        }
        try {
            Charset charset2 = StandardCharsets.UTF_8;
            f0.o(charset2, "UTF_8");
            str2 = new String(bArr2, charset2);
        } catch (Throwable unused2) {
            td.a.g(this.f52670b, "onReadCommissioningInfo: parse product name fail");
            str2 = str4;
        }
        try {
            Charset charset3 = StandardCharsets.UTF_8;
            f0.o(charset3, "UTF_8");
            str4 = new String(bArr3, charset3);
        } catch (Throwable unused3) {
            td.a.g(this.f52670b, "onReadCommissioningInfo: parse part number fail");
        }
        String str5 = this.f52670b;
        td.a.l(str5, "onReadCommissioningInfo: " + str + ' ' + str2 + ' ' + str4);
        this.f52669a.onNext(k.f29754e.e(new c(1003, str, str2, str4)));
    }

    public void onStatusUpdate(int i10) {
        String str = this.f52670b;
        td.a.e(str, "Pairing status update: " + i10);
    }
}
