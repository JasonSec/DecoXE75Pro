package com.amazon.identity.auth.device.api.authorization;

import com.amazon.identity.auth.device.authorization.n;

public enum Region {
    AUTO(n.f17573a),
    NA(n.f17574b),
    EU(n.f17575c),
    FE(n.f17576d);
    
    private String stringValue;

    private Region(String str) {
        this.stringValue = str;
    }

    public String getStringValue() {
        return this.stringValue;
    }
}
