package io.netty.handler.codec.mqtt;

import io.netty.util.internal.StringUtil;

public final class MqttMessageIdAndPropertiesVariableHeader extends MqttMessageIdVariableHeader {
    private final MqttProperties properties;

    public MqttMessageIdAndPropertiesVariableHeader(int i10, MqttProperties mqttProperties) {
        super(i10);
        if (i10 < 1 || i10 > 65535) {
            throw new IllegalArgumentException("messageId: " + i10 + " (expected: 1 ~ 65535)");
        }
        this.properties = MqttProperties.withEmptyDefaults(mqttProperties);
    }

    public MqttProperties properties() {
        return this.properties;
    }

    public String toString() {
        return StringUtil.simpleClassName((Object) this) + "[messageId=" + messageId() + ", properties=" + this.properties + ']';
    }

    /* access modifiers changed from: package-private */
    public MqttMessageIdAndPropertiesVariableHeader withDefaultEmptyProperties() {
        return this;
    }
}
