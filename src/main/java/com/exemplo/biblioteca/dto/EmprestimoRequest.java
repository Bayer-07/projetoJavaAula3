package com.exemplo.biblioteca.dto;

public class EmprestimoRequest {

    private Long leitorId;

    public EmprestimoRequest() {
    }

    public EmprestimoRequest(Long leitorId) {
        this.leitorId = leitorId;
    }

    public Long getLeitorId() {
        return leitorId;
    }

    public void setLeitorId(Long leitorId) {
        this.leitorId = leitorId;
    }
}
