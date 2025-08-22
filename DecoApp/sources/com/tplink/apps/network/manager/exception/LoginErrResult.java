package com.tplink.apps.network.manager.exception;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J?\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/tplink/apps/network/manager/exception/LoginErrResult;", "", "lockedMinute", "", "remainAttempts", "failedAttempts", "mfaProcessId", "", "mfaEmail", "(IIILjava/lang/String;Ljava/lang/String;)V", "getFailedAttempts", "()I", "getLockedMinute", "getMfaEmail", "()Ljava/lang/String;", "getMfaProcessId", "getRemainAttempts", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "manager_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Keep
public final class LoginErrResult {
    private final int failedAttempts;
    @SerializedName(alternate = {"lockedMinute"}, value = "lockedMinutes")
    private final int lockedMinute;
    @Nullable
    private final String mfaEmail;
    @SerializedName("MFAProcessId")
    @Nullable
    private final String mfaProcessId;
    private final int remainAttempts;

    public LoginErrResult() {
        this(0, 0, 0, (String) null, (String) null, 31, (u) null);
    }

    public LoginErrResult(int i10, int i11, int i12, @Nullable String str, @Nullable String str2) {
        this.lockedMinute = i10;
        this.remainAttempts = i11;
        this.failedAttempts = i12;
        this.mfaProcessId = str;
        this.mfaEmail = str2;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ LoginErrResult(int r4, int r5, int r6, java.lang.String r7, java.lang.String r8, int r9, kotlin.jvm.internal.u r10) {
        /*
            r3 = this;
            r10 = r9 & 1
            r0 = 0
            if (r10 == 0) goto L_0x0007
            r10 = r0
            goto L_0x0008
        L_0x0007:
            r10 = r4
        L_0x0008:
            r4 = r9 & 2
            if (r4 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r5
        L_0x000f:
            r4 = r9 & 4
            if (r4 == 0) goto L_0x0014
            goto L_0x0015
        L_0x0014:
            r0 = r6
        L_0x0015:
            r4 = r9 & 8
            r5 = 0
            if (r4 == 0) goto L_0x001c
            r2 = r5
            goto L_0x001d
        L_0x001c:
            r2 = r7
        L_0x001d:
            r4 = r9 & 16
            if (r4 == 0) goto L_0x0023
            r9 = r5
            goto L_0x0024
        L_0x0023:
            r9 = r8
        L_0x0024:
            r4 = r3
            r5 = r10
            r6 = r1
            r7 = r0
            r8 = r2
            r4.<init>(r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.manager.exception.LoginErrResult.<init>(int, int, int, java.lang.String, java.lang.String, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ LoginErrResult copy$default(LoginErrResult loginErrResult, int i10, int i11, int i12, String str, String str2, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i10 = loginErrResult.lockedMinute;
        }
        if ((i13 & 2) != 0) {
            i11 = loginErrResult.remainAttempts;
        }
        int i14 = i11;
        if ((i13 & 4) != 0) {
            i12 = loginErrResult.failedAttempts;
        }
        int i15 = i12;
        if ((i13 & 8) != 0) {
            str = loginErrResult.mfaProcessId;
        }
        String str3 = str;
        if ((i13 & 16) != 0) {
            str2 = loginErrResult.mfaEmail;
        }
        return loginErrResult.copy(i10, i14, i15, str3, str2);
    }

    public final int component1() {
        return this.lockedMinute;
    }

    public final int component2() {
        return this.remainAttempts;
    }

    public final int component3() {
        return this.failedAttempts;
    }

    @Nullable
    public final String component4() {
        return this.mfaProcessId;
    }

    @Nullable
    public final String component5() {
        return this.mfaEmail;
    }

    @NotNull
    public final LoginErrResult copy(int i10, int i11, int i12, @Nullable String str, @Nullable String str2) {
        return new LoginErrResult(i10, i11, i12, str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LoginErrResult)) {
            return false;
        }
        LoginErrResult loginErrResult = (LoginErrResult) obj;
        return this.lockedMinute == loginErrResult.lockedMinute && this.remainAttempts == loginErrResult.remainAttempts && this.failedAttempts == loginErrResult.failedAttempts && f0.g(this.mfaProcessId, loginErrResult.mfaProcessId) && f0.g(this.mfaEmail, loginErrResult.mfaEmail);
    }

    public final int getFailedAttempts() {
        return this.failedAttempts;
    }

    public final int getLockedMinute() {
        return this.lockedMinute;
    }

    @Nullable
    public final String getMfaEmail() {
        return this.mfaEmail;
    }

    @Nullable
    public final String getMfaProcessId() {
        return this.mfaProcessId;
    }

    public final int getRemainAttempts() {
        return this.remainAttempts;
    }

    public int hashCode() {
        int hashCode = ((((Integer.hashCode(this.lockedMinute) * 31) + Integer.hashCode(this.remainAttempts)) * 31) + Integer.hashCode(this.failedAttempts)) * 31;
        String str = this.mfaProcessId;
        int i10 = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.mfaEmail;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return hashCode2 + i10;
    }

    @NotNull
    public String toString() {
        return "LoginErrResult(lockedMinute=" + this.lockedMinute + ", remainAttempts=" + this.remainAttempts + ", failedAttempts=" + this.failedAttempts + ", mfaProcessId=" + this.mfaProcessId + ", mfaEmail=" + this.mfaEmail + ')';
    }
}
