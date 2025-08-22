package com.tplink.tls.exception;

import android.util.ArrayMap;
import io.netty.handler.codec.CodecException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

public class TlaException extends CodecException {
    private static final int DEFAULT_STRING_CAPACITY = 128;
    protected static final Map<Integer, String> ERR_CODE_SENSE;
    public static final int ERR_CODE_TLA_AUTHID_EMPTY = -2501;
    public static final int ERR_CODE_TLA_AUTH_ATTEMPTS_LIMIT = -2101;
    public static final int ERR_CODE_TLA_BLE_CONNECT_FAILED = -2007;
    public static final int ERR_CODE_TLA_DECRYPTION_FAILED = -2006;
    public static final int ERR_CODE_TLA_ENCRYPTION_FAILED = -2005;
    public static final int ERR_CODE_TLA_ENCRYPTION_TYPE_UNSUPPORTED = -2100;
    public static final int ERR_CODE_TLA_HOST_OR_PORT_EMPTY = -2503;
    public static final int ERR_CODE_TLA_INTERNAL = -2401;
    public static final int ERR_CODE_TLA_INVALID_ARG = -2402;
    public static final int ERR_CODE_TLA_NOC_AUTH_CERTIFICATES_PARTIALLY_EMPTY = -2502;
    public static final int ERR_CODE_TLA_NOC_AUTH_CERT_ILLEGAL = -2303;
    public static final int ERR_CODE_TLA_NOC_AUTH_CERT_SN = -2304;
    public static final int ERR_CODE_TLA_NOC_AUTH_CREDENTIALS_ILLEGAL = -2301;
    public static final int ERR_CODE_TLA_NOC_AUTH_SIGNATURE_ILLEGAL = -2302;
    public static final int ERR_CODE_TLA_NOC_UNSUPPORTED = -2300;
    public static final int ERR_CODE_TLA_NONE_CONFIG = -2504;
    public static final int ERR_CODE_TLA_SESSION_NOT_CONNECTED = -2004;
    public static final int ERR_CODE_TLA_SOCKET_CONNECT_ABORT = -2002;
    public static final int ERR_CODE_TLA_SOCKET_CONNECT_RESET = -2001;
    public static final int ERR_CODE_TLA_SOCKET_NOT_CONNECTED = -2000;
    public static final int ERR_CODE_TLA_SPAKE2P_DAC_AUTH_CERT_ILLEGAL = -2306;
    public static final int ERR_CODE_TLA_SPAKE2P_DAC_AUTH_SIGNATURE_ILLEGAL = -2305;
    public static final int ERR_CODE_TLA_SPAKE2_AUTH_CREDENTIALS_PARTIALLY_EMPTY = -2500;
    public static final int ERR_CODE_TLA_SPAKE_AUTH_CREDENTIALS_ILLEGAL = -2203;
    public static final int ERR_CODE_TLA_SPAKE_CIPHER_SUITES_UNSUPPORTED = -2201;
    public static final int ERR_CODE_TLA_SPAKE_PASSCODE_TYPE_UNSUPPORTED = -2202;
    public static final int ERR_CODE_TLA_SPAKE_UNSUPPORTED = -2200;
    public static final int ERR_CODE_TLA_TLS_HANDSHAKE_FAILED = -2003;
    private Throwable cause;
    private final int errorCode;
    private final Serializable errorInfo;
    private List<TlaException> exceptions;
    private String message;

    static final class TlaExceptionCausalChain extends RuntimeException {

        /* renamed from: a  reason: collision with root package name */
        static final String f57688a = "Chain of Causes for TlaException In Order Received =>";
        private static final long serialVersionUID = 3875212506787802066L;

        TlaExceptionCausalChain() {
        }

        public String getMessage() {
            return f57688a;
        }
    }

    static abstract class a {
        a() {
        }

        /* access modifiers changed from: package-private */
        public abstract void a(Object obj);
    }

    static final class b extends a {

        /* renamed from: a  reason: collision with root package name */
        private final PrintStream f57689a;

        b(PrintStream printStream) {
            this.f57689a = printStream;
        }

        /* access modifiers changed from: package-private */
        public void a(Object obj) {
            this.f57689a.println(obj);
        }
    }

    static final class c extends a {

        /* renamed from: a  reason: collision with root package name */
        private final PrintWriter f57690a;

        c(PrintWriter printWriter) {
            this.f57690a = printWriter;
        }

        /* access modifiers changed from: package-private */
        public void a(Object obj) {
            this.f57690a.println(obj);
        }
    }

    static {
        ArrayMap arrayMap = new ArrayMap();
        ERR_CODE_SENSE = arrayMap;
        arrayMap.put(-2000, "ERR_CODE_TLA_SOCKET_NOT_CONNECTED");
        arrayMap.put(-2001, "ERR_CODE_TLA_SOCKET_CONNECT_RESET");
        arrayMap.put(-2002, "ERR_CODE_TLA_SOCKET_CONNECT_ABORT");
        arrayMap.put(-2003, "ERR_CODE_TLA_TLS_HANDSHAKE_FAILED");
        arrayMap.put(-2004, "ERR_CODE_TLA_SESSION_NOT_CONNECTED");
        arrayMap.put(-2005, "ERR_CODE_TLA_ENCRYPTION_FAILED");
        arrayMap.put(Integer.valueOf(ERR_CODE_TLA_ENCRYPTION_TYPE_UNSUPPORTED), "ERR_CODE_TLA_ENCRYPTION_TYPE_UNSUPPORTED");
        arrayMap.put(-2006, "ERR_CODE_TLA_DECRYPTION_FAILED");
        arrayMap.put(-2007, "ERR_CODE_TLA_BLE_CONNECT_FAILED");
        arrayMap.put(-2101, "ERR_CODE_TLA_AUTH_ATTEMPTS_LIMIT");
        arrayMap.put(-2200, "ERR_CODE_TLA_SPAKE_UNSUPPORTED");
        arrayMap.put(-2201, "ERR_CODE_TLA_SPAKE_CIPHER_SUITES_UNSUPPORTED");
        arrayMap.put(-2202, "ERR_CODE_TLA_SPAKE_PASSCODE_TYPE_UNSUPPORTED");
        arrayMap.put(-2203, "ERR_CODE_TLA_SPAKE_AUTH_CREDENTIALS_ILLEGAL");
        arrayMap.put(Integer.valueOf(ERR_CODE_TLA_NOC_UNSUPPORTED), "ERR_CODE_TLA_NOC_UNSUPPORTED");
        arrayMap.put(-2301, "ERR_CODE_TLA_NOC_AUTH_CREDENTIALS_ILLEGAL");
        arrayMap.put(-2302, "ERR_CODE_TLA_NOC_AUTH_SIGNATURE_ILLEGAL");
        arrayMap.put(Integer.valueOf(ERR_CODE_TLA_NOC_AUTH_CERT_ILLEGAL), "ERR_CODE_TLA_NOC_AUTH_CERT_ILLEGAL");
        arrayMap.put(Integer.valueOf(ERR_CODE_TLA_NOC_AUTH_CERT_SN), "ERR_CODE_TLA_NOC_AUTH_CERT_SN");
        arrayMap.put(-2401, "ERR_CODE_TLA_INTERNAL");
        arrayMap.put(-2402, "ERR_CODE_TLA_INVALID_ARG");
        arrayMap.put(Integer.valueOf(ERR_CODE_TLA_SPAKE2_AUTH_CREDENTIALS_PARTIALLY_EMPTY), "spake2pAuthCredentials & spake2pAuthCredentialsType Must be both null or not null");
        arrayMap.put(Integer.valueOf(ERR_CODE_TLA_AUTHID_EMPTY), "AuthId Must not be null");
        arrayMap.put(Integer.valueOf(ERR_CODE_TLA_NOC_AUTH_CERTIFICATES_PARTIALLY_EMPTY), "rootCertificate & nocPrivateKey & nodeCertificate Must be all null or not null");
        arrayMap.put(Integer.valueOf(ERR_CODE_TLA_HOST_OR_PORT_EMPTY), "Host & Port Must not be null");
        arrayMap.put(Integer.valueOf(ERR_CODE_TLA_NONE_CONFIG), "At least one of SPAKE2+ or NOC");
    }

    public TlaException(int i10) {
        this(i10, (String) null);
    }

    public TlaException(int i10, Serializable serializable) {
        this(i10, (String) null, serializable);
    }

    public TlaException(int i10, String str) {
        this(i10, str, (Serializable) null);
    }

    public TlaException(int i10, String str, Serializable serializable) {
        this(i10, str, (Throwable) null, serializable, (List<? extends TlaException>) null);
    }

    public TlaException(int i10, String str, Throwable th2, Serializable serializable) {
        this(i10, str, th2, serializable, (List<? extends TlaException>) null);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    private TlaException(int i10, String str, Throwable th2, Serializable serializable, List<? extends TlaException> list) {
        super(str == null ? ERR_CODE_SENSE.get(Integer.valueOf(i10)) : str, th2);
        this.errorCode = i10;
        this.errorInfo = serializable;
        initExceptionList(list);
    }

    public TlaException(int i10, Throwable th2) {
        this(i10, th2, (Serializable) null);
    }

    public TlaException(int i10, Throwable th2, Serializable serializable) {
        this(i10, (String) null, th2, serializable, (List<? extends TlaException>) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public TlaException(List<? extends TlaException> list) {
        this((list == null || list.isEmpty() || list.get(0) == null) ? -2402 : ((TlaException) list.get(0)).getErrorCode(), (list == null || list.isEmpty() || list.get(0) == null) ? null : ((TlaException) list.get(0)).getMessage(), (list == null || list.isEmpty() || list.get(0) == null) ? null : ((TlaException) list.get(0)).getCause(), (list == null || list.isEmpty() || list.get(0) == null) ? null : ((TlaException) list.get(0)).getErrorInfo(), list);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public TlaException(TlaException... tlaExceptionArr) {
        this((List<? extends TlaException>) tlaExceptionArr == null ? new ArrayList() : Arrays.asList(tlaExceptionArr));
    }

    private void appendStackTrace(StringBuilder sb2, Throwable th2, String str) {
        sb2.append(str);
        sb2.append(th2);
        sb2.append(10);
        for (StackTraceElement append : th2.getStackTrace()) {
            sb2.append("\t\tat ");
            sb2.append(append);
            sb2.append(10);
        }
        if (th2.getCause() != null) {
            sb2.append("\tCaused by: ");
            appendStackTrace(sb2, th2.getCause(), "");
        }
    }

    private boolean checkListEmpty(List<? extends TlaException> list) {
        return list == null || list.isEmpty();
    }

    private List<Throwable> getListOfCauses(Throwable th2) {
        ArrayList arrayList = new ArrayList();
        Throwable cause2 = th2.getCause();
        if (cause2 != null && cause2 != th2) {
            while (true) {
                arrayList.add(cause2);
                Throwable cause3 = cause2.getCause();
                if (cause3 == null || cause3 == cause2) {
                    break;
                }
                cause2 = cause3;
            }
        }
        return arrayList;
    }

    private void initExceptionList(List<? extends TlaException> list) {
        if (!checkListEmpty(list)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (TlaException tlaException : list) {
                if (tlaException != null) {
                    if (checkListEmpty(tlaException.getExceptions())) {
                        linkedHashSet.add(tlaException);
                    } else {
                        linkedHashSet.addAll(tlaException.getExceptions());
                    }
                }
            }
            if (!linkedHashSet.isEmpty()) {
                this.exceptions = Collections.unmodifiableList(new ArrayList(linkedHashSet));
                this.message = this.exceptions.size() + " exceptions occurred. ";
                return;
            }
            throw new IllegalArgumentException("errors is empty");
        }
    }

    private void printStackTrace(a aVar) {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append(this);
        sb2.append(10);
        for (StackTraceElement append : getStackTrace()) {
            sb2.append("\tat ");
            sb2.append(append);
            sb2.append(10);
        }
        int i10 = 1;
        for (TlaException appendStackTrace : this.exceptions) {
            sb2.append("  ComposedException ");
            sb2.append(i10);
            sb2.append(" :\n");
            appendStackTrace(sb2, appendStackTrace, "\t");
            i10++;
        }
        aVar.a(sb2.toString());
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(7:16|(4:19|(2:21|39)(2:22|40)|38|17)|23|24|25|26|37) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0063 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized java.lang.Throwable getCause() {
        /*
            r8 = this;
            monitor-enter(r8)
            java.util.List<com.tplink.tls.exception.TlaException> r0 = r8.exceptions     // Catch:{ all -> 0x006e }
            boolean r0 = r8.checkListEmpty(r0)     // Catch:{ all -> 0x006e }
            if (r0 == 0) goto L_0x000f
            java.lang.Throwable r0 = super.getCause()     // Catch:{ all -> 0x006e }
            monitor-exit(r8)
            return r0
        L_0x000f:
            java.lang.Throwable r0 = r8.cause     // Catch:{ all -> 0x006e }
            if (r0 != 0) goto L_0x006a
            com.tplink.tls.exception.TlaException$TlaExceptionCausalChain r0 = new com.tplink.tls.exception.TlaException$TlaExceptionCausalChain     // Catch:{ all -> 0x006e }
            r0.<init>()     // Catch:{ all -> 0x006e }
            java.util.HashSet r1 = new java.util.HashSet     // Catch:{ all -> 0x006e }
            r1.<init>()     // Catch:{ all -> 0x006e }
            java.util.List<com.tplink.tls.exception.TlaException> r2 = r8.exceptions     // Catch:{ all -> 0x006e }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ all -> 0x006e }
            r3 = r0
        L_0x0024:
            boolean r4 = r2.hasNext()     // Catch:{ all -> 0x006e }
            if (r4 == 0) goto L_0x0068
            java.lang.Object r4 = r2.next()     // Catch:{ all -> 0x006e }
            java.lang.Throwable r4 = (java.lang.Throwable) r4     // Catch:{ all -> 0x006e }
            boolean r5 = r1.contains(r4)     // Catch:{ all -> 0x006e }
            if (r5 == 0) goto L_0x0037
            goto L_0x0024
        L_0x0037:
            r1.add(r4)     // Catch:{ all -> 0x006e }
            java.util.List r5 = r8.getListOfCauses(r4)     // Catch:{ all -> 0x006e }
            java.util.Iterator r5 = r5.iterator()     // Catch:{ all -> 0x006e }
        L_0x0042:
            boolean r6 = r5.hasNext()     // Catch:{ all -> 0x006e }
            if (r6 == 0) goto L_0x0060
            java.lang.Object r6 = r5.next()     // Catch:{ all -> 0x006e }
            java.lang.Throwable r6 = (java.lang.Throwable) r6     // Catch:{ all -> 0x006e }
            boolean r7 = r1.contains(r6)     // Catch:{ all -> 0x006e }
            if (r7 == 0) goto L_0x005c
            java.lang.RuntimeException r4 = new java.lang.RuntimeException     // Catch:{ all -> 0x006e }
            java.lang.String r6 = "Duplicate found in causal chain so cropping to prevent loop ..."
            r4.<init>(r6)     // Catch:{ all -> 0x006e }
            goto L_0x0042
        L_0x005c:
            r1.add(r6)     // Catch:{ all -> 0x006e }
            goto L_0x0042
        L_0x0060:
            r3.initCause(r4)     // Catch:{ IllegalArgumentException | IllegalStateException -> 0x0063 }
        L_0x0063:
            java.lang.Throwable r3 = r8.getRootCause(r3)     // Catch:{ all -> 0x006e }
            goto L_0x0024
        L_0x0068:
            r8.cause = r0     // Catch:{ all -> 0x006e }
        L_0x006a:
            java.lang.Throwable r0 = r8.cause     // Catch:{ all -> 0x006e }
            monitor-exit(r8)
            return r0
        L_0x006e:
            r0 = move-exception
            monitor-exit(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tls.exception.TlaException.getCause():java.lang.Throwable");
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public Serializable getErrorInfo() {
        return this.errorInfo;
    }

    public List<TlaException> getExceptions() {
        return this.exceptions;
    }

    public String getMessage() {
        String str = this.message;
        return (str == null || str.isEmpty()) ? super.getMessage() : this.message;
    }

    /* access modifiers changed from: package-private */
    public Throwable getRootCause(Throwable th2) {
        Throwable cause2 = th2.getCause();
        if (cause2 == null || th2 == cause2) {
            return th2;
        }
        while (true) {
            Throwable cause3 = cause2.getCause();
            if (cause3 == null || cause3 == cause2) {
                return cause2;
            }
            cause2 = cause3;
        }
        return cause2;
    }

    public void printStackTrace() {
        printStackTrace(System.err);
    }

    public void printStackTrace(PrintStream printStream) {
        printStackTrace((a) new b(printStream));
    }

    public void printStackTrace(PrintWriter printWriter) {
        printStackTrace((a) new c(printWriter));
    }

    public int size() {
        return this.exceptions.size();
    }

    public String toString() {
        return String.format("{\"errCode\":%s,\"errMsg\":\"%s\",\"cause\":\"%s\"}", new Object[]{Integer.valueOf(this.errorCode), ERR_CODE_SENSE.get(Integer.valueOf(this.errorCode)), super.toString()});
    }
}
