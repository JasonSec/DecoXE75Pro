package com.tplink.apps.data.parentalcontrols.onthego.model;

import androidx.annotation.Keep;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.apache.commons.net.telnet.f;
import org.bouncycastle.asn1.p1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Bg\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÆ\u0003Ji\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\r¨\u0006&"}, d2 = {"Lcom/tplink/apps/data/parentalcontrols/onthego/model/CloudMessagePushBean;", "Ljava/io/Serializable;", "messageId", "", "taskId", "messageType", "timestamp", "content", "title", "subTitle", "tag", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/io/Serializable;)V", "getContent", "()Ljava/lang/String;", "getMessageId", "getMessageType", "getSubTitle", "getTag", "()Ljava/io/Serializable;", "getTaskId", "getTimestamp", "getTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "", "toString", "kidshield_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@Keep
public final class CloudMessagePushBean implements Serializable {
    @Nullable
    private final String content;
    @Nullable
    private final String messageId;
    @Nullable
    private final String messageType;
    @Nullable
    private final String subTitle;
    @Nullable
    private final Serializable tag;
    @Nullable
    private final String taskId;
    @Nullable
    private final String timestamp;
    @Nullable
    private final String title;

    @JvmOverloads
    public CloudMessagePushBean() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Serializable) null, 255, (u) null);
    }

    @JvmOverloads
    public CloudMessagePushBean(@Nullable String str) {
        this(str, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Serializable) null, 254, (u) null);
    }

    @JvmOverloads
    public CloudMessagePushBean(@Nullable String str, @Nullable String str2) {
        this(str, str2, (String) null, (String) null, (String) null, (String) null, (String) null, (Serializable) null, 252, (u) null);
    }

    @JvmOverloads
    public CloudMessagePushBean(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this(str, str2, str3, (String) null, (String) null, (String) null, (String) null, (Serializable) null, f.f95292i, (u) null);
    }

    @JvmOverloads
    public CloudMessagePushBean(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this(str, str2, str3, str4, (String) null, (String) null, (String) null, (Serializable) null, 240, (u) null);
    }

    @JvmOverloads
    public CloudMessagePushBean(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        this(str, str2, str3, str4, str5, (String) null, (String) null, (Serializable) null, p1.f96724s4, (u) null);
    }

    @JvmOverloads
    public CloudMessagePushBean(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        this(str, str2, str3, str4, str5, str6, (String) null, (Serializable) null, 192, (u) null);
    }

    @JvmOverloads
    public CloudMessagePushBean(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        this(str, str2, str3, str4, str5, str6, str7, (Serializable) null, 128, (u) null);
    }

    @JvmOverloads
    public CloudMessagePushBean(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable Serializable serializable) {
        this.messageId = str;
        this.taskId = str2;
        this.messageType = str3;
        this.timestamp = str4;
        this.content = str5;
        this.title = str6;
        this.subTitle = str7;
        this.tag = serializable;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ CloudMessagePushBean(java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.io.Serializable r17, int r18, kotlin.jvm.internal.u r19) {
        /*
            r9 = this;
            r0 = r18
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r10
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r11
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0018
        L_0x0017:
            r4 = r12
        L_0x0018:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001e
            r5 = r2
            goto L_0x001f
        L_0x001e:
            r5 = r13
        L_0x001f:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0025
            r6 = r2
            goto L_0x0026
        L_0x0025:
            r6 = r14
        L_0x0026:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002c
            r7 = r2
            goto L_0x002d
        L_0x002c:
            r7 = r15
        L_0x002d:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0033
            r8 = r2
            goto L_0x0035
        L_0x0033:
            r8 = r16
        L_0x0035:
            r0 = r0 & 128(0x80, float:1.794E-43)
            if (r0 == 0) goto L_0x003a
            goto L_0x003c
        L_0x003a:
            r2 = r17
        L_0x003c:
            r10 = r9
            r11 = r1
            r12 = r3
            r13 = r4
            r14 = r5
            r15 = r6
            r16 = r7
            r17 = r8
            r18 = r2
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.parentalcontrols.onthego.model.CloudMessagePushBean.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.io.Serializable, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ CloudMessagePushBean copy$default(CloudMessagePushBean cloudMessagePushBean, String str, String str2, String str3, String str4, String str5, String str6, String str7, Serializable serializable, int i10, Object obj) {
        CloudMessagePushBean cloudMessagePushBean2 = cloudMessagePushBean;
        int i11 = i10;
        return cloudMessagePushBean.copy((i11 & 1) != 0 ? cloudMessagePushBean2.messageId : str, (i11 & 2) != 0 ? cloudMessagePushBean2.taskId : str2, (i11 & 4) != 0 ? cloudMessagePushBean2.messageType : str3, (i11 & 8) != 0 ? cloudMessagePushBean2.timestamp : str4, (i11 & 16) != 0 ? cloudMessagePushBean2.content : str5, (i11 & 32) != 0 ? cloudMessagePushBean2.title : str6, (i11 & 64) != 0 ? cloudMessagePushBean2.subTitle : str7, (i11 & 128) != 0 ? cloudMessagePushBean2.tag : serializable);
    }

    @Nullable
    public final String component1() {
        return this.messageId;
    }

    @Nullable
    public final String component2() {
        return this.taskId;
    }

    @Nullable
    public final String component3() {
        return this.messageType;
    }

    @Nullable
    public final String component4() {
        return this.timestamp;
    }

    @Nullable
    public final String component5() {
        return this.content;
    }

    @Nullable
    public final String component6() {
        return this.title;
    }

    @Nullable
    public final String component7() {
        return this.subTitle;
    }

    @Nullable
    public final Serializable component8() {
        return this.tag;
    }

    @NotNull
    public final CloudMessagePushBean copy(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable Serializable serializable) {
        return new CloudMessagePushBean(str, str2, str3, str4, str5, str6, str7, serializable);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CloudMessagePushBean)) {
            return false;
        }
        CloudMessagePushBean cloudMessagePushBean = (CloudMessagePushBean) obj;
        return f0.g(this.messageId, cloudMessagePushBean.messageId) && f0.g(this.taskId, cloudMessagePushBean.taskId) && f0.g(this.messageType, cloudMessagePushBean.messageType) && f0.g(this.timestamp, cloudMessagePushBean.timestamp) && f0.g(this.content, cloudMessagePushBean.content) && f0.g(this.title, cloudMessagePushBean.title) && f0.g(this.subTitle, cloudMessagePushBean.subTitle) && f0.g(this.tag, cloudMessagePushBean.tag);
    }

    @Nullable
    public final String getContent() {
        return this.content;
    }

    @Nullable
    public final String getMessageId() {
        return this.messageId;
    }

    @Nullable
    public final String getMessageType() {
        return this.messageType;
    }

    @Nullable
    public final String getSubTitle() {
        return this.subTitle;
    }

    @Nullable
    public final Serializable getTag() {
        return this.tag;
    }

    @Nullable
    public final String getTaskId() {
        return this.taskId;
    }

    @Nullable
    public final String getTimestamp() {
        return this.timestamp;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.messageId;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.taskId;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.messageType;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.timestamp;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.content;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.title;
        int hashCode6 = (hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.subTitle;
        int hashCode7 = (hashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Serializable serializable = this.tag;
        if (serializable != null) {
            i10 = serializable.hashCode();
        }
        return hashCode7 + i10;
    }

    @NotNull
    public String toString() {
        return "CloudMessagePushBean(messageId=" + this.messageId + ", taskId=" + this.taskId + ", messageType=" + this.messageType + ", timestamp=" + this.timestamp + ", content=" + this.content + ", title=" + this.title + ", subTitle=" + this.subTitle + ", tag=" + this.tag + ')';
    }
}
