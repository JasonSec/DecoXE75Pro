package jcifs.context;

import java.util.Properties;
import jcifs.CIFSException;
import jcifs.config.c;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.d;

public class e extends b implements d {

    /* renamed from: k  reason: collision with root package name */
    private static final Logger f90673k = LoggerFactory.getLogger((Class<?>) e.class);

    /* renamed from: l  reason: collision with root package name */
    private static e f90674l;

    private e(Properties properties) throws CIFSException {
        super(new c(properties));
    }

    public static final synchronized e q() {
        e eVar;
        synchronized (e.class) {
            if (f90674l == null) {
                try {
                    f90673k.debug("Initializing singleton context");
                    r((Properties) null);
                } catch (CIFSException e10) {
                    f90673k.error("Failed to create singleton JCIFS context", (Throwable) e10);
                }
            }
            eVar = f90674l;
        }
        return eVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0029, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:?, code lost:
        r3.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0032, code lost:
        throw r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final synchronized void r(java.util.Properties r5) throws jcifs.CIFSException {
        /*
            java.lang.Class<jcifs.context.e> r0 = jcifs.context.e.class
            monitor-enter(r0)
            jcifs.context.e r1 = f90674l     // Catch:{ all -> 0x0058 }
            if (r1 != 0) goto L_0x0050
            java.util.Properties r1 = new java.util.Properties     // Catch:{ all -> 0x0058 }
            r1.<init>()     // Catch:{ all -> 0x0058 }
            java.lang.String r2 = "jcifs.properties"
            java.lang.String r2 = java.lang.System.getProperty(r2)     // Catch:{ IOException -> 0x0033 }
            if (r2 == 0) goto L_0x003b
            int r3 = r2.length()     // Catch:{ IOException -> 0x0033 }
            r4 = 1
            if (r3 <= r4) goto L_0x003b
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch:{ IOException -> 0x0033 }
            r3.<init>(r2)     // Catch:{ IOException -> 0x0033 }
            r1.load(r3)     // Catch:{ all -> 0x0027 }
            r3.close()     // Catch:{ IOException -> 0x0033 }
            goto L_0x003b
        L_0x0027:
            r2 = move-exception
            throw r2     // Catch:{ all -> 0x0029 }
        L_0x0029:
            r4 = move-exception
            r3.close()     // Catch:{ all -> 0x002e }
            goto L_0x0032
        L_0x002e:
            r3 = move-exception
            r2.addSuppressed(r3)     // Catch:{ IOException -> 0x0033 }
        L_0x0032:
            throw r4     // Catch:{ IOException -> 0x0033 }
        L_0x0033:
            r2 = move-exception
            org.slf4j.Logger r3 = f90673k     // Catch:{ all -> 0x0058 }
            java.lang.String r4 = "Failed to load config"
            r3.error((java.lang.String) r4, (java.lang.Throwable) r2)     // Catch:{ all -> 0x0058 }
        L_0x003b:
            java.util.Properties r2 = java.lang.System.getProperties()     // Catch:{ all -> 0x0058 }
            r1.putAll(r2)     // Catch:{ all -> 0x0058 }
            if (r5 == 0) goto L_0x0047
            r1.putAll(r5)     // Catch:{ all -> 0x0058 }
        L_0x0047:
            jcifs.context.e r5 = new jcifs.context.e     // Catch:{ all -> 0x0058 }
            r5.<init>(r1)     // Catch:{ all -> 0x0058 }
            f90674l = r5     // Catch:{ all -> 0x0058 }
            monitor-exit(r0)
            return
        L_0x0050:
            jcifs.CIFSException r5 = new jcifs.CIFSException     // Catch:{ all -> 0x0058 }
            java.lang.String r1 = "Singleton context is already initialized"
            r5.<init>((java.lang.String) r1)     // Catch:{ all -> 0x0058 }
            throw r5     // Catch:{ all -> 0x0058 }
        L_0x0058:
            r5 = move-exception
            monitor-exit(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.context.e.r(java.util.Properties):void");
    }

    public static void s() {
        q();
        String property = System.getProperty("java.protocol.handler.pkgs");
        if (property == null) {
            System.setProperty("java.protocol.handler.pkgs", "jcifs");
        } else if (property.indexOf("jcifs") == -1) {
            System.setProperty("java.protocol.handler.pkgs", property + "|jcifs");
        }
    }
}
