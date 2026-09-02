package com.rkkalyan.app.ui.chartHistory.view;

import android.app.DatePickerDialog;
import android.view.View;
import android.view.WindowManager;
import android.widget.DatePicker;

import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.rkkalyan.app.R;
import com.rkkalyan.app.data.local.sharedpreferences.SharedPreferencesHelper;
import com.rkkalyan.app.databinding.ActivityChartHistoryBinding;
import com.rkkalyan.app.model.Market;
import com.rkkalyan.app.ui.AppConstants;
import com.rkkalyan.app.ui.base.BaseActivity;
import com.rkkalyan.app.ui.chartHistory.MonthYearPickerDialog;
import com.rkkalyan.app.ui.chartHistory.adapter.ChartHistoryAdapterDate;
import com.rkkalyan.app.ui.home.fragment.choosemarket.singledigit.viewmodel.SingleDigitModel;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class ChartHistoryActivity extends BaseActivity<ActivityChartHistoryBinding> {

    SingleDigitModel viewModel;

    String marketId = "";
    String marketName = "";

    ArrayList<Market> homeArrayList = new ArrayList<>();
    ArrayList<Market> DataArrayList = new ArrayList<>();

    @Inject
    SharedPreferencesHelper sharedPreferencesHelper;

    ChartHistoryAdapterDate chartHistoryAdapter;
    int totalPages = 0, count = 1;
    String itemPerPageInProduct = "15";

    @Override
    protected ActivityChartHistoryBinding getViewBinding() {
        return ActivityChartHistoryBinding.inflate(getLayoutInflater());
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
        Calendar calendar;
        SimpleDateFormat dateFormat;
        String date;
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

        //viewBinding.userNameTextInputEditText.setText("2023");
        viewBinding.userNameTextInputEditText.setText(String.valueOf(year));
        viewBinding.emailTextInputEditText.setText(date);
        if (getIntent().getExtras() != null) {
            marketId = getIntent().getExtras().getString(AppConstants.Extras.MARKET_ID);
            marketName = getIntent().getExtras().getString(AppConstants.Extras.MARKET_NAME);
            viewBinding.gameName.setText(marketName + " CHART");
        }
        setRecyclerView();
    }

    private void setRecyclerView() {
        chartHistoryAdapter = new ChartHistoryAdapterDate(this);
        viewBinding.recyclerView.setLayoutManager(new LinearLayoutManager(this));
        viewBinding.recyclerView.setHasFixedSize(true);
        chartHistoryAdapter.clearAllItem();
        chartHistoryAdapter.addArrayList(homeArrayList);
        viewBinding.recyclerView.setAdapter(chartHistoryAdapter);
    }

    @Override
    protected void addTextChangedListener() {

    }

    @Override
    protected void setOnFocusChangeListener() {

    }

    @Override
    protected void observeViewModel() {
        DataArrayList.clear();
        count = 1;
        viewModel.resultHistory(marketId, viewBinding.userNameTextInputEditText.getText().toString(),String.valueOf(count));
        showProgressDialog();


        Observer<String> chartUserError = new Observer<String>() {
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
                viewBinding.recyclerView.setVisibility(View.GONE);
            }
        };
        viewModel.chartUserError().observe(this, chartUserError);

        final Observer<ArrayList<Market>> chartUserSuccess = new Observer<ArrayList<Market>>() {
            @Override
            public void onChanged(ArrayList<Market> markets) {
                hideProgressDialog();
                if (markets.size() == 0) {
                    viewBinding.errorImageView.setVisibility(View.VISIBLE);
                    viewBinding.errorTextView.setVisibility(View.VISIBLE);
                    viewBinding.recyclerView.setVisibility(View.GONE);
                } else {
                    viewBinding.errorImageView.setVisibility(View.GONE);
                    viewBinding.errorTextView.setVisibility(View.GONE);
                    viewBinding.recyclerView.setVisibility(View.VISIBLE);
                }
               // totalPages = markets.getTotal_pages();
                chartHistoryAdapter.clearAllItem();
                homeArrayList = markets;
                DataArrayList.addAll(homeArrayList);
                chartHistoryAdapter.addArrayList(DataArrayList);
            }
        };
        viewModel.chartUserSuccess().observe(this, chartUserSuccess);
    }

    @Override
    protected void setOnClickListener() {

/*
        viewBinding.nestedScrollView.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() {
            @Override
            public void onScrollChange(NestedScrollView v, int scrollX, int scrollY, int oldScrollX, int oldScrollY) {
                if (scrollY == v.getChildAt(0).getMeasuredHeight() - v.getMeasuredHeight()) {
                    ++count;
                    if (count <= 4) {
                        viewModel.resultHistory(marketId, viewBinding.userNameTextInputEditText.getText().toString(),String.valueOf(count));
                        showProgressDialog();
                    }

                }
            }
        });
*/


        viewBinding.backImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                onBackPressed();
            }
        });
        viewBinding.goToBottomMaterialButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                viewBinding.nestedScrollView.fling(0);
                viewBinding.nestedScrollView.smoothScrollTo(0, viewBinding.recyclerView.getBottom());
            }
        });
        viewBinding.goToTopMaterialButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                viewBinding.nestedScrollView.fling(0);
                viewBinding.nestedScrollView.smoothScrollTo(0, viewBinding.goToBottomMaterialButton.getTop());
            }
        });

        viewBinding.userNameTextInputEditText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                MonthYearPickerDialog pickerDialog = new MonthYearPickerDialog();
                pickerDialog.setListener(new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker datePicker, int year, int month, int i2) {
                        viewBinding.userNameTextInputEditText.setText(String.valueOf(year));
                    }
                });
                pickerDialog.show(getSupportFragmentManager(), "MonthYearPickerDialog");

            }
        });

        viewBinding.emailTextInputEditText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final Calendar c = Calendar.getInstance();
                int year = c.get(Calendar.YEAR);
                int month = c.get(Calendar.MONTH);
                int day = c.get(Calendar.DAY_OF_MONTH);
                DatePickerDialog datePickerDialog = new DatePickerDialog(ChartHistoryActivity.this, new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year,
                                          int monthOfYear, int dayOfMonth) {
                        if (monthOfYear + 1 < 10) {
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
                DataArrayList.clear();
                count = 1;
                viewModel.resultHistory(marketId, viewBinding.userNameTextInputEditText.getText().toString(),String.valueOf(count));
                showProgressDialog();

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