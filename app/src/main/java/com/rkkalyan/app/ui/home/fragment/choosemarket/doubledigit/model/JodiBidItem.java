package com.rkkalyan.app.ui.home.fragment.choosemarket.doubledigit.model;

public class JodiBidItem {
    private String jodiDigit;
    private String points;
    private String gameType;

    public JodiBidItem(String jodiDigit, String points, String gameType) {
        this.jodiDigit = jodiDigit;
        this.points = points;
        this.gameType = gameType;
    }

    public String getJodiDigit() {
        return jodiDigit;
    }

    public void setJodiDigit(String jodiDigit) {
        this.jodiDigit = jodiDigit;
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
