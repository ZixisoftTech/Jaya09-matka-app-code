package com.rkkalyan.app.ui.home.fragment.profile.view;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.Toast;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AlertDialog;
import androidx.lifecycle.Observer;
import androidx.multidex.BuildConfig;

import com.library.utilities.ImageAndVideoUtils;
import com.library.utilities.ImplicitIntentUtils;
import com.library.utilities.ValidationUtils;
import com.library.utilities.file.FileProviderUtils;
import com.library.utilities.file.MediaFileUtils;
import com.library.utilities.file.RealPathUtils;
import com.library.utilities.file.SharedFileUtils;
import com.library.utilities.file.StorageUtils;
import com.library.utilities.permissionutils.ManagePermission;
import com.library.utilities.permissionutils.PermissionDialog;
import com.library.utilities.permissionutils.PermissionName;
import com.rkkalyan.app.R;
import com.rkkalyan.app.data.local.sharedpreferences.SharedPreferencesHelper;
import com.rkkalyan.app.data.remote.RequestUtils;
import com.rkkalyan.app.data.remote.glide.GlideImageLoader;
import com.rkkalyan.app.data.remote.glide.GlideImageLoadingListener;
import com.rkkalyan.app.databinding.FragmentProfileBinding;
import com.rkkalyan.app.model.User;
import com.rkkalyan.app.ui.AppConstants;
import com.rkkalyan.app.ui.base.BaseFragment;
import com.rkkalyan.app.ui.home.fragment.profile.viewmodel.ProfileViewModel;

import java.io.File;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

@AndroidEntryPoint
public class ProfileFragment extends BaseFragment<FragmentProfileBinding> {
    ProfileViewModel viewModel;
    @Inject
    SharedPreferencesHelper sharedPreferencesHelper;
    private String profilePictureRealPath = "Path";
    private static final int MULTIPLE_PERMISSION_REQUEST_CODE = 1001;
    public static final String[] MULTIPLE_PERMISSIONS =
            {
                    PermissionName.READ_EXTERNAL_STORAGE,
                    PermissionName.WRITE_EXTERNAL_STORAGE,
                    PermissionName.CAMERA
            };

    private ManagePermission managePermission;
    private Uri profilePictureUri;


    @Override
    protected FragmentProfileBinding getViewBinding() {
        return FragmentProfileBinding.inflate(getLayoutInflater());
    }

    @Override
    protected void initializeViewModel() {
        viewModel = createViewModel(ProfileViewModel.class);
    }

    @Override
    protected void initializeToolBar() {

    }

    @Override
    protected void initializeObject() {
        managePermission = new ManagePermission(getActivity());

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
                    Log.e("", "userErrorObserver" + getString(R.string.something_went_wrong_please_try_again));
                } else {
                    Log.e("", "userErrorObserver" + error);
                }
            }
        };
        viewModel.userError().observe(this, userError);

        final Observer<User> userSuccessObserver = new Observer<User>() {
            @Override
            public void onChanged(User user) {
                hideProgressDialog();
                viewModel.fetchProfile(sharedPreferencesHelper.getUserId());
                showProgressDialog();
            }
        };
        viewModel.userSuccess().observe(this, userSuccessObserver);

        viewModel.fetchProfile(sharedPreferencesHelper.getUserId());
        showProgressDialog();

        Observer<String> userOtpError = new Observer<String>() {
            @Override
            public void onChanged(@Nullable String error) {
                hideProgressDialog();
                if (error == null) {
                    Log.e("", "userOtpErrorObserver" + getString(R.string.something_went_wrong_please_try_again));
                } else {
                    Log.e("", "userOtpErrorObserver" + error);
                }
            }
        };
        viewModel.userOtpError().observe(this, userOtpError);

        final Observer<User> userOtpSuccessObserver = new Observer<User>() {
            @Override
            public void onChanged(User user) {
                hideProgressDialog();
                sharedPreferencesHelper.setPicture(user.getImage());
                viewBinding.userNameTextInputEditText.setText(user.getName());
                viewBinding.emailTextInputEditText.setText(user.getMobile());

                Log.e("image", "" + user.getImage());
                Log.e("imagePath", "" + AppConstants.APIPath.IMAGE_BASE_URL + user.getImage());
                GlideImageLoader.load(
                        getContext(),
                        AppConstants.APIPath.IMAGE_BASE_URL + user.getImage(),
                        R.drawable.ic_user_profile,
                        R.drawable.ic_user_profile,
                        viewBinding.profilePictureCircleImageView,
                        new GlideImageLoadingListener() {
                            @Override
                            public void imageLoadSuccess() {
                            }

                            @Override
                            public void imageLoadError() {
                            }
                        });
            }
        };
        viewModel.userOtpSuccess().observe(this, userOtpSuccessObserver);
    }

    @Override
    protected void setOnClickListener() {
        viewBinding.imageFromFloatingActionButton.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.M)
            @Override
            public void onClick(View v) {
                if (managePermission.hasPermission(MULTIPLE_PERMISSIONS)) {
                    Log.e("TAG", "permission already granted");
                    showPictureDialog(getActivity());
                } else {
                    Log.e("TAG", "permission is not granted, request for permission");
                    requestPermissions(
                            MULTIPLE_PERMISSIONS,
                            MULTIPLE_PERMISSION_REQUEST_CODE);
                }
            }
        });

        viewBinding.updateMaterialButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                hideKeyboard();

                String FirstName = viewBinding.userNameTextInputEditText.getText().toString();

                String phoneNumber = viewBinding.emailTextInputEditText.getText().toString();

                if (loginRegisterValidation(phoneNumber, FirstName)) {
                    RequestBody userIdRequestBody = RequestUtils.createRequestBodyForString(String.valueOf(sharedPreferencesHelper.getUserId()));

                    MultipartBody.Part profilePic;
                    if (profilePictureRealPath.equals("Path")) {
                        profilePic = null;
                    } else {
                        profilePic = RequestUtils.createMultipartBody("image", profilePictureRealPath);
                    }

                    RequestBody nameRequestBody = RequestUtils.createRequestBodyForString(FirstName);
                    RequestBody phoneNumberRequestBody = RequestUtils.createRequestBodyForString(phoneNumber);
                    Log.e("UpdateProfilePic//", "" + profilePic);
                    viewModel.updateProfile(userIdRequestBody, nameRequestBody, phoneNumberRequestBody, profilePic);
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


    @RequiresApi(api = Build.VERSION_CODES.M)
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        switch (requestCode) {
            case MULTIPLE_PERMISSION_REQUEST_CODE:
                if (grantResults.length > 0) {
                    for (int i = 0; i < grantResults.length; i++) {
                        if (grantResults[i] != PackageManager.PERMISSION_GRANTED) {
                            String permission = permissions[i];

                            if (permission.equalsIgnoreCase(PermissionName.READ_EXTERNAL_STORAGE)) {
                                boolean showRationale = managePermission.shouldShowRequestPermissionRationale(permission);
                                if (showRationale) {
                                    Log.e("TAG", "READ_EXTERNAL_STORAGE permission denied");
                                    requestPermissions(
                                            MULTIPLE_PERMISSIONS,
                                            MULTIPLE_PERMISSION_REQUEST_CODE);
                                    return;
                                } else {
                                    Log.e("TAG", "READ_EXTERNAL_STORAGE denied and don't ask for it again");
                                    PermissionDialog.permissionDeniedWithNeverAskAgain(
                                            getActivity(),
                                            com.library.utilities.R.drawable.permission_ic_storage,
                                            "Storage Permission",
                                            "Kindly allow Storage Permission from Settings, without this permission the app is unable to provide upload image feature. Please turn on permissions at [Setting] -> [Permissions]",
                                            permission,
                                            permissionFromSettingActivityResultLauncher);
                                    return;
                                }
                            }

                            if (permission.equalsIgnoreCase(PermissionName.WRITE_EXTERNAL_STORAGE)) {
                                boolean showRationale = managePermission.shouldShowRequestPermissionRationale(permission);
                                if (showRationale) {
                                    Log.e("TAG", "WRITE_EXTERNAL_STORAGE permission denied");
                                    requestPermissions(
                                            MULTIPLE_PERMISSIONS,
                                            MULTIPLE_PERMISSION_REQUEST_CODE);
                                    return;
                                } else {
                                    Log.e("TAG", "WRITE_EXTERNAL_STORAGE denied and don't ask for it again");
                                    PermissionDialog.permissionDeniedWithNeverAskAgain(
                                            getActivity(),
                                            com.library.utilities.R.drawable.permission_ic_storage,
                                            "Storage Permission",
                                            "Kindly allow Storage Permission from Settings, without this permission the app is unable to provide upload image feature. Please turn on permissions at [Setting] -> [Permissions]",
                                            permission,
                                            permissionFromSettingActivityResultLauncher);
                                    return;
                                }
                            }

                            if (permission.equalsIgnoreCase(PermissionName.CAMERA)) {
                                boolean showRationale = managePermission.shouldShowRequestPermissionRationale(permission);
                                if (showRationale) {
                                    Log.e("TAG", "CAMERA permission denied");
                                    requestPermissions(
                                            MULTIPLE_PERMISSIONS,
                                            MULTIPLE_PERMISSION_REQUEST_CODE);
                                    return;
                                } else {
                                    Log.e("TAG", "CAMERA permission denied and don't ask for it again");
                                    PermissionDialog.permissionDeniedWithNeverAskAgain(
                                            getActivity(),
                                            com.library.utilities.R.drawable.permission_ic_camera,
                                            "Camera Permission",
                                            "Kindly allow Camera Permission from Settings, without this permission the app is unable to provide photo capture feature. Please turn on permissions at [Setting] -> [Permissions]",
                                            permission,
                                            permissionFromSettingActivityResultLauncher);
                                    return;
                                }
                            }
                        }
                    }
                    Log.e("TAG", "all permission granted, do the task");
                    showPictureDialog(getActivity());
                } else {
                    Log.e("TAG", "Unknown Error");
                }
                break;
            default:
                throw new RuntimeException("unhandled permissions request code: " + requestCode);
        }
    }

    private void showPictureDialog(Activity activity) {
        AlertDialog.Builder option = new AlertDialog.Builder(activity);
        option.setTitle("Select Action");
        String[] pictureDialogItems = {
                "Select photo from gallery",
                "Capture photo from camera",
                "Cancel"
        };

        option.setItems(pictureDialogItems,
                new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        switch (which) {
                            case 0:
                                Intent selectImageIntent = ImplicitIntentUtils.actionPickIntent(1);
                                selectImageActivityResultLauncher.launch(selectImageIntent);
                                break;
                            case 1:
                                String customDirectoryName = AppConstants.AppConfig.APP_NAME;
                                String fileName = MediaFileUtils.getRandomFileName(1);
                                String extension = "jpg";

                                Intent captureImageIntent = createUri(customDirectoryName, fileName, extension);
                                captureImageActivityResultLauncher.launch(captureImageIntent);
                                break;
                            case 2:
                                dialog.dismiss();
                                break;
                        }
                    }
                });
        option.show();
    }

    private Intent createUri(String customDirectoryName, String fileName, String extension) {
        if (StorageUtils.isExternalStorageAvailableAndWriteable()) {
            File directory = SharedFileUtils.createDirectory(getActivity(), customDirectoryName);
            File mediaFile = SharedFileUtils.createFile(directory, extension, fileName);
            assert mediaFile != null;
            profilePictureRealPath = mediaFile.getAbsolutePath();
            profilePictureUri = FileProviderUtils.getFileUri(getActivity(), mediaFile, BuildConfig.APPLICATION_ID);
        }
        return ImageAndVideoUtils.cameraIntent(1, profilePictureUri, getActivity());
    }

    ActivityResultLauncher<Intent> permissionFromSettingActivityResultLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>() {
                @RequiresApi(api = Build.VERSION_CODES.M)
                @Override
                public void onActivityResult(ActivityResult result) {
                    int resultCode = result.getResultCode();
                    if (result.getResultCode() == Activity.RESULT_OK) {
                        if (managePermission.hasPermission(MULTIPLE_PERMISSIONS)) {
                            Log.e("TAG", "permission granted from settings");
                            showPictureDialog(getActivity());
                        } else {
                            Log.e("TAG", "permission is not granted, request for permission, from settings");
                            requestPermissions(
                                    MULTIPLE_PERMISSIONS,
                                    MULTIPLE_PERMISSION_REQUEST_CODE);
                        }
                    } else if (resultCode == Activity.RESULT_CANCELED) {
                        Toast.makeText(getActivity(), "User cancelled permission from settings", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(getActivity(), "Sorry! Failed to provider permission from settings", Toast.LENGTH_SHORT).show();
                    }
                }
            });

    ActivityResultLauncher<Intent> selectImageActivityResultLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult result) {
                    int resultCode = result.getResultCode();
                    if (result.getResultCode() == Activity.RESULT_OK) {
                        Intent data = result.getData();
                        if (data != null) {
                            profilePictureUri = data.getData();
                            if (profilePictureUri != null) {
                                profilePictureRealPath = RealPathUtils.getRealPath(getActivity(), profilePictureUri);
                                viewBinding.profilePictureCircleImageView.setImageURI(profilePictureUri);
                            }
                        }
                    } else if (resultCode == Activity.RESULT_CANCELED) {
                        Toast.makeText(getActivity(), "User cancelled select image", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(getActivity(), "Sorry! Failed to select image", Toast.LENGTH_SHORT).show();
                    }
                }
            });

    ActivityResultLauncher<Intent> captureImageActivityResultLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult result) {
                    int resultCode = result.getResultCode();
                    if (result.getResultCode() == Activity.RESULT_OK) {
                        viewBinding.profilePictureCircleImageView.setImageURI(profilePictureUri);
                    } else if (resultCode == Activity.RESULT_CANCELED) {
                        if (android.os.Build.VERSION.SDK_INT >= 29) {
                            ContentResolver contentResolver = getActivity().getContentResolver();
                            ContentValues updateContentValue = new ContentValues();
                            updateContentValue.put(MediaStore.Images.Media.IS_PENDING, true);
                            contentResolver.update(profilePictureUri, updateContentValue, null, null);
                        }
                        Toast.makeText(getActivity(), "User cancelled select image", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(getActivity(), "Sorry! Failed to select image", Toast.LENGTH_SHORT).show();
                    }
                }
            });

    private boolean loginRegisterValidation(String phoneNumber, String password) {
        boolean isValid = true;
        int phoneValidCode = ValidationUtils.isPhoneNumberValid(phoneNumber);

        if (phoneValidCode > 0) {
            if (phoneValidCode == 1) {
                viewBinding.emailTextInputLayout.setErrorEnabled(true);
                viewBinding.emailTextInputLayout.setError(getString(R.string.login_register_error_phone_number_one));
                isValid = false;
            } else if (phoneValidCode == 2) {
                viewBinding.emailTextInputLayout.setErrorEnabled(true);
                viewBinding.emailTextInputLayout.setError(getString(R.string.login_register_error_phone_number_two));
                isValid = false;
            } else {
                viewBinding.emailTextInputLayout.setErrorEnabled(false);
                viewBinding.emailTextInputLayout.setError("");
            }
        }

        if (password.equalsIgnoreCase("")) {
            viewBinding.userNameTextInputLayout.setErrorEnabled(true);
            viewBinding.userNameTextInputLayout.setError(getString(R.string.login_register_error_phone_number_one));
        } else {
            viewBinding.userNameTextInputLayout.setErrorEnabled(false);
            viewBinding.userNameTextInputLayout.setError("");
        }
        return isValid;
    }

}