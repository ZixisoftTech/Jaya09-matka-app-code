package com.rkkalyan.app.ui.home.fragment.choosemarket.triplepanna.model;

public class TriplePanaBidItem {
    private String panaDigit;
    private String points;
    private String gameType;

    public TriplePanaBidItem(String panaDigit, String points, String gameType) {
        this.panaDigit = panaDigit;
        this.points = points;
        this.gameType = gameType;
    }

    public String getPanaDigit() {
        return panaDigit;
    }

    public void setPanaDigit(String panaDigit) {
        this.panaDigit = panaDigit;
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
