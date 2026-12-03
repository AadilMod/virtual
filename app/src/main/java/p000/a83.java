package p000;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public abstract class a83 implements IInterface {

    /* JADX INFO: renamed from: a */
    public final IBinder f110a;

    public a83(IBinder iBinder) {
        this.f110a = iBinder;
    }

    /* JADX INFO: renamed from: a */
    public final void m111a(Parcel parcel, int i) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f110a.transact(i, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f110a;
    }
}
