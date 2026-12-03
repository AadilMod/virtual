package p000;

import android.accounts.Account;
import android.os.Bundle;
import android.os.Parcel;
import com.google.android.gms.internal.auth.zzf;

/* JADX INFO: loaded from: classes.dex */
public final class sh3 extends u43 implements zzf {
    @Override // com.google.android.gms.internal.auth.zzf
    public final Bundle zzd(String str, Bundle bundle) {
        Parcel parcelM7638h = m7638h();
        parcelM7638h.writeString(str);
        eg3.m2700c(parcelM7638h, bundle);
        Parcel parcelM7639i = m7639i(parcelM7638h, 2);
        Bundle bundle2 = (Bundle) eg3.m2698a(parcelM7639i, Bundle.CREATOR);
        parcelM7639i.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.auth.zzf
    public final Bundle zze(Account account, String str, Bundle bundle) {
        Parcel parcelM7638h = m7638h();
        eg3.m2700c(parcelM7638h, account);
        parcelM7638h.writeString(str);
        eg3.m2700c(parcelM7638h, bundle);
        Parcel parcelM7639i = m7639i(parcelM7638h, 5);
        Bundle bundle2 = (Bundle) eg3.m2698a(parcelM7639i, Bundle.CREATOR);
        parcelM7639i.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.auth.zzf
    public final Bundle zzf(Account account) {
        Parcel parcelM7638h = m7638h();
        eg3.m2700c(parcelM7638h, account);
        Parcel parcelM7639i = m7639i(parcelM7638h, 7);
        Bundle bundle = (Bundle) eg3.m2698a(parcelM7639i, Bundle.CREATOR);
        parcelM7639i.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.auth.zzf
    public final Bundle zzg(String str) {
        Parcel parcelM7638h = m7638h();
        parcelM7638h.writeString(str);
        Parcel parcelM7639i = m7639i(parcelM7638h, 8);
        Bundle bundle = (Bundle) eg3.m2698a(parcelM7639i, Bundle.CREATOR);
        parcelM7639i.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.auth.zzf
    public final C0934v2 zzh(C0897u2 c0897u2) {
        Parcel parcelM7638h = m7638h();
        eg3.m2700c(parcelM7638h, c0897u2);
        Parcel parcelM7639i = m7639i(parcelM7638h, 3);
        C0934v2 c0934v2 = (C0934v2) eg3.m2698a(parcelM7639i, C0934v2.CREATOR);
        parcelM7639i.recycle();
        return c0934v2;
    }
}
