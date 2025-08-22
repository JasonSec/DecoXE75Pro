package jcifs.config;

import androidx.lifecycle.CoroutineLiveDataKt;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import java.net.InetAddress;
import java.util.Properties;
import jcifs.CIFSException;
import jcifs.DialectVersion;
import tl.f;
import tl.g;
import tl.v;

public final class c extends a implements g {
    public c(Properties properties) throws CIFSException {
        this.f90615e = f.a(properties, "jcifs.smb.client.useBatching", true);
        this.f90617f = f.a(properties, "jcifs.smb.client.useUnicode", true);
        this.f90641r = f.a(properties, "jcifs.smb.client.useLargeReadWrite", true);
        this.f90619g = f.a(properties, "jcifs.smb.client.forceUnicode", false);
        this.f90621h = f.a(properties, "jcifs.smb.client.signingPreferred", false);
        this.f90623i = f.a(properties, "jcifs.smb.client.signingEnforced", false);
        this.f90625j = f.a(properties, "jcifs.smb.client.ipcSigningEnforced", true);
        this.f90627k = f.a(properties, "jcifs.smb.client.encryptionEnabled", false);
        this.f90643s = f.e(properties, "jcifs.smb.lmCompatibility", 3);
        this.f90645t = f.a(properties, "jcifs.smb.allowNTLMFallback", true);
        this.f90647u = f.a(properties, "jcifs.smb.useRawNTLM", false);
        this.f90649v = f.a(properties, "jcifs.smb.client.disableSpnegoIntegrity", false);
        this.f90651w = f.a(properties, "jcifs.smb.client.enforceSpnegoIntegrity", false);
        this.f90653x = f.a(properties, "jcifs.smb.client.disablePlainTextPasswords", true);
        this.f90655y = properties.getProperty("jcifs.encoding", v.Bc);
        this.f90629l = f.a(properties, "jcifs.smb.client.useNtStatus", true);
        this.f90631m = f.a(properties, "jcifs.smb.client.useExtendedSecurity", true);
        this.f90633n = f.a(properties, "jcifs.smb.client.forceExtendedSecurity", false);
        this.f90635o = f.a(properties, "jcifs.smb.client.useSMB2Negotiation", false);
        this.f90637p = f.a(properties, "jcifs.smb.client.port139.enabled", false);
        this.f90639q = f.a(properties, "jcifs.smb.client.useNTSmbs", true);
        this.f90657z = f.e(properties, "jcifs.smb.client.flags2", 0);
        this.A = f.e(properties, "jcifs.smb.client.capabilities", 0);
        this.B = f.e(properties, "jcifs.smb.client.ssnLimit", 250);
        this.f90648u0 = f.e(properties, "jcifs.smb.client.maxRequestRetries", 2);
        this.C = f.a(properties, "jcifs.smb.client.tcpNoDelay", false);
        this.D = f.e(properties, "jcifs.smb.client.responseTimeout", 30000);
        this.E = f.e(properties, "jcifs.smb.client.soTimeout", 35000);
        this.F = f.e(properties, "jcifs.smb.client.connTimeout", 35000);
        this.G = f.e(properties, "jcifs.smb.client.sessionTimeout", 35000);
        this.H = f.a(properties, "jcifs.smb.client.disableIdleTimeout", false);
        this.I = f.f(properties);
        this.J = f.e(properties, "jcifs.smb.client.lport", 0);
        this.K = f.e(properties, "jcifs.smb.client.maxMpxCount", 10);
        this.L = f.e(properties, "jcifs.smb.client.snd_buf_size", 65535);
        this.M = f.e(properties, "jcifs.smb.client.rcv_buf_size", 65535);
        this.N = f.e(properties, "jcifs.smb.client.notify_buf_size", 1024);
        this.O = properties.getProperty("jcifs.smb.client.nativeOs", System.getProperty("os.name"));
        this.P = properties.getProperty("jcifs.smb.client.nativeLanMan", "jCIFS");
        this.Q = 1;
        this.R = f.a(properties, "jcifs.smb.client.dfs.disabled", false);
        this.S = f.g(properties, "jcifs.smb.client.dfs.ttl", 300);
        this.T = f.a(properties, "jcifs.smb.client.dfs.strictView", false);
        this.U = f.a(properties, "jcifs.smb.client.dfs.convertToFQDN", false);
        DialectVersion dialectVersion = null;
        this.V = properties.getProperty("jcifs.smb.client.logonShare", (String) null);
        this.W = properties.getProperty("jcifs.smb.client.domain", (String) null);
        this.X = properties.getProperty("jcifs.smb.client.username", (String) null);
        this.Y = properties.getProperty("jcifs.smb.client.password", (String) null);
        this.Z = properties.getProperty("jcifs.netbios.hostname", (String) null);
        this.f90608a0 = f.e(properties, "jcifs.netbios.cachePolicy", 600) * 60;
        this.f90610b0 = f.e(properties, "jcifs.netbios.soTimeout", 5000);
        this.f90612c0 = f.e(properties, "jcifs.netbios.snd_buf_size", 576);
        this.f90614d0 = f.e(properties, "jcifs.netbios.rcv_buf_size", 576);
        this.f90616e0 = f.e(properties, "jcifs.netbios.retryCount", 2);
        this.f90618f0 = f.e(properties, "jcifs.netbios.retryTimeout", 3000);
        this.f90620g0 = properties.getProperty("jcifs.netbios.scope");
        this.f90622h0 = f.e(properties, "jcifs.netbios.lport", 0);
        this.f90624i0 = f.b(properties, "jcifs.netbios.laddr", (InetAddress) null);
        this.f90626j0 = properties.getProperty("jcifs.netbios.lmhosts");
        this.f90628k0 = f.c(properties, "jcifs.netbios.wins", AppInfo.f17638o, new InetAddress[0]);
        this.f90636o0 = f.e(properties, "jcifs.smb.client.transaction_buf_size", 65535) - 512;
        this.f90638p0 = f.e(properties, "jcifs.smb.maxBuffers", 16);
        this.f90640q0 = f.e(properties, "jcifs.smb.client.listSize", 65535);
        this.f90642r0 = f.e(properties, "jcifs.smb.client.listCount", 200);
        this.f90644s0 = f.g(properties, "jcifs.smb.client.attrExpirationPeriod", CoroutineLiveDataKt.f11872a);
        this.f90646t0 = f.a(properties, "jcifs.smb.client.ignoreCopyToException", false);
        this.f90630l0 = f.b(properties, "jcifs.netbios.baddr", (InetAddress) null);
        this.f90650v0 = f.a(properties, "jcifs.traceResources", false);
        this.f90652w0 = f.a(properties, "jcifs.smb.client.strictResourceLifecycle", false);
        String property = properties.getProperty("jcifs.smb.client.minVersion");
        String property2 = properties.getProperty("jcifs.smb.client.maxVersion");
        if (property == null && property2 == null) {
            f(f.a(properties, "jcifs.smb.client.disableSMB1", false) ? DialectVersion.SMB202 : null, !f.a(properties, "jcifs.smb.client.enableSMB2", true) ? DialectVersion.SMB1 : dialectVersion);
        } else {
            e(property, property2);
        }
        g(properties.getProperty("jcifs.resolveOrder"));
        d(properties.getProperty("jcifs.smb.client.disallowCompound"));
        c();
    }
}
