package www.droidmatrix.com.powerbudgettracker.repository;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import www.droidmatrix.com.powerbudgettracker.dao.BudgetTrackerUserDao;
import www.droidmatrix.com.powerbudgettracker.dto.BudgetTrackerUserDto;
import www.droidmatrix.com.powerbudgettracker.util.LoginCallback;

public class BudgetTrackerUserRepository {

    private BudgetTrackerUserDao userDao;
    private Context context;
    private final ExecutorService ioExecutor = Executors.newSingleThreadExecutor();
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    public BudgetTrackerUserRepository(Context context) {
        this.context = context.getApplicationContext();
        userDao = new BudgetTrackerUserDao(context);
    }

    public void login(BudgetTrackerUserDto budgetTrackerUserDto, LoginCallback callback) {
        ioExecutor.execute(() -> {
            userDao.login(budgetTrackerUserDto, new LoginCallback() {
                @Override
                public void onSuccess() {
                    mainHandler.post(callback::onSuccess);
                }

                @Override
                public void onFailure(String errorMessage) {
                    mainHandler.post(() -> callback.onFailure(errorMessage)); // ← add this
                }
            });
        });
    }


    // Optional: call when you’re done with the repo (e.g., ViewModel.onCleared)
    public void shutdown() {
        ioExecutor.shutdown();
    }

}
