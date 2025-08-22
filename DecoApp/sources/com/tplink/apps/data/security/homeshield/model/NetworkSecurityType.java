package com.tplink.apps.data.security.homeshield.model;

import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.Retention;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003B\u0000¨\u0006\u0004"}, d2 = {"Lcom/tplink/apps/data/security/homeshield/model/NetworkSecurityType;", "", "Companion", "a", "homeshield_release"}, k = 1, mv = {1, 7, 1})
@Retention(AnnotationRetention.SOURCE)
@java.lang.annotation.Retention(RetentionPolicy.SOURCE)
public @interface NetworkSecurityType {
    @NotNull
    public static final a Companion = a.f29012a;
    @NotNull
    public static final String DMZ = "dmz";
    @NotNull
    public static final String FIRMWARE_VER = "firmware_ver";
    @NotNull
    public static final String GUEST_NETWORK = "guest_network";
    @NotNull
    public static final String GUEST_NETWORK_6G = "guest_network_6g";
    @NotNull
    public static final String MULTI_SSID = "multi_ssid";
    @NotNull
    public static final String PORT_FORWARDING = "port_forwarding";
    @NotNull
    public static final String PORT_TRIGGER = "port_trigger";
    @NotNull
    public static final String UPNP = "upnp";
    @NotNull
    public static final String VIRTUAL_SERVER = "virtual_server";
    @NotNull
    public static final String WAN_PING = "wan_ping";
    @NotNull
    public static final String WAN_WEB_ACCESS = "wan_web_access";
    @NotNull
    public static final String WIFI_PASSWORD = "wifi_password";
    @NotNull
    public static final String WIFI_PASSWORD_6G = "wifi_password_6g";
    @NotNull
    public static final String WIFI_PASSWORD_IOT = "wifi_password_iot";
    @NotNull
    public static final String WIFI_PASSWORD_MLO = "wifi_password_mlo";
    @NotNull
    public static final String WIRELESS_ENCRYPTION = "wireless_encryption";
    @NotNull
    public static final String WIRELESS_ENCRYPTION_6G = "wireless_encryption_6g";
    @NotNull
    public static final String WIRELESS_ENCRYPTION_IOT = "wireless_encryption_iot";
    @NotNull
    public static final String WIRELESS_ENCRYPTION_MLO = "wireless_encryption_mlo";
    @NotNull
    public static final String WPS = "wps";

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b,\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0012\u0010\u0004R\u0014\u0010\u0015\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0014\u0010\u0004R\u0014\u0010\u0017\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0016\u0010\u0004R\u0014\u0010\u0019\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0018\u0010\u0004R\u0014\u0010\u001b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u001a\u0010\u0004R\u0014\u0010\u001d\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u001c\u0010\u0004R\u0014\u0010\u001f\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u001e\u0010\u0004R\u0014\u0010!\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b \u0010\u0004R\u0014\u0010#\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\"\u0010\u0004R\u0014\u0010%\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b$\u0010\u0004R\u0014\u0010'\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b&\u0010\u0004R\u0014\u0010)\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b(\u0010\u0004R\u0014\u0010+\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b*\u0010\u0004¨\u0006."}, d2 = {"Lcom/tplink/apps/data/security/homeshield/model/NetworkSecurityType$a;", "", "", "b", "Ljava/lang/String;", "WIFI_PASSWORD", "c", "UPNP", "d", "DMZ", "e", "WPS", "f", "WAN_WEB_ACCESS", "g", "WAN_PING", "h", "PORT_TRIGGER", "i", "PORT_FORWARDING", "j", "GUEST_NETWORK", "k", "FIRMWARE_VER", "l", "WIRELESS_ENCRYPTION", "m", "WIRELESS_ENCRYPTION_6G", "n", "WIRELESS_ENCRYPTION_IOT", "o", "WIRELESS_ENCRYPTION_MLO", "p", "WIFI_PASSWORD_6G", "q", "WIFI_PASSWORD_IOT", "r", "WIFI_PASSWORD_MLO", "s", "GUEST_NETWORK_6G", "t", "MULTI_SSID", "u", "VIRTUAL_SERVER", "<init>", "()V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f29012a = new a();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final String f29013b = "wifi_password";
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public static final String f29014c = "upnp";
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        public static final String f29015d = "dmz";
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        public static final String f29016e = "wps";
        @NotNull

        /* renamed from: f  reason: collision with root package name */
        public static final String f29017f = "wan_web_access";
        @NotNull

        /* renamed from: g  reason: collision with root package name */
        public static final String f29018g = "wan_ping";
        @NotNull

        /* renamed from: h  reason: collision with root package name */
        public static final String f29019h = "port_trigger";
        @NotNull

        /* renamed from: i  reason: collision with root package name */
        public static final String f29020i = "port_forwarding";
        @NotNull

        /* renamed from: j  reason: collision with root package name */
        public static final String f29021j = "guest_network";
        @NotNull

        /* renamed from: k  reason: collision with root package name */
        public static final String f29022k = "firmware_ver";
        @NotNull

        /* renamed from: l  reason: collision with root package name */
        public static final String f29023l = "wireless_encryption";
        @NotNull

        /* renamed from: m  reason: collision with root package name */
        public static final String f29024m = "wireless_encryption_6g";
        @NotNull

        /* renamed from: n  reason: collision with root package name */
        public static final String f29025n = "wireless_encryption_iot";
        @NotNull

        /* renamed from: o  reason: collision with root package name */
        public static final String f29026o = "wireless_encryption_mlo";
        @NotNull

        /* renamed from: p  reason: collision with root package name */
        public static final String f29027p = "wifi_password_6g";
        @NotNull

        /* renamed from: q  reason: collision with root package name */
        public static final String f29028q = "wifi_password_iot";
        @NotNull

        /* renamed from: r  reason: collision with root package name */
        public static final String f29029r = "wifi_password_mlo";
        @NotNull

        /* renamed from: s  reason: collision with root package name */
        public static final String f29030s = "guest_network_6g";
        @NotNull

        /* renamed from: t  reason: collision with root package name */
        public static final String f29031t = "multi_ssid";
        @NotNull

        /* renamed from: u  reason: collision with root package name */
        public static final String f29032u = "virtual_server";

        private a() {
        }
    }
}
