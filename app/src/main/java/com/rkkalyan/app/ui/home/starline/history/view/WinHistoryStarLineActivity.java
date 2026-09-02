package com.rkkalyan.app.ui.home.starline.history.view;

import android.app.DatePickerDialog;
import android.view.View;
import android.view.WindowManager;
import android.widget.DatePicker;

import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.rkkalyan.app.R;
import com.rkkalyan.app.data.local.sharedpreferences.SharedPreferencesHelper;
import com.rkkalyan.app.databinding.ActivityWinHistoryStarLineBinding;
import com.rkkalyan.app.model.History;
import com.rkkalyan.app.ui.base.BaseActivity;
import com.rkkalyan.app.ui.home.fragment.addfundhistory.viewmodel.HistoryViewModel;
import com.rkkalyan.app.ui.home.starline.history.adapter.StarLineHistoryAdapter;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class WinHistoryStarLineActivity extends BaseActivity<ActivityWinHistoryStarLineBinding> {
    HistoryViewModel viewModel;

    @Inject
    SharedPreferencesHelper sharedPreferencesHelper;

    StarLineHistoryAdapter bidHistoryAdapter;
    ArrayList<History> historyArrayList = new ArrayList<>();
    String historyType = "";

    @Override
    protected ActivityWinHistoryStarLineBinding getViewBinding() {
        return ActivityWinHistoryStarLineBinding.inflate(getLayoutInflater());
    }

    @Override
    protected void initializeViewModel() {
        viewModel = createViewModel(HistoryViewModel.class);
    }

    @Override
    protected void initializeToolBar() {

    }

    @Override
    protected void initializeObject() {
        Calendar calendar;
        SimpleDateFormat dateFormat;
        String date;
        calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);
        if (month+1 < 10) {
            dateFormat = new SimpleDateFormat(year + "-" + "0" + (month + 1) + "-" + day);
        } else {
            dateFormat = new SimpleDateFormat(year + "-" + (month + 1) + "-" + day);
        }
        date = dateFormat.format(calendar.getTime());
        viewBinding.userNameTextInputEditText.setText(date);
        viewBinding.emailTextInputEditText.setText(date);

        String input = "";
        if (getIntent().getExtras() != null) {
            historyType = getIntent().getExtras().getString("History");
            if (historyType.equalsIgnoreCase("BidHistory")) {
                viewBinding.titleHeading.setText("Bid History");
                input = "StarLine";
                viewModel.history(sharedPreferencesHelper.getUserId(), date, date, "1", "game_bids", "1");
                showProgressDialog();
            } else if (historyType.equalsIgnoreCase("WinHistory")) {
                viewBinding.titleHeading.setText("Win History");
                input = "StarLine";
                viewModel.history(sharedPreferencesHelper.getUserId(), date, date, "2", "game_bids", "1");
                showProgressDialog();
            } else if (historyType.equalsIgnoreCase("BidHistoryGaliDisawar")) {
                viewBinding.titleHeading.setText("Bid History");
                input = "GaliDisawar";
                viewModel.history(sharedPreferencesHelper.getUserId(), date, date, "1", "game_bids", "2");
                showProgressDialog();
            } else if (historyType.equalsIgnoreCase("WinHistoryGaliDisawar")) {
                viewBinding.titleHeading.setText("Win History");
                input = "GaliDisawar";
                viewModel.history(sharedPreferencesHelper.getUserId(), date, date, "2", "game_bids", "2");
                showProgressDialog();
            }
        }

        viewBinding.bidHistoryRecyclerView.setHasFixedSize(true);
        viewBinding.bidHistoryRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        bidHistoryAdapter = new StarLineHistoryAdapter(this, input);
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
        Observer<String> userError = new Observer<String>() {
            @Override
            public void onChanged(@Nullable String error) {
                hideProgressDialog();
                if (error == null) {
                    showToast(getString(R.string.something_went_wrong_please_try_again));
                } else {
                    showToast(error);
                }
                viewBinding.errorImageView.setVisibility(View.VISIBLE);
                viewBinding.errorTextView.setVisibility(View.VISIBLE);
                viewBinding.bidHistoryRecyclerView.setVisibility(View.GONE);

                viewBinding.startImageView.setVisibility(View.GONE);
                viewBinding.startTextView.setVisibility(View.GONE);

            }
        };
        viewModel.userError().observe(this, userError);

        final Observer<ArrayList<History>> userSuccessObserver = new Observer<ArrayList<History>>() {
            @Override
            public void onChanged(ArrayList<History> histories) {
                hideProgressDialog();
                bidHistoryAdapter.clearAllItem();
                historyArrayList = histories;
                bidHistoryAdapter.addArrayList(historyArrayList);
                viewBinding.errorImageView.setVisibility(View.GONE);
                viewBinding.errorTextView.setVisibility(View.GONE);
                viewBinding.bidHistoryRecyclerView.setVisibility(View.VISIBLE);

                viewBinding.startImageView.setVisibility(View.GONE);
                viewBinding.startTextView.setVisibility(View.GONE);

            }
        };
        viewModel.userSuccess().observe(this, userSuccessObserver);

    }

    @Override
    protected void setOnClickListener() {
        viewBinding.backImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
        viewBinding.userNameTextInputEditText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final Calendar c = Calendar.getInstance();
                int year = c.get(Calendar.YEAR);
                int month = c.get(Calendar.MONTH);
                int day = c.get(Calendar.DAY_OF_MONTH);
                DatePickerDialog datePickerDialog = new DatePickerDialog(WinHistoryStarLineActivity.this, new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year,
                                          int monthOfYear, int dayOfMonth) {
                        if (monthOfYear+1 < 10) {
                            viewBinding.userNameTextInputEditText.setText(year + "-" + "0" + (monthOfYear + 1) + "-" + dayOfMonth);
                        } else {
                            viewBinding.userNameTextInputEditText.setText(year + "-" + (monthOfYear + 1) + "-" + dayOfMonth);
                        }
                    }
                },
                        year, month, day);
                datePickerDialog.getDatePicker().setMaxDate(System.currentTimeMillis());
                datePickerDialog.show();

            }
        });
        viewBinding.emailTextInputEditText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final Calendar c = Calendar.getInstance();
                int year = c.get(Calendar.YEAR);
                int month = c.get(Calendar.MONTH);
                int day = c.get(Calendar.DAY_OF_MONTH);
                DatePickerDialog datePickerDialog = new DatePickerDialog(WinHistoryStarLineActivity.this, new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year,
                                          int monthOfYear, int dayOfMonth) {
                        if (monthOfYear+1 < 10) {
                            viewBinding.emailTextInputEditText.setText(year + "-" + "0" + (monthOfYear + 1) + "-" + dayOfMonth);
                        } else {
                            viewBinding.emailTextInputEditText.setText(year + "-" + (monthOfYear + 1) + "-" + dayOfMonth);
                        }
                    }
                },
                        year, month, day);
                datePickerDialog.getDatePicker().setMaxDate(System.currentTimeMillis());
                datePickerDialog.show();

            }
        });

        viewBinding.updateMaterialButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (viewBinding.userNameTextInputEditText.getText().toString().equalsIgnoreCase("")) {
                    viewBinding.userNameTextInputLayout.setErrorEnabled(true);
                    viewBinding.userNameTextInputLayout.setError("Please Select start Date");
                } else if (viewBinding.emailTextInputEditText.getText().toString().equalsIgnoreCase("")) {
                    viewBinding.emailTextInputLayout.setErrorEnabled(true);
                    viewBinding.emailTextInputLayout.setError("Please Select End Date");
                } else {
                    String startDate = viewBinding.userNameTextInputEditText.getText().toString();
                    String endDate = viewBinding.emailTextInputEditText.getText().toString();
                    viewBinding.emailTextInputLayout.setErrorEnabled(false);
                    viewBinding.emailTextInputLayout.setError("");
                    viewBinding.userNameTextInputLayout.setErrorEnabled(false);
                    viewBinding.userNameTextInputLayout.setError("");
                    if (historyType != null) {
                        if (historyType.equalsIgnoreCase("BidHistory")) {
                            viewModel.history(sharedPreferencesHelper.getUserId(), startDate, endDate, "1", "game_bids", "1");
                            showProgressDialog();
                        } else if (historyType.equalsIgnoreCase("WinHistory")) {
                            viewModel.history(sharedPreferencesHelper.getUserId(), startDate, endDate, "2", "game_bids", "1");
                            showProgressDialog();
                        } else if (historyType.equalsIgnoreCase("BidHistoryGaliDisawar")) {
                            viewModel.history(sharedPreferencesHelper.getUserId(), startDate, endDate, "1", "game_bids", "2");
                            showProgressDialog();
                        } else if (historyType.equalsIgnoreCase("WinHistoryGaliDisawar")) {
                            viewModel.history(sharedPreferencesHelper.getUserId(), startDate, endDate, "2", "game_bids", "2");
                            showProgressDialog();
                        }
                    }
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
}