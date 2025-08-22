package com.tplink.apps.network.cloud.basic.model.device;

import com.tplink.cloud.bean.device.result.DeviceUserInfoResult;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0000¢\u0006\u0002\u0010\u0003B\u000f\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B?\b\u0007\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\u000fJ\u000b\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\"\u001a\u00020\u000bHÆ\u0003J\t\u0010#\u001a\u00020\rHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\bHÆ\u0003JA\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0003J\t\u0010*\u001a\u00020\rHÖ\u0001J\u0006\u0010+\u001a\u00020'J\t\u0010,\u001a\u00020\bHÖ\u0001R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\n\u001a\u00020\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u001c\u0010\t\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0013R\u001a\u0010\f\u001a\u00020\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006-"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/model/device/TCDeviceUserInfoBean;", "Ljava/io/Serializable;", "userInfoBean", "(Lcom/tplink/apps/network/cloud/basic/model/device/TCDeviceUserInfoBean;)V", "result", "Lcom/tplink/cloud/bean/device/result/DeviceUserInfoResult;", "(Lcom/tplink/cloud/bean/device/result/DeviceUserInfoResult;)V", "cloudUserName", "", "nickname", "bindingTime", "", "role", "", "avatarUrl", "(Ljava/lang/String;Ljava/lang/String;JILjava/lang/String;)V", "getAvatarUrl", "()Ljava/lang/String;", "setAvatarUrl", "(Ljava/lang/String;)V", "getBindingTime", "()J", "setBindingTime", "(J)V", "getCloudUserName", "setCloudUserName", "getNickname", "setNickname", "getRole", "()I", "setRole", "(I)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "isOwner", "toString", "cloud_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TCDeviceUserInfoBean implements Serializable {
    @Nullable
    private String avatarUrl;
    private long bindingTime;
    @Nullable
    private String cloudUserName;
    @Nullable
    private String nickname;
    private int role;

    @JvmOverloads
    public TCDeviceUserInfoBean() {
        this((String) null, (String) null, 0, 0, (String) null, 31, (u) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public TCDeviceUserInfoBean(@NotNull TCDeviceUserInfoBean tCDeviceUserInfoBean) {
        this(tCDeviceUserInfoBean.cloudUserName, tCDeviceUserInfoBean.nickname, tCDeviceUserInfoBean.bindingTime, tCDeviceUserInfoBean.role, tCDeviceUserInfoBean.avatarUrl);
        f0.p(tCDeviceUserInfoBean, "userInfoBean");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public TCDeviceUserInfoBean(@NotNull DeviceUserInfoResult deviceUserInfoResult) {
        this(deviceUserInfoResult.getCloudUserName(), deviceUserInfoResult.getNickname(), deviceUserInfoResult.getBindingTime(), deviceUserInfoResult.getRole(), deviceUserInfoResult.getAvatarUrl());
        f0.p(deviceUserInfoResult, "result");
    }

    @JvmOverloads
    public TCDeviceUserInfoBean(@Nullable String str) {
        this(str, (String) null, 0, 0, (String) null, 30, (u) null);
    }

    @JvmOverloads
    public TCDeviceUserInfoBean(@Nullable String str, @Nullable String str2) {
        this(str, str2, 0, 0, (String) null, 28, (u) null);
    }

    @JvmOverloads
    public TCDeviceUserInfoBean(@Nullable String str, @Nullable String str2, long j10) {
        this(str, str2, j10, 0, (String) null, 24, (u) null);
    }

    @JvmOverloads
    public TCDeviceUserInfoBean(@Nullable String str, @Nullable String str2, long j10, int i10) {
        this(str, str2, j10, i10, (String) null, 16, (u) null);
    }

    @JvmOverloads
    public TCDeviceUserInfoBean(@Nullable String str, @Nullable String str2, long j10, int i10, @Nullable String str3) {
        this.cloudUserName = str;
        this.nickname = str2;
        this.bindingTime = j10;
        this.role = i10;
        this.avatarUrl = str3;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ TCDeviceUserInfoBean(java.lang.String r6, java.lang.String r7, long r8, int r10, java.lang.String r11, int r12, kotlin.jvm.internal.u r13) {
        /*
            r5 = this;
            r13 = r12 & 1
            r0 = 0
            if (r13 == 0) goto L_0x0007
            r13 = r0
            goto L_0x0008
        L_0x0007:
            r13 = r6
        L_0x0008:
            r6 = r12 & 2
            if (r6 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r7
        L_0x000f:
            r6 = r12 & 4
            if (r6 == 0) goto L_0x0015
            r8 = 0
        L_0x0015:
            r2 = r8
            r6 = r12 & 8
            if (r6 == 0) goto L_0x001b
            r10 = 0
        L_0x001b:
            r4 = r10
            r6 = r12 & 16
            if (r6 == 0) goto L_0x0022
            r12 = r0
            goto L_0x0023
        L_0x0022:
            r12 = r11
        L_0x0023:
            r6 = r5
            r7 = r13
            r8 = r1
            r9 = r2
            r11 = r4
            r6.<init>(r7, r8, r9, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.cloud.basic.model.device.TCDeviceUserInfoBean.<init>(java.lang.String, java.lang.String, long, int, java.lang.String, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ TCDeviceUserInfoBean copy$default(TCDeviceUserInfoBean tCDeviceUserInfoBean, String str, String str2, long j10, int i10, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = tCDeviceUserInfoBean.cloudUserName;
        }
        if ((i11 & 2) != 0) {
            str2 = tCDeviceUserInfoBean.nickname;
        }
        String str4 = str2;
        if ((i11 & 4) != 0) {
            j10 = tCDeviceUserInfoBean.bindingTime;
        }
        long j11 = j10;
        if ((i11 & 8) != 0) {
            i10 = tCDeviceUserInfoBean.role;
        }
        int i12 = i10;
        if ((i11 & 16) != 0) {
            str3 = tCDeviceUserInfoBean.avatarUrl;
        }
        return tCDeviceUserInfoBean.copy(str, str4, j11, i12, str3);
    }

    @Nullable
    public final String component1() {
        return this.cloudUserName;
    }

    @Nullable
    public final String component2() {
        return this.nickname;
    }

    public final long component3() {
        return this.bindingTime;
    }

    public final int component4() {
        return this.role;
    }

    @Nullable
    public final String component5() {
        return this.avatarUrl;
    }

    @NotNull
    public final TCDeviceUserInfoBean copy(@Nullable String str, @Nullable String str2, long j10, int i10, @Nullable String str3) {
        return new TCDeviceUserInfoBean(str, str2, j10, i10, str3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TCDeviceUserInfoBean)) {
            return false;
        }
        TCDeviceUserInfoBean tCDeviceUserInfoBean = (TCDeviceUserInfoBean) obj;
        return f0.g(this.cloudUserName, tCDeviceUserInfoBean.cloudUserName) && f0.g(this.nickname, tCDeviceUserInfoBean.nickname) && this.bindingTime == tCDeviceUserInfoBean.bindingTime && this.role == tCDeviceUserInfoBean.role && f0.g(this.avatarUrl, tCDeviceUserInfoBean.avatarUrl);
    }

    @Nullable
    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final long getBindingTime() {
        return this.bindingTime;
    }

    @Nullable
    public final String getCloudUserName() {
        return this.cloudUserName;
    }

    @Nullable
    public final String getNickname() {
        return this.nickname;
    }

    public final int getRole() {
        return this.role;
    }

    public int hashCode() {
        String str = this.cloudUserName;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.nickname;
        int hashCode2 = (((((hashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Long.hashCode(this.bindingTime)) * 31) + Integer.hashCode(this.role)) * 31;
        String str3 = this.avatarUrl;
        if (str3 != null) {
            i10 = str3.hashCode();
        }
        return hashCode2 + i10;
    }

    public final boolean isOwner() {
        return this.role == 0;
    }

    public final void setAvatarUrl(@Nullable String str) {
        this.avatarUrl = str;
    }

    public final void setBindingTime(long j10) {
        this.bindingTime = j10;
    }

    public final void setCloudUserName(@Nullable String str) {
        this.cloudUserName = str;
    }

    public final void setNickname(@Nullable String str) {
        this.nickname = str;
    }

    public final void setRole(int i10) {
        this.role = i10;
    }

    @NotNull
    public String toString() {
        return "TCDeviceUserInfoBean(cloudUserName=" + this.cloudUserName + ", nickname=" + this.nickname + ", bindingTime=" + this.bindingTime + ", role=" + this.role + ", avatarUrl=" + this.avatarUrl + ')';
    }
}
