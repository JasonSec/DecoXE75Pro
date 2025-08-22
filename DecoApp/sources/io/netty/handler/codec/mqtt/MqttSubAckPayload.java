package io.netty.handler.codec.mqtt;

import io.netty.handler.codec.mqtt.MqttReasonCodes;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class MqttSubAckPayload {
    private final List<MqttReasonCodes.SubAck> reasonCodes;

    public MqttSubAckPayload(Iterable<Integer> iterable) {
        Integer next;
        ObjectUtil.checkNotNull(iterable, "reasonCodes");
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it2 = iterable.iterator();
        while (it2.hasNext() && (next = it2.next()) != null) {
            arrayList.add(MqttReasonCodes.SubAck.valueOf(next.byteValue()));
        }
        this.reasonCodes = Collections.unmodifiableList(arrayList);
    }

    public MqttSubAckPayload(int... iArr) {
        ObjectUtil.checkNotNull(iArr, "reasonCodes");
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i10 : iArr) {
            arrayList.add(MqttReasonCodes.SubAck.valueOf((byte) (i10 & 255)));
        }
        this.reasonCodes = Collections.unmodifiableList(arrayList);
    }

    public MqttSubAckPayload(MqttReasonCodes.SubAck... subAckArr) {
        ObjectUtil.checkNotNull(subAckArr, "reasonCodes");
        ArrayList arrayList = new ArrayList(subAckArr.length);
        arrayList.addAll(Arrays.asList(subAckArr));
        this.reasonCodes = Collections.unmodifiableList(arrayList);
    }

    private List<Integer> typedReasonCodesToOrdinal() {
        ArrayList arrayList = new ArrayList(this.reasonCodes.size());
        for (MqttReasonCodes.SubAck byteValue : this.reasonCodes) {
            arrayList.add(Integer.valueOf(byteValue.byteValue() & 255));
        }
        return arrayList;
    }

    public List<Integer> grantedQoSLevels() {
        ArrayList arrayList = new ArrayList(this.reasonCodes.size());
        for (MqttReasonCodes.SubAck next : this.reasonCodes) {
            arrayList.add(Integer.valueOf((next.byteValue() & 255) > MqttQoS.EXACTLY_ONCE.value() ? MqttQoS.FAILURE.value() : next.byteValue() & 255));
        }
        return arrayList;
    }

    public List<Integer> reasonCodes() {
        return typedReasonCodesToOrdinal();
    }

    public String toString() {
        return StringUtil.simpleClassName((Object) this) + '[' + "reasonCodes=" + this.reasonCodes + ']';
    }

    public List<MqttReasonCodes.SubAck> typedReasonCodes() {
        return this.reasonCodes;
    }
}
