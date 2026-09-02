package com.rkkalyan.app.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class History {
    @SerializedName("bid_id")
    @Expose
    public String bidId;
    @SerializedName("id")
    @Expose
    public String id;
    @SerializedName("user_id")
    @Expose
    public String userId;
    @SerializedName("market_id")
    @Expose
    public String marketId;
    @SerializedName("type")
    @Expose
    public String type;
    @SerializedName("bid_date")
    @Expose
    public String bidDate;
    @SerializedName("session")
    @Expose
    public String session;
    @SerializedName("single_digit")
    @Expose
    public String singleDigit;
    @SerializedName("double_digit")
    @Expose
    public String doubleDigit;
    @SerializedName("single_pana")
    @Expose
    public String singlePana;
    @SerializedName("double_pana")
    @Expose
    public String doublePana;
    @SerializedName("triple_pana")
    @Expose
    public String triplePana;
    @SerializedName("open_pana")
    @Expose
    public String openPana;
    @SerializedName("close_digit")
    @Expose
    public String closeDigit;
    @SerializedName("close_pana")
    @Expose
    public String closePana;
    @SerializedName("open_digit")
    @Expose
    public String openDigit;
    @SerializedName("bid_point")
    @Expose
    public String bidPoint;
    @SerializedName("is_win")
    @Expose
    public String isWin;
    @SerializedName("created_at")
    @Expose
    public String createdAt;
    @SerializedName("updated_at")
    @Expose
    public String updatedAt;
    @SerializedName("market_name")
    @Expose
    public String marketName;
    @SerializedName("instruction")
    @Expose
    public String instruction;
    @SerializedName("color")
    @Expose
    public String color;

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @SerializedName("game_id")
    @Expose
    public String gameId;
    @SerializedName("market_type")
    @Expose
    public String starLineMarketType;
    @SerializedName("single_panna")
    @Expose
    public String starLineSinglePanna;
    @SerializedName("double_panna")
    @Expose
    public String starLineDoublePanna;
    @SerializedName("triple_panna")
    @Expose
    public String starLineTriplePanna;
    @SerializedName("left_digit")
    @Expose
    public String left_digit;
    @SerializedName("right_digit")
    @Expose
    public String right_digit;


    public String getLeft_digit() {
        return left_digit;
    }

    public void setLeft_digit(String left_digit) {
        this.left_digit = left_digit;
    }

    public String getRight_digit() {
        return right_digit;
    }

    public void setRight_digit(String right_digit) {
        this.right_digit = right_digit;
    }


    public String getGameId() {
        return gameId;
    }

    public void setGameId(String gameId) {
        this.gameId = gameId;
    }

    public String getStarLineMarketType() {
        return starLineMarketType;
    }

    public void setStarLineMarketType(String starLineMarketType) {
        this.starLineMarketType = starLineMarketType;
    }

    public String getStarLineSinglePanna() {
        return starLineSinglePanna;
    }

    public void setStarLineSinglePanna(String starLineSinglePanna) {
        this.starLineSinglePanna = starLineSinglePanna;
    }

    public String getStarLineDoublePanna() {
        return starLineDoublePanna;
    }

    public void setStarLineDoublePanna(String starLineDoublePanna) {
        this.starLineDoublePanna = starLineDoublePanna;
    }

    public String getStarLineTriplePanna() {
        return starLineTriplePanna;
    }

    public void setStarLineTriplePanna(String starLineTriplePanna) {
        this.starLineTriplePanna = starLineTriplePanna;
    }

    public String getInstruction() {
        return instruction;
    }

    public void setInstruction(String instruction) {
        this.instruction = instruction;
    }

    public String getBidId() {
        return bidId;
    }

    public void setBidId(String bidId) {
        this.bidId = bidId;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getMarketId() {
        return marketId;
    }

    public void setMarketId(String marketId) {
        this.marketId = marketId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getBidDate() {
        return bidDate;
    }

    public void setBidDate(String bidDate) {
        this.bidDate = bidDate;
    }

    public String getSession() {
        return session;
    }

    public void setSession(String session) {
        this.session = session;
    }

    public String getSingleDigit() {
        return singleDigit;
    }

    public void setSingleDigit(String singleDigit) {
        this.singleDigit = singleDigit;
    }

    public String getDoubleDigit() {
        return doubleDigit;
    }

    public void setDoubleDigit(String doubleDigit) {
        this.doubleDigit = doubleDigit;
    }

    public String getSinglePana() {
        return singlePana;
    }

    public void setSinglePana(String singlePana) {
        this.singlePana = singlePana;
    }

    public String getDoublePana() {
        return doublePana;
    }

    public void setDoublePana(String doublePana) {
        this.doublePana = doublePana;
    }

    public String getTriplePana() {
        return triplePana;
    }

    public void setTriplePana(String triplePana) {
        this.triplePana = triplePana;
    }

    public String getOpenPana() {
        return openPana;
    }

    public void setOpenPana(String openPana) {
        this.openPana = openPana;
    }

    public String getCloseDigit() {
        return closeDigit;
    }

    public void setCloseDigit(String closeDigit) {
        this.closeDigit = closeDigit;
    }

    public String getClosePana() {
        return closePana;
    }

    public void setClosePana(String closePana) {
        this.closePana = closePana;
    }

    public String getOpenDigit() {
        return openDigit;
    }

    public void setOpenDigit(String openDigit) {
        this.openDigit = openDigit;
    }

    public String getBidPoint() {
        return bidPoint;
    }

    public void setBidPoint(String bidPoint) {
        this.bidPoint = bidPoint;
    }

    public String getIsWin() {
        return isWin;
    }

    public void setIsWin(String isWin) {
        this.isWin = isWin;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getMarketName() {
        return marketName;
    }

    public void setMarketName(String marketName) {
        this.marketName = marketName;
    }
}
