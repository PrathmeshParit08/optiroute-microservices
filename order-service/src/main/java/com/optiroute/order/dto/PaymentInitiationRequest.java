package com.optiroute.order.dto;

public class PaymentInitiationRequest {
    private Long routeId;

    public PaymentInitiationRequest() {
    }

    public PaymentInitiationRequest(Long routeId) {
        this.routeId = routeId;
    }

    public Long getRouteId() {
        return routeId;
    }

    public void setRouteId(Long routeId) {
        this.routeId = routeId;
    }
}
