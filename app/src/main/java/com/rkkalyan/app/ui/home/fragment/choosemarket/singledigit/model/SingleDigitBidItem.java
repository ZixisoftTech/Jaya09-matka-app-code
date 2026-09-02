package com.rkkalyan.app.ui.home.fragment.choosemarket.singledigit.model;

public class SingleDigitBidItem {
    private String digit;
    private String bidPoint;

    public SingleDigitBidItem(String digit, String bidPoint) {
        this.digit = digit;
        this.bidPoint = bidPoint;
    }

    public String getDigit() {
        return digit;
    }

    public void setDigit(String digit) {
        this.digit = digit;
    }

    public String getBidPoint() {
        return bidPoint;
    }

    public void setBidPoint(String bidPoint) {
        this.bidPoint = bidPoint;
    }
}
