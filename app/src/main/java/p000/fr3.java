package p000;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.common.internal.IGmsCallbacks;

/* JADX INFO: loaded from: classes.dex */
public final class fr3 extends u43 implements IGmsCallbacks {
    @Override // com.google.android.gms.common.internal.IGmsCallbacks
    public final void onPostInitComplete(int i, IBinder iBinder, Bundle bundle) {
        Parcel parcelM7638h = m7638h();
        parcelM7638h.writeInt(i);
        parcelM7638h.writeStrongBinder(iBinder);
        xf3.m8549b(parcelM7638h, bundle);
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f12646b.transact(1, parcelM7638h, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcelM7638h.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.google.android.gms.common.internal.IGmsCallbacks
    public final void zzb(int i, Bundle bundle) {
        throw null;
    }

    @Override // com.google.android.gms.common.internal.IGmsCallbacks
    public final void zzc(int i, IBinder iBinder, vk3 vk3Var) {
        throw null;
    }
}
