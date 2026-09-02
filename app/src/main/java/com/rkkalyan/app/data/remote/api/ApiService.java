package com.rkkalyan.app.data.remote.api;

import com.rkkalyan.app.data.remote.ApiConfiguration;
import com.rkkalyan.app.data.remote.ApiResponseArray;
import com.rkkalyan.app.data.remote.ApiResponseObject;
import com.rkkalyan.app.model.History;
import com.rkkalyan.app.model.Home;
import com.rkkalyan.app.model.Market;
import com.rkkalyan.app.model.NotificationModel;
import com.rkkalyan.app.model.StarLine;
import com.rkkalyan.app.model.TransactionHistory;
import com.rkkalyan.app.model.User;

import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;

public interface ApiService {

    @FormUrlEncoded
    @POST(ApiConfiguration.signup)
    Call<ApiResponseObject<User>> signUp(@Field("name") String username,
                                         @Field("mobile") String mobileNumber,
                                         @Field("password") String password,
                                         @Field("fcm_token") String fcm_token
    );

    @FormUrlEncoded
    @POST(ApiConfiguration.otpVerify)
    Call<ApiResponseObject<User>> otpVerify(@Field("mobile") String mobileNumber, @Field("otp") String otp);

    @FormUrlEncoded
    @POST(ApiConfiguration.login)
    Call<ApiResponseObject<User>> login(@Field("mobile") String mobileNumber,
                                        @Field("password") String password,
                                        @Field("fcm_token") String fcm_token
    );

    @FormUrlEncoded
    @POST(ApiConfiguration.addBalance)
    Call<ApiResponseObject<User>> addBalance(@Field("amount") String amount,
                                             @Field("user_id") String user_id,
                                             @Field("merchant_id") String merchant_id
    );

    @FormUrlEncoded
    @POST(ApiConfiguration.history)/*type: 1 => Bid History, 2 => Win History*/ /* table= bids,game_bids*/
    Call<ApiResponseArray<History>> history(@Field("user_id") String user_id,
                                            @Field("start_date") String start_date,
                                            @Field("end_date") String end_date,
                                            @Field("type") String type,
                                            @Field("table") String table,
                                            @Field("game_type") String game_type  /* game_type 1 => Starline, 2 => Disawar*/
    );
    @FormUrlEncoded
    @POST(ApiConfiguration.history)/*type: 1 => Bid History, 2 => Win History*/ /* table= bids,game_bids*/
    Call<ApiResponseArray<History>> history2(@Field("user_id") String user_id,
                                            @Field("start_date") String start_date,
                                            @Field("end_date") String end_date,
                                            @Field("type") String type,
                                            @Field("table") String table,
                                            @Field("game_type") String game_type,
                                            @Field("market_id") String market_id
    );

    @FormUrlEncoded
    @POST(ApiConfiguration.transactionHistory)
    Call<ApiResponseArray<TransactionHistory>> transactionHistory(@Field("user_id") String user_id,
                                                                  @Field("from_date") String start_date,
                                                                  @Field("end_date") String end_date

    );

    @FormUrlEncoded
    @POST(ApiConfiguration.fundHistory)
    Call<ApiResponseArray<TransactionHistory>> fundHistory(@Field("user_id") String user_id,
                                                                  @Field("from_date") String start_date,
                                                                  @Field("end_date") String end_date,
                                                                  @Field("type") String type

    );

    @FormUrlEncoded
    @POST(ApiConfiguration.getUpi)
    Call<ApiResponseObject<TransactionHistory>> getUpi(@Field("user_id") String user_id,
                                                       @Field("type") String type

    );

    @FormUrlEncoded
    @POST(ApiConfiguration.updateUpi)
    Call<ApiResponseObject<History>> updateUpi(@Field("user_id") String user_id,
                                               @Field("type") String type,
                                               @Field("upi_id") String upi_id);

    @FormUrlEncoded
    @POST(ApiConfiguration.gameRate)/*1 => Main Market, 2 => Starline, 3 => Disawar*/
    Call<ApiResponseArray<Home>> gameRate(@Field("game_type") String game_type);

    @FormUrlEncoded
    @POST(ApiConfiguration.MarketBids)
    Call<ApiResponseObject<Market>> marketBids(@Field("user_id") String user_id,
                                               @Field("market_id") String market_id,
                                               @Field("type") String type,
                                               @Field("session") String session,
                                               @Field("single_digit") String single_digit,
                                               @Field("double_digit") String double_digit,
                                               @Field("single_pana") String single_pana,
                                               @Field("double_pana") String double_pana,
                                               @Field("triple_pana") String triple_pana,
                                               @Field("open_pana") String open_pana,
                                               @Field("close_digit") String close_digit,
                                               @Field("close_pana") String close_pana,
                                               @Field("open_digit") String open_digit,
                                               @Field("bid_point") String bid_point
    );

    @FormUrlEncoded
    @POST(ApiConfiguration.mainMarketBids)
    Call<ApiResponseObject<Market>> mainMarketBids(@Field("user_id") String user_id,
                                                   @Field("market_id") String market_id,
                                                   @Field("type") String type,
                                                   @Field("session") String session,
                                                   @Field("total_point") String total_point,
                                                   @Field("bids") String bids
    );

    @FormUrlEncoded
    @POST(ApiConfiguration.gameBid)
    Call<ApiResponseObject<Market>> gameBid(@Field("user_id") String user_id,
                                            @Field("game_id") String game_id,
                                            @Field("market_type") String market_type,
                                            @Field("single_digit") String single_digit,
                                            @Field("single_panna") String single_pana,
                                            @Field("double_panna") String double_pana,
                                            @Field("triple_panna") String triple_pana,
                                            @Field("left_digit") String left_digit,
                                            @Field("right_digit") String right_digit,
                                            @Field("double_digit") String double_digit,
                                            @Field("bid_point") String bid_point
    );

    @FormUrlEncoded
    @POST(ApiConfiguration.gameBidNew)
    Call<ApiResponseObject<Market>> gameBidNew(@Field("user_id") String user_id,
                                               @Field("game_id") String game_id,
                                               @Field("market_type") String market_type,
                                               @Field("total_point") String total_point,
                                               @Field("bids") String bids
    );

    @FormUrlEncoded
    @POST(ApiConfiguration.resendOtp)
    Call<ApiResponseObject<User>> resendOtp(@Field("mobile") String mobileNumber);

    @FormUrlEncoded
    @POST(ApiConfiguration.fetchProfile)
    Call<ApiResponseObject<User>> fetchProfile(@Field("user_id") String user_id);

    @FormUrlEncoded
    @POST(ApiConfiguration.amount)
    Call<ApiResponseObject<User>> amount(@Field("user_id") String user_id);

    @FormUrlEncoded
    @POST(ApiConfiguration.changePassword)
    Call<ApiResponseObject<User>> changePassword(@Field("user_id") String user_id,
                                                 @Field("current_password") String current_password,
                                                 @Field("new_password") String new_password
    );

    @Multipart
    @POST(ApiConfiguration.updateProfile)
    Call<ApiResponseObject<User>> updateProfile(@Part("user_id") RequestBody user_id,
                                                @Part("name") RequestBody name,
                                                @Part("mobile") RequestBody mobile,
                                                @Part MultipartBody.Part profilePicture
    );

    @FormUrlEncoded
    @POST(ApiConfiguration.logout)
    Call<ApiResponseObject<User>> logout(@Field("id") String id);

    @FormUrlEncoded
    @POST(ApiConfiguration.getGames) /*type=1=Disawar 2=StarLine*/
    Call<ApiResponseArray<StarLine>> getGames(@Field("type") String type);

    @FormUrlEncoded
    @POST(ApiConfiguration.MarketStatus)
    Call<ApiResponseObject<Market>> marketStatus(@Field("market_id") String market_id);

    @FormUrlEncoded
    @POST(ApiConfiguration.withdrawAmount)
    Call<ApiResponseObject<Market>> withdrawAmount(@Field("user_id") String user_id, @Field("amount") String amount, @Field("upi_type") String upi_type);

    @GET(ApiConfiguration.getHomePage)
    Call<ApiResponseObject<Home>> getHomePage();

    @FormUrlEncoded
    @POST(ApiConfiguration.todayMarkets)
    Call<ApiResponseArray<Market>> todayMarkets(@Field("user_id") String user_id);

    @GET(ApiConfiguration.howToPlay)
    Call<ApiResponseObject<History>> howToPlay();

    @GET(ApiConfiguration.upiSetting)
    Call<ApiResponseObject<Home>> upiSetting();

    @GET(ApiConfiguration.walletSetting)
    Call<ApiResponseObject<Home>> walletSetting();



    @FormUrlEncoded
    @POST(ApiConfiguration.forgotPassword)
    Call<ApiResponseObject<User>> forgotPassword(@Field("mobile") String mobileNumber);

    @FormUrlEncoded
    @POST(ApiConfiguration.sentOtp)
    Call<ApiResponseObject<User>> sentOtp(@Field("mobile") String mobile);

    @FormUrlEncoded
    @POST(ApiConfiguration.resetPassword)
    Call<ApiResponseObject<User>> resetPassword(@Field("mobile") String mobile,
                                                @Field("password") String current_password,
                                                @Field("confirm_password") String confirm_password
    );

    @FormUrlEncoded
    @POST(ApiConfiguration.getChart)
    Call<ApiResponseArray<Market>> getChart(@Field("market_id") String market_id,
                                            @Field("year") String year,
                                            @Field("page_no") String page_no
    );

    @FormUrlEncoded
    @POST(ApiConfiguration.getChart)
    Call<ApiResponseArray<Market>> getChart(@Field("market_id") String market_id,
                                            @Field("year") String year
    );

    @FormUrlEncoded
    @POST(ApiConfiguration.addBankDetails)
    Call<ApiResponseObject<History>> addBankDetails(@Field("user_id") String user_id,
                                                    @Field("bank_name") String bank_name,
                                                    @Field("customer_name") String customer_name,
                                                    @Field("bank_account_number") String bank_account_number,
                                                    @Field("ifsc_code") String ifsc_code,
                                                    @Field("bank_address") String bank_address);


    @FormUrlEncoded
    @POST(ApiConfiguration.getBankDetails)
    Call<ApiResponseObject<TransactionHistory>> getBankDetails(@Field("user_id") String user_id);

    @GET(ApiConfiguration.getNotifications)
    Call<ApiResponseArray<NotificationModel>> getNotifications();
}
