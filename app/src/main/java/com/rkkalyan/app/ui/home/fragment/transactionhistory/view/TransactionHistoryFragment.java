package com.rkkalyan.app.ui.home.fragment.transactionhistory.view;

import android.app.DatePickerDialog;
import android.view.View;
import android.view.WindowManager;
import android.widget.DatePicker;

import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.rkkalyan.app.data.local.sharedpreferences.SharedPreferencesHelper;
import com.rkkalyan.app.databinding.FragmentTransactionHistoryBinding;
import com.rkkalyan.app.model.TransactionHistory;
import com.rkkalyan.app.ui.base.BaseFragment;
import com.rkkalyan.app.ui.home.fragment.addfundhistory.viewmodel.HistoryViewModel;
import com.rkkalyan.app.ui.home.fragment.transactionhistory.adapter.TransactionHistoryAdapter;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class TransactionHistoryFragment extends BaseFragment<FragmentTransactionHistoryBinding> {
    HistoryViewModel viewModel;

    TransactionHistoryAdapter transactionHistoryAdapter;
    ArrayList<TransactionHistory> transactionHistories = new ArrayList<>();
    String date;
    @Inject
    SharedPreferencesHelper sharedPreferencesHelper;

    @Override
    protected FragmentTransactionHistoryBinding getViewBinding() {
        return FragmentTransactionHistoryBinding.inflate(getLayoutInflater());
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
        viewBinding.bidHistoryRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        viewBinding.bidHistoryRecyclerView.setHasFixedSize(true);
        transactionHistoryAdapter = new TransactionHistoryAdapter(getContext());
        transactionHistoryAdapter.addArrayList(transactionHistories);
        viewBinding.bidHistoryRecyclerView.setAdapter(transactionHistoryAdapter);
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
                    // showToast(getString(R.string.something_went_wrong_please_try_again));
                } else {
                    //  showToast(error);
                }
                viewBinding.errorImageView.setVisibility(View.VISIBLE);
                viewBinding.errorTextView.setVisibility(View.VISIBLE);
                viewBinding.bidHistoryRecyclerView.setVisibility(View.GONE);


                viewBinding.startImageView.setVisibility(View.GONE);
                viewBinding.startTextView.setVisibility(View.GONE);
            }
        };
        viewModel.transactionError().observe(this, userError);

        final Observer<ArrayList<TransactionHistory>> userSuccessObserver = new Observer<ArrayList<TransactionHistory>>() {
            @Override
            public void onChanged(ArrayList<TransactionHistory> histories) {
                hideProgressDialog();
                transactionHistoryAdapter.clearAllItem();
                transactionHistories = histories;
                transactionHistoryAdapter.addArrayList(transactionHistories);
                viewBinding.errorImageView.setVisibility(View.GONE);
                viewBinding.errorTextView.setVisibility(View.GONE);
                viewBinding.bidHistoryRecyclerView.setVisibility(View.VISIBLE);


                viewBinding.startImageView.setVisibility(View.GONE);
                viewBinding.startTextView.setVisibility(View.GONE);
            }
        };
        viewModel.transactionSuccess().observe(this, userSuccessObserver);
    }

    @Override
    protected void setOnClickListener() {
        viewBinding.userNameTextInputEditText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final Calendar c = Calendar.getInstance();
                int year = c.get(Calendar.YEAR);
                int month = c.get(Calendar.MONTH);
                int day = c.get(Calendar.DAY_OF_MONTH);
                DatePickerDialog datePickerDialog = new DatePickerDialog(getActivity(), new DatePickerDialog.OnDateSetListener() {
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
                DatePickerDialog datePickerDialog = new DatePickerDialog(getActivity(), new DatePickerDialog.OnDateSetListener() {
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
                    viewModel.transactionHistory(sharedPreferencesHelper.getUserId(), startDate, endDate);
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
            getActivity().getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        }

    }

    @Override
    public void hideProgressDialog() {
        if (viewBinding.progressDialog.pleaseWaitProgressBar.getVisibility() == View.VISIBLE) {
            viewBinding.progressDialog.pleaseWaitProgressBar.setVisibility(View.GONE);
            getActivity().getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        Calendar calendar;
        SimpleDateFormat dateFormat;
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
        viewModel.transactionHistory(sharedPreferencesHelper.getUserId(), date, date);
         showProgressDialog();
    }
}