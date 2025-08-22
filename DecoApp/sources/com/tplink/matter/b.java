package com.tplink.matter;

import android.annotation.SuppressLint;
import android.app.Application;
import android.bluetooth.BluetoothGatt;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import chip.devicecontroller.AttestationInfo;
import chip.devicecontroller.ChipDeviceController;
import chip.devicecontroller.ControllerParams;
import chip.devicecontroller.DeviceAttestationDelegate;
import chip.devicecontroller.KeypairDelegate;
import chip.devicecontroller.NetworkCredentials;
import chip.devicecontroller.OperationalKeyConfig;
import chip.platform.AndroidBleManager;
import chip.platform.AndroidChipPlatform;
import chip.platform.ChipMdnsCallbackImpl;
import chip.platform.DiagnosticDataProviderImpl;
import chip.platform.NsdManagerServiceBrowser;
import chip.platform.NsdManagerServiceResolver;
import chip.platform.PreferencesConfigurationManager;
import chip.platform.PreferencesKeyValueStoreManager;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0018\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003vTWB\t\b\u0002¢\u0006\u0004\bt\u0010uJl\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00062\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0013J@\u0010\u001a\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000bJ\u000e\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001bJ\u0006\u0010\u001e\u001a\u00020\u0006J\u0016\u0010\"\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 J\u0006\u0010#\u001a\u00020\u0006J&\u0010&\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\b\u0010(\u001a\u0004\u0018\u00010'J\u000e\u0010*\u001a\u00020\u00062\u0006\u0010)\u001a\u00020'J\u0006\u0010+\u001a\u00020\u0006J\u000e\u0010.\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,J\u0006\u0010/\u001a\u00020\u0006J\u0012\u00101\u001a\u0004\u0018\u0001002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J;\u00109\u001a\u00020\u00062\b\u00103\u001a\u0004\u0018\u0001022\u0006\u00104\u001a\u00020\u00042\b\u00105\u001a\u0004\u0018\u00010\u000b2\u0006\u00106\u001a\u00020\u000b2\b\u00108\u001a\u0004\u0018\u000107¢\u0006\u0004\b9\u0010:J\u0006\u0010<\u001a\u00020;J\u0006\u0010=\u001a\u00020;J\u000e\u0010>\u001a\u00020;2\u0006\u0010\u0012\u001a\u00020\u0006J\u0016\u0010A\u001a\u00020;2\u0006\u0010?\u001a\u00020\u000b2\u0006\u0010@\u001a\u00020\u0006J2\u0010B\u001a\u00020\u00062\b\u00103\u001a\u0004\u0018\u0001022\u0006\u00104\u001a\u00020\u00042\u0006\u00105\u001a\u00020\u000b2\u0006\u00106\u001a\u00020\u000b2\b\u00108\u001a\u0004\u0018\u000107J.\u0010G\u001a\u00020\u00062\u0006\u0010D\u001a\u00020C2\u0006\u0010E\u001a\u00020\u00042\u0006\u00105\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020\u00042\u0006\u00106\u001a\u00020\u000bJ\u000e\u0010J\u001a\u00020I2\u0006\u0010H\u001a\u00020\u0002J\b\u0010K\u001a\u00020;H\u0007J\b\u0010L\u001a\u0004\u0018\u000102J\u0010\u0010N\u001a\u00020;2\b\u0010M\u001a\u0004\u0018\u000102J\u000e\u0010P\u001a\u00020C2\u0006\u0010O\u001a\u00020CJ\u0016\u0010Q\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010K\u001a\u00020\u000bJ\u0006\u0010R\u001a\u00020\u000bJ\u0006\u0010S\u001a\u00020\u000bR\u0014\u0010V\u001a\u00020C8\u0002XT¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010Y\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010\\\u001a\u0004\u0018\u0001008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0018\u0010^\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u0010]R\u0016\u0010a\u001a\u00020_8\u0002@\u0002X.¢\u0006\u0006\n\u0004\bQ\u0010`R\u0018\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bS\u0010bR\u0018\u0010M\u001a\u0004\u0018\u0001028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010cR\u0018\u0010e\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bR\u0010dR\u0014\u0010g\u001a\u00020\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b1\u0010fR\u0014\u0010i\u001a\u00020\u00048\u0006XT¢\u0006\u0006\n\u0004\bL\u0010hR\u001a\u0010l\u001a\u00020\u00048\u0006XD¢\u0006\f\n\u0004\bj\u0010h\u001a\u0004\bj\u0010kR\u0014\u0010m\u001a\u00020\u00048\u0006XT¢\u0006\u0006\n\u0004\b(\u0010hR\u0014\u0010n\u001a\u00020\u00048\u0006XT¢\u0006\u0006\n\u0004\bJ\u0010hR\u0014\u0010o\u001a\u00020\u00048\u0006XT¢\u0006\u0006\n\u0004\b\u0015\u0010hR\u0014\u0010p\u001a\u00020\u00048\u0006XT¢\u0006\u0006\n\u0004\b&\u0010hR\u0014\u0010q\u001a\u00020C8\u0006XT¢\u0006\u0006\n\u0004\b9\u0010UR\u0014\u0010r\u001a\u00020C8\u0006XT¢\u0006\u0006\n\u0004\bB\u0010UR\u0014\u0010s\u001a\u00020\u00048\u0006XT¢\u0006\u0006\n\u0004\bG\u0010h¨\u0006w"}, d2 = {"Lcom/tplink/matter/b;", "", "Landroid/content/Context;", "context", "", "vendorId", "", "skipCommissionComplete", "", "icac", "rcac", "", "fabricId", "appNoc", "Lchip/devicecontroller/KeypairDelegate;", "keypairDelegate", "ipk", "adminSubject", "skipDAC", "", "paaList", "o", "rootNodeId", "nocPublicKey", "validityStart", "validityEnd", "h", "Lchip/devicecontroller/ChipDeviceController$NOCChainIssuer;", "issuer", "x", "G", "failSafeExpiryTimeoutSecs", "Lchip/devicecontroller/DeviceAttestationDelegate;", "delegate", "v", "D", "Lchip/devicecontroller/OperationalKeyConfig;", "operationalKeyConfig", "p", "Lcom/tplink/matter/b$c;", "m", "logger", "w", "E", "Lchip/devicecontroller/ChipDeviceController$CompletionListener;", "commissionFlowListener", "u", "F", "Lchip/platform/AndroidChipPlatform;", "j", "Landroid/bluetooth/BluetoothGatt;", "gatt", "connId", "deviceId", "setupPinCode", "Lchip/devicecontroller/NetworkCredentials;", "network", "q", "(Landroid/bluetooth/BluetoothGatt;ILjava/lang/Long;JLchip/devicecontroller/NetworkCredentials;)Z", "Lkotlin/d1;", "B", "C", "A", "iotNodeId", "ignoreDACFail", "e", "r", "", "address", "port", "discriminator", "s", "contorllerContext", "Lchip/devicecontroller/ChipDeviceController;", "n", "y", "k", "bluetoothGatt", "z", "pemStr", "t", "f", "i", "g", "b", "Ljava/lang/String;", "TAG", "c", "Lchip/devicecontroller/ChipDeviceController;", "chipDeviceController", "d", "Lchip/platform/AndroidChipPlatform;", "androidPlatform", "Lcom/tplink/matter/b$c;", "matterLog", "Landroid/app/Application;", "Landroid/app/Application;", "mApplication", "Lchip/devicecontroller/ChipDeviceController$CompletionListener;", "Landroid/bluetooth/BluetoothGatt;", "Ljava/lang/Long;", "mNodeId", "J", "chipStartTimeSec", "I", "VENDOR_ID", "l", "()I", "ERROR_CODE_SUCCESS", "ERROR_PAA_NOT_FOUND", "ERROR_DEVICE_CONNECT_NETWORK_FAIL", "ERROR_INVALID_ARGUMENT", "ERROR_SEND_COMMAND_TIME_OUT", "STAGE_WIFI_SETUP", "STAGE_WIFI_ENABLE", "INVALID_END_POINT_ID", "<init>", "()V", "a", "libtpmatter_release"}, k = 1, mv = {1, 6, 0})
public final class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final b f57331a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final String f57332b = "Matter-SDK";
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    public static ChipDeviceController f57333c = null;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private static AndroidChipPlatform f57334d = null;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    public static c f57335e = null;

    /* renamed from: f  reason: collision with root package name */
    private static Application f57336f = null;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    public static ChipDeviceController.CompletionListener f57337g = null;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private static BluetoothGatt f57338h = null;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    public static Long f57339i = null;

    /* renamed from: j  reason: collision with root package name */
    private static final long f57340j;

    /* renamed from: k  reason: collision with root package name */
    public static final int f57341k = 65524;

    /* renamed from: l  reason: collision with root package name */
    private static final int f57342l = 0;

    /* renamed from: m  reason: collision with root package name */
    public static final int f57343m = 240;

    /* renamed from: n  reason: collision with root package name */
    public static final int f57344n = 241;

    /* renamed from: o  reason: collision with root package name */
    public static final int f57345o = 47;

    /* renamed from: p  reason: collision with root package name */
    public static final int f57346p = 50;
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    public static final String f57347q = "WiFiNetworkSetup";
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public static final String f57348r = "WiFiNetworkEnable";

    /* renamed from: s  reason: collision with root package name */
    public static final int f57349s = 65535;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\n\u0010\u000bJ \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\f"}, d2 = {"Lcom/tplink/matter/b$a;", "Lchip/devicecontroller/DeviceAttestationDelegate;", "", "devicePtr", "Lchip/devicecontroller/AttestationInfo;", "attestationInfo", "", "errorCode", "Lkotlin/d1;", "onDeviceAttestationCompleted", "<init>", "()V", "libtpmatter_release"}, k = 1, mv = {1, 6, 0})
    private static final class a implements DeviceAttestationDelegate {
        public void onDeviceAttestationCompleted(long j10, @NotNull AttestationInfo attestationInfo, int i10) {
            f0.p(attestationInfo, "attestationInfo");
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0003\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b!\u0010\"J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\n\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004H\u0016J@\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000fH\u0016J\"\u0010\u0016\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\t\u001a\u00020\u0004H\u0016J\b\u0010\u0017\u001a\u00020\u0002H\u0016J\u0010\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0004H\u0016J\u0010\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u000fH\u0016J\u0010\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0004H\u0016J\b\u0010\u001d\u001a\u00020\u0002H\u0016J\u0012\u0010 \u001a\u00020\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¨\u0006#"}, d2 = {"Lcom/tplink/matter/b$b;", "Lchip/devicecontroller/ChipDeviceController$CompletionListener;", "Lkotlin/d1;", "onConnectDeviceComplete", "", "status", "onStatusUpdate", "", "nodeId", "errorCode", "onCommissioningComplete", "vendorId", "productId", "wifiEndpointId", "threadEndpointId", "", "vendorName", "productName", "partNumber", "onReadCommissioningInfo", "", "stage", "onCommissioningStatusUpdate", "onNotifyChipConnectionClosed", "code", "onPairingComplete", "csr", "onOpCSRGenerationComplete", "onPairingDeleted", "onCloseBleComplete", "", "error", "onError", "<init>", "()V", "libtpmatter_release"}, k = 1, mv = {1, 6, 0})
    /* renamed from: com.tplink.matter.b$b  reason: collision with other inner class name */
    public static final class C0456b implements ChipDeviceController.CompletionListener {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final C0456b f57350a = new C0456b();

        private C0456b() {
        }

        public void onCloseBleComplete() {
            c c10 = b.f57335e;
            if (c10 != null) {
                c10.g(b.f57332b, "onCloseBleComplete");
            }
            ChipDeviceController.CompletionListener b10 = b.f57337g;
            if (b10 != null) {
                b10.onCloseBleComplete();
            }
        }

        public void onCommissioningComplete(long j10, int i10) {
            c c10 = b.f57335e;
            if (c10 != null) {
                c10.g(b.f57332b, j10 + " onCommissioningComplete: " + i10 + ' ');
            }
            ChipDeviceController.CompletionListener b10 = b.f57337g;
            if (b10 != null) {
                b10.onCommissioningComplete(j10, i10);
            }
        }

        public void onCommissioningStatusUpdate(long j10, @Nullable String str, int i10) {
            c c10 = b.f57335e;
            if (c10 != null) {
                c10.g(b.f57332b, "onCommissioningStatusUpdate: nodeId:" + j10 + " stage:" + str + " errorCode:" + i10);
            }
            ChipDeviceController.CompletionListener b10 = b.f57337g;
            if (b10 != null) {
                b10.onCommissioningStatusUpdate(j10, str, i10);
            }
        }

        public void onConnectDeviceComplete() {
            c c10 = b.f57335e;
            if (c10 != null) {
                c10.g(b.f57332b, "onConnectDeviceComplete");
            }
            ChipDeviceController.CompletionListener b10 = b.f57337g;
            if (b10 != null) {
                b10.onConnectDeviceComplete();
            }
        }

        public void onError(@Nullable Throwable th2) {
            c c10 = b.f57335e;
            if (c10 != null) {
                c10.a(b.f57332b, "onError:error: " + th2);
            }
            ChipDeviceController.CompletionListener b10 = b.f57337g;
            if (b10 != null) {
                b10.onError(th2);
            }
        }

        public void onNotifyChipConnectionClosed() {
            c c10 = b.f57335e;
            if (c10 != null) {
                c10.g(b.f57332b, "onNotifyChipConnectionClosed");
            }
            ChipDeviceController.CompletionListener b10 = b.f57337g;
            if (b10 != null) {
                b10.onNotifyChipConnectionClosed();
            }
        }

        public void onOpCSRGenerationComplete(@NotNull byte[] bArr) {
            f0.p(bArr, "csr");
            c c10 = b.f57335e;
            if (c10 != null) {
                c10.g(b.f57332b, "onOpCSRGenerationComplete");
            }
            ChipDeviceController.CompletionListener b10 = b.f57337g;
            if (b10 != null) {
                b10.onOpCSRGenerationComplete(bArr);
            }
        }

        public void onPairingComplete(int i10) {
            c c10 = b.f57335e;
            if (c10 != null) {
                c10.g(b.f57332b, "onPairingComplete:code: " + i10);
            }
            ChipDeviceController.CompletionListener b10 = b.f57337g;
            if (b10 != null) {
                b10.onPairingComplete(i10);
            }
        }

        public void onPairingDeleted(int i10) {
            c c10 = b.f57335e;
            if (c10 != null) {
                c10.g(b.f57332b, "onPairingDeleted:code: " + i10);
            }
            ChipDeviceController.CompletionListener b10 = b.f57337g;
            if (b10 != null) {
                b10.onPairingDeleted(i10);
            }
        }

        public void onReadCommissioningInfo(int i10, int i11, int i12, int i13, @NotNull byte[] bArr, @NotNull byte[] bArr2, @NotNull byte[] bArr3) {
            byte[] bArr4 = bArr;
            f0.p(bArr, "vendorName");
            f0.p(bArr2, "productName");
            f0.p(bArr3, "partNumber");
            c c10 = b.f57335e;
            if (c10 != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("onReadCommissioningInfo: vendorId:");
                int i14 = i10;
                sb2.append(i10);
                sb2.append(" productId:");
                int i15 = i11;
                sb2.append(i11);
                sb2.append(" wifiEndpointId:");
                int i16 = i12;
                sb2.append(i12);
                sb2.append(" threadEndpointId:");
                int i17 = i13;
                sb2.append(i13);
                c10.g(b.f57332b, sb2.toString());
            } else {
                int i18 = i10;
                int i19 = i11;
                int i20 = i12;
                int i21 = i13;
            }
            ChipDeviceController.CompletionListener b10 = b.f57337g;
            if (b10 != null) {
                b10.onReadCommissioningInfo(i10, i11, i12, i13, bArr, bArr2, bArr3);
            }
        }

        public void onStatusUpdate(int i10) {
            c c10 = b.f57335e;
            if (c10 != null) {
                c10.g(b.f57332b, "onStatusUpdate: " + i10);
            }
            ChipDeviceController.CompletionListener b10 = b.f57337g;
            if (b10 != null) {
                b10.onStatusUpdate(i10);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&J\u0018\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¨\u0006\t"}, d2 = {"Lcom/tplink/matter/b$c;", "", "", "tag", "text", "Lkotlin/d1;", "g", "a", "b", "libtpmatter_release"}, k = 1, mv = {1, 6, 0})
    public interface c {
        void a(@NotNull String str, @NotNull String str2);

        void b(@NotNull String str, @NotNull String str2);

        void g(@NotNull String str, @NotNull String str2);
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/matter/b$d", "Ljava/lang/Runnable;", "Lkotlin/d1;", "run", "libtpmatter_release"}, k = 1, mv = {1, 6, 0})
    public static final class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ long f57351a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f57352b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f57353c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f57354d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ long f57355e;

        d(long j10, String str, int i10, int i11, long j11) {
            this.f57351a = j10;
            this.f57352b = str;
            this.f57353c = i10;
            this.f57354d = i11;
            this.f57355e = j11;
        }

        public void run() {
            if (b.f57333c != null) {
                b bVar = b.f57331a;
                b.f57339i = Long.valueOf(this.f57351a);
                c c10 = b.f57335e;
                if (c10 != null) {
                    c10.g(b.f57332b, "pairDeviceWithCustomFlow:setNOCChainIssuer");
                }
                c c11 = b.f57335e;
                if (c11 != null) {
                    c11.b(b.f57332b, "pairDeviceWithCustomFlow:add GlobalCommissionFlowCallback");
                }
                ChipDeviceController a10 = b.f57333c;
                if (a10 != null) {
                    a10.setCompletionListener(C0456b.f57350a);
                }
                c c12 = b.f57335e;
                if (c12 != null) {
                    c12.g(b.f57332b, "pairDeviceWithCustomFlow:start pairWithCustomFlow");
                }
                ChipDeviceController a11 = b.f57333c;
                if (a11 != null) {
                    a11.pairDeviceWithAddress(this.f57351a, this.f57352b, this.f57353c, this.f57354d, this.f57355e, (byte[]) null);
                }
            }
        }
    }

    static {
        b bVar = new b();
        f57331a = bVar;
        f57340j = bVar.f(new Date(100, 0, 1, 0, 0).getTime(), 1000);
    }

    private b() {
    }

    public final void A(boolean z10) {
        c cVar = f57335e;
        if (cVar != null) {
            cVar.g(f57332b, "setSkipDAC");
        }
        ChipDeviceController chipDeviceController = f57333c;
        if (chipDeviceController != null) {
            c cVar2 = f57335e;
            if (cVar2 != null) {
                cVar2.g(f57332b, "setSkipDAC:not null");
            }
            chipDeviceController.setSkipDAC(z10);
        }
    }

    public final void B() {
        c cVar = f57335e;
        if (cVar != null) {
            cVar.g(f57332b, "shutDownCommissioning");
        }
        ChipDeviceController chipDeviceController = f57333c;
        if (chipDeviceController != null) {
            c cVar2 = f57335e;
            if (cVar2 != null) {
                cVar2.g(f57332b, "shutDownCommissioning:not null");
            }
            chipDeviceController.shutdownCommissioning();
        }
    }

    public final void C() {
        c cVar = f57335e;
        if (cVar != null) {
            cVar.g(f57332b, "stopPairing");
        }
        ChipDeviceController chipDeviceController = f57333c;
        if (chipDeviceController != null) {
            c cVar2 = f57335e;
            if (cVar2 != null) {
                cVar2.g(f57332b, "stopPairing:not null");
            }
            Long l10 = f57339i;
            if (l10 != null) {
                try {
                    chipDeviceController.stopDevicePairing(chipDeviceController.getDeviceBeingCommissionedPointer(l10.longValue()));
                    chipDeviceController.shutdownCommissioning();
                    d1 d1Var = d1.f92397a;
                } catch (Throwable th2) {
                    c cVar3 = f57335e;
                    if (cVar3 != null) {
                        cVar3.a(f57332b, "stopPairing:exception: " + th2);
                        d1 d1Var2 = d1.f92397a;
                    }
                }
            }
        }
    }

    public final boolean D() {
        ChipDeviceController chipDeviceController = f57333c;
        if (chipDeviceController == null) {
            return false;
        }
        if (chipDeviceController == null) {
            return true;
        }
        chipDeviceController.setDeviceAttestationDelegate(0, new a());
        return true;
    }

    public final boolean E() {
        f57335e = null;
        return true;
    }

    public final boolean F() {
        f57337g = null;
        return true;
    }

    public final boolean G() {
        ChipDeviceController chipDeviceController = f57333c;
        if (chipDeviceController == null) {
            return false;
        }
        if (chipDeviceController == null) {
            return true;
        }
        chipDeviceController.setNOCChainIssuer((ChipDeviceController.NOCChainIssuer) null);
        return true;
    }

    public final void e(long j10, boolean z10) {
        c cVar = f57335e;
        if (cVar != null) {
            cVar.g(f57332b, "continueCommissionAfterDAC");
        }
        ChipDeviceController chipDeviceController = f57333c;
        if (chipDeviceController != null) {
            c cVar2 = f57335e;
            if (cVar2 != null) {
                cVar2.g(f57332b, "continueCommissionAfterDAC:not null");
            }
            chipDeviceController.continueCommissioning(j10, z10);
        }
    }

    public final long f(long j10, long j11) {
        long j12 = j10 / j11;
        return ((j10 ^ j11) >= 0 || j11 * j12 == j10) ? j12 : j12 - 1;
    }

    public final long g() {
        Calendar instance = Calendar.getInstance();
        instance.setTime(new Date());
        instance.add(1, 10);
        long f10 = f(instance.getTimeInMillis(), 1000);
        c cVar = f57335e;
        if (cVar != null) {
            cVar.b(f57332b, "generateEndTime:endTime: " + f10);
        }
        c cVar2 = f57335e;
        if (cVar2 != null) {
            cVar2.b(f57332b, "generateEndTime:chipTimeStart: " + f57340j);
        }
        long j10 = f10 - f57340j;
        c cVar3 = f57335e;
        if (cVar3 != null) {
            cVar3.b(f57332b, "generateEndTime:result: " + j10);
        }
        return j10;
    }

    @Nullable
    public final byte[] h(long j10, long j11, @NotNull byte[] bArr, @NotNull KeypairDelegate keypairDelegate, @NotNull byte[] bArr2, long j12, long j13) {
        f0.p(bArr, "icac");
        f0.p(keypairDelegate, "keypairDelegate");
        f0.p(bArr2, "nocPublicKey");
        ChipDeviceController chipDeviceController = f57333c;
        if (chipDeviceController == null || chipDeviceController == null) {
            return null;
        }
        return chipDeviceController.generateNOCByICAC(j10, j11, bArr, keypairDelegate, bArr2, j12, j13);
    }

    public final long i() {
        Calendar instance = Calendar.getInstance();
        instance.setTime(new Date());
        instance.add(5, -1);
        long f10 = f(instance.getTimeInMillis(), 1000);
        c cVar = f57335e;
        if (cVar != null) {
            cVar.b(f57332b, "generateStartTime:start: " + f10);
        }
        c cVar2 = f57335e;
        if (cVar2 != null) {
            cVar2.b(f57332b, "generateStartTime:chipTimeStart: " + f57340j);
        }
        long j10 = f10 - f57340j;
        c cVar3 = f57335e;
        if (cVar3 != null) {
            cVar3.b(f57332b, "generateStartTime:result: " + j10);
        }
        return j10;
    }

    @Nullable
    public final AndroidChipPlatform j(@Nullable Context context) {
        if (f57334d == null && context != null) {
            ChipDeviceController.loadJni();
            f57334d = new AndroidChipPlatform(new AndroidBleManager(), new PreferencesKeyValueStoreManager(context), new PreferencesConfigurationManager(context), new NsdManagerServiceResolver(context, new NsdManagerServiceResolver.NsdManagerResolverAvailState()), new NsdManagerServiceBrowser(context), new ChipMdnsCallbackImpl(), new DiagnosticDataProviderImpl(context));
        }
        return f57334d;
    }

    @Nullable
    public final BluetoothGatt k() {
        return f57338h;
    }

    public final int l() {
        return f57342l;
    }

    @Nullable
    public final c m() {
        return f57335e;
    }

    @NotNull
    public final ChipDeviceController n(@NotNull Context context) {
        f0.p(context, "contorllerContext");
        j(context);
        return new ChipDeviceController(ControllerParams.newBuilder().setFabricId(1).setControllerVendorId(f57341k).build());
    }

    public final boolean o(@NotNull Context context, int i10, boolean z10, @NotNull byte[] bArr, @NotNull byte[] bArr2, long j10, @NotNull byte[] bArr3, @NotNull KeypairDelegate keypairDelegate, @NotNull byte[] bArr4, long j11, boolean z11, @NotNull List<byte[]> list) {
        f0.p(context, "context");
        f0.p(bArr, "icac");
        f0.p(bArr2, "rcac");
        f0.p(bArr3, "appNoc");
        f0.p(keypairDelegate, "keypairDelegate");
        f0.p(bArr4, "ipk");
        f0.p(list, "paaList");
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            Application application = (Application) applicationContext;
            f57336f = application;
            j(application);
            if (f57333c != null) {
                return true;
            }
            f57333c = new ChipDeviceController(ControllerParams.newBuilder().setControllerVendorId(i10).setSkipCommissioningComplete(z10).setRootCertificate(bArr2).setIntermediateCertificate(bArr).setOperationalCertificate(bArr3).setFabricId(j10).setKeypairDelegate(keypairDelegate).setAdminSubject(j11).setIpk(bArr4).setSkipDAC(z11).setPaaList(list).build());
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.app.Application");
    }

    public final boolean p(@NotNull OperationalKeyConfig operationalKeyConfig, long j10, int i10, boolean z10) {
        f0.p(operationalKeyConfig, "operationalKeyConfig");
        if (f57333c == null) {
            return false;
        }
        ControllerParams build = ControllerParams.newBuilder(operationalKeyConfig).setControllerVendorId(i10).setSkipCommissioningComplete(z10).setAdminSubject(j10).build();
        f0.o(build, "newBuilder(operationalKe…\n                .build()");
        c cVar = f57335e;
        if (cVar != null) {
            cVar.g(f57332b, "chipDeviceController.onNOCChainGeneration");
        }
        ChipDeviceController chipDeviceController = f57333c;
        if (chipDeviceController == null) {
            return true;
        }
        chipDeviceController.onNOCChainGeneration(build);
        return true;
    }

    public final boolean q(@Nullable BluetoothGatt bluetoothGatt, int i10, @Nullable Long l10, long j10, @Nullable NetworkCredentials networkCredentials) {
        c cVar = f57335e;
        if (cVar == null) {
            return true;
        }
        cVar.g(f57332b, "start pair device");
        return true;
    }

    public final boolean r(@Nullable BluetoothGatt bluetoothGatt, int i10, long j10, long j11, @Nullable NetworkCredentials networkCredentials) {
        if (f57333c != null) {
            f57339i = Long.valueOf(j10);
            c cVar = f57335e;
            if (cVar != null) {
                cVar.g(f57332b, "setNOCChainIssuer");
            }
            c cVar2 = f57335e;
            if (cVar2 != null) {
                cVar2.b(f57332b, "add GlobalCommissionFlowCallback");
            }
            ChipDeviceController chipDeviceController = f57333c;
            if (chipDeviceController != null) {
                chipDeviceController.setCompletionListener(C0456b.f57350a);
            }
            c cVar3 = f57335e;
            if (cVar3 != null) {
                cVar3.g(f57332b, "start pairWithCustomFlow");
            }
            ChipDeviceController chipDeviceController2 = f57333c;
            if (chipDeviceController2 == null) {
                return true;
            }
            chipDeviceController2.pairDevice(bluetoothGatt, i10, j10, j11, networkCredentials);
            return true;
        }
        c cVar4 = f57335e;
        if (cVar4 == null) {
            return false;
        }
        cVar4.a(f57332b, "Matter SDK is not initialized");
        return false;
    }

    public final boolean s(@NotNull String str, int i10, long j10, int i11, long j11) {
        String str2 = str;
        f0.p(str, "address");
        ChipDeviceController chipDeviceController = f57333c;
        if (chipDeviceController != null) {
            if (chipDeviceController != null) {
                chipDeviceController.discoverCommissionableNodes();
            }
            c cVar = f57335e;
            if (cVar != null) {
                cVar.g(f57332b, "pairDeviceWithCustomFlow:discoverCommissionableNodes");
            }
            new Handler(Looper.getMainLooper()).postDelayed(new d(j10, str, i10, i11, j11), 10000);
            return true;
        }
        c cVar2 = f57335e;
        if (cVar2 == null) {
            return false;
        }
        cVar2.a(f57332b, "Matter SDK is not initialized");
        return false;
    }

    @NotNull
    public final String t(@NotNull String str) {
        f0.p(str, "pemStr");
        return TextUtils.isEmpty(str) ? "" : u.k2(u.k2(u.k2(str, "\n", "", false, 4, (Object) null), "-----BEGIN CERTIFICATE-----", "", false, 4, (Object) null), "-----END CERTIFICATE-----", "", false, 4, (Object) null);
    }

    public final boolean u(@NotNull ChipDeviceController.CompletionListener completionListener) {
        f0.p(completionListener, "commissionFlowListener");
        f57337g = completionListener;
        return true;
    }

    public final boolean v(int i10, @NotNull DeviceAttestationDelegate deviceAttestationDelegate) {
        f0.p(deviceAttestationDelegate, "delegate");
        ChipDeviceController chipDeviceController = f57333c;
        if (chipDeviceController == null) {
            return false;
        }
        if (chipDeviceController == null) {
            return true;
        }
        chipDeviceController.setDeviceAttestationDelegate(i10, deviceAttestationDelegate);
        return true;
    }

    public final boolean w(@NotNull c cVar) {
        f0.p(cVar, "logger");
        f57335e = cVar;
        return true;
    }

    public final boolean x(@NotNull ChipDeviceController.NOCChainIssuer nOCChainIssuer) {
        f0.p(nOCChainIssuer, "issuer");
        ChipDeviceController chipDeviceController = f57333c;
        if (chipDeviceController == null) {
            return false;
        }
        if (chipDeviceController == null) {
            return true;
        }
        chipDeviceController.setNOCChainIssuerStillVerifyOnNative(nOCChainIssuer);
        return true;
    }

    @SuppressLint({"MissingPermission"})
    public final void y() {
        try {
            BluetoothGatt k10 = f57331a.k();
            if (k10 != null) {
                k10.disconnect();
            }
        } catch (Throwable th2) {
            c cVar = f57335e;
            if (cVar != null) {
                cVar.a(f57332b, "Matter.getBluetoothGatt()?.disconnect() fail : " + th2);
            }
        }
        try {
            BluetoothGatt k11 = f57331a.k();
            if (k11 != null) {
                k11.close();
            }
        } catch (Throwable th3) {
            c cVar2 = f57335e;
            if (cVar2 != null) {
                cVar2.a(f57332b, "Matter.getBluetoothGatt()?.close() fail : " + th3);
            }
        }
        C();
        f57339i = null;
        f57334d = null;
        D();
        E();
        F();
        G();
        f57338h = null;
        f57333c = null;
    }

    public final void z(@Nullable BluetoothGatt bluetoothGatt) {
        f57338h = bluetoothGatt;
    }
}
