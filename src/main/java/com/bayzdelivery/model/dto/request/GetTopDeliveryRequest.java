package com.bayzdelivery.model.dto.request;

import java.time.Instant;

public class GetTopDeliveryRequest extends BaseRequest{
    private Instant start;
    private Instant end;
    private int limit;

    public GetTopDeliveryRequest() {
    }
    public GetTopDeliveryRequest(Instant start, Instant end, int limit) {
        this.start = start;
        this.end = end;
        this.limit = limit;
    }

    public Instant getStart() {
        return start;
    }

    public void setStart(Instant start) {
        this.start = start;
    }

    public Instant getEnd() {
        return end;
    }

    public void setEnd(Instant end) {
        this.end = end;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    @Override
    public String toString() {
        return "GetTopDeliveryRequest{" +
                "start=" + start +
                ", end=" + end +
                ", limit=" + limit +
                '}';
    }
}
