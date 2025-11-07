package www.droidmatrix.com.powerbudgettracker.repository;

import android.app.Application;
import android.util.Log;

import java.util.List;

import www.droidmatrix.com.powerbudgettracker.dao.BudgetTrackerSpendingInsertDao;
import www.droidmatrix.com.powerbudgettracker.dto.BudgetTrackerSpendingDto;
import www.droidmatrix.com.powerbudgettracker.util.SpendingInsertCallback;
import www.droidmatrix.com.powerbudgettracker.util.SpendingListCallback;

public class BudgetTrackerSpendingRepository {

    private BudgetTrackerSpendingInsertDao budgetTrackerMysqlSpendingInsertDao;

    public BudgetTrackerSpendingRepository(Application application) {
        budgetTrackerMysqlSpendingInsertDao = new BudgetTrackerSpendingInsertDao(application);
    }

    /**
     *
     * @param budgetTrackerMysqlSpendingDto
     * @param callback
     */
    public void insert(BudgetTrackerSpendingDto budgetTrackerMysqlSpendingDto, SpendingInsertCallback callback) {
        budgetTrackerMysqlSpendingInsertDao.insertIntoSpending(budgetTrackerMysqlSpendingDto, new SpendingListCallback() {
            @Override
            public void onSuccess(List<BudgetTrackerSpendingDto> spendingList) {
                for (BudgetTrackerSpendingDto dto : spendingList) {
                    Log.d("ViewModelResponse", dto.toString());
                }
                callback.onSuccess(spendingList);
            }

            @Override
            public void onError(String error) {
                callback.onError(error);
            }
        });
    }
}
