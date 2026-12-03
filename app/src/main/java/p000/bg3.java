package p000;

import android.accounts.Account;
import android.os.Parcel;
import com.google.android.gms.auth.account.zzb;
import com.google.android.gms.auth.account.zze;

/* JADX INFO: loaded from: classes.dex */
public final class bg3 extends u43 implements zze {
    @Override // com.google.android.gms.auth.account.zze
    public final void zzd(zzb zzbVar, String str) {
        Parcel parcelM7638h = m7638h();
        int i = eg3.f3491a;
        if (zzbVar == null) {
            parcelM7638h.writeStrongBinder(null);
        } else {
            parcelM7638h.writeStrongBinder(zzbVar.asBinder());
        }
        parcelM7638h.writeString(str);
        m7640j(parcelM7638h, 2);
    }

    @Override // com.google.android.gms.auth.account.zze
    public final void zze(zzb zzbVar, Account account) {
        Parcel parcelM7638h = m7638h();
        int i = eg3.f3491a;
        if (zzbVar == null) {
            parcelM7638h.writeStrongBinder(null);
        } else {
            parcelM7638h.writeStrongBinder(zzbVar.asBinder());
        }
        eg3.m2700c(parcelM7638h, account);
        m7640j(parcelM7638h, 3);
    }

    @Override // com.google.android.gms.auth.account.zze
    public final void zzf(boolean z) {
        Parcel parcelM7638h = m7638h();
        int i = eg3.f3491a;
        parcelM7638h.writeInt(z ? 1 : 0);
        m7640j(parcelM7638h, 1);
    }
}
