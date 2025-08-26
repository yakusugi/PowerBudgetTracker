package www.droidmatrix.com.powerbudgettracker.util;

public interface LoginCallback {
    void onSuccess();
    void onFailure(String errorMessage);
}