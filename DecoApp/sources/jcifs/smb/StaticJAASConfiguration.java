package jcifs.smb;

import java.util.HashMap;
import java.util.Map;
import javax.security.auth.login.AppConfigurationEntry;
import javax.security.auth.login.Configuration;

class StaticJAASConfiguration extends Configuration {

    /* renamed from: a  reason: collision with root package name */
    private Map<String, ?> f91733a;

    public StaticJAASConfiguration() {
        this.f91733a = new HashMap();
    }

    public StaticJAASConfiguration(Map<String, ?> map) {
        this.f91733a = map;
    }

    public AppConfigurationEntry[] a(String str) {
        return new AppConfigurationEntry[]{new AppConfigurationEntry("com.sun.security.auth.module.Krb5LoginModule", AppConfigurationEntry.LoginModuleControlFlag.REQUIRED, this.f91733a)};
    }
}
