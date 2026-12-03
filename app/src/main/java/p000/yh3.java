package p000;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
public final class yh3 implements IInterface {

    /* JADX INFO: renamed from: a */
    public final IBinder f14982a;

    public yh3(IBinder iBinder) {
        this.f14982a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f14982a;
    }
}
