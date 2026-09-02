package com.rkkalyan.app.ui.home.fragment.galidisawar.galidisawargamedetail;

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
import com.rkkalyan.app.databinding.ActivityGaliDisawarGameDetailBinding;
import com.rkkalyan.app.model.History;
import com.rkkalyan.app.model.Market;
import com.rkkalyan.app.model.User;
import com.rkkalyan.app.ui.base.BaseActivity;
import com.rkkalyan.app.ui.home.fragment.galidisawar.galidisawargamedetail.adapter.GaliDisawarBidAdapter;
import com.rkkalyan.app.ui.home.fragment.galidisawar.galidisawargamedetail.model.GaliDisawarBidItem;
import com.rkkalyan.app.ui.home.starline.history.adapter.StarLineHistoryAdapter;
import com.rkkalyan.app.ui.home.starline.starlinegamedetail.viewmodel.StarLineGameViewModel;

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
public class GaliDisawarGameDetailActivity extends BaseActivity<ActivityGaliDisawarGameDetailBinding> {

    StarLineGameViewModel viewModel;

    @Inject
    SharedPreferencesHelper sharedPreferencesHelper;

    String marketId = "", marketType = "";

    StarLineHistoryAdapter bidHistoryAdapter;
    GaliDisawarBidAdapter galiDisawarBidAdapter;
    ArrayList<History> historyArrayList = new ArrayList<>();
    private final List<GaliDisawarBidItem> addedBidsList = new ArrayList<>();
    String historyType = "";
    String date;

    @Override
    protected ActivityGaliDisawarGameDetailBinding getViewBinding() {
        return ActivityGaliDisawarGameDetailBinding.inflate(getLayoutInflater());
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

        if (marketType != null) {
            if (marketType.equalsIgnoreCase("left digit")) {
                viewBinding.bidDigitTextInputEditText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(1)});
                viewBinding.bidDigitTextView.setText("LEFT DIGIT :");
                viewBinding.headerDigitTextView.setText("LEFT DIGIT");
            } else if (marketType.equalsIgnoreCase("right digit")) {
                viewBinding.bidDigitTextInputEditText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(1)});
                viewBinding.bidDigitTextView.setText("RIGHT DIGIT :");
                viewBinding.headerDigitTextView.setText("RIGHT DIGIT");
            } else if (marketType.equalsIgnoreCase("double digit")) {
                viewBinding.bidDigitTextInputEditText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(2)});
                viewBinding.bidDigitTextView.setText("JODI DIGIT :");
                viewBinding.headerDigitTextView.setText("JODI DIGIT");
            }
        }

        viewBinding.galiDisawarBidsRecyclerView.setHasFixedSize(true);
        viewBinding.galiDisawarBidsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        galiDisawarBidAdapter = new GaliDisawarBidAdapter(addedBidsList, new GaliDisawarBidAdapter.OnItemDeleteListener() {
            @Override
            public void onDeleteClick(int position) {
                if (position >= 0 && position < addedBidsList.size()) {
                    addedBidsList.remove(position);
                    galiDisawarBidAdapter.notifyItemRemoved(position);
                    galiDisawarBidAdapter.notifyItemRangeChanged(position, addedBidsList.size());
                }
            }
        });
        viewBinding.galiDisawarBidsRecyclerView.setAdapter(galiDisawarBidAdapter);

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

        viewModel.history2(sharedPreferencesHelper.getUserId(), date, date, "1", "game_bids", "2", marketId);
        showProgressDialog();

        viewBinding.bidHistoryRecyclerView.setHasFixedSize(true);
        viewBinding.bidHistoryRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        bidHistoryAdapter = new StarLineHistoryAdapter(this, "GaliDisawar");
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
                if (galiDisawarBidAdapter != null) {
                    galiDisawarBidAdapter.notifyDataSetChanged();
                }
                viewBinding.bidDigitTextInputEditText.setText("");
                viewBinding.bidAmountTextInputEditText.setText("");
                viewModel.history2(sharedPreferencesHelper.getUserId(), date, date, "1", "game_bids", "2", marketId);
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

        viewBinding.startDateTextInputEditText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final Calendar c = Calendar.getInstance();
                int year = c.get(Calendar.YEAR);
                int month = c.get(Calendar.MONTH);
                int day = c.get(Calendar.DAY_OF_MONTH);
                DatePickerDialog datePickerDialog = new DatePickerDialog(GaliDisawarGameDetailActivity.this, new DatePickerDialog.OnDateSetListener() {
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
                DatePickerDialog datePickerDialog = new DatePickerDialog(GaliDisawarGameDetailActivity.this, new DatePickerDialog.OnDateSetListener() {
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

                    viewModel.history2(sharedPreferencesHelper.getUserId(), startDate, endDate, "1", "game_bids", "2", marketId);
                    showProgressDialog();
                }
            }
        });
    }

    private void addBidToList() {
        String digit = viewBinding.bidDigitTextInputEditText.getText().toString().trim();
        String bidPoint = viewBinding.bidAmountTextInputEditText.getText().toString().trim();

        if (digit.isEmpty()) {
            showToast("Please enter digit");
            return;
        }

        if (marketType.equalsIgnoreCase("left digit") || marketType.equalsIgnoreCase("right digit")) {
            if (digit.length() != 1) {
                showToast("Digit must be a single digit (0-9)");
                return;
            }
        } else if (marketType.equalsIgnoreCase("double digit")) {
            if (digit.length() != 2) {
                showToast("Double digit must be 2 digits (00-99)");
                return;
            }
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

        for (GaliDisawarBidItem item : addedBidsList) {
            if (item.getDigit().equals(digit)) {
                showToast("Bid for digit " + digit + " is already added!");
                return;
            }
        }

        addedBidsList.add(new GaliDisawarBidItem(digit, bidPoint));
        if (galiDisawarBidAdapter != null) {
            galiDisawarBidAdapter.notifyDataSetChanged();
        }

        viewBinding.bidDigitTextInputEditText.setText("");
        viewBinding.bidAmountTextInputEditText.setText("");
        viewBinding.bidDigitTextInputEditText.requestFocus();
    }

    private void submitBids() {
        if (addedBidsList.isEmpty()) {
            String digit = viewBinding.bidDigitTextInputEditText.getText().toString().trim();
            String bidPoint = viewBinding.bidAmountTextInputEditText.getText().toString().trim();

            if (!digit.isEmpty() && !bidPoint.isEmpty()) {
                addBidToList();
            }

            if (addedBidsList.isEmpty()) {
                showToast("Please add at least one bid");
                return;
            }
        }

        int totalPoints = 0;
        JSONArray bidsArray = new JSONArray();

        try {
            for (GaliDisawarBidItem item : addedBidsList) {
                int points = Integer.parseInt(item.getPoints());
                totalPoints += points;

                JSONObject bidObj = new JSONObject();
                if (marketType.equalsIgnoreCase("left digit")) {
                    bidObj.put("left_digit", item.getDigit());
                } else if (marketType.equalsIgnoreCase("right digit")) {
                    bidObj.put("right_digit", item.getDigit());
                } else if (marketType.equalsIgnoreCase("double digit")) {
                    bidObj.put("double_digit", item.getDigit());
                }
                bidObj.put("bid_point", String.valueOf(points));
                bidsArray.put(bidObj);
            }

            JSONObject bidsContainer = new JSONObject();
            bidsContainer.put("bids", bidsArray);
            String bidsJsonString = bidsContainer.toString();

            showProgressDialog();
            viewModel.gameBidNew(
                    sharedPreferencesHelper.getUserId(),
                    marketId,
                    marketType,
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

    @Override
    protected void onResume() {
        super.onResume();
        viewModel.amount(sharedPreferencesHelper.getUserId());
    }
}