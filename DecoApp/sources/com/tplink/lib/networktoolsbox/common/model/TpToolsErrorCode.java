package com.tplink.lib.networktoolsbox.common.model;

import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import com.tplink.apps.feature.security.norton.viewmodel.PortCheckerViewModel;
import com.tplink.tpresourceupdate.packageinstall.c;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b%\b\u0001\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001'B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003@DX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&¨\u0006("}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/model/TpToolsErrorCode;", "", "code", "", "(Ljava/lang/String;II)V", "<set-?>", "getCode", "()I", "setCode", "(I)V", "UNKNOWN", "NO_RESPONSE", "CONFIGURED_ERROR", "TYPE_CAST_EXCEPTION_NULL_TO_NONE_NULL", "NETWORK_TIMEOUT", "LOSE_CONNECTION", "CONNECT_FAIL", "ILLEGAL_PARAM", "ERROR_CODE_SDK_21", "ERROR_CODE_REQUEST_PERMISSION", "ERROR_CODE_SDK_23", "ERROR_CODE_DELETE_CURRENT_HISTORY", "ERROR_CODE_CLEAR_HISTORY", "ERROR_CODE_EXAMINE_QUIT", "ERROR_CODE_INTERFER_NO_FREQUENCY_INFO", "ERROR_CODE_INTERFERENCE_TEST_ERROR", "ERROR_CODE_CAMERA_DETECT_QUIT", "ERROR_CODE_DEVICE_SCAN_QUIT", "ERROR_CODE_PING_TEST_QUIT", "ERROR_CODE_PORT_CHECK_QUIT", "ERROR_CODE_SPEED_TEST_QUIT", "ERROR_CODE_ASK_LOCATION_PERMISSION", "ERROR_CODE_NO_NETWORK", "ERROR_CODE_SHOW_MSG", "ERROR_CODE_SHOW_CLEAR_HISTORY_DIALOG", "ERROR_CODE_TARGET_HOST_UNREACHABLE", "ERROR_CODE_WIFI_INTERFERE_TEST_QUIT", "ERROR_CODE_COMMON_ERROR", "OK", "Companion", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum TpToolsErrorCode {
    UNKNOWN(1),
    NO_RESPONSE(2),
    CONFIGURED_ERROR(3),
    TYPE_CAST_EXCEPTION_NULL_TO_NONE_NULL(101),
    NETWORK_TIMEOUT(10000),
    LOSE_CONNECTION(10001),
    CONNECT_FAIL(CameraAccessExceptionCompat.CAMERA_CHARACTERISTICS_CREATION_ERROR),
    ILLEGAL_PARAM(c.f80060g),
    ERROR_CODE_SDK_21(100),
    ERROR_CODE_REQUEST_PERMISSION(101),
    ERROR_CODE_SDK_23(102),
    ERROR_CODE_DELETE_CURRENT_HISTORY(-200),
    ERROR_CODE_CLEAR_HISTORY(-201),
    ERROR_CODE_EXAMINE_QUIT(-1000),
    ERROR_CODE_INTERFER_NO_FREQUENCY_INFO(bb.c.f35581b),
    ERROR_CODE_INTERFERENCE_TEST_ERROR(-1101),
    ERROR_CODE_CAMERA_DETECT_QUIT(-1102),
    ERROR_CODE_DEVICE_SCAN_QUIT(-1103),
    ERROR_CODE_PING_TEST_QUIT(-1104),
    ERROR_CODE_PORT_CHECK_QUIT(-1105),
    ERROR_CODE_SPEED_TEST_QUIT(-1106),
    ERROR_CODE_ASK_LOCATION_PERMISSION(-1107),
    ERROR_CODE_NO_NETWORK(PortCheckerViewModel.F),
    ERROR_CODE_SHOW_MSG(-1109),
    ERROR_CODE_SHOW_CLEAR_HISTORY_DIALOG(-1110),
    ERROR_CODE_TARGET_HOST_UNREACHABLE(PortCheckerViewModel.G),
    ERROR_CODE_WIFI_INTERFERE_TEST_QUIT(-1112),
    ERROR_CODE_COMMON_ERROR(-1113),
    OK(0);
    
    @NotNull
    public static final Companion Companion = null;
    private int code;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/model/TpToolsErrorCode$Companion;", "", "()V", "fromCode", "Lcom/tplink/lib/networktoolsbox/common/model/TpToolsErrorCode;", "code", "", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(u uVar) {
            this();
        }

        @NotNull
        public final TpToolsErrorCode fromCode(int i10) {
            for (TpToolsErrorCode tpToolsErrorCode : TpToolsErrorCode.values()) {
                if (tpToolsErrorCode.getCode() == i10) {
                    return tpToolsErrorCode;
                }
            }
            return TpToolsErrorCode.UNKNOWN;
        }
    }

    static {
        Companion = new Companion((u) null);
    }

    private TpToolsErrorCode(int i10) {
        this.code = i10;
    }

    public final int getCode() {
        return this.code;
    }

    /* access modifiers changed from: protected */
    public final void setCode(int i10) {
        this.code = i10;
    }
}
