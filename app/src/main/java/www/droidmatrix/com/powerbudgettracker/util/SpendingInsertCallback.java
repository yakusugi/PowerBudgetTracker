package www.droidmatrix.com.powerbudgettracker.util;

import www.droidmatrix.com.powerbudgettracker.dto.BudgetTrackerSpendingDto;

import java.util.List;

public interface SpendingInsertCallback {
    void onSuccess(List<BudgetTrackerSpendingDto> spendingInsertList);
    void onError(String error);
}
