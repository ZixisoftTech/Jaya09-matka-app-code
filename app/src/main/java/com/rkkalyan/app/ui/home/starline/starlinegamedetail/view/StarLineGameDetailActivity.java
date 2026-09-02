package com.rkkalyan.app.ui.home.starline.starlinegamedetail.view;

import android.app.DatePickerDialog;
import android.text.InputFilter;
import android.view.View;
import android.view.WindowManager;
import android.widget.DatePicker;

import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.rkkalyan.app.R;
import com.rkkalyan.app.data.local.sharedpreferences.SharedPreferencesHelper;
import com.rkkalyan.app.databinding.ActivityStarLineGameDetailBinding;
import com.rkkalyan.app.model.History;
import com.rkkalyan.app.model.Market;
import com.rkkalyan.app.model.User;
import com.rkkalyan.app.ui.base.BaseActivity;
import com.rkkalyan.app.ui.home.starline.history.adapter.StarLineHistoryAdapter;
import com.rkkalyan.app.ui.home.starline.starlinegamedetail.viewmodel.StarLineGameViewModel;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class StarLineGameDetailActivity extends BaseActivity<ActivityStarLineGameDetailBinding> {

    StarLineGameViewModel viewModel;

    @Inject
    SharedPreferencesHelper sharedPreferencesHelper;

    String marketId = "", marketType = "";

    StarLineHistoryAdapter bidHistoryAdapter;
    ArrayList<History> historyArrayList = new ArrayList<>();
    String date;

    @Override
    protected ActivityStarLineGameDetailBinding getViewBinding() {
        return ActivityStarLineGameDetailBinding.inflate(getLayoutInflater());
    }

    @Override
    protected void initializeViewModel() {
        viewModel = createViewModel(StarLineGameViewModel.class);
    }

    @Override
    protected void initializeToolBar() {

    }

    @Override
    protected void initializeObject() {
        viewBinding.userNameTextInputEditText.setText(sharedPreferencesHelper.getGameDate());
        if (getIntent().getExtras() != null) {
            marketId = getIntent().getExtras().getString("marketId");
            marketType = getIntent().getExtras().getString("marketType");
        }
        if (marketType.equalsIgnoreCase("single digit")) {
            viewBinding.bidDigitTextInputEditText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(1)});
        } else if (marketType.equalsIgnoreCase("single panna")) {
            viewBinding.bidDigitTextInputEditText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(3)});
        } else if (marketType.equalsIgnoreCase("double panna")) {
            viewBinding.bidDigitTextInputEditText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(3)});
        } else if (marketType.equalsIgnoreCase("triple panna")) {
            viewBinding.bidDigitTextInputEditText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(3)});
        }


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
        viewBinding.startDateTextInputEditText.setText(date);
        viewBinding.endDateTextInputEditText.setText(date);


        viewModel.history2(sharedPreferencesHelper.getUserId(), date, date, "1", "game_bids", "1", marketId);
        showProgressDialog();


        viewBinding.bidHistoryRecyclerView.setHasFixedSize(true);
        viewBinding.bidHistoryRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        bidHistoryAdapter = new StarLineHistoryAdapter(this, "StarLine");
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
                viewBinding.bidDigitTextInputEditText.setText("");
                viewBinding.bidAmountTextInputEditText.setText("");
                viewModel.history2(sharedPreferencesHelper.getUserId(), date, date, "1", "game_bids", "1", marketId);
                showProgressDialog();
                viewModel.amount(sharedPreferencesHelper.getUserId());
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
                    showToast(getString(R.string.something_went_wrong_please_try_again));
                } else {
                    showToast(error);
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

        viewBinding.updateMaterialButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String bidDigit = viewBinding.bidDigitTextInputEditText.getText().toString();
                String bidPoint = viewBinding.bidAmountTextInputEditText.getText().toString();
                if (validation()) {
                    if (marketId != null) {
                        if (marketType.equalsIgnoreCase("single digit")) {
                            viewModel.gameBid(sharedPreferencesHelper.getUserId(), marketId, marketType, bidDigit, "", "", "", "", "", "", bidPoint);
                            showProgressDialog();
                        } else if (marketType.equalsIgnoreCase("single panna")) {
                            if (bidDigit.length() == 3) {
                                viewBinding.bidDigitTextInputLayout.setErrorEnabled(false);
                                viewBinding.bidDigitTextInputLayout.setError("");
                                viewModel.gameBid(sharedPreferencesHelper.getUserId(), marketId, marketType, "", bidDigit, "", "", "", "", "", bidPoint);
                                showProgressDialog();
                            } else {
                                viewBinding.bidDigitTextInputLayout.setErrorEnabled(true);
                                viewBinding.bidDigitTextInputLayout.setError("Please enter 3 value");
                            }
                        } else if (marketType.equalsIgnoreCase("double panna")) {
                            if (bidDigit.length() == 3) {
                                viewBinding.bidDigitTextInputLayout.setErrorEnabled(false);
                                viewBinding.bidDigitTextInputLayout.setError("");
                                viewModel.gameBid(sharedPreferencesHelper.getUserId(), marketId, marketType, "", "", bidDigit, "", "", "", "", bidPoint);
                                showProgressDialog();
                            } else {
                                viewBinding.bidDigitTextInputLayout.setErrorEnabled(true);
                                viewBinding.bidDigitTextInputLayout.setError("Please enter 3 value");
                            }
                        } else if (marketType.equalsIgnoreCase("triple panna")) {
                            if (bidDigit.length() == 3) {
                                viewBinding.bidDigitTextInputLayout.setErrorEnabled(false);
                                viewBinding.bidDigitTextInputLayout.setError("");
                                viewModel.gameBid(sharedPreferencesHelper.getUserId(), marketId, marketType, "", "", "", bidDigit, "", "", "", bidPoint);
                                showProgressDialog();
                            } else {
                                viewBinding.bidDigitTextInputLayout.setErrorEnabled(true);
                                viewBinding.bidDigitTextInputLayout.setError("Please enter 3 value");
                            }
                        }
                    }
                }
            }
        });


        viewBinding.startDateTextInputEditText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final Calendar c = Calendar.getInstance();
                int year = c.get(Calendar.YEAR);
                int month = c.get(Calendar.MONTH);
                int day = c.get(Calendar.DAY_OF_MONTH);
                DatePickerDialog datePickerDialog = new DatePickerDialog(StarLineGameDetailActivity.this, new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year,
                                          int monthOfYear, int dayOfMonth) {
                        if (monthOfYear + 1 < 10) {
                            viewBinding.startDateTextInputEditText.setText(year + "-" + "0" + (monthOfYear + 1) + "-" + dayOfMonth);
                        } else {
                            viewBinding.startDateTextInputEditText.setText(year + "-" + (monthOfYear + 1) + "-" + dayOfMonth);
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
                DatePickerDialog datePickerDialog = new DatePickerDialog(StarLineGameDetailActivity.this, new DatePickerDialog.OnDateSetListener() {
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
                if (viewBinding.startDateTextInputEditText.getText().toString().equalsIgnoreCase("")) {
                    viewBinding.startDateTextInputLayout.setErrorEnabled(true);
                    viewBinding.startDateTextInputLayout.setError("Please Select start Date");
                } else if (viewBinding.endDateTextInputEditText.getText().toString().equalsIgnoreCase("")) {
                    viewBinding.endDateTextInputLayout.setErrorEnabled(true);
                    viewBinding.endDateTextInputLayout.setError("Please Select End Date");
                } else {
                    String startDate = viewBinding.startDateTextInputEditText.getText().toString();
                    String endDate = viewBinding.endDateTextInputEditText.getText().toString();
                    viewBinding.endDateTextInputLayout.setErrorEnabled(false);
                    viewBinding.endDateTextInputLayout.setError("");
                    viewBinding.startDateTextInputLayout.setErrorEnabled(false);
                    viewBinding.startDateTextInputLayout.setError("");
                    viewModel.history2(sharedPreferencesHelper.getUserId(), startDate, endDate, "1", "game_bids", "1", marketId);
                    showProgressDialog();
                }
            }
        });

    }

    @Override
    public void showProgressBar() {

    }

    @Override
    public void hideProgressBar() {

    }

    @Override
    public void showProgressDialog() {
        if (viewBinding.progressDialog.pleaseWaitProgressBar.getVisibility() == View.GONE) {
            viewBinding.progressDialog.pleaseWaitProgressBar.setVisibility(View.VISIBLE);
            getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        }

    }

    @Override
    public void hideProgressDialog() {
        if (viewBinding.progressDialog.pleaseWaitProgressBar.getVisibility() == View.VISIBLE) {
            viewBinding.progressDialog.pleaseWaitProgressBar.setVisibility(View.GONE);
            getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        }
    }

    private boolean validation() {
        boolean isValid = true;
        if (viewBinding.bidDigitTextInputEditText.getText().toString().equalsIgnoreCase("")) {
            viewBinding.bidDigitTextInputLayout.setErrorEnabled(true);
            viewBinding.bidDigitTextInputLayout.setError("Please Enter Bid Digit");
            isValid = false;
        } else {
            viewBinding.bidDigitTextInputLayout.setErrorEnabled(false);
            viewBinding.bidDigitTextInputLayout.setError("");
        }
        if (viewBinding.bidAmountTextInputEditText.getText().toString().equalsIgnoreCase("")) {
            viewBinding.bidAmountTextInputLayout.setErrorEnabled(true);
            viewBinding.bidAmountTextInputLayout.setError("Please Enter Bid Point");
            isValid = false;
        } else {
            viewBinding.bidAmountTextInputLayout.setErrorEnabled(false);
            viewBinding.bidAmountTextInputLayout.setError("");
        }
        return isValid;
    }

    @Override
    protected void onResume() {
        super.onResume();
        viewModel.amount(sharedPreferencesHelper.getUserId());
    }
}