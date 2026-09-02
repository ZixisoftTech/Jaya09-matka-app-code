package com.rkkalyan.app.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.rkkalyan.app.ui.home.fragment.home.adapter.SliderItem;

import java.util.ArrayList;

public class Home {
    String heading;
    String description;
    String openTime;
    String CloseTime;
    String button;
    String video;

    public Home(String heading, String description, String openTime, String closeTime, String button, String video) {
        this.heading = heading;
        this.description = description;
        this.openTime = openTime;
        CloseTime = closeTime;
        this.button = button;
        this.video = video;
    }

    public String getHeading() {
        return heading;
    }

    public void setHeading(String heading) {
        this.heading = heading;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getOpenTime() {
        return openTime;
    }

    public void setOpenTime(String openTime) {
        this.openTime = openTime;
    }

    public String getCloseTime() {
        return CloseTime;
    }

    public void setCloseTime(String closeTime) {
        CloseTime = closeTime;
    }

    public String getButton() {
        return button;
    }

    public void setButton(String button) {
        this.button = button;
    }

    public String getVideo() {
        return video;
    }

    public void setVideo(String video) {
        this.video = video;
    }

    @SerializedName("market_type")
    @Expose
    public String marketName;

    String marketRatesStart;
    @SerializedName("game_rate")
    @Expose
    String marketRatesEnd;
    @SerializedName("share_message")
    @Expose
    String share_message;

    @SerializedName("drive_link")
    @Expose
    String drive_link;

    @SerializedName("marquee_text")
    @Expose
    String marquee_text;

    public String getShare_message() {
        return share_message;
    }

    public String getdrive_link() {
        return drive_link;
    }

    public String getmarquee_text() {
        return marquee_text;
    }

    public void setShare_message(String share_message) {
        this.share_message = share_message;
    }
    public void setdrive_link(String drive_link) {
        this.drive_link = drive_link;
    }

    public void setmarquee_text(String marquee_text) {
        this.marquee_text = marquee_text;
    }

    public Home(String marketName, String marketRatesStart, String marketRatesEnd) {
        this.marketName = marketName;
        this.marketRatesStart = marketRatesStart;
        this.marketRatesEnd = marketRatesEnd;
    }

    public String getMarketName() {
        return marketName;
    }

    public void setMarketName(String marketName) {
        this.marketName = marketName;
    }

    public String getMarketRatesStart() {
        return marketRatesStart;
    }

    public void setMarketRatesStart(String marketRatesStart) {
        this.marketRatesStart = marketRatesStart;
    }

    public String getMarketRatesEnd() {
        return marketRatesEnd;
    }

    public void setMarketRatesEnd(String marketRatesEnd) {
        this.marketRatesEnd = marketRatesEnd;
    }

    @SerializedName("banner")
    @Expose
    public ArrayList<SliderItem> banner = null;
    @SerializedName("contact")
    @Expose
    public Contact contact;

    public class Contact {

        @SerializedName("contact_no")
        @Expose
        public String contactNo;
        @SerializedName("watsapp_no")
        @Expose
        public String watsappNo;

        public String getContactNo() {
            return contactNo;
        }

        public void setContactNo(String contactNo) {
            this.contactNo = contactNo;
        }

        public String getWatsappNo() {
            return watsappNo;
        }

        public void setWatsappNo(String watsappNo) {
            this.watsappNo = watsappNo;
        }
    }


    public ArrayList<SliderItem> getBanner() {
        return banner;
    }

    public void setBanner(ArrayList<SliderItem> banner) {
        this.banner = banner;
    }


    public Contact getContact() {
        return contact;
    }

    public void setContact(Contact contact) {
        this.contact = contact;
    }

   /* @SerializedName("markets")
    @Expose
    public ArrayList<Market> markets = null;*/

   /* public ArrayList<Market> getMarkets() {
        return markets;
    }

    public void setMarkets(ArrayList<Market> markets) {
        this.markets = markets;
    }*/


    @SerializedName("merchant_id")
    @Expose
    public String merchant_id;
    @SerializedName("marchant_name")
    @Expose
    public String marchant_name;

    public String getMerchant_id() {
        return merchant_id;
    }

    public void setMerchant_id(String merchant_id) {
        this.merchant_id = merchant_id;
    }

    public String getMarchant_name() {
        return marchant_name;
    }

    public void setMarchant_name(String marchant_name) {
        this.marchant_name = marchant_name;
    }
    @SerializedName("minimum_deposit")
    @Expose
    public int minimumDeposit;
    @SerializedName("minimum_withdraw")
    @Expose
    public int minimumWithdraw;
    @SerializedName("withdraw_start_time")
    @Expose
    public String withdrawStartTime;
    @SerializedName("withdraw_end_time")
    @Expose
    public String withdrawEndTime;

    public int getMinimumDeposit() {
        return minimumDeposit;
    }

    public void setMinimumDeposit(int minimumDeposit) {
        this.minimumDeposit = minimumDeposit;
    }

    public int getMinimumWithdraw() {
        return minimumWithdraw;
    }

    public void setMinimumWithdraw(int minimumWithdraw) {
        this.minimumWithdraw = minimumWithdraw;
    }

    public String getWithdrawStartTime() {
        return withdrawStartTime;
    }

    public void setWithdrawStartTime(String withdrawStartTime) {
        this.withdrawStartTime = withdrawStartTime;
    }

    public String getWithdrawEndTime() {
        return withdrawEndTime;
    }

    public void setWithdrawEndTime(String withdrawEndTime) {
        this.withdrawEndTime = withdrawEndTime;
    }
}
