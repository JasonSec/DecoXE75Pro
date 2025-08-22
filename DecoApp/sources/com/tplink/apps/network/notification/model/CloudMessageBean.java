package com.tplink.apps.network.notification.model;

import androidx.constraintlayout.core.motion.utils.v;
import androidx.core.app.FrameMetricsAggregator;
import java.io.Serializable;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.apache.commons.net.nntp.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0002\b\u0019\b\b\u0018\u0000 92\u00020\u0001:\u0001:Bu\b\u0007\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b7\u00108J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0002J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0002J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0002J\u0006\u0010\r\u001a\u00020\fJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÆ\u0003Ju\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\t\u0010 \u001a\u00020\fHÖ\u0001J\t\u0010!\u001a\u00020\bHÖ\u0001J\u0013\u0010#\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\"HÖ\u0003R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0017\u0010$\u001a\u0004\b%\u0010&R$\u0010\u0018\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010$\u001a\u0004\b'\u0010&\"\u0004\b(\u0010)R$\u0010\u0019\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010$\u001a\u0004\b*\u0010&\"\u0004\b+\u0010)R$\u0010\u0007\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010$\u001a\u0004\b,\u0010&\"\u0004\b-\u0010)R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u001a\u0010$\u001a\u0004\b.\u0010&R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u001b\u0010$\u001a\u0004\b/\u0010&R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u001c\u0010$\u001a\u0004\b0\u0010&R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u001d\u0010$\u001a\u0004\b1\u0010&R$\u0010\u001e\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001e\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u0006;"}, d2 = {"Lcom/tplink/apps/network/notification/model/CloudMessageBean;", "Ljava/io/Serializable;", "Ljava/sql/Timestamp;", "current", "other", "", "isSameDay", "timestamp", "", "getYears", "getMonths", "getDays", "", "getFormatTimestamp", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "messageId", "taskId", "messageType", "content", "title", "subTitle", "deviceId", "tag", "copy", "toString", "hashCode", "", "equals", "Ljava/lang/String;", "getMessageId", "()Ljava/lang/String;", "getTaskId", "setTaskId", "(Ljava/lang/String;)V", "getMessageType", "setMessageType", "getTimestamp", "setTimestamp", "getContent", "getTitle", "getSubTitle", "getDeviceId", "Ljava/io/Serializable;", "getTag", "()Ljava/io/Serializable;", "setTag", "(Ljava/io/Serializable;)V", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/io/Serializable;)V", "Companion", "a", "notification_release"}, k = 1, mv = {1, 7, 1})
public final class CloudMessageBean implements Serializable {
    @NotNull
    public static final a Companion = new a((u) null);
    private static final long serialVersionUID = -9108861792777834693L;
    private static final int timestampBase = 1000;
    private static final int timestampSecondLength = 10;
    @Nullable
    private final String content;
    @Nullable
    private final String deviceId;
    @Nullable
    private final String messageId;
    @Nullable
    private String messageType;
    @Nullable
    private final String subTitle;
    @Nullable
    private Serializable tag;
    @Nullable
    private String taskId;
    @Nullable
    private String timestamp;
    @Nullable
    private final String title;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/tplink/apps/network/notification/model/CloudMessageBean$a;", "", "", "serialVersionUID", "J", "", "timestampBase", "I", "timestampSecondLength", "<init>", "()V", "notification_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @JvmOverloads
    public CloudMessageBean() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Serializable) null, FrameMetricsAggregator.f8108u, (u) null);
    }

    @JvmOverloads
    public CloudMessageBean(@Nullable String str) {
        this(str, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Serializable) null, v.g.f6263r, (u) null);
    }

    @JvmOverloads
    public CloudMessageBean(@Nullable String str, @Nullable String str2) {
        this(str, str2, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Serializable) null, v.g.f6261p, (u) null);
    }

    @JvmOverloads
    public CloudMessageBean(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this(str, str2, str3, (String) null, (String) null, (String) null, (String) null, (String) null, (Serializable) null, 504, (u) null);
    }

    @JvmOverloads
    public CloudMessageBean(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this(str, str2, str3, str4, (String) null, (String) null, (String) null, (String) null, (Serializable) null, 496, (u) null);
    }

    @JvmOverloads
    public CloudMessageBean(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        this(str, str2, str3, str4, str5, (String) null, (String) null, (String) null, (Serializable) null, h.G, (u) null);
    }

    @JvmOverloads
    public CloudMessageBean(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        this(str, str2, str3, str4, str5, str6, (String) null, (String) null, (Serializable) null, 448, (u) null);
    }

    @JvmOverloads
    public CloudMessageBean(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        this(str, str2, str3, str4, str5, str6, str7, (String) null, (Serializable) null, 384, (u) null);
    }

    @JvmOverloads
    public CloudMessageBean(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        this(str, str2, str3, str4, str5, str6, str7, str8, (Serializable) null, 256, (u) null);
    }

    @JvmOverloads
    public CloudMessageBean(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable Serializable serializable) {
        this.messageId = str;
        this.taskId = str2;
        this.messageType = str3;
        this.timestamp = str4;
        this.content = str5;
        this.title = str6;
        this.subTitle = str7;
        this.deviceId = str8;
        this.tag = serializable;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ CloudMessageBean(java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.io.Serializable r19, int r20, kotlin.jvm.internal.u r21) {
        /*
            r10 = this;
            r0 = r20
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r11
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r12
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0018
        L_0x0017:
            r4 = r13
        L_0x0018:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001e
            r5 = r2
            goto L_0x001f
        L_0x001e:
            r5 = r14
        L_0x001f:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0025
            r6 = r2
            goto L_0x0026
        L_0x0025:
            r6 = r15
        L_0x0026:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002c
            r7 = r2
            goto L_0x002e
        L_0x002c:
            r7 = r16
        L_0x002e:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0034
            r8 = r2
            goto L_0x0036
        L_0x0034:
            r8 = r17
        L_0x0036:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x003c
            r9 = r2
            goto L_0x003e
        L_0x003c:
            r9 = r18
        L_0x003e:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x0043
            goto L_0x0045
        L_0x0043:
            r2 = r19
        L_0x0045:
            r11 = r10
            r12 = r1
            r13 = r3
            r14 = r4
            r15 = r5
            r16 = r6
            r17 = r7
            r18 = r8
            r19 = r9
            r20 = r2
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.notification.model.CloudMessageBean.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.io.Serializable, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ CloudMessageBean copy$default(CloudMessageBean cloudMessageBean, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Serializable serializable, int i10, Object obj) {
        CloudMessageBean cloudMessageBean2 = cloudMessageBean;
        int i11 = i10;
        return cloudMessageBean.copy((i11 & 1) != 0 ? cloudMessageBean2.messageId : str, (i11 & 2) != 0 ? cloudMessageBean2.taskId : str2, (i11 & 4) != 0 ? cloudMessageBean2.messageType : str3, (i11 & 8) != 0 ? cloudMessageBean2.timestamp : str4, (i11 & 16) != 0 ? cloudMessageBean2.content : str5, (i11 & 32) != 0 ? cloudMessageBean2.title : str6, (i11 & 64) != 0 ? cloudMessageBean2.subTitle : str7, (i11 & 128) != 0 ? cloudMessageBean2.deviceId : str8, (i11 & 256) != 0 ? cloudMessageBean2.tag : serializable);
    }

    private final int getDays(Timestamp timestamp2) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(new Date(timestamp2.getTime()));
        return instance.get(5);
    }

    private final int getMonths(Timestamp timestamp2) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(new Date(timestamp2.getTime()));
        return instance.get(2);
    }

    private final int getYears(Timestamp timestamp2) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(new Date(timestamp2.getTime()));
        return instance.get(1);
    }

    private final boolean isSameDay(Timestamp timestamp2, Timestamp timestamp3) {
        return getYears(timestamp2) - getYears(timestamp3) == 0 && getMonths(timestamp2) - getMonths(timestamp3) == 0 && getDays(timestamp2) - getDays(timestamp3) == 0;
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
    public final String component8() {
        return this.deviceId;
    }

    @Nullable
    public final Serializable component9() {
        return this.tag;
    }

    @NotNull
    public final CloudMessageBean copy(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable Serializable serializable) {
        return new CloudMessageBean(str, str2, str3, str4, str5, str6, str7, str8, serializable);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CloudMessageBean)) {
            return false;
        }
        CloudMessageBean cloudMessageBean = (CloudMessageBean) obj;
        return f0.g(this.messageId, cloudMessageBean.messageId) && f0.g(this.taskId, cloudMessageBean.taskId) && f0.g(this.messageType, cloudMessageBean.messageType) && f0.g(this.timestamp, cloudMessageBean.timestamp) && f0.g(this.content, cloudMessageBean.content) && f0.g(this.title, cloudMessageBean.title) && f0.g(this.subTitle, cloudMessageBean.subTitle) && f0.g(this.deviceId, cloudMessageBean.deviceId) && f0.g(this.tag, cloudMessageBean.tag);
    }

    @Nullable
    public final String getContent() {
        return this.content;
    }

    @Nullable
    public final String getDeviceId() {
        return this.deviceId;
    }

    @NotNull
    public final String getFormatTimestamp() {
        Timestamp timestamp2;
        String str;
        String str2;
        try {
            if (this.timestamp == null) {
                System.currentTimeMillis();
            }
            String str3 = this.timestamp;
            f0.m(str3);
            if (str3.length() <= 10) {
                String str4 = this.timestamp;
                f0.m(str4);
                timestamp2 = new Timestamp(Long.parseLong(str4) * ((long) 1000));
            } else {
                String str5 = this.timestamp;
                f0.m(str5);
                timestamp2 = new Timestamp(Long.parseLong(str5));
            }
        } catch (NumberFormatException unused) {
            timestamp2 = new Timestamp(System.currentTimeMillis());
        }
        if (isSameDay(new Timestamp(System.currentTimeMillis()), timestamp2)) {
            str2 = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(timestamp2);
            str = "{\n            // 同一天\n   …at(messageTime)\n        }";
        } else {
            str2 = new SimpleDateFormat("MM/dd/yyyy", Locale.getDefault()).format(timestamp2);
            str = "{\n            // 不同一天\n  …at(messageTime)\n        }";
        }
        f0.o(str2, str);
        return str2;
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
        String str8 = this.deviceId;
        int hashCode8 = (hashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Serializable serializable = this.tag;
        if (serializable != null) {
            i10 = serializable.hashCode();
        }
        return hashCode8 + i10;
    }

    public final void setMessageType(@Nullable String str) {
        this.messageType = str;
    }

    public final void setTag(@Nullable Serializable serializable) {
        this.tag = serializable;
    }

    public final void setTaskId(@Nullable String str) {
        this.taskId = str;
    }

    public final void setTimestamp(@Nullable String str) {
        this.timestamp = str;
    }

    @NotNull
    public String toString() {
        return "CloudMessageBean(messageId=" + this.messageId + ", taskId=" + this.taskId + ", messageType=" + this.messageType + ", timestamp=" + this.timestamp + ", content=" + this.content + ", title=" + this.title + ", subTitle=" + this.subTitle + ", deviceId=" + this.deviceId + ", tag=" + this.tag + ')';
    }
}
