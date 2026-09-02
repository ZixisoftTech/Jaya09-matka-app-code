package com.rkkalyan.app.ui.home.fragment.home.view;

import android.app.Dialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;

import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.library.adapter.recyclerview.listener.OnRecyclerViewItemChildClick;
import com.rkkalyan.app.R;
import com.rkkalyan.app.data.local.sharedpreferences.SharedPreferencesHelper;
import com.rkkalyan.app.databinding.FragmentHomeBinding;
import com.rkkalyan.app.model.Home;
import com.rkkalyan.app.model.Market;
import com.rkkalyan.app.model.User;
import com.rkkalyan.app.ui.AppConstants;
import com.rkkalyan.app.ui.addfunds.AddFundsActivity;
import com.rkkalyan.app.ui.base.BaseFragment;
import com.rkkalyan.app.ui.chartHistory.view.ChartHistoryActivity;
import com.rkkalyan.app.ui.home.fragment.choosemarket.view.ChooseMarketActivity;
import com.rkkalyan.app.ui.home.fragment.galidisawar.view.GaliDisawarActivity;
import com.rkkalyan.app.ui.home.fragment.home.adapter.CategoryRecyclerViewAdapter;
import com.rkkalyan.app.ui.home.fragment.home.adapter.SliderAdapter;
import com.rkkalyan.app.ui.home.fragment.home.adapter.SliderItem;
import com.rkkalyan.app.ui.home.fragment.home.viewmodel.HomeFragmentViewModel;
import com.rkkalyan.app.ui.home.starline.view.StarLineActivity;
import com.rkkalyan.app.ui.home.view.HomeActivity;
import com.rkkalyan.app.ui.withdrawfunds.WithDrawFundsActivity;
import com.smarteist.autoimageslider.IndicatorView.animation.type.IndicatorAnimationType;
import com.smarteist.autoimageslider.SliderAnimations;

import java.util.ArrayList;
import java.util.List;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class HomeFragment extends BaseFragment<FragmentHomeBinding> {
    //  private ArrayList<SubCategoryBanner> subCategoryBannerArrayList = new ArrayList<>();
    CategoryRecyclerViewAdapter categoryRecyclerViewAdapter;
    NavController navController;
    ArrayList<Market> homeArrayList = new ArrayList<>();
    private SliderAdapter categoriesOffersBannerSliderAdapter;
    List<SliderItem> sliderItemList = new ArrayList<>();
    HomeFragmentViewModel viewModel;
    private boolean stop = true;
    private Handler handler;
    private Runnable runnable;

    @Inject
    SharedPreferencesHelper sharedPreferencesHelper;

    String whatsAppNumber = "";
    String contactNumber = "";
    String radioSession = "";
    Dialog dialog;

    @Override
    protected FragmentHomeBinding getViewBinding() {
        return FragmentHomeBinding.inflate(getLayoutInflater());
    }

    @Override
    protected void initializeViewModel() {
        viewModel = createViewModel(HomeFragmentViewModel.class);
    }

    @Override
    protected void initializeToolBar() {

    }

    @Override
    protected void initializeObject() {
        navController = Navigation.findNavController(rootView);
        categoriesOffersBannerSliderAdapter = new SliderAdapter(getActivity(), null);
        viewBinding.imageSlider.setIndicatorAnimation(IndicatorAnimationType.WORM);
        viewBinding.imageSlider.setSliderTransformAnimation(SliderAnimations.SIMPLETRANSFORMATION);
        viewBinding.imageSlider.startAutoCycle();
        viewBinding.imageSlider.setSliderAdapter(categoriesOffersBannerSliderAdapter);


        viewBinding.homeRecyclerView.setHasFixedSize(true);
        viewBinding.homeRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        categoryRecyclerViewAdapter = new CategoryRecyclerViewAdapter(getContext());
        categoryRecyclerViewAdapter.addArrayList(homeArrayList);
        viewBinding.homeRecyclerView.setAdapter(categoryRecyclerViewAdapter);

        dialog = new Dialog(getContext());
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setCancelable(true);
        dialog.setContentView(R.layout.dialog_market_close);
        dialog.getWindow().setBackgroundDrawableResource(R.drawable.curve_otp_background);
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
                    //  showToast(getString(R.string.something_went_wrong_please_try_again));
                } else {
                    //   showToast(error);
                }
            }
        };
        viewModel.userError().observe(this, userError);

        final Observer<Home> userSuccessObserver = new Observer<Home>() {
            @Override
            public void onChanged(Home home) {
                hideProgressDialog();
//                viewBinding.callAttachmentTextView.setText(home.getContact().getContactNo());
//                if (home.getContact().getWatsappNo() == null) {
//                    viewBinding.callAttachmentButton.setVisibility(View.GONE);
//                } else {
//                    viewBinding.callAttachmentButton.setVisibility(View.VISIBLE);
//                    viewBinding.callAttachmentTextView.setText(home.getContact().getWatsappNo());
                    viewBinding.whatsAppAttachmentTextView.setText("WhatsApp");
                    whatsAppNumber = home.getContact().getWatsappNo();

                viewBinding.callAttachmentTextView.setText("Call");
                contactNumber = home.getContact().getContactNo();
//                }

                if (home.getmarquee_text() != null) {
                    viewBinding.marqueeTextView.setText(home.getmarquee_text());
                    viewBinding.marqueeTextView.setSelected(true);
                }
                sliderItemList.clear();
                for (int i = 0; i < home.getBanner().size(); i++) {
                    sliderItemList.add(new SliderItem(AppConstants.APIPath.IMAGE_BASE_URL + home.getBanner().get(i).getImage()));
                    //sliderItemList.add(new SliderItem("http://103.171.180.139/ar-bss/uploads/course_banner_images/f5db104f527c0e63ba8844804d0c9f07.png"));
                }
                categoriesOffersBannerSliderAdapter.renewItems(sliderItemList);
                viewBinding.imageSlider.setSliderAdapter(categoriesOffersBannerSliderAdapter);
            }
        };
        viewModel.userSuccess().observe(this, userSuccessObserver);
        viewModel.getHomePage();
        viewModel.todayMarkets(sharedPreferencesHelper.getUserId());
        showProgressDialog();

        Observer<String> userMarketError = new Observer<String>() {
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
        viewModel.userOtpError().observe(this, userMarketError);

        final Observer<ArrayList<Market>> userMarketSuccessObserver = new Observer<ArrayList<Market>>() {
            @Override
            public void onChanged(ArrayList<Market> markets) {
                hideProgressDialog();
                boolean check = false;
                categoryRecyclerViewAdapter.clearAllItem();
                homeArrayList = markets;
                categoryRecyclerViewAdapter.addArrayList(homeArrayList);
                if (markets != null) {
                    if (markets.get(0).getOn_wallet().equalsIgnoreCase("0")) {
                        check = true;
                        viewBinding.gridLayout.setVisibility(View.GONE);
                        viewBinding.linearLayoutNumbers1.setVisibility(View.GONE);

                    } else {
                        check = false;
                        viewBinding.gridLayout.setVisibility(View.VISIBLE);
                        viewBinding.linearLayoutNumbers1.setVisibility(View.VISIBLE);
                    }
                    if (getActivity() instanceof HomeActivity) {
                        HomeActivity leftNavDrawerActivity = (HomeActivity) getActivity();
                        leftNavDrawerActivity.setWalletVisibility(check);
                        leftNavDrawerActivity.setDrawerItemVisibility(check);
                        Log.e("", "HomeFragmentWalletVisibility" + check);
                    }
                }


            }
        };
        viewModel.userOtpSuccess().observe(this, userMarketSuccessObserver);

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
        viewModel.getMarketUserError().observe(this, getMarketUserError);

        final Observer<Market> getMarketUserSuccessObserver = new Observer<Market>() {
            @Override
            public void onChanged(Market market) {
                hideProgressDialog();
                sharedPreferencesHelper.setMarketId(market.getId());
                sharedPreferencesHelper.setMarketName(market.getMarketName());
                sharedPreferencesHelper.setMarketStatus(market.getStatus());
                sharedPreferencesHelper.setMarketOpen(market.getOpens());
                sharedPreferencesHelper.setMarketClose(market.getClose());
                sharedPreferencesHelper.setMarketDate(market.getDate());
                if (market.getOpens().equalsIgnoreCase("0")) {
                    radioSession = "close";
                } else {
                    radioSession = "open";
                }
                Intent intent = new Intent(getActivity(), ChooseMarketActivity.class);
                intent.putExtra(AppConstants.Extras.RADIO_SESSION, radioSession);
                startActivity(intent);
            }
        };
        viewModel.getMarketUserSuccess().observe(this, getMarketUserSuccessObserver);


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
                if (getActivity() instanceof HomeActivity) {
                    HomeActivity leftNavDrawerActivity = (HomeActivity) getActivity();
                    leftNavDrawerActivity.setWalletAmount(user.getAmount());
                    Log.e("HomeFragment", "" + user.getAmount());
                }
            }
        };
        viewModel.userWalletSuccess().observe(this, userWalletSuccessObserver);
    }

    @Override
    protected void setOnClickListener() {
        categoryRecyclerViewAdapter.setOnRecyclerViewItemChildClick(new OnRecyclerViewItemChildClick<Market>() {
            @Override
            public void OnItemChildClick(View viewChild, Market market, int position) {
                switch (viewChild.getId()) {
                    case R.id.playImageView:
                        if (market.getOpen()) {
                            viewModel.marketStatus(market.getId());
                            showProgressDialog();
                        } else {
                            dialog();
                        }
                        break;
                    case R.id.linearLayoutFirst:
                        if (market.getOpen()) {
                            viewModel.marketStatus(market.getId());
                            showProgressDialog();
                        } else {
                            dialog();
                        }
                        break;
                    case R.id.marketImage:
                        Intent intent = new Intent(getActivity(), ChartHistoryActivity.class);
                        intent.putExtra(AppConstants.Extras.MARKET_ID, market.getId());
                        intent.putExtra(AppConstants.Extras.MARKET_NAME, market.getMarketName());
                        startActivity(intent);
                        break;
                    default:
                        break;

                }
            }
        });

        viewBinding.secondAttachmentButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getActivity(), StarLineActivity.class);
                startActivity(intent);
            }
        });
        viewBinding.firstAttachmentButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getActivity(), GaliDisawarActivity.class);
                startActivity(intent);
            }
        });

        viewBinding.thirdAttachmentButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getActivity(), AddFundsActivity.class);
                startActivity(intent);
            }
        });
        viewBinding.fourthAttachmentButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getActivity(), WithDrawFundsActivity.class);
                startActivity(intent);
            }
        });

       /* viewBinding.callTextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(CallUtils.dial(viewBinding.callTextView.getText().toString()));
            }
        });*/
        viewBinding.whatsAppAttachmentButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

            /*    Uri uri = Uri.parse("smsto:" + viewBinding.whatsAppTextView.getText().toString().trim());
                Intent i = new Intent(Intent.ACTION_SENDTO, uri);
                i.setPackage("com.whatsapp");
                startActivity(Intent.createChooser(i, ""));*/
                String url = "https://api.whatsapp.com/send?phone=" + whatsAppNumber;
                Intent i = new Intent(Intent.ACTION_VIEW);
                i.setData(Uri.parse(url));
                startActivity(i);
            }
        });

        viewBinding.callAttachmentButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(Uri.parse("tel:" + contactNumber));
                startActivity(intent);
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
        viewModel.amount(sharedPreferencesHelper.getUserId());
        showProgressDialog();
        stop = true;
        call(AppConstants.Delay.API_CALL);
    }

    @Override
    public void onPause() {
        super.onPause();
        stopHandler();
    }

    public void call(long delayMillis) {
        showProgressDialog();
        viewModel.todayMarkets(sharedPreferencesHelper.getUserId());

        handler = new Handler();
        runnable = new Runnable() {
            @Override
            public void run() {
                if (stop) {
                    viewModel.todayMarkets(sharedPreferencesHelper.getUserId());
                    if (handler != null) {
                        handler.postDelayed(this, delayMillis);
                    }
                }
            }
        };
        handler.postDelayed(runnable, delayMillis);
    }

    private void stopHandler() {
        stop = false;
        if (handler != null) {
            handler.removeCallbacks(runnable);
        }
    }


    public void dialog() {
        Button imageView1 = dialog.findViewById(R.id.imageView1);

        imageView1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dialog.dismiss();

            }
        });

        dialog.show();
    }

}