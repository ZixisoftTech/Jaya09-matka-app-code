package com.rkkalyan.app.ui.home.fragment.choosemarket.singlepanna.view;

import android.app.Activity;
import android.app.DatePickerDialog;
import android.util.Log;
import android.view.View;
import android.widget.DatePicker;
import android.widget.RadioGroup;

import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.navigation.NavController;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.rkkalyan.app.R;
import com.rkkalyan.app.data.local.sharedpreferences.SharedPreferencesHelper;
import com.rkkalyan.app.databinding.ActivitySinglePanaBinding;
import com.rkkalyan.app.model.History;
import com.rkkalyan.app.model.Market;
import com.rkkalyan.app.model.User;
import com.rkkalyan.app.ui.base.BaseActivity;
import com.rkkalyan.app.ui.home.fragment.addfundhistory.adapter.BidHistoryAdapter;
import com.rkkalyan.app.ui.home.fragment.choosemarket.singlepanna.adapter.SinglePanaBidAdapter;
import com.rkkalyan.app.ui.home.fragment.choosemarket.singlepanna.model.SinglePanaBidItem;
import com.rkkalyan.app.ui.home.fragment.choosemarket.singledigit.viewmodel.SingleDigitModel;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class SinglePanaActivity extends BaseActivity<ActivitySinglePanaBinding> {

    NavController navController;
    @Inject
    SharedPreferencesHelper sharedPreferencesHelper;
    SingleDigitModel viewModel;

    String radioSession = "open";

    BidHistoryAdapter bidHistoryAdapter;
    SinglePanaBidAdapter singlePanaBidAdapter;
    ArrayList<History> historyArrayList = new ArrayList<>();
    private final List<SinglePanaBidItem> addedBidsList = new ArrayList<>();
    String date;
    Activity activity = SinglePanaActivity.this;

    @Override
    protected ActivitySinglePanaBinding getViewBinding() {
        return ActivitySinglePanaBinding.inflate(getLayoutInflater());
    }

    @Override
    protected void initializeViewModel() {
        viewModel = createViewModel(SingleDigitModel.class);
    }

    @Override
    protected void initializeToolBar() {

    }

    @Override
    protected void initializeObject() {
        Log.e("", "MarketStatusOpen" + sharedPreferencesHelper.getMarketOpen());
        if (sharedPreferencesHelper.getMarketOpen().equalsIgnoreCase("0")) {
            radioSession = "close";
            viewBinding.radioButtonClose.setChecked(true);
            viewBinding.radioButtonOpen.setEnabled(false);
        } else {
            radioSession = "open";
            viewBinding.radioButtonOpen.setChecked(true);
            viewBinding.radioButtonOpen.setEnabled(true);
        }
        viewBinding.sriDeviNightTextView.setText(sharedPreferencesHelper.getMarketName());
        viewBinding.userNameTextInputEditText.setText(sharedPreferencesHelper.getMarketDate());

        viewBinding.singlePanaBidsRecyclerView.setHasFixedSize(true);
        viewBinding.singlePanaBidsRecyclerView.setLayoutManager(new LinearLayoutManager(activity));
        singlePanaBidAdapter = new SinglePanaBidAdapter(addedBidsList, new SinglePanaBidAdapter.OnItemDeleteListener() {
            @Override
            public void onDeleteClick(int position) {
                if (position >= 0 && position < addedBidsList.size()) {
                    addedBidsList.remove(position);
                    singlePanaBidAdapter.notifyItemRemoved(position);
                    singlePanaBidAdapter.notifyItemRangeChanged(position, addedBidsList.size());
                }
            }
        });
        viewBinding.singlePanaBidsRecyclerView.setAdapter(singlePanaBidAdapter);

        viewBinding.bidHistoryRecyclerView.setHasFixedSize(true);
        viewBinding.bidHistoryRecyclerView.setLayoutManager(new LinearLayoutManager(activity));
        bidHistoryAdapter = new BidHistoryAdapter(activity);
        bidHistoryAdapter.addArrayList(historyArrayList);
        viewBinding.bidHistoryRecyclerView.setAdapter(bidHistoryAdapter);
    }

    @Override
    protected void addTextChangedListener() {

    }

    @Override
    protected void setOnFocusChangeListener() {

    }

    @Override
    protected void observeViewModel() {

        Observer<String> getMarketUserError = new Observer<String>() {
            @Override
            public void onChanged(@Nullable String error) {
                hideProgressDialog();
                if (error == null) {
                    showToast(getString(R.string.something_went_wrong_please_try_again));
                } else {
                    showToast(error);
                }
            }
        };
        viewModel.userError().observe(this, getMarketUserError);

        final Observer<Market> getMarketUserSuccessObserver = new Observer<Market>() {
            @Override
            public void onChanged(Market market) {
                hideProgressDialog();
                showToast("Success");
                addedBidsList.clear();
                if (singlePanaBidAdapter != null) {
                    singlePanaBidAdapter.notifyDataSetChanged();
                }
                viewBinding.bidDigitTextInputEditText.setText("");
                viewBinding.bidAmountTextInputEditText.setText("");
                viewModel.history2(sharedPreferencesHelper.getUserId(), date, date, "1", "bids", "", sharedPreferencesHelper.getMarketId());
                showProgressDialog();
            }
        };
        viewModel.userSuccess().observe(this, getMarketUserSuccessObserver);

        viewModel.amount(sharedPreferencesHelper.getUserId());
        showProgressDialog();
        Observer<String> userWalletError = new Observer<String>() {
            @Override
            public void onChanged(@Nullable String error) {
                hideProgressDialog();
                if (error == null) {
                    showToast(getString(R.string.something_went_wrong_please_try_again));
                } else {
                    showToast(error);
                }
            }
        };
        viewModel.userWalletError().observe(this, userWalletError);

        final Observer<User> userWalletSuccessObserver = new Observer<User>() {
            @Override
            public void onChanged(User user) {
                hideProgressDialog();
                viewBinding.walletAmount.setText(user.getAmount());
            }
        };
        viewModel.userWalletSuccess().observe(this, userWalletSuccessObserver);

        Observer<String> bidHistoryUserError = new Observer<String>() {
            @Override
            public void onChanged(@Nullable String error) {
                hideProgressDialog();
                if (error == null) {
                    // showToast(getString(R.string.something_went_wrong_please_try_again));
                } else {
                    //  showToast(error);
                }
                viewBinding.bidHistoryRecyclerView.setVisibility(View.GONE);
            }
        };
        viewModel.bidHistoryUserError().observe(this, bidHistoryUserError);

        final Observer<ArrayList<History>> bidHistoryUserSuccess = new Observer<ArrayList<History>>() {
            @Override
            public void onChanged(ArrayList<History> histories) {
                hideProgressDialog();
                bidHistoryAdapter.clearAllItem();
                historyArrayList = histories;
                bidHistoryAdapter.addArrayList(historyArrayList);
                viewBinding.bidHistoryRecyclerView.setVisibility(View.VISIBLE);
            }
        };
        viewModel.bidHistoryUserSuccess().observe(this, bidHistoryUserSuccess);
    }

    @Override
    protected void setOnClickListener() {
        viewBinding.backImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });

        viewBinding.addMoreButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                addBidToList();
            }
        });

        viewBinding.updateMaterialButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                submitBids();
            }
        });

        viewBinding.radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup radioGroup, int checkedId) {
                checkedId = radioGroup.getCheckedRadioButtonId();
                switch (checkedId) {
                    case R.id.radioButtonOpen:
                        radioSession = "open";
                        Log.e("", "radioSession " + radioSession);
                        break;
                    case R.id.radioButtonClose:
                        radioSession = "close";
                        Log.e("", "radioSession " + radioSession);
                        break;
                }
            }
        });

        viewBinding.startDateTextInputEditText2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final Calendar c = Calendar.getInstance();
                int year = c.get(Calendar.YEAR);
                int month = c.get(Calendar.MONTH);
                int day = c.get(Calendar.DAY_OF_MONTH);
                DatePickerDialog datePickerDialog = new DatePickerDialog(activity, new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year,
                                          int monthOfYear, int dayOfMonth) {
                        if (monthOfYear + 1 < 10) {
                            viewBinding.startDateTextInputEditText2.setText(year + "-" + "0" + (monthOfYear + 1) + "-" + dayOfMonth);
                        } else {
                            viewBinding.startDateTextInputEditText2.setText(year + "-" + (monthOfYear + 1) + "-" + dayOfMonth);
                        }
                    }
                },
                        year, month, day);
                datePickerDialog.getDatePicker().setMaxDate(System.currentTimeMillis());
                datePickerDialog.show();

            }
        });

        viewBinding.endDateTextInputEditText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final Calendar c = Calendar.getInstance();
                int year = c.get(Calendar.YEAR);
                int month = c.get(Calendar.MONTH);
                int day = c.get(Calendar.DAY_OF_MONTH);
                DatePickerDialog datePickerDialog = new DatePickerDialog(activity, new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year,
                                          int monthOfYear, int dayOfMonth) {
                        if (monthOfYear + 1 < 10) {
                            viewBinding.endDateTextInputEditText.setText(year + "-" + "0" + (monthOfYear + 1) + "-" + dayOfMonth);
                        } else {
                            viewBinding.endDateTextInputEditText.setText(year + "-" + (monthOfYear + 1) + "-" + dayOfMonth);
                        }
                    }
                },
                        year, month, day);
                datePickerDialog.getDatePicker().setMaxDate(System.currentTimeMillis());
                datePickerDialog.show();

            }
        });

        viewBinding.updateMaterialButton2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (viewBinding.startDateTextInputEditText2.getText().toString().equalsIgnoreCase("")) {
                    viewBinding.startDateTextInputLayout.setErrorEnabled(true);
                    viewBinding.startDateTextInputLayout.setError("Please Select start Date");
                } else if (viewBinding.endDateTextInputEditText.getText().toString().equalsIgnoreCase("")) {
                    viewBinding.endDateTextInputLayout.setErrorEnabled(true);
                    viewBinding.endDateTextInputLayout.setError("Please Select End Date");
                } else {
                    String startDate = viewBinding.startDateTextInputEditText2.getText().toString();
                    String endDate = viewBinding.endDateTextInputEditText.getText().toString();
                    viewBinding.endDateTextInputLayout.setErrorEnabled(false);
                    viewBinding.endDateTextInputLayout.setError("");
                    viewBinding.startDateTextInputLayout.setErrorEnabled(false);
                    viewBinding.startDateTextInputLayout.setError("");
                    viewModel.history2(sharedPreferencesHelper.getUserId(), startDate, endDate, "1", "bids", "", sharedPreferencesHelper.getMarketId());
                    showProgressDialog();
                }
            }
        });
    }

    private boolean isValidSinglePana(String pana) {
        if (pana == null || pana.length() != 3) {
            return false;
        }
        char c1 = pana.charAt(0);
        char c2 = pana.charAt(1);
        char c3 = pana.charAt(2);
        return (c1 != c2 && c2 != c3 && c1 != c3);
    }

    private void addBidToList() {
        String panaDigit = viewBinding.bidDigitTextInputEditText.getText().toString().trim();
        String bidPoint = viewBinding.bidAmountTextInputEditText.getText().toString().trim();

        if (panaDigit.isEmpty()) {
            showToast("Please enter Single Pana");
            return;
        }
        if (!isValidSinglePana(panaDigit)) {
            showToast("Please enter a valid 3-digit Single Pana (all 3 digits must be different, e.g. 128)");
            return;
        }
        if (bidPoint.isEmpty()) {
            showToast("Please enter Bid Points");
            return;
        }

        try {
            int points = Integer.parseInt(bidPoint);
            if (points <= 0) {
                showToast("Bid Points must be greater than 0");
                return;
            }
        } catch (NumberFormatException e) {
            showToast("Invalid Bid Points");
            return;
        }

        String sessionUpper = radioSession.toUpperCase();

        for (SinglePanaBidItem item : addedBidsList) {
            if (item.getPanaDigit().equals(panaDigit) && item.getGameType().equalsIgnoreCase(sessionUpper)) {
                showToast("Single Pana " + panaDigit + " (" + sessionUpper + ") is already added!");
                return;
            }
        }

        addedBidsList.add(new SinglePanaBidItem(panaDigit, bidPoint, sessionUpper));
        if (singlePanaBidAdapter != null) {
            singlePanaBidAdapter.notifyDataSetChanged();
        }

        viewBinding.bidDigitTextInputEditText.setText("");
        viewBinding.bidAmountTextInputEditText.setText("");
        viewBinding.bidDigitTextInputEditText.requestFocus();
    }

    private void submitBids() {
        if (addedBidsList.isEmpty()) {
            String panaDigit = viewBinding.bidDigitTextInputEditText.getText().toString().trim();
            String bidPoint = viewBinding.bidAmountTextInputEditText.getText().toString().trim();

            if (!panaDigit.isEmpty() && !bidPoint.isEmpty()) {
                addBidToList();
            }

            if (addedBidsList.isEmpty()) {
                showToast("Please add at least one Single Pana bid");
                return;
            }
        }

        int totalPoints = 0;
        JSONArray bidsArray = new JSONArray();

        try {
            for (SinglePanaBidItem item : addedBidsList) {
                int points = Integer.parseInt(item.getPoints());
                totalPoints += points;

                JSONObject bidObj = new JSONObject();
                bidObj.put("single_pana", item.getPanaDigit());
                bidObj.put("bid_point", String.valueOf(points));
                bidsArray.put(bidObj);
            }

            JSONObject bidsContainer = new JSONObject();
            bidsContainer.put("bids", bidsArray);
            String bidsJsonString = bidsContainer.toString();

            showProgressDialog();
            viewModel.mainMarketBids(
                    sharedPreferencesHelper.getUserId(),
                    sharedPreferencesHelper.getMarketId(),
                    "single panna",
                    radioSession,
                    String.valueOf(totalPoints),
                    bidsJsonString
            );
        } catch (JSONException | NumberFormatException e) {
            e.printStackTrace();
            showToast("Error creating bid payload");
        }
    }

    @Override
    public void showProgressBar() {

    }

    @Override
    public void hideProgressBar() {

    }

    @Override
    public void showProgressDialog() {

    }

    @Override
    public void hideProgressDialog() {

    }

    @Override
    protected void onResume() {
        super.onResume();
        viewModel.amount(sharedPreferencesHelper.getUserId());

        Calendar calendar;
        SimpleDateFormat dateFormat;
        calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);
        if (month + 1 < 10) {
            dateFormat = new SimpleDateFormat(year + "-" + "0" + (month + 1) + "-" + day);
        } else {
            dateFormat = new SimpleDateFormat(year + "-" + (month + 1) + "-" + day);
        }
        date = dateFormat.format(calendar.getTime());
        viewBinding.startDateTextInputEditText2.setText(date);
        viewBinding.endDateTextInputEditText.setText(date);
        viewModel.history2(sharedPreferencesHelper.getUserId(), date, date, "1", "bids", "", sharedPreferencesHelper.getMarketId());
        showProgressDialog();
    }
}