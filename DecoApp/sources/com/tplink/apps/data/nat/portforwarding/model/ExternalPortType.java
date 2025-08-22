package com.tplink.apps.data.nat.portforwarding.model;

import com.tplink.tpm5.component.more.speedtest.repository.bo.SpeedTestModeType;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.Retention;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003B\u0000¨\u0006\u0004"}, d2 = {"Lcom/tplink/apps/data/nat/portforwarding/model/ExternalPortType;", "", "Companion", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
@Retention(AnnotationRetention.SOURCE)
@java.lang.annotation.Retention(RetentionPolicy.SOURCE)
public @interface ExternalPortType {
    @NotNull
    public static final a Companion = a.f28626a;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00028\u0006XD¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006XD¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0006XD¢\u0006\f\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcom/tplink/apps/data/nat/portforwarding/model/ExternalPortType$a;", "", "", "b", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "SINGLE", "a", "MULTIPLE", "d", "RANGE", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f28626a = new a();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private static final String f28627b = "single";
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private static final String f28628c = SpeedTestModeType.MULTIPLE;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private static final String f28629d = "range";

        private a() {
        }

        @NotNull
        public final String a() {
            return f28628c;
        }

        @NotNull
        public final String b() {
            return f28629d;
        }

        @NotNull
        public final String c() {
            return f28627b;
        }
    }
}
