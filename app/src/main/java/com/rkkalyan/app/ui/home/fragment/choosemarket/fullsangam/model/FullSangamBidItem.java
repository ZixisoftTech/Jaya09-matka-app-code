package com.rkkalyan.app.ui.home.fragment.choosemarket.fullsangam.model;

public class FullSangamBidItem {
    private String openPana;
    private String closePana;
    private String points;

    public FullSangamBidItem(String openPana, String closePana, String points) {
        this.openPana = openPana;
        this.closePana = closePana;
        this.points = points;
    }

    public String getOpenPana() {
        return openPana;
    }

    public void setOpenPana(String openPana) {
        this.openPana = openPana;
    }

    public String getClosePana() {
        return closePana;
    }

    public void setClosePana(String closePana) {
        this.closePana = closePana;
    }

    public String getPoints() {
        return points;
    }

    public void setPoints(String points) {
        this.points = points;
    }
}
