package p000;

import android.os.Parcel;
import com.google.android.gms.common.internal.zzx;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes.dex */
public final class qp3 extends u43 implements zzx {
    @Override // com.google.android.gms.common.internal.zzx
    public final IObjectWrapper zzd() {
        Parcel parcelM7637g = m7637g(m7638h(), 1);
        IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcelM7637g.readStrongBinder());
        parcelM7637g.recycle();
        return iObjectWrapperAsInterface;
    }

    @Override // com.google.android.gms.common.internal.zzx
    public final int zze() {
        Parcel parcelM7637g = m7637g(m7638h(), 2);
        int i = parcelM7637g.readInt();
        parcelM7637g.recycle();
        return i;
    }
}
