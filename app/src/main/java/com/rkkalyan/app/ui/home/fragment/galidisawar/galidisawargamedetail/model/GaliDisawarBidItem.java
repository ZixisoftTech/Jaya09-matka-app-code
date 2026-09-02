package com.rkkalyan.app.ui.home.fragment.galidisawar.galidisawargamedetail.model;

public class GaliDisawarBidItem {
    private String digit;
    private String points;

    public GaliDisawarBidItem(String digit, String points) {
        this.digit = digit;
        this.points = points;
    }

    public String getDigit() {
        return digit;
    }

    public void setDigit(String digit) {
        this.digit = digit;
    }

    public String getPoints() {
        return points;
    }

    public void setPoints(String points) {
        this.points = points;
    }
}
