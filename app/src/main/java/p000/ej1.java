package p000;

import android.view.View;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class ej1 {

    /* JADX INFO: renamed from: a */
    public OnBackInvokedCallback f3525a;

    /* JADX INFO: renamed from: a */
    public OnBackInvokedCallback mo2738a(dj1 dj1Var) {
        Objects.requireNonNull(dj1Var);
        return new C0559l7(dj1Var, 1);
    }

    /* JADX INFO: renamed from: b */
    public void m2739b(dj1 dj1Var, View view, boolean z) {
        OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
        if (this.f3525a == null && (onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher()) != null) {
            OnBackInvokedCallback onBackInvokedCallbackMo2738a = mo2738a(dj1Var);
            this.f3525a = onBackInvokedCallbackMo2738a;
            onBackInvokedDispatcherFindOnBackInvokedDispatcher.registerOnBackInvokedCallback(z ? 1000000 : 0, onBackInvokedCallbackMo2738a);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m2740c(View view) {
        OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
        if (this.f3525a == null || (onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        onBackInvokedDispatcherFindOnBackInvokedDispatcher.unregisterOnBackInvokedCallback(this.f3525a);
        this.f3525a = null;
    }
}
