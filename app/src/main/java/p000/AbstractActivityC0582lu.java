package p000;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;

/* JADX INFO: renamed from: lu */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractActivityC0582lu extends Activity implements hc1, oa1 {

    /* JADX INFO: renamed from: a */
    public final jc1 f7459a = new jc1(this);

    @Override // p000.oa1
    /* JADX INFO: renamed from: d */
    public final boolean mo5183d(KeyEvent keyEvent) {
        keyEvent.getClass();
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        keyEvent.getClass();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        if (k61.m4672f(decorView, keyEvent)) {
            return true;
        }
        return k61.m4673g(this, decorView, this, keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        keyEvent.getClass();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        if (k61.m4672f(decorView, keyEvent)) {
            return true;
        }
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i = q72.f10794b;
        o72.m5816b(this);
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        jc1 jc1Var = this.f7459a;
        jc1Var.m4447c("setCurrentState");
        jc1Var.m4449e(wb1.f13810c);
        super.onSaveInstanceState(bundle);
    }

    public Context zza() {
        return getApplicationContext();
    }
}
