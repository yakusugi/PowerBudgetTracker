package www.droidmatrix.com.powerbudgettracker.util;

import java.util.List;

import www.droidmatrix.com.powerbudgettracker.dto.BudgetTrackerSpendingDto;

public interface SpendingListCallback {
    void onSuccess(List<BudgetTrackerSpendingDto> spendingList);

    void onError(String error);
}
