package p000;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public abstract class u43 implements IInterface {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12645a;

    /* JADX INFO: renamed from: b */
    public final IBinder f12646b;

    /* JADX INFO: renamed from: c */
    public final String f12647c;

    public /* synthetic */ u43(IBinder iBinder, String str, int i) {
        this.f12645a = i;
        this.f12646b = iBinder;
        this.f12647c = str;
    }

    /* JADX INFO: renamed from: a */
    public void m7631a(Parcel parcel, int i) {
        try {
            this.f12646b.transact(i, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        int i = this.f12645a;
        return this.f12646b;
    }

    /* JADX INFO: renamed from: b */
    public Parcel m7632b() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f12647c);
        return parcelObtain;
    }

    /* JADX INFO: renamed from: c */
    public void m7633c(Parcel parcel, int i) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f12646b.transact(i, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }

    /* JADX INFO: renamed from: d */
    public void m7634d(Parcel parcel, int i) {
        try {
            this.f12646b.transact(i, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }

    /* JADX INFO: renamed from: e */
    public Parcel m7635e() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f12647c);
        return parcelObtain;
    }

    /* JADX INFO: renamed from: f */
    public void m7636f(Parcel parcel, int i) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f12646b.transact(i, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }

    /* JADX INFO: renamed from: g */
    public Parcel m7637g(Parcel parcel, int i) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f12646b.transact(i, parcel, parcelObtain, 0);
                parcelObtain.readException();
                parcel.recycle();
                return parcelObtain;
            } catch (RuntimeException e) {
                parcelObtain.recycle();
                throw e;
            }
        } catch (Throwable th) {
            parcel.recycle();
            throw th;
        }
    }

    /* JADX INFO: renamed from: h */
    public Parcel m7638h() {
        int i = this.f12645a;
        String str = this.f12647c;
        switch (i) {
            case 3:
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken(str);
                return parcelObtain;
            default:
                Parcel parcelObtain2 = Parcel.obtain();
                parcelObtain2.writeInterfaceToken(str);
                return parcelObtain2;
        }
    }

    /* JADX INFO: renamed from: i */
    public Parcel m7639i(Parcel parcel, int i) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f12646b.transact(i, parcel, parcelObtain, 0);
                parcelObtain.readException();
                parcel.recycle();
                return parcelObtain;
            } catch (RuntimeException e) {
                parcelObtain.recycle();
                throw e;
            }
        } catch (Throwable th) {
            parcel.recycle();
            throw th;
        }
    }

    /* JADX INFO: renamed from: j */
    public void m7640j(Parcel parcel, int i) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f12646b.transact(i, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }
}
