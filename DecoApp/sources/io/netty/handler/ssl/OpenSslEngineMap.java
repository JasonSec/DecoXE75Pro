package io.netty.handler.ssl;

interface OpenSslEngineMap {
    void add(ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine);

    ReferenceCountedOpenSslEngine get(long j10);

    ReferenceCountedOpenSslEngine remove(long j10);
}
