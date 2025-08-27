package www.droidmatrix.com.powerbudgettracker.activity;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import www.droidmatrix.com.powerbudgettracker.R;
import www.droidmatrix.com.powerbudgettracker.fragment.AddFragment;
import www.droidmatrix.com.powerbudgettracker.fragment.DashFragment;
import www.droidmatrix.com.powerbudgettracker.fragment.MenuFragment;
import www.droidmatrix.com.powerbudgettracker.fragment.SearchFragment;
import www.droidmatrix.com.powerbudgettracker.fragment.StatsFragment;

public class MainContainerActivity extends AppCompatActivity {

    BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        bottomNavigationView = findViewById(R.id.bottom_navigation);
        getSupportFragmentManager().beginTransaction().replace(R.id.main_container, new DashFragment()).commit();

        bottomNavigationView.setSelectedItemId(R.id.nav_dash);

        bottomNavigationView.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_dash) {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.main_container, new DashFragment())
                        .commit();
                return true;
            } else if (id == R.id.nav_stats) {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.main_container, new StatsFragment())
                        .commit();
                return true;
            } else if (id == R.id.nav_add) {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.main_container, new AddFragment())
                        .commit();
                return true;
            } else if (id == R.id.nav_search) {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.main_container, new SearchFragment())
                        .commit();
                return true;
            } else if (id == R.id.nav_menu) {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.main_container, new MenuFragment())
                        .commit();
                return true;
            }
            return false;
        });


    }
}