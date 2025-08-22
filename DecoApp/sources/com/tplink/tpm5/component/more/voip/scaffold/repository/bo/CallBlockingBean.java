package com.tplink.tpm5.component.more.voip.scaffold.repository.bo;

public class CallBlockingBean {
    private IncomingBean incoming;
    private OutgoingBean outgoing;

    public CallBlockingBean() {
    }

    public CallBlockingBean(IncomingBean incomingBean, OutgoingBean outgoingBean) {
        this.incoming = incomingBean;
        this.outgoing = outgoingBean;
    }

    public CallBlockingBean(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17) {
        boolean z18 = z10;
        boolean z19 = z11;
        this.incoming = new IncomingBean(z10, z11);
        this.outgoing = new OutgoingBean(z12, z13, z14, z15, z16, z17);
    }

    public IncomingBean getIncoming() {
        return this.incoming;
    }

    public OutgoingBean getOutgoing() {
        return this.outgoing;
    }

    public void setIncoming(IncomingBean incomingBean) {
        this.incoming = incomingBean;
    }

    public void setOutgoing(OutgoingBean outgoingBean) {
        this.outgoing = outgoingBean;
    }
}
