package p000;

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: loaded from: classes.dex */
public final class t51 extends InputConnectionWrapper {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1084z4 f12255a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t51(InputConnection inputConnection, C1084z4 c1084z4) {
        super(inputConnection, false);
        this.f12255a = c1084z4;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        w73 w73Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            w73Var = new w73(new v51(inputContentInfo));
        }
        if (this.f12255a.m9055d(w73Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
