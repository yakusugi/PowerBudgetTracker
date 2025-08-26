package www.droidmatrix.com.powerbudgettracker.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;

import www.droidmatrix.com.powerbudgettracker.dto.BudgetTrackerUserDto;
import www.droidmatrix.com.powerbudgettracker.repository.BudgetTrackerUserRepository;
import www.droidmatrix.com.powerbudgettracker.util.LoginCallback;

public class BudgetTrackerUserViewModel extends AndroidViewModel {

    private final BudgetTrackerUserRepository userRepository;

    public BudgetTrackerUserViewModel(@NonNull Application application) {
        super(application);
        userRepository = new BudgetTrackerUserRepository(application); // uses app context
    }

    public void login(BudgetTrackerUserDto dto, LoginCallback callback) {
        userRepository.login(dto, callback);
    }
}
