package com.rkkalyan.app.ui.home.view;

import android.Manifest;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.core.content.ContextCompat;
import androidx.appcompat.app.AlertDialog;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.lifecycle.Observer;
import androidx.navigation.NavController;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationView;
import com.library.utilities.activity.ActivityUtils;
import com.rkkalyan.app.R;
import com.rkkalyan.app.data.local.sharedpreferences.SharedPreferencesHelper;
import com.rkkalyan.app.databinding.ActivityHomeBinding;
import com.rkkalyan.app.model.Home;
import com.rkkalyan.app.model.User;
import com.rkkalyan.app.ui.addfunds.AddFundsActivity;
import com.rkkalyan.app.ui.base.BaseActivity;
import com.rkkalyan.app.ui.home.viewmodel.HomeViewModel;
import com.rkkalyan.app.ui.login.view.LoginActivity;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class HomeActivity extends BaseActivity<ActivityHomeBinding> {
    private AppBarConfiguration mAppBarConfiguration;

    HomeViewModel viewModel;
    @Inject
    SharedPreferencesHelper sharedPreferencesHelper;
    View headerView;
    TextView name;
    TextView number;
    ActionBarDrawerToggle mActionBarDrawerToggle;

    TextView priceAmount;
    TextView shareOurAppTextViewButton;
    TextView rateUsAppTextViewButton;

    String driveLink="";
    String marqueeText="";
    String whatsAppNumber = "";

    private AlertDialog notificationSettingsDialog;
    private boolean isNotificationDialogDismissed = false;

    private final ActivityResultLauncher<String> requestNotificationPermissionLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), isGranted -> {
                if (!isGranted) {
                    showNotificationSettingsDialog();
                }
            });

    @Override
    protected ActivityHomeBinding getViewBinding() {
        return ActivityHomeBinding.inflate(getLayoutInflater());
    }

    @Override
    protected void initializeViewModel() {
        viewModel = createViewModel(HomeViewModel.class);
    }

    @Override
    protected void initializeToolBar() {

    }

    @Override
    protected void initializeObject() {
        setSupportActionBar(viewBinding.appBarMain.toolbar);
        viewBinding.appBarMain.toolbar.setTitleTextColor(getResources().getColor(R.color.colorBlack));

        mActionBarDrawerToggle = new ActionBarDrawerToggle(this, viewBinding.drawerLayout, viewBinding.appBarMain.toolbar, R.string.drawer_open, R.string.drawer_close) {
            @Override
            public void onDrawerOpened(View drawerView) {
                super.onDrawerOpened(drawerView);
                // Update navigation header text
                viewModel.fetchProfile(sharedPreferencesHelper.getUserId());
                viewModel.amount(sharedPreferencesHelper.getUserId());
                viewModel.upiSetting();
                hideKeyboard(HomeActivity.this);
            }

            @Override
            public void onDrawerClosed(View drawerView) {
                super.onDrawerClosed(drawerView);
                viewModel.amount(sharedPreferencesHelper.getUserId());
                viewModel.upiSetting();
                hideKeyboard(HomeActivity.this);
            }
        };
        viewBinding.drawerLayout.setDrawerListener(mActionBarDrawerToggle);
        mActionBarDrawerToggle.syncState();
        mActionBarDrawerToggle.getDrawerArrowDrawable().setColor(ContextCompat.getColor(this, R.color.colorBlack));
        DrawerLayout drawer = viewBinding.drawerLayout;
        NavigationView navigationView = viewBinding.navView;
        // Passing each menu ID as a set of Ids because each
        // menu should be considered as top level destinations.
        navigationView.setItemIconTintList(null);

        mAppBarConfiguration = new AppBarConfiguration.Builder(
                R.id.nav_home, R.id.nav_profile, R.id.nav_withdraw_fund, R.id.nav_add_fund_history, R.id.nav_withdraw_fund_history, R.id.nav_transaction_history,
                R.id.nav_paytm, R.id.nav_google_pay, R.id.nav_phone_pay, R.id.nav_market_rates, R.id.nav_help_and_guide,
                R.id.nav_add_fund, R.id.nav_change_password, R.id.nav_bank_detail)
                .setOpenableLayout(drawer)
                .build();
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        NavigationUI.setupActionBarWithNavController(this, navController, mAppBarConfiguration);
        NavigationUI.setupWithNavController(navigationView, navController);

        headerView = viewBinding.navView.getHeaderView(0);
        name = headerView.findViewById(R.id.name);
        number = headerView.findViewById(R.id.textView);
        priceAmount = viewBinding.appBarMain.toolbar.findViewById(R.id.walletAmount);
        shareOurAppTextViewButton = headerView.findViewById(R.id.shareOurAppTextViewButton);
        rateUsAppTextViewButton = headerView.findViewById(R.id.rateUsAppTextViewButton);

        // Setup Bottom Navigation
        BottomNavigationView bottomNav = viewBinding.appBarMain.bottomNavigation;
        bottomNav.setItemIconTintList(getResources().getColorStateList(R.color.bottom_nav_item_color));
        bottomNav.setSelectedItemId(R.id.nav_bottom_home);

        // Sync bottom nav selection and drawer selection when navigating
        navController.addOnDestinationChangedListener(new NavController.OnDestinationChangedListener() {
            @Override
            public void onDestinationChanged(@NonNull NavController controller, @NonNull androidx.navigation.NavDestination destination, @Nullable Bundle arguments) {
                int destId = destination.getId();
                if (destId == R.id.nav_notification) {
                    bottomNav.setVisibility(View.GONE);
                    priceAmount.setVisibility(View.GONE);
                    if (viewBinding.appBarMain.ivNotification != null) {
                        viewBinding.appBarMain.ivNotification.setVisibility(View.GONE);
                    }
                    viewBinding.drawerLayout.setDrawerLockMode(DrawerLayout.LOCK_MODE_LOCKED_CLOSED);
                    mActionBarDrawerToggle.setDrawerIndicatorEnabled(false);
                    if (getSupportActionBar() != null) {
                        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
                        getSupportActionBar().setHomeAsUpIndicator(R.drawable.ic_back_arrow);
                    }
                    mActionBarDrawerToggle.setToolbarNavigationClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            navController.navigateUp();
                        }
                    });
                } else {
                    bottomNav.setVisibility(View.VISIBLE);
                    priceAmount.setVisibility(View.VISIBLE);
                    if (viewBinding.appBarMain.ivNotification != null) {
                        viewBinding.appBarMain.ivNotification.setVisibility(View.VISIBLE);
                    }
                    viewBinding.drawerLayout.setDrawerLockMode(DrawerLayout.LOCK_MODE_UNLOCKED);
                    mActionBarDrawerToggle.setDrawerIndicatorEnabled(true);
                    mActionBarDrawerToggle.syncState();
                    mActionBarDrawerToggle.setToolbarNavigationClickListener(null);
                }

                Menu bottomMenu = bottomNav.getMenu();
                if (destId == R.id.nav_home) {
                    if (getSupportActionBar() != null) {
                        getSupportActionBar().setDisplayShowTitleEnabled(false);
                    }
                    if (viewBinding.appBarMain.ivToolbarLogo != null) {
                        viewBinding.appBarMain.ivToolbarLogo.setVisibility(View.VISIBLE);
                    }
                    bottomMenu.findItem(R.id.nav_bottom_home).setChecked(true);
                    navigationView.setCheckedItem(R.id.nav_home);
                } else {
                    if (getSupportActionBar() != null) {
                        getSupportActionBar().setDisplayShowTitleEnabled(true);
                    }
                    if (viewBinding.appBarMain.ivToolbarLogo != null) {
                        viewBinding.appBarMain.ivToolbarLogo.setVisibility(View.GONE);
                    }
                    if (destId == R.id.nav_add_fund_history) {
                        bottomMenu.findItem(R.id.nav_bottom_my_bids).setChecked(true);
                        navigationView.setCheckedItem(R.id.nav_add_fund_history);
                    } else if (destId == R.id.nav_transaction_history) {
                        bottomMenu.findItem(R.id.nav_bottom_passbook).setChecked(true);
                        navigationView.setCheckedItem(R.id.nav_transaction_history);
                    } else if (destId == R.id.nav_add_fund) {
                        bottomMenu.findItem(R.id.nav_bottom_fund).setChecked(true);
                        navigationView.setCheckedItem(R.id.nav_add_fund);
                    } else {
                        navigationView.setCheckedItem(destId);
                        for (int i = 0; i < bottomMenu.size(); i++) {
                            bottomMenu.getItem(i).setChecked(false);
                        }
                    }
                }
            }
        });

        // Intercept drawer navigation items to ensure backstack consistency with bottom nav
        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id = item.getItemId();
                if (id == R.id.nav_home) {
                    navigateToNavDestination(R.id.nav_home);
                } else if (id == R.id.nav_add_fund_history) {
                    navigateToNavDestination(R.id.nav_add_fund_history);
                } else if (id == R.id.nav_transaction_history) {
                    navigateToNavDestination(R.id.nav_transaction_history);
                } else if (id == R.id.nav_add_fund) {
                    navigateToNavDestination(R.id.nav_add_fund);
                } else {
                    NavOptions navOptions = new NavOptions.Builder()
                            .setPopUpTo(R.id.nav_home, false)
                            .setLaunchSingleTop(true)
                            .build();
                    navController.navigate(id, null, navOptions);
                }
                viewBinding.drawerLayout.closeDrawers();
                return true;
            }
        });
    }

    @Override
    protected void addTextChangedListener() {

    }

    @Override
    protected void setOnFocusChangeListener() {

    }

    @Override
    protected void observeViewModel() {
        viewModel.getHomePage();

        Observer<String> gameSettingError = new Observer<String>() {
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
        viewModel.gameSettingError().observe(this, gameSettingError);

        final Observer<Home> gameSettingSuccess = new Observer<Home>() {
            @Override
            public void onChanged(Home user) {
                driveLink = user.getdrive_link();
                marqueeText = user.getmarquee_text();
                // Store WhatsApp number for bottom nav Chat button
                if (user.getContact() != null && user.getContact().getWatsappNo() != null) {
                    whatsAppNumber = user.getContact().getWatsappNo();
                }
            }
        };
        viewModel.gameSettingSuccess().observe(this, gameSettingSuccess);

        viewModel.amount(sharedPreferencesHelper.getUserId());
        showProgressDialog();

        viewModel.upiSetting();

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
                priceAmount.setText(user.getAmount());
            }
        };
        viewModel.userWalletSuccess().observe(this, userWalletSuccessObserver);

        viewModel.fetchProfile(sharedPreferencesHelper.getUserId());
        showProgressDialog();
        Observer<String> userError = new Observer<String>() {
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
        viewModel.userError().observe(this, userError);

        final Observer<User> userSuccessObserver = new Observer<User>() {
            @Override
            public void onChanged(User user) {
                hideProgressDialog();
                sharedPreferencesHelper.setRemember(false);
                Intent intent = ActivityUtils.launchActivityWithClearBackStack(HomeActivity.this, LoginActivity.class);
                startActivity(intent);
            }
        };
        viewModel.userSuccess().observe(this, userSuccessObserver);

        Observer<String> userOtpError = new Observer<String>() {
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
        viewModel.userOtpError().observe(this, userOtpError);

        final Observer<User> userOtpSuccessObserver = new Observer<User>() {
            @Override
            public void onChanged(User user) {
                hideProgressDialog();
                name.setText(user.getName());
                number.setText(user.getMobile());

            }
        };
        viewModel.userOtpSuccess().observe(this, userOtpSuccessObserver);

        Observer<String> upiDataError = new Observer<String>() {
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
        viewModel.upiDataError().observe(this, upiDataError);

        final Observer<Home> upiDataSuccessObserver = new Observer<Home>() {
            @Override
            public void onChanged(Home user) {
                hideProgressDialog();
                sharedPreferencesHelper.setMerchantId(user.getMerchant_id());
                sharedPreferencesHelper.setMerchantName(user.getMarchant_name());
            }
        };
        viewModel.upiDataSuccess().observe(this, upiDataSuccessObserver);
    }

    @Override
    protected void setOnClickListener() {
        TextView logoutTextViewButton = viewBinding.navView.findViewById(R.id.logoutTextViewButton);
        logoutTextViewButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                alertDialogConfirmDelete(HomeActivity.this);

            }
        });

        priceAmount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(HomeActivity.this, AddFundsActivity.class);
                startActivity(intent);
            }
        });

        if (viewBinding.appBarMain.ivNotification != null) {
            viewBinding.appBarMain.ivNotification.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    NavController navController = Navigation.findNavController(HomeActivity.this, R.id.nav_host_fragment_content_main);
                    if (navController.getCurrentDestination() != null && navController.getCurrentDestination().getId() == R.id.nav_notification) {
                        return;
                    }
                    NavOptions navOptions = new NavOptions.Builder()
                            .setLaunchSingleTop(true)
                            .build();
                    navController.navigate(R.id.nav_notification, null, navOptions);
                }
            });
        }
/*
        viewBinding.navView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                switch (item.getItemId()){
                    case R.id.share_our_app:
                        int applicationNameId = getApplicationInfo().labelRes;
                        final String appPackageName = getPackageName();
                        Intent intent = new Intent(Intent.ACTION_SEND);
                        intent.setType("text/plain");
                        intent.putExtra(Intent.EXTRA_SUBJECT, getString(applicationNameId));
                        String text = getResources().getString(R.string.app_name);
                        String link = "https://play.google.com/store/apps/details?id=" + appPackageName;
                        intent.putExtra(Intent.EXTRA_TEXT, text + " " + link);
                        startActivity(Intent.createChooser(intent, "Share Link : "));
                        Log.e("","appPackageName"+appPackageName);
                        Log.e("","applicationNameId"+applicationNameId);
                        break;
                    default:
                        break;
                }
                viewBinding.drawerLayout.closeDrawer(GravityCompat.START);
                return true;
            }
        });
*/

        shareOurAppTextViewButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int applicationNameId = getApplicationInfo().labelRes;
                final String appPackageName = getPackageName();
                Intent intent = new Intent(Intent.ACTION_SEND);
                intent.setType("text/plain");
                intent.putExtra(Intent.EXTRA_SUBJECT, getString(applicationNameId));
                //String text = getResources().getString(R.string.app_name);
                //String link = "https://play.google.com/store/apps/details?id=" + appPackageName;
                //intent.putExtra(Intent.EXTRA_TEXT, text + " " + link);
                intent.putExtra(Intent.EXTRA_TEXT, driveLink);
                startActivity(Intent.createChooser(intent, ""));
            }
        });
        rateUsAppTextViewButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final String appPackageName = getPackageName();
                try {
                    startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=" + appPackageName)));
                } catch (android.content.ActivityNotFoundException anfe) {
                    startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("http://play.google.com/store/apps/details?id=" + appPackageName)));
                }
            }
        });

        // Bottom Navigation click handler
        viewBinding.appBarMain.bottomNavigation.setOnItemSelectedListener(new BottomNavigationView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int itemId = item.getItemId();
                if (itemId == R.id.nav_bottom_home) {
                    navigateToNavDestination(R.id.nav_home);
                    return true;
                } else if (itemId == R.id.nav_bottom_my_bids) {
                    navigateToNavDestination(R.id.nav_add_fund_history);
                    return true;
                } else if (itemId == R.id.nav_bottom_passbook) {
                    navigateToNavDestination(R.id.nav_transaction_history);
                    return true;
                } else if (itemId == R.id.nav_bottom_fund) {
                    navigateToNavDestination(R.id.nav_add_fund);
                    return true;
                } else if (itemId == R.id.nav_bottom_chat) {
                    // Open WhatsApp without changing bottom nav selection
                    String url = "https://api.whatsapp.com/send?phone=" + whatsAppNumber;
                    Intent i = new Intent(Intent.ACTION_VIEW);
                    i.setData(Uri.parse(url));
                    startActivity(i);
                    return false;
                }
                return false;
            }
        });

    }

    private void navigateToNavDestination(int destinationId) {
        NavController navController = Navigation.findNavController(HomeActivity.this, R.id.nav_host_fragment_content_main);
        if (navController.getCurrentDestination() != null && navController.getCurrentDestination().getId() == destinationId) {
            return;
        }
        if (destinationId == R.id.nav_home) {
            if (!navController.popBackStack(R.id.nav_home, false)) {
                navController.navigate(R.id.nav_home);
            }
        } else {
            NavOptions navOptions = new NavOptions.Builder()
                    .setPopUpTo(R.id.nav_home, false)
                    .setLaunchSingleTop(true)
                    .build();
            navController.navigate(destinationId, null, navOptions);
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

   /* @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.main, menu);
        return true;
    }*/

    @Override
    public boolean onSupportNavigateUp() {
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        return NavigationUI.navigateUp(navController, mAppBarConfiguration)
                || super.onSupportNavigateUp();
    }

    public void hideAppBar() {
        if (getSupportActionBar() != null)
            getSupportActionBar().hide();
    }

    public void showAppBar() {
        if (getSupportActionBar() != null)
            getSupportActionBar().show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        viewModel.fetchProfile(sharedPreferencesHelper.getUserId());
        viewModel.amount(sharedPreferencesHelper.getUserId());
        viewModel.upiSetting();
        showProgressDialog();
        checkAndRequestNotificationPermission();
    }

    private void checkAndRequestNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED) {
                if (notificationSettingsDialog != null && notificationSettingsDialog.isShowing()) {
                    notificationSettingsDialog.dismiss();
                }
                return;
            }

            if (sharedPreferencesHelper.getHasRequestedNotificationPermission()) {
                showNotificationSettingsDialog();
            } else {
                sharedPreferencesHelper.setHasRequestedNotificationPermission(true);
                requestNotificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS);
            }
        }
    }

    private void showNotificationSettingsDialog() {
        if (isNotificationDialogDismissed) {
            return;
        }
        if (notificationSettingsDialog != null && notificationSettingsDialog.isShowing()) {
            return;
        }

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getString(R.string.app_name));
        builder.setMessage("Notifications are important so,\nPlease enable notification permissions in Settings.");

        builder.setPositiveButton("Settings", (dialog, which) -> {
            dialog.dismiss();
            openNotificationSettings();
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> {
            dialog.dismiss();
            isNotificationDialogDismissed = true;
        });

        notificationSettingsDialog = builder.create();
        notificationSettingsDialog.setCancelable(false);
        notificationSettingsDialog.setCanceledOnTouchOutside(false);
        notificationSettingsDialog.show();

        notificationSettingsDialog.getButton(AlertDialog.BUTTON_POSITIVE)
                .setTextColor(ContextCompat.getColor(this, R.color.home_brown_color2));

        notificationSettingsDialog.getButton(AlertDialog.BUTTON_NEGATIVE)
                .setTextColor(ContextCompat.getColor(this, R.color.colorBlack));
    }

    private void openNotificationSettings() {
        Intent intent = new Intent();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            intent.setAction(Settings.ACTION_APP_NOTIFICATION_SETTINGS);
            intent.putExtra(Settings.EXTRA_APP_PACKAGE, getPackageName());
        } else {
            intent.setAction(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
            intent.setData(Uri.fromParts("package", getPackageName(), null));
        }
        try {
            startActivity(intent);
        } catch (Exception e) {
            Intent fallbackIntent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
            fallbackIntent.setData(Uri.fromParts("package", getPackageName(), null));
            startActivity(fallbackIntent);
        }
    }

    public void setWalletAmount(String amount) {
        viewBinding.appBarMain.walletAmount.setText(amount);
        Log.e("", "HomeActivity" + amount);
    }

    public void setWalletVisibility(boolean check) {
        if (check) {
            viewBinding.appBarMain.walletAmount.setVisibility(View.GONE);
        } else {
            viewBinding.appBarMain.walletAmount.setVisibility(View.VISIBLE);
        }
    }


    public void setDrawerItemVisibility(boolean check) {
        Menu naveMenu = viewBinding.navView.getMenu();
        if (check) {
            naveMenu.findItem(R.id.nav_add_fund).setVisible(false);
            naveMenu.findItem(R.id.nav_withdraw_fund).setVisible(false);
            naveMenu.findItem(R.id.nav_add_fund_history).setVisible(false);
            naveMenu.findItem(R.id.nav_withdraw_fund_history).setVisible(false);
            naveMenu.findItem(R.id.nav_transaction_history).setVisible(false);
            naveMenu.findItem(R.id.nav_paytm).setVisible(false);
            naveMenu.findItem(R.id.nav_google_pay).setVisible(false);
            naveMenu.findItem(R.id.nav_phone_pay).setVisible(false);
            naveMenu.findItem(R.id.nav_bank_detail).setVisible(false);
        } else {
            naveMenu.findItem(R.id.nav_add_fund).setVisible(true);
            naveMenu.findItem(R.id.nav_withdraw_fund).setVisible(true);
            naveMenu.findItem(R.id.nav_add_fund_history).setVisible(true);
            naveMenu.findItem(R.id.nav_withdraw_fund_history).setVisible(true);
            naveMenu.findItem(R.id.nav_transaction_history).setVisible(true);
            naveMenu.findItem(R.id.nav_paytm).setVisible(true);
            naveMenu.findItem(R.id.nav_google_pay).setVisible(true);
            naveMenu.findItem(R.id.nav_phone_pay).setVisible(true);
            naveMenu.findItem(R.id.nav_bank_detail).setVisible(true);
        }

    }


    private void alertDialogConfirmDelete(Activity activity) {
        AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(activity);

        alertDialogBuilder.setIcon(R.drawable.ic_black_question_mark);
        alertDialogBuilder.setTitle("Confirm Delete");

        alertDialogBuilder.setMessage("Are you sure you want Logout");

        alertDialogBuilder.setNegativeButton("NO", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        });

        alertDialogBuilder.setPositiveButton("YES", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
                viewModel.logout(sharedPreferencesHelper.getUserId());
                showProgressDialog();
            }
        });

        AlertDialog alertDialog = alertDialogBuilder.create();
        alertDialog.setCancelable(false);
        alertDialog.setCanceledOnTouchOutside(false);
        alertDialog.show();

        Button positiveButton = alertDialog.getButton(AlertDialog.BUTTON_POSITIVE);
        Button negativeButton = alertDialog.getButton(AlertDialog.BUTTON_NEGATIVE);

        positiveButton.setTextColor(Color.parseColor("#FFFFFF"));
        positiveButton.setBackgroundColor(Color.parseColor("#000000"));

        negativeButton.setTextColor(Color.parseColor("#FFFFFF"));
        negativeButton.setBackgroundColor(Color.parseColor("#000000"));

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );

        params.setMargins(20, 0, 0, 0);
        positiveButton.setLayoutParams(params);
    }


    public static void hideKeyboard(Activity activity) {
        InputMethodManager imm = (InputMethodManager) activity.getSystemService(Activity.INPUT_METHOD_SERVICE);
        //Find the currently focused view, so we can grab the correct window token from it.
        View view = activity.getCurrentFocus();
        //If no view currently has focus, create a new one, just so we can grab a window token from it
        if (view == null) {
            view = new View(activity);
        }
        imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

}