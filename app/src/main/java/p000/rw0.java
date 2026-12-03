package p000;

import android.content.Context;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class rw0 extends j00 {

    /* JADX INFO: renamed from: d */
    public final Context f11701d;

    /* JADX INFO: renamed from: e */
    public b00 f11702e;

    /* JADX INFO: renamed from: f */
    public Executor f11703f;

    /* JADX INFO: renamed from: g */
    public CancellationSignal f11704g;

    /* JADX INFO: renamed from: h */
    public final h00 f11705h;

    public rw0(Context context) {
        context.getClass();
        this.f11701d = context;
        this.f11705h = new h00(this, new Handler(Looper.getMainLooper()), 2);
    }
}
