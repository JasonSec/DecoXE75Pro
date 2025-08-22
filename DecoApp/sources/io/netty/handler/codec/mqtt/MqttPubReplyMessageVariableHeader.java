package io.netty.handler.codec.mqtt;

import io.netty.util.internal.StringUtil;

public final class MqttPubReplyMessageVariableHeader extends MqttMessageIdVariableHeader {
    public static final byte REASON_CODE_OK = 0;
    private final MqttProperties properties;
    private final byte reasonCode;

    public MqttPubReplyMessageVariableHeader(int i10, byte b10, MqttProperties mqttProperties) {
        super(i10);
        if (i10 < 1 || i10 > 65535) {
            throw new IllegalArgumentException("messageId: " + i10 + " (expected: 1 ~ 65535)");
        }
        this.reasonCode = b10;
        this.properties = MqttProperties.withEmptyDefaults(mqttProperties);
    }

    public MqttProperties properties() {
        return this.properties;
    }

    public byte reasonCode() {
        return this.reasonCode;
    }

    public String toString() {
        return StringUtil.simpleClassName((Object) this) + "[messageId=" + messageId() + ", reasonCode=" + this.reasonCode + ", properties=" + this.properties + ']';
    }
}
