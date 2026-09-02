package com.rkkalyan.app.data.repository;

import com.rkkalyan.app.data.remote.ApiResponseArray;
import com.rkkalyan.app.data.remote.ApiResponseObject;
import com.rkkalyan.app.data.remote.api.ApiService;
import com.rkkalyan.app.model.History;
import com.rkkalyan.app.model.Home;
import com.rkkalyan.app.model.Market;
import com.rkkalyan.app.model.NotificationModel;
import com.rkkalyan.app.model.StarLine;
import com.rkkalyan.app.model.TransactionHistory;
import com.rkkalyan.app.model.User;

import javax.inject.Inject;
import javax.inject.Singleton;

import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;

@Singleton
public class RemoteRepository {

    private ApiService apiService;

    @Inject
    public RemoteRepository(ApiService apiService) {
        this.apiService = apiService;
    }

    public Call<ApiResponseObject<User>> signUp(String username, String mobileNumber, String password, String fcm_token) {
        return apiService.signUp(username, mobileNumber, password, fcm_token);
    }

    public Call<ApiResponseObject<User>> otpVerify(String mobileNumber, String otp) {
        return apiService.otpVerify(mobileNumber, otp);
    }

    public Call<ApiResponseObject<User>> login(String mobileNumber, String password, String fcm_token) {
        return apiService.login(mobileNumber, password, fcm_token);
    }

    public Call<ApiResponseObject<User>> addBalance(String amount,String userId, String merchant_id) {
        return apiService.addBalance(amount,userId, merchant_id);
    }

    public Call<ApiResponseArray<History>> history(String user_id,
                                                   String start_date,
                                                   String end_date,
                                                   String type,
                                                   String table,
                                                   String game_type) {
        return apiService.history(user_id, start_date, end_date, type, table, game_type);
    }

    public Call<ApiResponseArray<History>> history2(String user_id,
                                                   String start_date,
                                                   String end_date,
                                                   String type,
                                                   String table,
                                                   String game_type,
                                                    String market_id
    ) {
        return apiService.history2(user_id, start_date, end_date, type, table, game_type,market_id);
    }

    public Call<ApiResponseArray<TransactionHistory>> transactionHistory(String user_id,
                                                                         String start_date,
                                                                         String end_date
    ) {
        return apiService.transactionHistory(user_id, start_date, end_date);
    }

    public Call<ApiResponseArray<TransactionHistory>> fundHistory(String user_id,
                                                                         String start_date,
                                                                         String end_date,
                                                                         String type
    ) {
        return apiService.fundHistory(user_id, start_date, end_date,type);
    }

    public Call<ApiResponseObject<TransactionHistory>> getUpi(String user_id,
                                                              String type
    ) {
        return apiService.getUpi(user_id, type);
    }

    public Call<ApiResponseObject<History>> updateUpi(String user_id,
                                                      String type, String upi_id) {
        return apiService.updateUpi(user_id, type, upi_id);
    }

    public Call<ApiResponseArray<Home>> gameRate(String game_type
    ) {
        return apiService.gameRate(game_type);
    }

    public Call<ApiResponseObject<Market>> marketBids(String user_id,
                                                      String market_id,
                                                      String type,
                                                      String session,
                                                      String single_digit,
                                                      String double_digit,
                                                      String single_pana,
                                                      String double_pana,
                                                      String triple_pana,
                                                      String open_pana,
                                                      String close_digit,
                                                      String close_pana,
                                                      String open_digit,
                                                      String bid_point
    ) {
        return apiService.marketBids(user_id, market_id, type, session, single_digit, double_digit, single_pana, double_pana, triple_pana, open_pana, close_digit, close_pana, open_digit, bid_point);
    }

    public Call<ApiResponseObject<Market>> mainMarketBids(String user_id,
                                                          String market_id,
                                                          String type,
                                                          String session,
                                                          String total_point,
                                                          String bids
    ) {
        return apiService.mainMarketBids(user_id, market_id, type, session, total_point, bids);
    }

    public Call<ApiResponseObject<Market>> gameBid(String user_id,
                                                   String game_id,
                                                   String market_type,
                                                   String single_digit,
                                                   String single_pana,
                                                   String double_pana,
                                                   String triple_pana,
                                                   String left_digit,
                                                   String right_digit,
                                                   String double_digit,
                                                   String bid_point
    ) {
        return apiService.gameBid(user_id, game_id, market_type, single_digit, single_pana, double_pana, triple_pana, left_digit,
                right_digit, double_digit, bid_point);
    }

    public Call<ApiResponseObject<Market>> gameBidNew(String user_id,
                                                      String game_id,
                                                      String market_type,
                                                      String total_point,
                                                      String bids
    ) {
        return apiService.gameBidNew(user_id, game_id, market_type, total_point, bids);
    }

    public Call<ApiResponseObject<User>> resendOtp(String mobileNumber) {
        return apiService.resendOtp(mobileNumber);
    }

    public Call<ApiResponseObject<User>> updateProfile(RequestBody user_id, RequestBody name, RequestBody mobile, MultipartBody.Part profilePicture) {
        return apiService.updateProfile(user_id, name, mobile, profilePicture);
    }

    public Call<ApiResponseObject<User>> fetchProfile(String user_id) {
        return apiService.fetchProfile(user_id);
    }

    public Call<ApiResponseObject<User>> amount(String user_id) {
        return apiService.amount(user_id);
    }

    public Call<ApiResponseObject<User>> changePassword(String user_id, String current_password, String new_password) {
        return apiService.changePassword(user_id, current_password, new_password);
    }

    public Call<ApiResponseObject<User>> logout(String id) {
        return apiService.logout(id);
    }

    public Call<ApiResponseArray<StarLine>> getGames(String type) {
        return apiService.getGames(type);
    }

    public Call<ApiResponseObject<Market>> marketStatus(String marketId) {
        return apiService.marketStatus(marketId);
    }

    public Call<ApiResponseObject<Market>> withdrawAmount(String user_id, String amount, String upi_type) {
        return apiService.withdrawAmount(user_id, amount, upi_type);
    }

    public Call<ApiResponseObject<Home>> getHomePage() {
        return apiService.getHomePage();
    }

    public Call<ApiResponseArray<Market>> todayMarkets(String user_id) {
        return apiService.todayMarkets(user_id);
    }

    public Call<ApiResponseObject<History>> howToPlay() {
        return apiService.howToPlay();
    }

    public Call<ApiResponseObject<Home>> upiSetting() {
        return apiService.upiSetting();
    }

    public Call<ApiResponseObject<Home>> walletSetting() {
        return apiService.walletSetting();
    }


    public Call<ApiResponseObject<User>> forgotPassword(String mobileNumber) {
        return apiService.forgotPassword(mobileNumber);
    }

    public Call<ApiResponseObject<User>> sentOtp(String mobile) {
        return apiService.sentOtp(mobile);
    }

    public Call<ApiResponseObject<User>> resetPassword(String mobile, String current_password, String new_password) {
        return apiService.resetPassword(mobile, current_password, new_password);
    }

    public Call<ApiResponseArray<Market>> getChart(String market_id,
                                                   String year,
                                                   String page_no
    ) {
        return apiService.getChart(market_id, year,page_no);
    }


    public Call<ApiResponseObject<TransactionHistory>> getBankDetails(String user_id) {
        return apiService.getBankDetails(user_id);
    }


    public Call<ApiResponseObject<History>> addBankDetails(String user_id,
                                                           String bank_name,
                                                           String user_name,
                                                           String bank_account_number,
                                                           String ifsc_code,
                                                           String bank_address) {
        return apiService.addBankDetails(user_id, bank_name,user_name, bank_account_number, ifsc_code, bank_address);
    }

    public Call<ApiResponseArray<NotificationModel>> getNotifications() {
        return apiService.getNotifications();
    }
}
