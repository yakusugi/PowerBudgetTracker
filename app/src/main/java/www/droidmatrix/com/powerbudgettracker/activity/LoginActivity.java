package www.droidmatrix.com.powerbudgettracker.activity;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import www.droidmatrix.com.powerbudgettracker.R;
import www.droidmatrix.com.powerbudgettracker.dto.BudgetTrackerUserDto;
import www.droidmatrix.com.powerbudgettracker.util.LoginCallback;
import www.droidmatrix.com.powerbudgettracker.util.SharedPreferencesManager;
import www.droidmatrix.com.powerbudgettracker.viewmodel.BudgetTrackerUserViewModel;

public class LoginActivity extends AppCompatActivity {

    EditText enterEmail;
    EditText enterPassword;
    ImageButton loginButton;

    BudgetTrackerUserDto budgetTrackerUserDto;

    BudgetTrackerUserViewModel budgetTrackerUserViewModel;

    Intent intent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        enterEmail = (EditText) findViewById(R.id.tv_username_input);
        enterPassword = (EditText) findViewById(R.id.tv_password_input);
        loginButton = (ImageButton) findViewById(R.id.ib_login_btn);

        budgetTrackerUserViewModel = new ViewModelProvider.AndroidViewModelFactory(LoginActivity.this.getApplication()).create(BudgetTrackerUserViewModel.class);

        if (enterEmail != null && enterPassword != null) {
            enterEmail.setError("Email cannot be empty");
            enterPassword.setError("Password cannot be empty");
        }

        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Log.d("LOGIN_TAG", "Login button clicked");

                String email = enterEmail.getText().toString();
                String password = enterPassword.getText().toString();

                Log.d("LOGIN_TAG", "Email: " + email + ", Password: " + password);

                budgetTrackerUserDto = new BudgetTrackerUserDto(email, password);

                budgetTrackerUserViewModel.login(budgetTrackerUserDto, new LoginCallback() {
                    @Override
                    public void onSuccess() {
                        Log.d("LOGIN_TAG", "Login successful");
                        Toast.makeText(LoginActivity.this, "Login successful", Toast.LENGTH_SHORT).show();

                        //Share and contain user email info
                        SharedPreferences sharedPref = getSharedPreferences("MyAppPrefs", Context.MODE_PRIVATE);
                        SharedPreferences.Editor editor = sharedPref.edit();
                        editor.putString("user_email", email);
                        SharedPreferencesManager.saveUserEmail(LoginActivity.this, email);
                        editor.apply();

                        // Navigate to another activity if needed
                        intent = new Intent(view.getContext(), MainContainerActivity.class);
                        startActivity(intent);
//                        replaceFragment(new MyqlDashboardFragment());
                    }

                    @Override
                    public void onFailure(String errorMessage) {
                        Log.d("LOGIN_TAG", "Login failed: " + errorMessage);
                        Toast.makeText(LoginActivity.this, "Login failed: " + errorMessage, Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });

    }
}