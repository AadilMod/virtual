package p000;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;

/* JADX INFO: loaded from: classes.dex */
public final class fu1 extends tq1 {

    /* JADX INFO: renamed from: c */
    public final OnBackInvokedDispatcher f4214c;

    /* JADX INFO: renamed from: d */
    public final int f4215d;

    /* JADX INFO: renamed from: e */
    public final OnBackInvokedCallback f4216e;

    /* JADX INFO: renamed from: f */
    public boolean f4217f;

    public fu1(OnBackInvokedDispatcher onBackInvokedDispatcher, int i) {
        this.f4214c = onBackInvokedDispatcher;
        this.f4215d = i;
        this.f4216e = Build.VERSION.SDK_INT == 33 ? new C0559l7(this, 2) : new gu1(this);
    }

    @Override // p000.tq1
    /* JADX INFO: renamed from: b */
    public final void mo3157b(boolean z) {
        OnBackInvokedCallback onBackInvokedCallback = this.f4216e;
        if (z && !this.f4217f) {
            this.f4214c.registerOnBackInvokedCallback(this.f4215d, onBackInvokedCallback);
            this.f4217f = true;
        } else {
            if (z || !this.f4217f) {
                return;
            }
            this.f4214c.unregisterOnBackInvokedCallback(onBackInvokedCallback);
            this.f4217f = false;
        }
    }
}
