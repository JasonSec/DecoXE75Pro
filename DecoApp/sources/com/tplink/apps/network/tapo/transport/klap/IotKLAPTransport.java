package com.tplink.apps.network.tapo.transport.klap;

import android.text.TextUtils;
import com.tplink.apps.network.tapo.TPIoTRequest;
import com.tplink.apps.network.tapo.TPIoTResponse;
import com.tplink.apps.network.tapo.b;
import com.tplink.apps.network.tapo.bean.common.IoTDataWrapper;
import com.tplink.apps.network.tapo.exception.IoTTransportException;
import com.tplink.apps.network.tapo.transport.IoTAbstractTransport;
import com.tplink.apps.network.tapo.transport.http.IoTHTTPTransportParams;
import com.tplink.apps.network.tapo.transport.http.IotRetrofitFactory;
import com.tplink.apps.network.tapo.transport.klap.api.IotKLAPApi;
import com.tplink.apps.network.tapo.transport.klap.cookie.KLAPCookieStore;
import com.tplink.cloud.core.https.d;
import gm.l;
import io.reactivex.subjects.a;
import io.reactivex.subjects.c;
import io.reactivex.z;
import java.net.SocketException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import okhttp3.c0;
import okhttp3.e0;
import okhttp3.x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.HttpException;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 X2\u00020\u0001:\u0002XYB\u000f\u0012\u0006\u0010:\u001a\u00020-¢\u0006\u0004\bV\u0010WJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J0\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b0\n\"\u0004\b\u0000\u0010\u00072\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\bH\u0002J\u0012\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002J\u0012\u0010\u0013\u001a\u00020\u00122\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002J\u0012\u0010\u0014\u001a\u00020\u00122\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002J\u0010\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u000fH\u0002J\u0018\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0002J \u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u0017H\u0002J(\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0017H\u0002J\u0010\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0017H\u0002J\u0010\u0010 \u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u0017H\u0002J\u0010\u0010!\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0017H\u0002J\b\u0010\"\u001a\u00020\u0012H\u0002J\u0018\u0010%\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\rH\u0002J\b\u0010&\u001a\u00020\u0002H\u0002J\u001c\u0010)\u001a\u00020\u00022\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010(\u001a\u00020'H\u0002J\u0010\u0010,\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020*H\u0002J\u000e\u0010/\u001a\u00020\u00022\u0006\u0010.\u001a\u00020-J$\u00101\u001a\b\u0012\u0004\u0012\u0002000\n\"\u0004\b\u0000\u0010\u00072\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\bH\u0016J&\u00105\u001a\u0004\u0018\u00010\u00172\b\u00102\u001a\u0004\u0018\u00010\u00172\b\u00103\u001a\u0004\u0018\u00010\u00172\b\u00104\u001a\u0004\u0018\u00010\u0017J&\u00106\u001a\u0004\u0018\u00010\u00172\b\u00102\u001a\u0004\u0018\u00010\u00172\b\u00103\u001a\u0004\u0018\u00010\u00172\b\u00104\u001a\u0004\u0018\u00010\u0017J\u001a\u00107\u001a\u0004\u0018\u00010\u001e2\b\u0010#\u001a\u0004\u0018\u00010\u00172\u0006\u0010$\u001a\u00020\rJ\u000e\u00109\u001a\u00020\u00172\u0006\u00108\u001a\u00020'R\u0016\u0010:\u001a\u00020-8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010=\u001a\u00020<8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010@\u001a\u00020?8\u0002X\u0004¢\u0006\u0006\n\u0004\b@\u0010AR.\u0010E\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020' D*\n\u0012\u0004\u0012\u00020'\u0018\u00010C0C0B8\u0002X\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010G\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010I\u001a\u00020*8\u0002X\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010K\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010N\u001a\u00020M8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010P\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010R\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bR\u0010QR\u0016\u0010S\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bS\u0010QR\u0016\u0010T\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bT\u0010QR\u0016\u0010U\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bU\u0010Q¨\u0006Z"}, d2 = {"Lcom/tplink/apps/network/tapo/transport/klap/IotKLAPTransport;", "Lcom/tplink/apps/network/tapo/transport/IoTAbstractTransport;", "Lkotlin/d1;", "generateLMK", "generateSessionInfo", "handshake2", "startHandshake", "T", "Lcom/tplink/apps/network/tapo/TPIoTRequest;", "request", "Lio/reactivex/z;", "Lkotlin/Pair;", "Lokhttp3/e0;", "Lcom/tplink/apps/network/tapo/transport/klap/IotKLAPTransport$SessionInfo;", "klapRequest", "", "t", "disableIotKLAPTransport", "", "isTransportNotAvailableException", "isIoTTransportExceptionForPairLogin", "throwable", "isSocketConnectReset", "", "byte1", "byte2", "mergeByte", "byte3", "byte4", "bytes", "", "getSHA256String", "getSHA256ByteArray", "toHexString", "needHandshake", "content", "sessionInfo", "buildRequest", "resetSessionInfo", "", "seq", "printRequestLog", "", "src", "getPrettyStr", "Lcom/tplink/apps/network/tapo/transport/http/IoTHTTPTransportParams;", "newHttpTransportParams", "updateTransportParams", "Lcom/tplink/apps/network/tapo/TPIoTResponse;", "postRequest", "sSrc", "sKey", "cKey", "encryptAES", "decryptAES", "decryptContent", "n", "intToBytes", "httpParams", "Lcom/tplink/apps/network/tapo/transport/http/IoTHTTPTransportParams;", "Lcom/tplink/apps/network/tapo/transport/klap/api/IotKLAPApi;", "ioTHttpApi", "Lcom/tplink/apps/network/tapo/transport/klap/api/IotKLAPApi;", "Lcom/tplink/apps/network/tapo/transport/klap/cookie/KLAPCookieStore;", "cookieStore", "Lcom/tplink/apps/network/tapo/transport/klap/cookie/KLAPCookieStore;", "Lio/reactivex/subjects/c;", "Lcom/tplink/apps/network/tapo/bean/common/IoTDataWrapper;", "kotlin.jvm.PlatformType", "subject", "Lio/reactivex/subjects/c;", "isHandShakeExecuted", "Z", "lockObject", "Ljava/lang/Object;", "mSessionInfo", "Lcom/tplink/apps/network/tapo/transport/klap/IotKLAPTransport$SessionInfo;", "Ljava/util/concurrent/atomic/AtomicInteger;", "mSeq", "Ljava/util/concurrent/atomic/AtomicInteger;", "mLMK", "[B", "mAppNonce", "mDevNonce", "mDevConfirm", "mAppConfirm", "<init>", "(Lcom/tplink/apps/network/tapo/transport/http/IoTHTTPTransportParams;)V", "Companion", "SessionInfo", "tapo_release"}, k = 1, mv = {1, 7, 1})
public final class IotKLAPTransport extends IoTAbstractTransport {
    @NotNull
    public static final Companion Companion = new Companion((u) null);
    @NotNull
    public static final String DEFAULT_EMAIL = "test@tp-link.net";
    @NotNull
    public static final String DEFAULT_PASSWORD = "test";
    public static final int ERROR_CODE_HANDSHAKE1_FAILED = -1;
    @NotNull
    public static final String TAG = "IotKLAPTransport";
    @NotNull
    private final KLAPCookieStore cookieStore;
    @NotNull
    private IoTHTTPTransportParams httpParams;
    /* access modifiers changed from: private */
    @NotNull
    public IotKLAPApi ioTHttpApi;
    /* access modifiers changed from: private */
    public volatile boolean isHandShakeExecuted;
    /* access modifiers changed from: private */
    @NotNull
    public final Object lockObject = new Object();
    /* access modifiers changed from: private */
    @NotNull
    public byte[] mAppConfirm = new byte[0];
    /* access modifiers changed from: private */
    @NotNull
    public byte[] mAppNonce = new byte[16];
    /* access modifiers changed from: private */
    @NotNull
    public byte[] mDevConfirm = new byte[0];
    /* access modifiers changed from: private */
    @NotNull
    public byte[] mDevNonce = new byte[0];
    /* access modifiers changed from: private */
    @NotNull
    public byte[] mLMK = new byte[0];
    /* access modifiers changed from: private */
    @NotNull
    public AtomicInteger mSeq = new AtomicInteger(0);
    /* access modifiers changed from: private */
    @NotNull
    public SessionInfo mSessionInfo = new SessionInfo((byte[]) null, (byte[]) null, (byte[]) null, 0, false, 31, (u) null);
    /* access modifiers changed from: private */
    @NotNull
    public final c<IoTDataWrapper<Integer>> subject;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/tplink/apps/network/tapo/transport/klap/IotKLAPTransport$Companion;", "", "()V", "DEFAULT_EMAIL", "", "DEFAULT_PASSWORD", "ERROR_CODE_HANDSHAKE1_FAILED", "", "TAG", "tapo_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J;\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010!\u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0007HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u001a\u0010\u0005\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001a\u0010\b\u001a\u00020\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006&"}, d2 = {"Lcom/tplink/apps/network/tapo/transport/klap/IotKLAPTransport$SessionInfo;", "", "lsk", "", "ldk", "ivb", "seq", "", "needUpdate", "", "([B[B[BIZ)V", "getIvb", "()[B", "setIvb", "([B)V", "getLdk", "setLdk", "getLsk", "setLsk", "getNeedUpdate", "()Z", "setNeedUpdate", "(Z)V", "getSeq", "()I", "setSeq", "(I)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "", "tapo_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class SessionInfo {
        @NotNull
        private byte[] ivb;
        @NotNull
        private byte[] ldk;
        @NotNull
        private byte[] lsk;
        private boolean needUpdate;
        private int seq;

        public SessionInfo() {
            this((byte[]) null, (byte[]) null, (byte[]) null, 0, false, 31, (u) null);
        }

        public SessionInfo(@NotNull byte[] bArr, @NotNull byte[] bArr2, @NotNull byte[] bArr3, int i10, boolean z10) {
            f0.p(bArr, "lsk");
            f0.p(bArr2, "ldk");
            f0.p(bArr3, "ivb");
            this.lsk = bArr;
            this.ldk = bArr2;
            this.ivb = bArr3;
            this.seq = i10;
            this.needUpdate = z10;
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public /* synthetic */ SessionInfo(byte[] r4, byte[] r5, byte[] r6, int r7, boolean r8, int r9, kotlin.jvm.internal.u r10) {
            /*
                r3 = this;
                r10 = r9 & 1
                r0 = 16
                if (r10 == 0) goto L_0x0008
                byte[] r4 = new byte[r0]
            L_0x0008:
                r10 = r9 & 2
                if (r10 == 0) goto L_0x0010
                r5 = 28
                byte[] r5 = new byte[r5]
            L_0x0010:
                r10 = r5
                r5 = r9 & 4
                if (r5 == 0) goto L_0x0017
                byte[] r6 = new byte[r0]
            L_0x0017:
                r1 = r6
                r5 = r9 & 8
                if (r5 == 0) goto L_0x001d
                r7 = 0
            L_0x001d:
                r2 = r7
                r5 = r9 & 16
                if (r5 == 0) goto L_0x0023
                r8 = 1
            L_0x0023:
                r0 = r8
                r5 = r3
                r6 = r4
                r7 = r10
                r8 = r1
                r9 = r2
                r10 = r0
                r5.<init>(r6, r7, r8, r9, r10)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tapo.transport.klap.IotKLAPTransport.SessionInfo.<init>(byte[], byte[], byte[], int, boolean, int, kotlin.jvm.internal.u):void");
        }

        public static /* synthetic */ SessionInfo copy$default(SessionInfo sessionInfo, byte[] bArr, byte[] bArr2, byte[] bArr3, int i10, boolean z10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                bArr = sessionInfo.lsk;
            }
            if ((i11 & 2) != 0) {
                bArr2 = sessionInfo.ldk;
            }
            byte[] bArr4 = bArr2;
            if ((i11 & 4) != 0) {
                bArr3 = sessionInfo.ivb;
            }
            byte[] bArr5 = bArr3;
            if ((i11 & 8) != 0) {
                i10 = sessionInfo.seq;
            }
            int i12 = i10;
            if ((i11 & 16) != 0) {
                z10 = sessionInfo.needUpdate;
            }
            return sessionInfo.copy(bArr, bArr4, bArr5, i12, z10);
        }

        @NotNull
        public final byte[] component1() {
            return this.lsk;
        }

        @NotNull
        public final byte[] component2() {
            return this.ldk;
        }

        @NotNull
        public final byte[] component3() {
            return this.ivb;
        }

        public final int component4() {
            return this.seq;
        }

        public final boolean component5() {
            return this.needUpdate;
        }

        @NotNull
        public final SessionInfo copy(@NotNull byte[] bArr, @NotNull byte[] bArr2, @NotNull byte[] bArr3, int i10, boolean z10) {
            f0.p(bArr, "lsk");
            f0.p(bArr2, "ldk");
            f0.p(bArr3, "ivb");
            return new SessionInfo(bArr, bArr2, bArr3, i10, z10);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SessionInfo)) {
                return false;
            }
            SessionInfo sessionInfo = (SessionInfo) obj;
            return f0.g(this.lsk, sessionInfo.lsk) && f0.g(this.ldk, sessionInfo.ldk) && f0.g(this.ivb, sessionInfo.ivb) && this.seq == sessionInfo.seq && this.needUpdate == sessionInfo.needUpdate;
        }

        @NotNull
        public final byte[] getIvb() {
            return this.ivb;
        }

        @NotNull
        public final byte[] getLdk() {
            return this.ldk;
        }

        @NotNull
        public final byte[] getLsk() {
            return this.lsk;
        }

        public final boolean getNeedUpdate() {
            return this.needUpdate;
        }

        public final int getSeq() {
            return this.seq;
        }

        public int hashCode() {
            int hashCode = ((((((Arrays.hashCode(this.lsk) * 31) + Arrays.hashCode(this.ldk)) * 31) + Arrays.hashCode(this.ivb)) * 31) + Integer.hashCode(this.seq)) * 31;
            boolean z10 = this.needUpdate;
            if (z10) {
                z10 = true;
            }
            return hashCode + (z10 ? 1 : 0);
        }

        public final void setIvb(@NotNull byte[] bArr) {
            f0.p(bArr, "<set-?>");
            this.ivb = bArr;
        }

        public final void setLdk(@NotNull byte[] bArr) {
            f0.p(bArr, "<set-?>");
            this.ldk = bArr;
        }

        public final void setLsk(@NotNull byte[] bArr) {
            f0.p(bArr, "<set-?>");
            this.lsk = bArr;
        }

        public final void setNeedUpdate(boolean z10) {
            this.needUpdate = z10;
        }

        public final void setSeq(int i10) {
            this.seq = i10;
        }

        @NotNull
        public String toString() {
            return "SessionInfo(lsk=" + Arrays.toString(this.lsk) + ", ldk=" + Arrays.toString(this.ldk) + ", ivb=" + Arrays.toString(this.ivb) + ", seq=" + this.seq + ", needUpdate=" + this.needUpdate + ')';
        }
    }

    public IotKLAPTransport(@NotNull IoTHTTPTransportParams ioTHTTPTransportParams) {
        f0.p(ioTHTTPTransportParams, "httpParams");
        this.httpParams = ioTHTTPTransportParams;
        KLAPCookieStore kLAPCookieStore = new KLAPCookieStore();
        this.cookieStore = kLAPCookieStore;
        c<IoTDataWrapper<Integer>> j10 = a.l().j();
        f0.o(j10, "create<IoTDataWrapper<Int>>().toSerialized()");
        this.subject = j10;
        Object g10 = d.b(new IotRetrofitFactory(kLAPCookieStore, this.httpParams.getUrl())).a(this.httpParams.getUrl()).g(IotKLAPApi.class);
        f0.o(g10, "of(IotRetrofitFactory(co…  IotKLAPApi::class.java)");
        this.ioTHttpApi = (IotKLAPApi) g10;
    }

    /* access modifiers changed from: private */
    public final byte[] buildRequest(String str, SessionInfo sessionInfo) {
        byte[] intToBytes = intToBytes(sessionInfo.getSeq());
        byte[] mergeByte = mergeByte(ArraysKt___ArraysKt.yu(sessionInfo.getIvb(), u.n2(0, sessionInfo.getIvb().length - 4)), intToBytes);
        Charset charset = StandardCharsets.UTF_8;
        f0.o(charset, "UTF_8");
        byte[] bytes = str.getBytes(charset);
        f0.o(bytes, "this as java.lang.String).getBytes(charset)");
        byte[] encryptAES = encryptAES(bytes, sessionInfo.getLsk(), mergeByte);
        if (encryptAES == null) {
            encryptAES = new byte[0];
        }
        byte[] decodeHex = KLAPUtils.decodeHex(getSHA256String(mergeByte(sessionInfo.getLdk(), intToBytes, encryptAES)));
        f0.o(decodeHex, "mMac");
        return mergeByte(decodeHex, encryptAES);
    }

    private final void disableIotKLAPTransport(Throwable th2) {
        if (isTransportNotAvailableException(th2)) {
            setAvailable(false);
            resetSessionInfo();
        }
    }

    /* access modifiers changed from: private */
    public final void generateLMK() {
        String userName = TextUtils.isEmpty(this.httpParams.getUserName()) ? "test@tp-link.net" : this.httpParams.getUserName();
        String password = TextUtils.isEmpty(this.httpParams.getPassword()) ? "test" : this.httpParams.getPassword();
        byte[] decodeHex = KLAPUtils.decodeHex(xd.a.t(userName));
        f0.o(decodeHex, "decodeHex(CodecUtils.getSHA1String(userName))");
        byte[] decodeHex2 = KLAPUtils.decodeHex(xd.a.t(password));
        f0.o(decodeHex2, "decodeHex(CodecUtils.getSHA1String(password))");
        this.mLMK = getSHA256ByteArray(mergeByte(decodeHex, decodeHex2));
    }

    private final void generateSessionInfo() {
        Charset charset = StandardCharsets.UTF_8;
        f0.o(charset, "UTF_8");
        byte[] bytes = "lsk".getBytes(charset);
        f0.o(bytes, "this as java.lang.String).getBytes(charset)");
        byte[] decodeHex = KLAPUtils.decodeHex(getSHA256String(mergeByte(bytes, this.mAppNonce, this.mDevNonce, this.mLMK)));
        f0.o(decodeHex, "decodeHex(lsk)");
        byte[] yu = ArraysKt___ArraysKt.yu(decodeHex, u.n2(0, 16));
        Charset charset2 = StandardCharsets.UTF_8;
        f0.o(charset2, "UTF_8");
        byte[] bytes2 = "ldk".getBytes(charset2);
        f0.o(bytes2, "this as java.lang.String).getBytes(charset)");
        byte[] decodeHex2 = KLAPUtils.decodeHex(getSHA256String(mergeByte(bytes2, this.mAppNonce, this.mDevNonce, this.mLMK)));
        f0.o(decodeHex2, "decodeHex(ldk)");
        byte[] yu2 = ArraysKt___ArraysKt.yu(decodeHex2, u.n2(0, 28));
        Charset charset3 = StandardCharsets.UTF_8;
        f0.o(charset3, "UTF_8");
        byte[] bytes3 = "iv".getBytes(charset3);
        f0.o(bytes3, "this as java.lang.String).getBytes(charset)");
        String sHA256String = getSHA256String(mergeByte(bytes3, this.mAppNonce, this.mDevNonce, this.mLMK));
        byte[] decodeHex3 = KLAPUtils.decodeHex(sHA256String);
        f0.o(decodeHex3, "decodeHex(ivb)");
        byte[] yu3 = ArraysKt___ArraysKt.yu(decodeHex3, u.n2(0, 16));
        byte[] decodeHex4 = KLAPUtils.decodeHex(sHA256String);
        f0.o(decodeHex4, "seqBytes");
        int bytesToInt = KLAPUtils.bytesToInt(ArraysKt___ArraysKt.yu(decodeHex4, u.n2(decodeHex4.length - 4, decodeHex4.length))) & Integer.MAX_VALUE;
        SessionInfo sessionInfo = this.mSessionInfo;
        sessionInfo.setLsk(yu);
        sessionInfo.setLdk(yu2);
        sessionInfo.setIvb(yu3);
        sessionInfo.setSeq(bytesToInt);
        sessionInfo.setNeedUpdate(false);
        this.mSeq.set(bytesToInt);
        td.a.e(TAG, "init seq: " + bytesToInt);
    }

    private final String getPrettyStr(Object obj) {
        try {
            String z10 = new com.google.gson.d().e().x().d().z(obj);
            f0.o(z10, "{\n            GsonBuilde…e().toJson(src)\n        }");
            return z10;
        } catch (Throwable unused) {
            return "";
        }
    }

    private final byte[] getSHA256ByteArray(byte[] bArr) throws NoSuchAlgorithmException {
        byte[] digest = MessageDigest.getInstance("SHA-256").digest(bArr);
        f0.o(digest, "md.digest(bytes)");
        return digest;
    }

    /* access modifiers changed from: private */
    public final String getSHA256String(byte[] bArr) {
        return toHexString(getSHA256ByteArray(bArr));
    }

    /* access modifiers changed from: private */
    public final void handshake2() {
        this.ioTHttpApi.klapHandshake2(c0.f(x.d("text/plain"), this.mAppConfirm)).M(new i(this)).O(new j(new IotKLAPTransport$handshake2$2(this))).J0();
    }

    /* access modifiers changed from: private */
    public static final void handshake2$lambda$1(IotKLAPTransport iotKLAPTransport) {
        f0.p(iotKLAPTransport, "this$0");
        iotKLAPTransport.isHandShakeExecuted = false;
        try {
            iotKLAPTransport.generateSessionInfo();
            iotKLAPTransport.subject.onNext(new IoTDataWrapper(Integer.valueOf(iotKLAPTransport.mSeq.get())));
        } catch (Exception e10) {
            throw new IoTTransportException(b.a.f44713k, "generateSessionInfo failed", e10);
        }
    }

    /* access modifiers changed from: private */
    public static final void handshake2$lambda$2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final boolean isIoTTransportExceptionForPairLogin(Throwable th2) {
        return (th2 instanceof IoTTransportException) && ((IoTTransportException) th2).getErrCode() == -1501;
    }

    private final boolean isSocketConnectReset(Throwable th2) {
        return (th2 instanceof SocketException) && f0.g("Connection reset", th2.getMessage());
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0029, code lost:
        if (r0.code() != 403) goto L_0x0038;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean isTransportNotAvailableException(java.lang.Throwable r4) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof java.net.ProtocolException
            if (r0 != 0) goto L_0x0038
            boolean r0 = r4 instanceof java.net.UnknownHostException
            if (r0 != 0) goto L_0x0038
            boolean r0 = r4 instanceof java.net.ConnectException
            if (r0 != 0) goto L_0x0038
            boolean r0 = r4 instanceof java.net.SocketException
            if (r0 != 0) goto L_0x0038
            boolean r0 = r4 instanceof java.net.SocketTimeoutException
            if (r0 != 0) goto L_0x0038
            boolean r0 = r4 instanceof retrofit2.HttpException
            if (r0 == 0) goto L_0x002b
            r0 = r4
            retrofit2.HttpException r0 = (retrofit2.HttpException) r0
            int r1 = r0.code()
            r2 = 300(0x12c, float:4.2E-43)
            if (r1 < r2) goto L_0x002b
            int r0 = r0.code()
            r1 = 403(0x193, float:5.65E-43)
            if (r0 != r1) goto L_0x0038
        L_0x002b:
            boolean r0 = r4 instanceof java.util.concurrent.TimeoutException
            if (r0 != 0) goto L_0x0038
            boolean r4 = r3.isIoTTransportExceptionForPairLogin(r4)
            if (r4 == 0) goto L_0x0036
            goto L_0x0038
        L_0x0036:
            r4 = 0
            goto L_0x0039
        L_0x0038:
            r4 = 1
        L_0x0039:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tapo.transport.klap.IotKLAPTransport.isTransportNotAvailableException(java.lang.Throwable):boolean");
    }

    private final <T> z<Pair<e0, SessionInfo>> klapRequest(TPIoTRequest<T> tPIoTRequest) {
        z<R> flatMap = this.subject.take(1).doOnSubscribe(new d(new IotKLAPTransport$klapRequest$1(this))).flatMap(new e(new IotKLAPTransport$klapRequest$2(this, tPIoTRequest)));
        f0.o(flatMap, "private fun <T : Any?> k…        }\n        }\n    }");
        return flatMap;
    }

    /* access modifiers changed from: private */
    public static final void klapRequest$lambda$6(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final io.reactivex.e0 klapRequest$lambda$7(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (io.reactivex.e0) lVar.invoke(obj);
    }

    private final byte[] mergeByte(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[(bArr.length + bArr2.length)];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    /* access modifiers changed from: private */
    public final byte[] mergeByte(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        byte[] bArr4 = new byte[(bArr.length + bArr2.length + bArr3.length)];
        System.arraycopy(bArr, 0, bArr4, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr4, bArr.length, bArr2.length);
        System.arraycopy(bArr3, 0, bArr4, bArr.length + bArr2.length, bArr3.length);
        return bArr4;
    }

    private final byte[] mergeByte(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        byte[] bArr5 = new byte[(bArr.length + bArr2.length + bArr3.length + bArr4.length)];
        System.arraycopy(bArr, 0, bArr5, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr5, bArr.length, bArr2.length);
        System.arraycopy(bArr3, 0, bArr5, bArr.length + bArr2.length, bArr3.length);
        System.arraycopy(bArr4, 0, bArr5, bArr.length + bArr2.length + bArr3.length, bArr4.length);
        return bArr5;
    }

    /* access modifiers changed from: private */
    public final boolean needHandshake() {
        SessionInfo sessionInfo = this.mSessionInfo;
        return sessionInfo.getNeedUpdate() || sessionInfo.getSeq() == 0 || Arrays.equals(sessionInfo.getLsk(), new byte[16]) || Arrays.equals(sessionInfo.getLdk(), new byte[28]) || Arrays.equals(sessionInfo.getIvb(), new byte[16]);
    }

    /* access modifiers changed from: private */
    public static final TPIoTResponse postRequest$lambda$10(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (TPIoTResponse) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final boolean postRequest$lambda$8(IotKLAPTransport iotKLAPTransport, Throwable th2) {
        f0.p(iotKLAPTransport, "this$0");
        f0.p(th2, "it");
        if (th2 instanceof HttpException) {
            if (((HttpException) th2).code() != 403 || iotKLAPTransport.isHandShakeExecuted) {
                return false;
            }
            iotKLAPTransport.resetSessionInfo();
            return true;
        } else if (!iotKLAPTransport.isSocketConnectReset(th2)) {
            return false;
        } else {
            iotKLAPTransport.resetSessionInfo();
            return true;
        }
    }

    /* access modifiers changed from: private */
    public static final void postRequest$lambda$9(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void printRequestLog(TPIoTRequest<?> tPIoTRequest, int i10) {
        int hashCode = tPIoTRequest.hashCode();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Url: [");
        sb2.append(this.httpParams.getUrl());
        sb2.append("]\n");
        sb2.append("DeviceIdMD5: [");
        sb2.append(this.httpParams.getDeviceIdMD5());
        sb2.append("]\n");
        sb2.append("Request@[");
        sb2.append(hashCode);
        sb2.append("], seq: [" + i10 + ']');
        sb2.append("\n");
        sb2.append(getPrettyStr(tPIoTRequest));
        sb2.append("\n");
        td.a.e(TAG, sb2.toString());
    }

    /* access modifiers changed from: private */
    public final void resetSessionInfo() {
        this.mSessionInfo.setNeedUpdate(true);
        this.cookieStore.removeCache();
    }

    /* access modifiers changed from: private */
    public final void startHandshake() {
        this.ioTHttpApi.klapHandshake1(c0.f(x.d("text/plain"), this.mAppNonce)).doOnSubscribe(new a(new IotKLAPTransport$startHandshake$1(this))).doOnNext(new b(new IotKLAPTransport$startHandshake$2(this))).doOnError(new c(new IotKLAPTransport$startHandshake$3(this))).subscribe();
    }

    /* access modifiers changed from: private */
    public static final void startHandshake$lambda$3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void startHandshake$lambda$4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void startHandshake$lambda$5(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final String toHexString(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b10 : bArr) {
            String hexString = Integer.toHexString(b10 & 255);
            f0.o(hexString, "toHexString((bytes[n].toInt() and 0xff))");
            if (hexString.length() == 1) {
                sb2.append("0");
            }
            sb2.append(hexString);
        }
        String sb3 = sb2.toString();
        f0.o(sb3, "hs.toString()");
        return sb3;
    }

    @Nullable
    public final byte[] decryptAES(@Nullable byte[] bArr, @Nullable byte[] bArr2, @Nullable byte[] bArr3) {
        if (bArr2 == null) {
            return null;
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
        Cipher instance = Cipher.getInstance("AES/CBC/PKCS7Padding");
        instance.init(2, secretKeySpec, new IvParameterSpec(bArr3));
        return instance.doFinal(bArr);
    }

    @Nullable
    public final String decryptContent(@Nullable byte[] bArr, @NotNull SessionInfo sessionInfo) {
        f0.p(sessionInfo, "sessionInfo");
        if (bArr == null) {
            return null;
        }
        byte[] intToBytes = intToBytes(sessionInfo.getSeq());
        String encodeHexString = KLAPUtils.encodeHexString(ArraysKt___ArraysKt.yu(bArr, u.n2(0, 32)));
        byte[] yu = ArraysKt___ArraysKt.yu(bArr, u.n2(32, bArr.length));
        if (!TextUtils.equals(encodeHexString, getSHA256String(mergeByte(sessionInfo.getLdk(), intToBytes, yu)))) {
            td.a.g(TAG, "mac of seq(" + sessionInfo.getSeq() + ") check failed");
            return null;
        }
        return KLAPUtils.encodeHexString(decryptAES(yu, sessionInfo.getLsk(), mergeByte(ArraysKt___ArraysKt.yu(sessionInfo.getIvb(), u.n2(0, sessionInfo.getIvb().length - 4)), intToBytes)));
    }

    @Nullable
    public final byte[] encryptAES(@Nullable byte[] bArr, @Nullable byte[] bArr2, @Nullable byte[] bArr3) {
        if (bArr2 == null) {
            return null;
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
        Cipher instance = Cipher.getInstance("AES/CBC/PKCS7Padding");
        instance.init(1, secretKeySpec, new IvParameterSpec(bArr3));
        return instance.doFinal(bArr);
    }

    @NotNull
    public final byte[] intToBytes(int i10) {
        byte[] bArr = new byte[4];
        bArr[3] = (byte) (i10 & 255);
        bArr[2] = (byte) ((i10 >> 8) & 255);
        bArr[1] = (byte) ((i10 >> 16) & 255);
        bArr[0] = (byte) ((i10 >> 24) & 255);
        return bArr;
    }

    @NotNull
    public <T> z<TPIoTResponse> postRequest(@Nullable TPIoTRequest<T> tPIoTRequest) {
        if (isAvailable()) {
            z<R> map = klapRequest(tPIoTRequest).retry(1, new f(this)).doOnError(new g(new IotKLAPTransport$postRequest$2(this, tPIoTRequest))).map(new h(new IotKLAPTransport$postRequest$3(this)));
            f0.o(map, "override fun <T : Any?> …\n                }\n\n    }");
            return map;
        }
        throw new IoTTransportException(1002);
    }

    public final void updateTransportParams(@NotNull IoTHTTPTransportParams ioTHTTPTransportParams) {
        f0.p(ioTHTTPTransportParams, "newHttpTransportParams");
        if (!TextUtils.equals(this.httpParams.getUrl(), ioTHTTPTransportParams.getUrl())) {
            Object g10 = d.b(new IotRetrofitFactory(this.cookieStore, ioTHTTPTransportParams.getUrl())).a(ioTHTTPTransportParams.getUrl()).g(IotKLAPApi.class);
            f0.o(g10, "of(IotRetrofitFactory(co…  IotKLAPApi::class.java)");
            this.ioTHttpApi = (IotKLAPApi) g10;
        }
        this.httpParams = ioTHTTPTransportParams;
    }
}
