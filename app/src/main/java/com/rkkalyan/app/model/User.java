package com.rkkalyan.app.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class User {

    @SerializedName("id")
    @Expose
    public String id;
    @SerializedName("name")
    @Expose
    public String name;
    @SerializedName("mobile")
    @Expose
    public String mobile;
    @SerializedName("password")
    @Expose
    public String password;
    @SerializedName("status")
    @Expose
    public String status;
    @SerializedName("on_wallet")
    @Expose
    public String onWallet;
    @SerializedName("otp")
    @Expose
    public String otp;
    @SerializedName("is_login")
    @Expose
    public String isLogin;
    @SerializedName("last_login_date_time")
    @Expose
    public Object lastLoginDateTime;
    @SerializedName("last_logout_date_time")
    @Expose
    public String lastLogoutDateTime;
    @SerializedName("created_at")
    @Expose
    public String createdAt;
    @SerializedName("updated_at")
    @Expose
    public String updatedAt;

    @SerializedName("image")
    @Expose
    public String image;
    @SerializedName("amount")
    @Expose
    public String amount;

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getOtp() {
        return otp;
    }

    public void setOtp(String otp) {
        this.otp = otp;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getOnWallet() {
        return onWallet;
    }

    public void setOnWallet(String onWallet) {
        this.onWallet = onWallet;
    }

    public String getIsLogin() {
        return isLogin;
    }

    public void setIsLogin(String isLogin) {
        this.isLogin = isLogin;
    }

    public Object getLastLoginDateTime() {
        return lastLoginDateTime;
    }

    public void setLastLoginDateTime(Object lastLoginDateTime) {
        this.lastLoginDateTime = lastLoginDateTime;
    }

    public String getLastLogoutDateTime() {
        return lastLogoutDateTime;
    }

    public void setLastLogoutDateTime(String lastLogoutDateTime) {
        this.lastLogoutDateTime = lastLogoutDateTime;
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
}
