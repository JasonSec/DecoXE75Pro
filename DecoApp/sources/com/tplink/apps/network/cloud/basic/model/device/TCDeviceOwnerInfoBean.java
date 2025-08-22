package com.tplink.apps.network.cloud.basic.model.device;

import com.tplink.cloud.bean.device.result.DeviceOwnerInfoResult;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B5\b\u0007\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003J7\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0006HÖ\u0001R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\b\u001a\u00020\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000f¨\u0006$"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/model/device/TCDeviceOwnerInfoBean;", "Ljava/io/Serializable;", "ownerInfoResult", "Lcom/tplink/cloud/bean/device/result/DeviceOwnerInfoResult;", "(Lcom/tplink/cloud/bean/device/result/DeviceOwnerInfoResult;)V", "cloudUserName", "", "nickname", "bindingTime", "", "avatarUrl", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "getAvatarUrl", "()Ljava/lang/String;", "setAvatarUrl", "(Ljava/lang/String;)V", "getBindingTime", "()J", "setBindingTime", "(J)V", "getCloudUserName", "setCloudUserName", "getNickname", "setNickname", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "cloud_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TCDeviceOwnerInfoBean implements Serializable {
    @Nullable
    private String avatarUrl;
    private long bindingTime;
    @Nullable
    private String cloudUserName;
    @Nullable
    private String nickname;

    @JvmOverloads
    public TCDeviceOwnerInfoBean() {
        this((String) null, (String) null, 0, (String) null, 15, (u) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public TCDeviceOwnerInfoBean(@NotNull DeviceOwnerInfoResult deviceOwnerInfoResult) {
        this(deviceOwnerInfoResult.getCloudUserName(), deviceOwnerInfoResult.getNickname(), deviceOwnerInfoResult.getBindingTime(), deviceOwnerInfoResult.getAvatarUrl());
        f0.p(deviceOwnerInfoResult, "ownerInfoResult");
    }

    @JvmOverloads
    public TCDeviceOwnerInfoBean(@Nullable String str) {
        this(str, (String) null, 0, (String) null, 14, (u) null);
    }

    @JvmOverloads
    public TCDeviceOwnerInfoBean(@Nullable String str, @Nullable String str2) {
        this(str, str2, 0, (String) null, 12, (u) null);
    }

    @JvmOverloads
    public TCDeviceOwnerInfoBean(@Nullable String str, @Nullable String str2, long j10) {
        this(str, str2, j10, (String) null, 8, (u) null);
    }

    @JvmOverloads
    public TCDeviceOwnerInfoBean(@Nullable String str, @Nullable String str2, long j10, @Nullable String str3) {
        this.cloudUserName = str;
        this.nickname = str2;
        this.bindingTime = j10;
        this.avatarUrl = str3;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ TCDeviceOwnerInfoBean(java.lang.String r5, java.lang.String r6, long r7, java.lang.String r9, int r10, kotlin.jvm.internal.u r11) {
        /*
            r4 = this;
            r11 = r10 & 1
            r0 = 0
            if (r11 == 0) goto L_0x0007
            r11 = r0
            goto L_0x0008
        L_0x0007:
            r11 = r5
        L_0x0008:
            r5 = r10 & 2
            if (r5 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r6
        L_0x000f:
            r5 = r10 & 4
            if (r5 == 0) goto L_0x0015
            r7 = 0
        L_0x0015:
            r2 = r7
            r5 = r10 & 8
            if (r5 == 0) goto L_0x001c
            r10 = r0
            goto L_0x001d
        L_0x001c:
            r10 = r9
        L_0x001d:
            r5 = r4
            r6 = r11
            r7 = r1
            r8 = r2
            r5.<init>(r6, r7, r8, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.cloud.basic.model.device.TCDeviceOwnerInfoBean.<init>(java.lang.String, java.lang.String, long, java.lang.String, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ TCDeviceOwnerInfoBean copy$default(TCDeviceOwnerInfoBean tCDeviceOwnerInfoBean, String str, String str2, long j10, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = tCDeviceOwnerInfoBean.cloudUserName;
        }
        if ((i10 & 2) != 0) {
            str2 = tCDeviceOwnerInfoBean.nickname;
        }
        String str4 = str2;
        if ((i10 & 4) != 0) {
            j10 = tCDeviceOwnerInfoBean.bindingTime;
        }
        long j11 = j10;
        if ((i10 & 8) != 0) {
            str3 = tCDeviceOwnerInfoBean.avatarUrl;
        }
        return tCDeviceOwnerInfoBean.copy(str, str4, j11, str3);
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

    @Nullable
    public final String component4() {
        return this.avatarUrl;
    }

    @NotNull
    public final TCDeviceOwnerInfoBean copy(@Nullable String str, @Nullable String str2, long j10, @Nullable String str3) {
        return new TCDeviceOwnerInfoBean(str, str2, j10, str3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TCDeviceOwnerInfoBean)) {
            return false;
        }
        TCDeviceOwnerInfoBean tCDeviceOwnerInfoBean = (TCDeviceOwnerInfoBean) obj;
        return f0.g(this.cloudUserName, tCDeviceOwnerInfoBean.cloudUserName) && f0.g(this.nickname, tCDeviceOwnerInfoBean.nickname) && this.bindingTime == tCDeviceOwnerInfoBean.bindingTime && f0.g(this.avatarUrl, tCDeviceOwnerInfoBean.avatarUrl);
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

    public int hashCode() {
        String str = this.cloudUserName;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.nickname;
        int hashCode2 = (((hashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Long.hashCode(this.bindingTime)) * 31;
        String str3 = this.avatarUrl;
        if (str3 != null) {
            i10 = str3.hashCode();
        }
        return hashCode2 + i10;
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

    @NotNull
    public String toString() {
        return "TCDeviceOwnerInfoBean(cloudUserName=" + this.cloudUserName + ", nickname=" + this.nickname + ", bindingTime=" + this.bindingTime + ", avatarUrl=" + this.avatarUrl + ')';
    }
}
