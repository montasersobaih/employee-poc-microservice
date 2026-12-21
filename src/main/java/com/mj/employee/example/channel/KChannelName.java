package com.mj.employee.example.channel;

public enum KChannelName {

    INCOMING_EMPLOYEE_EVENT("topic-name-event-in-0"),
    OUTGOING_EMPLOYEE_EVENT("employee-event-out-0");

    private String value;

    private KChannelName(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
