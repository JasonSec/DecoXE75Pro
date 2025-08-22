package io.netty.bootstrap;

import com.tplink.tpm5.component.more.cpe.repository.bo.results.NetworkSearchResult;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.ServiceLoader;

abstract class ChannelInitializerExtensions {
    private static volatile ChannelInitializerExtensions implementation;
    /* access modifiers changed from: private */
    public static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) ChannelInitializerExtensions.class);

    private static final class EmptyExtensions extends ChannelInitializerExtensions {
        private EmptyExtensions() {
            super();
        }

        /* access modifiers changed from: package-private */
        public Collection<ChannelInitializerExtension> extensions(ClassLoader classLoader) {
            return Collections.emptyList();
        }
    }

    private static final class ServiceLoadingExtensions extends ChannelInitializerExtensions {
        private WeakReference<ClassLoader> classLoader;
        private Collection<ChannelInitializerExtension> extensions;
        private final boolean loadAndCache;

        ServiceLoadingExtensions(boolean z10) {
            super();
            this.loadAndCache = z10;
        }

        private static Collection<ChannelInitializerExtension> serviceLoadExtensions(boolean z10, ClassLoader classLoader2) {
            ArrayList arrayList = new ArrayList();
            Class<ChannelInitializerExtension> cls = ChannelInitializerExtension.class;
            Iterator<S> it2 = ServiceLoader.load(cls, classLoader2).iterator();
            while (it2.hasNext()) {
                arrayList.add((ChannelInitializerExtension) it2.next());
            }
            boolean isEmpty = arrayList.isEmpty();
            String str = NetworkSearchResult.NetworkSearchStatus.REGISTERED;
            if (!isEmpty) {
                Collections.sort(arrayList, new Comparator<ChannelInitializerExtension>() {
                    public int compare(ChannelInitializerExtension channelInitializerExtension, ChannelInitializerExtension channelInitializerExtension2) {
                        return Double.compare(channelInitializerExtension.priority(), channelInitializerExtension2.priority());
                    }
                });
                InternalLogger access$200 = ChannelInitializerExtensions.logger;
                Object[] objArr = new Object[3];
                objArr[0] = cls.getSimpleName();
                if (!z10) {
                    str = "detected";
                }
                objArr[1] = str;
                objArr[2] = arrayList;
                access$200.info("ServiceLoader {}(s) {}: {}", objArr);
                return Collections.unmodifiableList(arrayList);
            }
            InternalLogger access$2002 = ChannelInitializerExtensions.logger;
            String simpleName = cls.getSimpleName();
            if (!z10) {
                str = "detected";
            }
            access$2002.debug("ServiceLoader {}(s) {}: []", simpleName, str);
            return Collections.emptyList();
        }

        /* access modifiers changed from: package-private */
        public synchronized Collection<ChannelInitializerExtension> extensions(ClassLoader classLoader2) {
            WeakReference<ClassLoader> weakReference = this.classLoader;
            ClassLoader classLoader3 = weakReference == null ? null : weakReference.get();
            if (classLoader3 == null || classLoader3 != classLoader2) {
                Collection<ChannelInitializerExtension> serviceLoadExtensions = serviceLoadExtensions(this.loadAndCache, classLoader2);
                this.classLoader = new WeakReference<>(classLoader2);
                if (!this.loadAndCache) {
                    serviceLoadExtensions = Collections.emptyList();
                }
                this.extensions = serviceLoadExtensions;
            }
            return this.extensions;
        }
    }

    private ChannelInitializerExtensions() {
    }

    static ChannelInitializerExtensions getExtensions() {
        ChannelInitializerExtensions channelInitializerExtensions = implementation;
        if (channelInitializerExtensions == null) {
            synchronized (ChannelInitializerExtensions.class) {
                ChannelInitializerExtensions channelInitializerExtensions2 = implementation;
                if (channelInitializerExtensions2 != null) {
                    return channelInitializerExtensions2;
                }
                String str = SystemPropertyUtil.get(ChannelInitializerExtension.EXTENSIONS_SYSTEM_PROPERTY);
                logger.debug("-Dio.netty.bootstrap.extensions: {}", (Object) str);
                channelInitializerExtensions = "serviceload".equalsIgnoreCase(str) ? new ServiceLoadingExtensions(true) : "log".equalsIgnoreCase(str) ? new ServiceLoadingExtensions(false) : new EmptyExtensions();
                implementation = channelInitializerExtensions;
            }
        }
        return channelInitializerExtensions;
    }

    /* access modifiers changed from: package-private */
    public abstract Collection<ChannelInitializerExtension> extensions(ClassLoader classLoader);
}
