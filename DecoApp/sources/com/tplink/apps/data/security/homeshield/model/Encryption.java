package com.tplink.apps.data.security.homeshield.model;

import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.Retention;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003B\u0000¨\u0006\u0004"}, d2 = {"Lcom/tplink/apps/data/security/homeshield/model/Encryption;", "", "Companion", "a", "homeshield_release"}, k = 1, mv = {1, 7, 1})
@Retention(AnnotationRetention.SOURCE)
@java.lang.annotation.Retention(RetentionPolicy.SOURCE)
public @interface Encryption {
    @NotNull
    public static final a Companion = a.f28998a;
    @NotNull
    public static final String NONE = "none";
    @NotNull
    public static final String OWE = "owe";
    @NotNull
    public static final String WPA2 = "wpa2";
    @NotNull
    public static final String WPA2_WPA = "wpa2+wpa";
    @NotNull
    public static final String WPA3 = "wpa3";
    @NotNull
    public static final String WPA3_WPA2 = "wpa3+wpa2";

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004¨\u0006\u0012"}, d2 = {"Lcom/tplink/apps/data/security/homeshield/model/Encryption$a;", "", "", "b", "Ljava/lang/String;", "WPA2", "c", "WPA2_WPA", "d", "WPA3", "e", "WPA3_WPA2", "f", "OWE", "g", "NONE", "<init>", "()V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f28998a = new a();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final String f28999b = "wpa2";
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public static final String f29000c = "wpa2+wpa";
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        public static final String f29001d = "wpa3";
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        public static final String f29002e = "wpa3+wpa2";
        @NotNull

        /* renamed from: f  reason: collision with root package name */
        public static final String f29003f = "owe";
        @NotNull

        /* renamed from: g  reason: collision with root package name */
        public static final String f29004g = "none";

        private a() {
        }
    }
}
