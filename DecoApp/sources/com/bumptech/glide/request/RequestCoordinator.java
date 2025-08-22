package com.bumptech.glide.request;

public interface RequestCoordinator {

    public enum RequestState {
        RUNNING(false),
        PAUSED(false),
        CLEARED(false),
        SUCCESS(true),
        FAILED(true);
        
        private final boolean isComplete;

        private RequestState(boolean z10) {
            this.isComplete = z10;
        }

        /* access modifiers changed from: package-private */
        public boolean isComplete() {
            return this.isComplete;
        }
    }

    boolean a();

    boolean b(e eVar);

    boolean c(e eVar);

    void e(e eVar);

    void g(e eVar);

    RequestCoordinator getRoot();

    boolean j(e eVar);
}
