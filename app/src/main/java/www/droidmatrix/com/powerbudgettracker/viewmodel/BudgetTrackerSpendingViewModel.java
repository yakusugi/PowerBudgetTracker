package www.droidmatrix.com.powerbudgettracker.viewmodel;

import android.app.Application;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;

import java.util.List;

import www.droidmatrix.com.powerbudgettracker.dto.BudgetTrackerSpendingDto;
import www.droidmatrix.com.powerbudgettracker.repository.BudgetTrackerSpendingRepository;
import www.droidmatrix.com.powerbudgettracker.util.SpendingInsertCallback;

public class BudgetTrackerSpendingViewModel extends AndroidViewModel {

    public static BudgetTrackerSpendingRepository repository;

    public BudgetTrackerSpendingViewModel(@NonNull Application application) {
        super(application);
        repository = new BudgetTrackerSpendingRepository(application);
    }

    /**
     *
     * @param budgetTrackerSpendingDto
     * @param callback
     */
    public void insertIntoDataBase(BudgetTrackerSpendingDto budgetTrackerSpendingDto, SpendingInsertCallback callback) {
        repository.insert(budgetTrackerSpendingDto, new SpendingInsertCallback() {
            @Override
            public void onSuccess(List<BudgetTrackerSpendingDto> spendingInsertList) {
                for (BudgetTrackerSpendingDto dto : spendingInsertList) {
                    Log.d("ViewModelResponse", dto.toString());
                }
                callback.onSuccess(spendingInsertList);
            }

            @Override
            public void onError(String error) {
                callback.onError(error);
            }
        });
    }
}
