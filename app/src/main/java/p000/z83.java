package p000;

import android.os.Parcel;
import com.google.android.gms.common.C0129d;
import com.google.android.gms.common.internal.zzad;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes.dex */
public final class z83 extends u43 implements zzad {
    @Override // com.google.android.gms.common.internal.zzad
    public final boolean zze(C0129d c0129d, IObjectWrapper iObjectWrapper) {
        Parcel parcelM7638h = m7638h();
        xf3.m8549b(parcelM7638h, c0129d);
        xf3.m8550c(parcelM7638h, iObjectWrapper);
        Parcel parcelM7637g = m7637g(parcelM7638h, 5);
        boolean z = parcelM7637g.readInt() != 0;
        parcelM7637g.recycle();
        return z;
    }

    @Override // com.google.android.gms.common.internal.zzad
    public final tn3 zzf(vm3 vm3Var) {
        Parcel parcelM7638h = m7638h();
        xf3.m8549b(parcelM7638h, vm3Var);
        Parcel parcelM7637g = m7637g(parcelM7638h, 6);
        tn3 tn3Var = (tn3) xf3.m8548a(parcelM7637g, tn3.CREATOR);
        parcelM7637g.recycle();
        return tn3Var;
    }

    @Override // com.google.android.gms.common.internal.zzad
    public final boolean zzg() {
        Parcel parcelM7637g = m7637g(m7638h(), 7);
        int i = xf3.f14378a;
        boolean z = parcelM7637g.readInt() != 0;
        parcelM7637g.recycle();
        return z;
    }

    @Override // com.google.android.gms.common.internal.zzad
    public final tn3 zzh(vm3 vm3Var) {
        Parcel parcelM7638h = m7638h();
        xf3.m8549b(parcelM7638h, vm3Var);
        Parcel parcelM7637g = m7637g(parcelM7638h, 8);
        tn3 tn3Var = (tn3) xf3.m8548a(parcelM7637g, tn3.CREATOR);
        parcelM7637g.recycle();
        return tn3Var;
    }

    @Override // com.google.android.gms.common.internal.zzad
    public final boolean zzi() {
        Parcel parcelM7637g = m7637g(m7638h(), 9);
        int i = xf3.f14378a;
        boolean z = parcelM7637g.readInt() != 0;
        parcelM7637g.recycle();
        return z;
    }
}
