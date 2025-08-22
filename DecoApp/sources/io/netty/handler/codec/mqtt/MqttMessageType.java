package io.netty.handler.codec.mqtt;

public enum MqttMessageType {
    CONNECT(1),
    CONNACK(2),
    PUBLISH(3),
    PUBACK(4),
    PUBREC(5),
    PUBREL(6),
    PUBCOMP(7),
    SUBSCRIBE(8),
    SUBACK(9),
    UNSUBSCRIBE(10),
    UNSUBACK(11),
    PINGREQ(12),
    PINGRESP(13),
    DISCONNECT(14),
    AUTH(15);
    
    private static final MqttMessageType[] VALUES = null;
    private final int value;

    static {
        MqttMessageType[] values = values();
        VALUES = new MqttMessageType[(values.length + 1)];
        int length = values.length;
        int i10 = 0;
        while (i10 < length) {
            MqttMessageType mqttMessageType = values[i10];
            int i11 = mqttMessageType.value;
            MqttMessageType[] mqttMessageTypeArr = VALUES;
            if (mqttMessageTypeArr[i11] == null) {
                mqttMessageTypeArr[i11] = mqttMessageType;
                i10++;
            } else {
                throw new AssertionError("value already in use: " + i11);
            }
        }
    }

    private MqttMessageType(int i10) {
        this.value = i10;
    }

    public static MqttMessageType valueOf(int i10) {
        if (i10 > 0) {
            MqttMessageType[] mqttMessageTypeArr = VALUES;
            if (i10 < mqttMessageTypeArr.length) {
                return mqttMessageTypeArr[i10];
            }
        }
        throw new IllegalArgumentException("unknown message type: " + i10);
    }

    public int value() {
        return this.value;
    }
}
