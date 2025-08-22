package ta;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.tplink.apps.network.manager.exception.LoginErrResult;
import com.tplink.apps.network.manager.exception.NetworkConnectException;
import com.tplink.cloud.define.CloudException;
import com.tplink.tls.exception.TlaException;
import com.tplink.tmp.exception.TPGeneralNetworkException;
import com.tplink.tmp.transport.tls.TlsTransportLayerException;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rd.b;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\f\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000\u001a\f\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u00020\u0003\u001a\u000e\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u00020\u0005H\u0002\u001a\f\u0010\t\u001a\u00020\b*\u0004\u0018\u00010\u0007\u001a\f\u0010\n\u001a\u00020\u0005*\u0004\u0018\u00010\u0007\u001a\f\u0010\u000b\u001a\u00020\b*\u0004\u0018\u00010\u0007¨\u0006\f"}, d2 = {"Lcom/tplink/cloud/define/CloudException;", "Lcom/tplink/apps/network/manager/exception/LoginErrResult;", "b", "Lcom/tplink/tmp/transport/tls/TlsTransportLayerException;", "c", "", "d", "", "", "f", "e", "g", "manager_release"}, k = 2, mv = {1, 7, 1})
public final class a {
    @Nullable
    public static final LoginErrResult b(@NotNull CloudException cloudException) {
        f0.p(cloudException, "<this>");
        try {
            return (LoginErrResult) b.a().n(cloudException.getMsg(), LoginErrResult.class);
        } catch (JsonSyntaxException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    @Nullable
    public static final LoginErrResult c(@NotNull TlsTransportLayerException tlsTransportLayerException) {
        f0.p(tlsTransportLayerException, "<this>");
        if (!(tlsTransportLayerException.getCause() instanceof TlaException)) {
            return null;
        }
        Throwable cause = tlsTransportLayerException.getCause();
        f0.n(cause, "null cannot be cast to non-null type com.tplink.tls.exception.TlaException");
        if (!(((TlaException) cause).getErrorInfo() instanceof String)) {
            return null;
        }
        try {
            Gson a10 = b.a();
            Throwable cause2 = tlsTransportLayerException.getCause();
            f0.n(cause2, "null cannot be cast to non-null type com.tplink.tls.exception.TlaException");
            Serializable errorInfo = ((TlaException) cause2).getErrorInfo();
            f0.n(errorInfo, "null cannot be cast to non-null type kotlin.String");
            return (LoginErrResult) a10.n((String) errorInfo, LoginErrResult.class);
        } catch (JsonSyntaxException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00bd A[Catch:{ NumberFormatException -> 0x015f }] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0111 A[Catch:{ NumberFormatException -> 0x015f }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.tplink.apps.network.manager.exception.LoginErrResult d(java.lang.String r13) {
        /*
            java.lang.String r0 = ":"
            kotlin.text.Regex r1 = new kotlin.text.Regex
            java.lang.String r2 = ","
            r1.<init>((java.lang.String) r2)
            r2 = 0
            java.util.List r13 = r1.split(r13, r2)
            boolean r1 = r13.isEmpty()
            r3 = 1
            if (r1 != 0) goto L_0x0040
            int r1 = r13.size()
            java.util.ListIterator r1 = r13.listIterator(r1)
        L_0x001d:
            boolean r4 = r1.hasPrevious()
            if (r4 == 0) goto L_0x0040
            java.lang.Object r4 = r1.previous()
            java.lang.String r4 = (java.lang.String) r4
            int r4 = r4.length()
            if (r4 != 0) goto L_0x0031
            r4 = r3
            goto L_0x0032
        L_0x0031:
            r4 = r2
        L_0x0032:
            if (r4 != 0) goto L_0x001d
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            int r1 = r1.nextIndex()
            int r1 = r1 + r3
            java.util.List r13 = kotlin.collections.CollectionsKt___CollectionsKt.E5(r13, r1)
            goto L_0x0044
        L_0x0040:
            java.util.List r13 = kotlin.collections.CollectionsKt__CollectionsKt.F()
        L_0x0044:
            java.util.Collection r13 = (java.util.Collection) r13
            java.lang.String[] r1 = new java.lang.String[r2]
            java.lang.Object[] r13 = r13.toArray(r1)
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>"
            kotlin.jvm.internal.f0.n(r13, r1)
            java.lang.String[] r13 = (java.lang.String[]) r13
            int r4 = r13.length
            r5 = 5
            if (r4 != r5) goto L_0x0164
            r4 = 2
            r4 = r13[r4]     // Catch:{ NumberFormatException -> 0x015f }
            kotlin.text.Regex r5 = new kotlin.text.Regex     // Catch:{ NumberFormatException -> 0x015f }
            r5.<init>((java.lang.String) r0)     // Catch:{ NumberFormatException -> 0x015f }
            java.util.List r4 = r5.split(r4, r2)     // Catch:{ NumberFormatException -> 0x015f }
            boolean r5 = r4.isEmpty()     // Catch:{ NumberFormatException -> 0x015f }
            if (r5 != 0) goto L_0x0094
            int r5 = r4.size()     // Catch:{ NumberFormatException -> 0x015f }
            java.util.ListIterator r5 = r4.listIterator(r5)     // Catch:{ NumberFormatException -> 0x015f }
        L_0x0071:
            boolean r6 = r5.hasPrevious()     // Catch:{ NumberFormatException -> 0x015f }
            if (r6 == 0) goto L_0x0094
            java.lang.Object r6 = r5.previous()     // Catch:{ NumberFormatException -> 0x015f }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ NumberFormatException -> 0x015f }
            int r6 = r6.length()     // Catch:{ NumberFormatException -> 0x015f }
            if (r6 != 0) goto L_0x0085
            r6 = r3
            goto L_0x0086
        L_0x0085:
            r6 = r2
        L_0x0086:
            if (r6 != 0) goto L_0x0071
            java.lang.Iterable r4 = (java.lang.Iterable) r4     // Catch:{ NumberFormatException -> 0x015f }
            int r5 = r5.nextIndex()     // Catch:{ NumberFormatException -> 0x015f }
            int r5 = r5 + r3
            java.util.List r4 = kotlin.collections.CollectionsKt___CollectionsKt.E5(r4, r5)     // Catch:{ NumberFormatException -> 0x015f }
            goto L_0x0098
        L_0x0094:
            java.util.List r4 = kotlin.collections.CollectionsKt__CollectionsKt.F()     // Catch:{ NumberFormatException -> 0x015f }
        L_0x0098:
            java.util.Collection r4 = (java.util.Collection) r4     // Catch:{ NumberFormatException -> 0x015f }
            java.lang.String[] r5 = new java.lang.String[r2]     // Catch:{ NumberFormatException -> 0x015f }
            java.lang.Object[] r4 = r4.toArray(r5)     // Catch:{ NumberFormatException -> 0x015f }
            kotlin.jvm.internal.f0.n(r4, r1)     // Catch:{ NumberFormatException -> 0x015f }
            java.lang.String[] r4 = (java.lang.String[]) r4     // Catch:{ NumberFormatException -> 0x015f }
            r4 = r4[r3]     // Catch:{ NumberFormatException -> 0x015f }
            int r6 = java.lang.Integer.parseInt(r4)     // Catch:{ NumberFormatException -> 0x015f }
            r4 = 3
            r4 = r13[r4]     // Catch:{ NumberFormatException -> 0x015f }
            kotlin.text.Regex r5 = new kotlin.text.Regex     // Catch:{ NumberFormatException -> 0x015f }
            r5.<init>((java.lang.String) r0)     // Catch:{ NumberFormatException -> 0x015f }
            java.util.List r4 = r5.split(r4, r2)     // Catch:{ NumberFormatException -> 0x015f }
            boolean r5 = r4.isEmpty()     // Catch:{ NumberFormatException -> 0x015f }
            if (r5 != 0) goto L_0x00e8
            int r5 = r4.size()     // Catch:{ NumberFormatException -> 0x015f }
            java.util.ListIterator r5 = r4.listIterator(r5)     // Catch:{ NumberFormatException -> 0x015f }
        L_0x00c5:
            boolean r7 = r5.hasPrevious()     // Catch:{ NumberFormatException -> 0x015f }
            if (r7 == 0) goto L_0x00e8
            java.lang.Object r7 = r5.previous()     // Catch:{ NumberFormatException -> 0x015f }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ NumberFormatException -> 0x015f }
            int r7 = r7.length()     // Catch:{ NumberFormatException -> 0x015f }
            if (r7 != 0) goto L_0x00d9
            r7 = r3
            goto L_0x00da
        L_0x00d9:
            r7 = r2
        L_0x00da:
            if (r7 != 0) goto L_0x00c5
            java.lang.Iterable r4 = (java.lang.Iterable) r4     // Catch:{ NumberFormatException -> 0x015f }
            int r5 = r5.nextIndex()     // Catch:{ NumberFormatException -> 0x015f }
            int r5 = r5 + r3
            java.util.List r4 = kotlin.collections.CollectionsKt___CollectionsKt.E5(r4, r5)     // Catch:{ NumberFormatException -> 0x015f }
            goto L_0x00ec
        L_0x00e8:
            java.util.List r4 = kotlin.collections.CollectionsKt__CollectionsKt.F()     // Catch:{ NumberFormatException -> 0x015f }
        L_0x00ec:
            java.util.Collection r4 = (java.util.Collection) r4     // Catch:{ NumberFormatException -> 0x015f }
            java.lang.String[] r5 = new java.lang.String[r2]     // Catch:{ NumberFormatException -> 0x015f }
            java.lang.Object[] r4 = r4.toArray(r5)     // Catch:{ NumberFormatException -> 0x015f }
            kotlin.jvm.internal.f0.n(r4, r1)     // Catch:{ NumberFormatException -> 0x015f }
            java.lang.String[] r4 = (java.lang.String[]) r4     // Catch:{ NumberFormatException -> 0x015f }
            r4 = r4[r3]     // Catch:{ NumberFormatException -> 0x015f }
            int r7 = java.lang.Integer.parseInt(r4)     // Catch:{ NumberFormatException -> 0x015f }
            r4 = 4
            r13 = r13[r4]     // Catch:{ NumberFormatException -> 0x015f }
            kotlin.text.Regex r4 = new kotlin.text.Regex     // Catch:{ NumberFormatException -> 0x015f }
            r4.<init>((java.lang.String) r0)     // Catch:{ NumberFormatException -> 0x015f }
            java.util.List r13 = r4.split(r13, r2)     // Catch:{ NumberFormatException -> 0x015f }
            boolean r0 = r13.isEmpty()     // Catch:{ NumberFormatException -> 0x015f }
            if (r0 != 0) goto L_0x013c
            int r0 = r13.size()     // Catch:{ NumberFormatException -> 0x015f }
            java.util.ListIterator r0 = r13.listIterator(r0)     // Catch:{ NumberFormatException -> 0x015f }
        L_0x0119:
            boolean r4 = r0.hasPrevious()     // Catch:{ NumberFormatException -> 0x015f }
            if (r4 == 0) goto L_0x013c
            java.lang.Object r4 = r0.previous()     // Catch:{ NumberFormatException -> 0x015f }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ NumberFormatException -> 0x015f }
            int r4 = r4.length()     // Catch:{ NumberFormatException -> 0x015f }
            if (r4 != 0) goto L_0x012d
            r4 = r3
            goto L_0x012e
        L_0x012d:
            r4 = r2
        L_0x012e:
            if (r4 != 0) goto L_0x0119
            java.lang.Iterable r13 = (java.lang.Iterable) r13     // Catch:{ NumberFormatException -> 0x015f }
            int r0 = r0.nextIndex()     // Catch:{ NumberFormatException -> 0x015f }
            int r0 = r0 + r3
            java.util.List r13 = kotlin.collections.CollectionsKt___CollectionsKt.E5(r13, r0)     // Catch:{ NumberFormatException -> 0x015f }
            goto L_0x0140
        L_0x013c:
            java.util.List r13 = kotlin.collections.CollectionsKt__CollectionsKt.F()     // Catch:{ NumberFormatException -> 0x015f }
        L_0x0140:
            java.util.Collection r13 = (java.util.Collection) r13     // Catch:{ NumberFormatException -> 0x015f }
            java.lang.String[] r0 = new java.lang.String[r2]     // Catch:{ NumberFormatException -> 0x015f }
            java.lang.Object[] r13 = r13.toArray(r0)     // Catch:{ NumberFormatException -> 0x015f }
            kotlin.jvm.internal.f0.n(r13, r1)     // Catch:{ NumberFormatException -> 0x015f }
            java.lang.String[] r13 = (java.lang.String[]) r13     // Catch:{ NumberFormatException -> 0x015f }
            r13 = r13[r3]     // Catch:{ NumberFormatException -> 0x015f }
            int r8 = java.lang.Integer.parseInt(r13)     // Catch:{ NumberFormatException -> 0x015f }
            com.tplink.apps.network.manager.exception.LoginErrResult r13 = new com.tplink.apps.network.manager.exception.LoginErrResult     // Catch:{ NumberFormatException -> 0x015f }
            r9 = 0
            r10 = 0
            r11 = 24
            r12 = 0
            r5 = r13
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)     // Catch:{ NumberFormatException -> 0x015f }
            goto L_0x0165
        L_0x015f:
            java.lang.String r13 = "stringToInt NumberFormatException"
            td.a.A(r13)
        L_0x0164:
            r13 = 0
        L_0x0165:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: ta.a.d(java.lang.String):com.tplink.apps.network.manager.exception.LoginErrResult");
    }

    @NotNull
    public static final String e(@Nullable Throwable th2) {
        int errCode = th2 instanceof NetworkConnectException ? ((NetworkConnectException) th2).getErrCode() : th2 != null ? -1 : 0;
        if (!(errCode == -23003 || errCode == -20661 || errCode == -20651)) {
            if (errCode != -20615) {
                if (errCode != -20200) {
                    if (errCode == 0) {
                        return "success_to_dashboard";
                    }
                    if (errCode == 3) {
                        return "phone_offline";
                    }
                    if (errCode == 5) {
                        return "no_device";
                    }
                    if (errCode != 6) {
                        switch (errCode) {
                            case -20602:
                            case -20600:
                                break;
                            case -20601:
                                break;
                            default:
                                return "other_reason_failed";
                        }
                    }
                }
            }
            return "wrong_password";
        }
        return "cloud_login_failed";
    }

    public static final boolean f(@Nullable Throwable th2) {
        if (!((th2 instanceof CloudException) && ((CloudException) th2).getErrCode() == -20651)) {
            return ((th2 instanceof TPGeneralNetworkException) && ((TPGeneralNetworkException) th2).isConnectionException()) || (th2 instanceof NetworkConnectException);
        }
        return true;
    }

    public static final boolean g(@Nullable Throwable th2) {
        return (th2 instanceof NetworkConnectException) && ((NetworkConnectException) th2).getErrCode() == 4;
    }
}
