package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public final class fr2 implements Comparable, Parcelable {
    public static final Parcelable.Creator<fr2> CREATOR = new a72(7);

    /* JADX INFO: renamed from: a */
    public final long f4184a;

    /* JADX INFO: renamed from: b */
    public final int f4185b;

    public fr2(Date date) {
        long time = date.getTime() / 1000;
        int time2 = (int) ((date.getTime() % 1000) * 1000000);
        wv1 wv1Var = time2 < 0 ? new wv1(Long.valueOf(time - 1), Integer.valueOf(time2 + 1000000000)) : new wv1(Long.valueOf(time), Integer.valueOf(time2));
        long jLongValue = ((Number) wv1Var.f14111a).longValue();
        int iIntValue = ((Number) wv1Var.f14112b).intValue();
        di1.m2248k(iIntValue, jLongValue);
        this.f4184a = jLongValue;
        this.f4185b = iIntValue;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(fr2 fr2Var) {
        fr2Var.getClass();
        vt0[] vt0VarArr = {cr2.f2547b, dr2.f3159b};
        for (int i = 0; i < 2; i++) {
            vt0 vt0Var = vt0VarArr[i];
            int iM2539d = e20.m2539d((Comparable) vt0Var.invoke(this), (Comparable) vt0Var.invoke(fr2Var));
            if (iM2539d != 0) {
                return iM2539d;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public final Date m3138c() {
        return new Date((this.f4184a * 1000) + ((long) (this.f4185b / 1000000)));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof fr2) && compareTo((fr2) obj) == 0;
        }
        return true;
    }

    public final int hashCode() {
        long j = this.f4184a;
        return (((((int) j) * 1369) + ((int) (j >> 32))) * 37) + this.f4185b;
    }

    public final String toString() {
        return "Timestamp(seconds=" + this.f4184a + ", nanoseconds=" + this.f4185b + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeLong(this.f4184a);
        parcel.writeInt(this.f4185b);
    }

    public fr2(int i, long j) {
        di1.m2248k(i, j);
        this.f4184a = j;
        this.f4185b = i;
    }
}
