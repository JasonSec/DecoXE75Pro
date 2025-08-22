package com.tplink.apps.network.kasa.bean;

import com.tplink.apps.network.kasa.base.common.DeviceContext;

public class IOTContextImpl implements IOTContext {
    private ActorContext actorContext;
    private UserContextImpl adminContext;
    private DeviceContextImpl deviceContext;
    private UserContextImpl userContext;

    public IOTContextImpl() {
    }

    public IOTContextImpl(DeviceContext deviceContext2) {
        this.deviceContext = (DeviceContextImpl) deviceContext2;
    }

    public IOTContextImpl(UserContext userContext2) {
        this.userContext = (UserContextImpl) userContext2;
    }

    public IOTContextImpl(UserContext userContext2, DeviceContext deviceContext2) {
        this.userContext = (UserContextImpl) userContext2;
        this.deviceContext = (DeviceContextImpl) deviceContext2;
    }

    public IOTContextImpl(UserContext userContext2, DeviceContext deviceContext2, ActorContext actorContext2, UserContext userContext3) {
        this.userContext = (UserContextImpl) userContext2;
        this.deviceContext = (DeviceContextImpl) deviceContext2;
        this.actorContext = actorContext2;
        this.adminContext = (UserContextImpl) userContext3;
    }

    public IOTContextImpl clone() {
        UserContextImpl userContextImpl = this.userContext;
        UserContextImpl userContextImpl2 = null;
        UserContextImpl clone = userContextImpl != null ? userContextImpl.clone() : null;
        DeviceContextImpl deviceContextImpl = this.deviceContext;
        DeviceContextImpl deviceContextImpl2 = deviceContextImpl != null ? (DeviceContextImpl) deviceContextImpl.clone() : null;
        ActorContext actorContext2 = this.actorContext;
        ActorContext clone2 = actorContext2 != null ? actorContext2.clone() : null;
        UserContextImpl userContextImpl3 = this.adminContext;
        if (userContextImpl3 != null) {
            userContextImpl2 = userContextImpl3.clone();
        }
        return new IOTContextImpl(clone, deviceContextImpl2, clone2, userContextImpl2);
    }

    public ActorContext getActorContext() {
        return this.actorContext;
    }

    public UserContextImpl getAdminContext() {
        return this.adminContext;
    }

    public DeviceContextImpl getDeviceContext() {
        return this.deviceContext;
    }

    public UserContextImpl getUserContext() {
        return this.userContext;
    }

    public IOTContextImpl mergeFrom(IOTContextImpl iOTContextImpl) {
        if (iOTContextImpl == null) {
            return this;
        }
        if (getUserContext() != null) {
            getUserContext().mergeFrom(iOTContextImpl.getUserContext());
        } else if (iOTContextImpl.getUserContext() != null) {
            setUserContext(iOTContextImpl.getUserContext().clone());
        }
        if (getDeviceContext() != null) {
            getDeviceContext().mergeFrom(iOTContextImpl.getDeviceContext());
        } else if (iOTContextImpl.getDeviceContext() != null) {
            setDeviceContext(iOTContextImpl.getDeviceContext().clone());
        }
        return this;
    }

    public void setActorContext(ActorContext actorContext2) {
        this.actorContext = actorContext2;
    }

    public void setAdminContext(UserContextImpl userContextImpl) {
        this.adminContext = userContextImpl;
    }

    public void setDeviceContext(DeviceContext deviceContext2) {
        this.deviceContext = (DeviceContextImpl) deviceContext2;
    }

    public void setUserContext(UserContext userContext2) {
        this.userContext = (UserContextImpl) userContext2;
    }
}
