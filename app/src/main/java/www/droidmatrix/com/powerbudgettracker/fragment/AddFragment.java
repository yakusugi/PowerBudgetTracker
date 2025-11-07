package www.droidmatrix.com.powerbudgettracker.fragment;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import www.droidmatrix.com.powerbudgettracker.R;
import www.droidmatrix.com.powerbudgettracker.activity.CameraCaptureActivity;
import www.droidmatrix.com.powerbudgettracker.dto.BudgetTrackerSpendingDto;
import www.droidmatrix.com.powerbudgettracker.modal.DrumrollPickerFragment;
import www.droidmatrix.com.powerbudgettracker.util.CameraPermissionControl;
import www.droidmatrix.com.powerbudgettracker.util.DrumrollConstants;
import www.droidmatrix.com.powerbudgettracker.util.SpendingInsertCallback;
import www.droidmatrix.com.powerbudgettracker.viewmodel.BudgetTrackerSpendingViewModel;

public class AddFragment extends Fragment implements DrumrollPickerFragment.OnCategorySelectedListener {

    EditText enterDate;
    EditText enterStoreName;
    EditText enterProductName;
    EditText enterProductType;
    EditText enterVatRate;
    EditText enterPrice;
    EditText enterNotes;
    EditText enterCurrencyCode;
    EditText enterQuantity;
    RadioGroup radioGroup;
    ImageButton addButton;
    ImageButton deleteButton;
    ImageButton updateButton;
    double vatRate;
    boolean spdBool = false;
    boolean isProductTypeSelected = false;
    boolean isCurrencyCodeSelected = false;
    BudgetTrackerSpendingViewModel budgetTrackerSpendingViewModel;
    private String capturedImageUri;
    private static final int REQUEST_CAMERA_CAPTURE = 2002;

    public AddFragment() {
        // Required empty public constructor
    }



    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {

        }
    }

    @Override
    public void onCategorySelected(String selectedCategory, String dialogType) {
        if ("PRODUCT_TYPE".equals(dialogType)) {
            enterProductType.setText(selectedCategory);
            isProductTypeSelected = false;
        } else if ("CURRENCY_CODE".equals(dialogType)) {
            enterCurrencyCode.setText(selectedCategory);
            isCurrencyCodeSelected = false;
        }
    }

    @Override
    public void onCategorySelected(String selectedCategory) {
        // Not used in your current flow. You can leave it empty or delegate if needed.
        // onCategorySelected(selectedCategory, /* some dialogType */);
    }

    @SuppressLint("MissingInflatedId")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_add, container, false);
        enterDate = (EditText) view.findViewById(R.id.add_date_name);
        enterStoreName = (EditText) view.findViewById(R.id.add_store_name);
        enterProductName = (EditText) view.findViewById(R.id.add_product_name);
        enterProductType = (EditText) view.findViewById(R.id.add_product_type);
        enterVatRate = (EditText) view.findViewById(R.id.add_vat_rate);
        enterPrice = (EditText) view.findViewById(R.id.add_price);
        enterNotes = (EditText) view.findViewById(R.id.add_note_name);
        radioGroup = (RadioGroup) view.findViewById(R.id.add_radio_group);
        enterCurrencyCode = (EditText) view.findViewById(R.id.add_currency_code);
        enterQuantity = (EditText) view.findViewById(R.id.add_quantity);
        addButton = (ImageButton) view.findViewById(R.id.add_btn);
        deleteButton = (ImageButton) view.findViewById(R.id.delete_btn);
        updateButton = (ImageButton) view.findViewById(R.id.update_btn);

        addButton.setOnClickListener(buttonClickListener);
        deleteButton.setOnClickListener(buttonClickListener);
        updateButton.setOnClickListener(buttonClickListener);

        budgetTrackerSpendingViewModel = new ViewModelProvider(requireActivity()).get(BudgetTrackerSpendingViewModel.class);

        Calendar calendar = Calendar.getInstance();
        final int year = calendar.get(Calendar.YEAR);
        final int month = calendar.get(Calendar.MONTH);
        final int day = calendar.get(Calendar.DAY_OF_MONTH);


        enterDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                DatePickerDialog datePickerDialog = new DatePickerDialog(
                        getActivity(), new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker datePicker, int year, int month, int dayOfMonth) {
                        month = month + 1;
                        String date = year + "-" + month + "-" + dayOfMonth;
                        enterDate.setText(date);
                    }
                }, year, month, day);
                datePickerDialog.show();
            }
        });

        enterProductType.setOnClickListener(v -> {
            isProductTypeSelected = true;
            DrumrollPickerFragment dialogFragment = DrumrollPickerFragment.newInstance(DrumrollConstants.LIST_KEY_MYSQL_SPENDING, "PRODUCT_TYPE");
            dialogFragment.setOnCategorySelectedListener(this);
            dialogFragment.show(getParentFragmentManager(), "SpendingTypeDialogFragment");
        });
        isProductTypeSelected = false;

        enterCurrencyCode.setOnClickListener(v -> {
            isCurrencyCodeSelected = true;
            DrumrollPickerFragment dialogFragment = DrumrollPickerFragment.newInstance(DrumrollConstants.LIST_KEY_MYSQL_CURRENCY, "CURRENCY_CODE");
            dialogFragment.setOnCategorySelectedListener(this);
            dialogFragment.show(getParentFragmentManager(), "SpendingTypeDialogFragment");
        });
        isCurrencyCodeSelected = false;

        return view;
    }



    private final View.OnClickListener buttonClickListener = new View.OnClickListener() {
        @Override public void onClick(View view) {
            int id = view.getId();
            if (id == R.id.add_btn) {
                handleSaveButtonClick();
            } else if (id == R.id.update_btn) {
                // handleUpdateButtonClick();
            } else if (id == R.id.delete_btn) {
                // handleDeleteButtonClick();
            }
        }
    };




    private void handleSaveButtonClick() {
        // Get the date string from the EditText
        String dateString = enterDate.getText().toString();

        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

        Date date = null;
        try {
            // Parse the date string into a Date object
            date = dateFormat.parse(dateString);
        } catch (ParseException e) {
            e.printStackTrace();
            // Show an error message to the user if parsing fails
            Toast.makeText(getActivity(), "Invalid date format", Toast.LENGTH_SHORT).show();
            return;
        }

//        date = (Date) enterDate.getText();
        String storeName = enterStoreName.getText().toString();
        String productName = enterProductName.getText().toString();
        String productType = enterProductType.getText().toString();
        double price = Double.parseDouble(enterPrice.getText().toString());
        double vatRate = radioGroup.getCheckedRadioButtonId() == R.id.mysql_vat_no ? 0.0 : Double.parseDouble(enterVatRate.getText().toString());
        String notes = enterNotes.getText().toString();
        String currencyCode = enterCurrencyCode.getText().toString();
        int quantity = Integer.parseInt(enterQuantity.getText().toString());

//        BudgetTrackerMysqlSpendingDto budgetTrackerMysqlSpendingDto = new BudgetTrackerMysqlSpendingDto(date, storeName, productName, productType, price, vatRate, notes, currencyCode, quantity);
        BudgetTrackerSpendingDto budgetTrackerMysqlSpendingDto = new BudgetTrackerSpendingDto(
                date, storeName, productName, productType, price, vatRate, notes, currencyCode, quantity, capturedImageUri
        );


        budgetTrackerSpendingViewModel.insertIntoDataBase(budgetTrackerMysqlSpendingDto, new SpendingInsertCallback() {
            @Override
            public void onSuccess(List<BudgetTrackerSpendingDto> spendingInsertList) {
                Toast.makeText(getContext(), "Successfully added", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onError(String error) {
                Toast.makeText(getContext(), "failed to add", Toast.LENGTH_SHORT).show();
            }
        });

        Toast.makeText(getActivity(), "Saved Successfully", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        boolean granted = CameraPermissionControl.handlePermissionResult(requestCode, grantResults, getContext());

        if (granted) {
            // Launch the camera activity here
            launchCameraActivity();
        }
    }

    private void launchCameraActivity() {
        Intent intent = new Intent(getActivity(), CameraCaptureActivity.class);
        startActivityForResult(intent, REQUEST_CAMERA_CAPTURE);
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_CAMERA_CAPTURE && resultCode == Activity.RESULT_OK && data != null) {
            String uriString = data.getStringExtra("capturedImageUri");
            if (uriString != null) {
                Toast.makeText(getContext(), "Photo captured successfully", Toast.LENGTH_SHORT).show();
                // Save the URI as a member variable or in a hidden field
                capturedImageUri = uriString;
            }
        }
    }
}