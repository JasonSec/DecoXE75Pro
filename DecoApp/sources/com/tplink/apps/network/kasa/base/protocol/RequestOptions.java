package com.tplink.apps.network.kasa.base.protocol;

import com.tplink.apps.network.kasa.util.g;

public class RequestOptions {
    private Boolean fetchAccountInfo;
    private Boolean fetchAccountToken;

    public static final class RequestOptionsBuilder {
        private Boolean fetchAccountInfo;
        private Boolean fetchAccountToken;

        private RequestOptionsBuilder() {
        }

        public static RequestOptionsBuilder aRequestOptions() {
            return new RequestOptionsBuilder();
        }

        public RequestOptions build() {
            RequestOptions requestOptions = new RequestOptions();
            requestOptions.setFetchAccountToken(this.fetchAccountToken);
            requestOptions.setFetchAccountInfo(this.fetchAccountInfo);
            return requestOptions;
        }

        public RequestOptionsBuilder fetchAccountInfo(Boolean bool) {
            this.fetchAccountInfo = bool;
            return this;
        }

        public RequestOptionsBuilder fetchAccountToken(Boolean bool) {
            this.fetchAccountToken = bool;
            return this;
        }
    }

    public static RequestOptionsBuilder builder() {
        return new RequestOptionsBuilder();
    }

    public Boolean getFetchAccountInfo() {
        return Boolean.valueOf(g.J(this.fetchAccountInfo, false));
    }

    public Boolean getFetchAccountToken() {
        return Boolean.valueOf(g.J(this.fetchAccountToken, false));
    }

    public void setFetchAccountInfo(Boolean bool) {
        this.fetchAccountInfo = bool;
    }

    public void setFetchAccountToken(Boolean bool) {
        this.fetchAccountToken = bool;
    }
}
