package com.rkkalyan.app.ui.home.fragment.choosemarket.halfsangam.model;

public class HalfSangamBidItem {
    private String pana;
    private String digit;
    private String points;
    private String gameType;

    public HalfSangamBidItem(String pana, String digit, String points, String gameType) {
        this.pana = pana;
        this.digit = digit;
        this.points = points;
        this.gameType = gameType;
    }

    public String getPana() {
        return pana;
    }

    public void setPana(String pana) {
        this.pana = pana;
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

    public String getGameType() {
        return gameType;
    }

    public void setGameType(String gameType) {
        this.gameType = gameType;
    }
}
