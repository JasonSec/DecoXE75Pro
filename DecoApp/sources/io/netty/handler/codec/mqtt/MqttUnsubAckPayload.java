package io.netty.handler.codec.mqtt;

import io.netty.handler.codec.mqtt.MqttReasonCodes;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class MqttUnsubAckPayload {
    private static final MqttUnsubAckPayload EMPTY = new MqttUnsubAckPayload(new short[0]);
    private final List<MqttReasonCodes.UnsubAck> unsubscribeReasonCodes;

    public MqttUnsubAckPayload(Iterable<Short> iterable) {
        ObjectUtil.checkNotNull(iterable, "unsubscribeReasonCodes");
        ArrayList arrayList = new ArrayList();
        for (Short next : iterable) {
            ObjectUtil.checkNotNull(next, "unsubscribeReasonCode");
            arrayList.add(MqttReasonCodes.UnsubAck.valueOf(next.byteValue()));
        }
        this.unsubscribeReasonCodes = Collections.unmodifiableList(arrayList);
    }

    public MqttUnsubAckPayload(short... sArr) {
        ObjectUtil.checkNotNull(sArr, "unsubscribeReasonCodes");
        ArrayList arrayList = new ArrayList(sArr.length);
        for (short valueOf : sArr) {
            arrayList.add(MqttReasonCodes.UnsubAck.valueOf((byte) (Short.valueOf(valueOf).shortValue() & 255)));
        }
        this.unsubscribeReasonCodes = Collections.unmodifiableList(arrayList);
    }

    private List<Short> typedReasonCodesToOrdinal() {
        ArrayList arrayList = new ArrayList(this.unsubscribeReasonCodes.size());
        for (MqttReasonCodes.UnsubAck byteValue : this.unsubscribeReasonCodes) {
            arrayList.add(Short.valueOf((short) (byteValue.byteValue() & 255)));
        }
        return arrayList;
    }

    public static MqttUnsubAckPayload withEmptyDefaults(MqttUnsubAckPayload mqttUnsubAckPayload) {
        return mqttUnsubAckPayload == null ? EMPTY : mqttUnsubAckPayload;
    }

    public String toString() {
        return StringUtil.simpleClassName((Object) this) + '[' + "unsubscribeReasonCodes=" + this.unsubscribeReasonCodes + ']';
    }

    public List<MqttReasonCodes.UnsubAck> typedReasonCodes() {
        return this.unsubscribeReasonCodes;
    }

    public List<Short> unsubscribeReasonCodes() {
        return typedReasonCodesToOrdinal();
    }
}
