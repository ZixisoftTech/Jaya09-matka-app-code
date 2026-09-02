package com.rkkalyan.app.data.remote;


import com.rkkalyan.app.ui.AppConstants;

public class ApiConfiguration {

    public static final int CUSTOM_HTTP_CONNECT_TIMEOUT_IN_SECONDS = 2 * 60; /* 2 minutes */
    public static final int CUSTOM_HTTP_WRITE_TIMEOUT_IN_SECONDS = 25; /* 25 seconds */
    public static final int CUSTOM_HTTP_READ_TIMEOUT_IN_SECONDS = 40; /* 40 seconds */

    public static final String CUSTOM_OK_HTTP_CACHE_FILE_NAME = "customOkHttpClientCache";
    public static final long CUSTOM_OK_HTTP_CACHE_SIZE = 20 * 1024 * 1024; /* 20 MB Cache size */

    public static final int CUSTOM_CACHE_DURATION_WITH_NETWORK_IN_SECONDS = 10;
    public static final int CUSTOM_CACHE_DURATION_WITHOUT_NETWORK_IN_SECONDS = 14 * 24 * 60 * 60; /* Expired in two week. */

    public static final String BASE_URL = AppConstants.APIPath.BASE_URL;
    public static final String API_KEY = AppConstants.APIPath.API_KEY;
    public static final String BEARER_AUTHENTICATION_TOKEN = AppConstants.APIPath.BEARER_AUTHENTICATION_TOKEN;

    /*
     * End points
     */
    public static final String signup = "signup";
    public static final String otpVerify = "otp-verify";
    public static final String login = "login";
    public static final String resendOtp = "resend-otp";
    public static final String logout = "logout";
    public static final String getHomePage = "home-page";
    public static final String todayMarkets = "today-markets";
    public static final String MarketStatus = "Market-Status";
    public static final String MarketBids = "Market-bids";
    public static final String mainMarketBids = "main-market-bids";
    public static final String updateProfile = "update-profile";
    public static final String fetchProfile = "fetch-profile";
    public static final String changePassword = "change-password";
    public static final String addBalance = "add-balance";
    public static final String amount = "amount";
    public static final String history = "history";
    public static final String updateUpi = "update-upi";
    public static final String howToPlay = "how-to-play";
    public static final String withdrawAmount = "withdraw-amount";
    public static final String getGames = "get-games";
    public static final String gameBid = "game-bid";
    public static final String gameBidNew = "game-bid-new";
    public static final String gameRate = "game-rate";
    public static final String upiSetting = "upi-setting";
    public static final String walletSetting = "wallet-setting";
    public static final String transactionHistory = "wallet-history";
    public static final String getUpi = "get-upi";
    public static final String fundHistory = "fund-history";

    public static final String resetPassword = "reset-password";
    public static final String forgotPassword = "forgot-password";
    public static final String sentOtp = "send-otp";
    public static final String getChart = "get-chart";



    public static final String addBankDetails = "add-bank-details";
    public static final String getBankDetails = "get-bank-details";
    public static final String getNotifications = "get-notifications";

}
