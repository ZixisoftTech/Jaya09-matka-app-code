package com.rkkalyan.app.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;

public class Market {
    @SerializedName("id")
    @Expose
    public String id;
    @SerializedName("market_name")
    @Expose
    public String marketName;
    @SerializedName("status")
    @Expose
    public String status;
    @SerializedName("pana")
    @Expose
    public String pana;
    @SerializedName("color")
    @Expose
    public String color;
    @SerializedName("is_open")
    @Expose
    public Boolean isOpen;
    @SerializedName("is_holiday")
    @Expose
    public String is_holiday;
    @SerializedName("open_time")
    @Expose
    public String openTime;
    @SerializedName("close_time")
    @Expose
    public String closeTime;
    @SerializedName("time_left_open_time")
    @Expose
    public String time_left_open_time;
    @SerializedName("time_left_close_time")
    @Expose
    public String time_left_close_time;
    @SerializedName("number")
    @Expose
    public String number;

    @SerializedName("open")
    @Expose
    public String opens;
    @SerializedName("close")
    @Expose
    public String close;
    @SerializedName("date")
    @Expose
    public String date;
    @SerializedName("on_wallet")
    @Expose
    public String on_wallet;
    @SerializedName("total_point")
    @Expose
    public String total_point;

    @SerializedName("startDate")
    @Expose
    public String startDate;
    @SerializedName("endDate")
    @Expose
    public String endDate;

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    @SerializedName("results")
    @Expose
    public ArrayList<Result> results;



    public ArrayList<Result> getResults() {
        return results;
    }

    public void setResults(ArrayList<Result> results) {
        this.results = results;
    }

    public class Result {

        @SerializedName("day")
        @Expose
        public String day;
        @SerializedName("market")
        @Expose
        public String market;
        @SerializedName("startDate")
        @Expose
        public String startDate;
        @SerializedName("color")
        @Expose
        public boolean color;
        @SerializedName("date")
        @Expose
        public String date;
        @SerializedName("open_panna")
        @Expose
        public String openPanna;
        @SerializedName("close_panna")
        @Expose
        public String closePanna;
        @SerializedName("panna")
        @Expose
        public String panna;
        @SerializedName("jodi")
        @Expose
        public String jodi;
        @SerializedName("digit")
        @Expose
        public String digit;

        public String getMarket() {
            return market;
        }

        public void setMarket(String market) {
            this.market = market;
        }

        public String getStartDate() {
            return startDate;
        }

        public void setStartDate(String startDate) {
            this.startDate = startDate;
        }

        public String getPanna() {
            return panna;
        }

        public void setPanna(String panna) {
            this.panna = panna;
        }

        public String getDigit() {
            return digit;
        }

        public void setDigit(String digit) {
            this.digit = digit;
        }

        public boolean isColor() {
            return color;
        }

        public void setColor(boolean color) {
            this.color = color;
        }

        public String getDay() {
            return day;
        }

        public void setDay(String day) {
            this.day = day;
        }

        public String getDate() {
            return date;
        }

        public void setDate(String date) {
            this.date = date;
        }

        public String getOpenPanna() {
            return openPanna;
        }

        public void setOpenPanna(String openPanna) {
            this.openPanna = openPanna;
        }

        public String getClosePanna() {
            return closePanna;
        }

        public void setClosePanna(String closePanna) {
            this.closePanna = closePanna;
        }

        public String getJodi() {
            return jodi;
        }

        public void setJodi(String jodi) {
            this.jodi = jodi;
        }
    }
    public String getTime_left_open_time() {
        return time_left_open_time;
    }

    public void setTime_left_open_time(String time_left_open_time) {
        this.time_left_open_time = time_left_open_time;
    }

    public String getTime_left_close_time() {
        return time_left_close_time;
    }

    public void setTime_left_close_time(String time_left_close_time) {
        this.time_left_close_time = time_left_close_time;
    }

    public String getPana() {
        return pana;
    }

    public void setPana(String pana) {
        this.pana = pana;
    }

    public String getTotal_point() {
        return total_point;
    }

    public void setTotal_point(String total_point) {
        this.total_point = total_point;
    }

    public String getOn_wallet() {
        return on_wallet;
    }

    public void setOn_wallet(String on_wallet) {
        this.on_wallet = on_wallet;
    }

    public String getIs_holiday() {
        return is_holiday;
    }

    public void setIs_holiday(String is_holiday) {
        this.is_holiday = is_holiday;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getMarketName() {
        return marketName;
    }

    public void setMarketName(String marketName) {
        this.marketName = marketName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Boolean getOpen() {
        return isOpen;
    }

    public void setOpen(Boolean open) {
        isOpen = open;
    }

    public String getOpenTime() {
        return openTime;
    }

    public void setOpenTime(String openTime) {
        this.openTime = openTime;
    }

    public String getCloseTime() {
        return closeTime;
    }

    public void setCloseTime(String closeTime) {
        this.closeTime = closeTime;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getOpens() {
        return opens;
    }

    public void setOpens(String opens) {
        this.opens = opens;
    }

    public String getClose() {
        return close;
    }

    public void setClose(String close) {
        this.close = close;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    @SerializedName("day")
    @Expose
    public String day;
    @SerializedName("open_panna")
    @Expose
    public String firstThree;
    @SerializedName("jodi")
    @Expose
    public String middle;
    @SerializedName("close_panna")
    @Expose
    public String lastThree;


    public String getDay() {
        return day;
    }

    public void setDay(String day) {
        this.day = day;
    }

    public String getFirstThree() {
        return firstThree;
    }

    public void setFirstThree(String firstThree) {
        this.firstThree = firstThree;
    }

    public String getMiddle() {
        return middle;
    }

    public void setMiddle(String middle) {
        this.middle = middle;
    }

    public String getLastThree() {
        return lastThree;
    }

    public void setLastThree(String lastThree) {
        this.lastThree = lastThree;
    }

    public Market(String day, String date, String firstThree, String middle, String lastThree) {
        this.date = date;
        this.day = day;
        this.firstThree = firstThree;
        this.middle = middle;
        this.lastThree = lastThree;
    }
}
