package com.tplink.apps.data.qos.dpi.model;

import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.Retention;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003B\u0000¨\u0006\u0004"}, d2 = {"Lcom/tplink/apps/data/qos/dpi/model/DpiQosMode;", "", "Companion", "a", "dpi_release"}, k = 1, mv = {1, 7, 1})
@Retention(AnnotationRetention.SOURCE)
@java.lang.annotation.Retention(RetentionPolicy.SOURCE)
public @interface DpiQosMode {
    @NotNull
    public static final String CUSTOM = "custom";
    @NotNull
    public static final a Companion = a.f28919a;
    @NotNull
    public static final String FILE_TRANSFER = "file_transfer";
    @NotNull
    public static final String GAME = "game";
    @NotNull
    public static final String ONLINE_CONFERENCE = "online_conference";
    @NotNull
    public static final String SOCIAL = "social";
    @NotNull
    public static final String STREAMING_MEDIA = "streaming_media";

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004¨\u0006\u0012"}, d2 = {"Lcom/tplink/apps/data/qos/dpi/model/DpiQosMode$a;", "", "", "b", "Ljava/lang/String;", "GAME", "c", "STREAMING_MEDIA", "d", "ONLINE_CONFERENCE", "e", "SOCIAL", "f", "FILE_TRANSFER", "g", "CUSTOM", "<init>", "()V", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f28919a = new a();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final String f28920b = "game";
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public static final String f28921c = "streaming_media";
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        public static final String f28922d = "online_conference";
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        public static final String f28923e = "social";
        @NotNull

        /* renamed from: f  reason: collision with root package name */
        public static final String f28924f = "file_transfer";
        @NotNull

        /* renamed from: g  reason: collision with root package name */
        public static final String f28925g = "custom";

        private a() {
        }
    }
}
