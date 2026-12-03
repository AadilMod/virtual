package p000;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import android.util.SparseArray;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class fc2 extends lj0 {
    public static final Parcelable.Creator<fc2> CREATOR = new a72(27);

    /* JADX INFO: renamed from: a */
    public final int f3881a;

    /* JADX INFO: renamed from: b */
    public final Parcel f3882b;

    /* JADX INFO: renamed from: c */
    public final int f3883c;

    /* JADX INFO: renamed from: d */
    public final z63 f3884d;

    /* JADX INFO: renamed from: e */
    public final String f3885e;

    /* JADX INFO: renamed from: f */
    public int f3886f;

    /* JADX INFO: renamed from: m */
    public int f3887m;

    public fc2(int i, Parcel parcel, z63 z63Var) {
        this.f3881a = i;
        do0.m2306i(parcel);
        this.f3882b = parcel;
        this.f3883c = 2;
        this.f3884d = z63Var;
        this.f3885e = z63Var == null ? null : z63Var.f15277c;
        this.f3886f = 2;
    }

    /* JADX INFO: renamed from: i */
    public static void m3038i(StringBuilder sb, Map map, Parcel parcel) {
        BigInteger bigInteger;
        Parcel parcelObtain;
        BigInteger[] bigIntegerArr;
        long[] jArrCreateLongArray;
        float[] fArrCreateFloatArray;
        double[] dArrCreateDoubleArray;
        BigDecimal[] bigDecimalArr;
        boolean[] zArrCreateBooleanArray;
        String[] strArrCreateStringArray;
        Parcel[] parcelArr;
        BigInteger bigInteger2;
        SparseArray sparseArray = new SparseArray();
        for (Map.Entry entry : map.entrySet()) {
            sparseArray.put(((ij0) entry.getValue()).f5615m, entry);
        }
        sb.append('{');
        int iM2532Z = e20.m2532Z(parcel);
        boolean z = false;
        while (parcel.dataPosition() < iM2532Z) {
            int i = parcel.readInt();
            Map.Entry entry2 = (Map.Entry) sparseArray.get((char) i);
            if (entry2 != null) {
                if (z) {
                    sb.append(",");
                }
                String str = (String) entry2.getKey();
                ij0 ij0Var = (ij0) entry2.getValue();
                sb.append("\"");
                sb.append(str);
                sb.append("\":");
                wk2 wk2Var = ij0Var.f5619q;
                String str2 = ij0Var.f5617o;
                int i2 = ij0Var.f5612d;
                if (wk2Var != null) {
                    switch (i2) {
                        case 0:
                            m3040k(sb, ij0Var, lj0.m5085f(ij0Var, Integer.valueOf(e20.m2516I(parcel, i))));
                            break;
                        case 1:
                            int iM2524Q = e20.m2524Q(parcel, i);
                            int iDataPosition = parcel.dataPosition();
                            if (iM2524Q == 0) {
                                bigInteger2 = null;
                            } else {
                                byte[] bArrCreateByteArray = parcel.createByteArray();
                                parcel.setDataPosition(iDataPosition + iM2524Q);
                                bigInteger2 = new BigInteger(bArrCreateByteArray);
                            }
                            m3040k(sb, ij0Var, lj0.m5085f(ij0Var, bigInteger2));
                            break;
                        case 2:
                            m3040k(sb, ij0Var, lj0.m5085f(ij0Var, Long.valueOf(e20.m2518K(parcel, i))));
                            break;
                        case 3:
                            e20.m2544f0(parcel, i, 4);
                            m3040k(sb, ij0Var, lj0.m5085f(ij0Var, Float.valueOf(parcel.readFloat())));
                            break;
                        case 4:
                            e20.m2544f0(parcel, i, 8);
                            m3040k(sb, ij0Var, lj0.m5085f(ij0Var, Double.valueOf(parcel.readDouble())));
                            break;
                        case 5:
                            m3040k(sb, ij0Var, lj0.m5085f(ij0Var, e20.m2541e(parcel, i)));
                            break;
                        case 6:
                            m3040k(sb, ij0Var, lj0.m5085f(ij0Var, Boolean.valueOf(e20.m2513F(parcel, i))));
                            break;
                        case 7:
                            m3040k(sb, ij0Var, lj0.m5085f(ij0Var, e20.m2553k(parcel, i)));
                            break;
                        case 8:
                        case 9:
                            m3040k(sb, ij0Var, lj0.m5085f(ij0Var, e20.m2545g(parcel, i)));
                            break;
                        case 10:
                            Bundle bundleM2543f = e20.m2543f(parcel, i);
                            HashMap map2 = new HashMap();
                            for (String str3 : bundleM2543f.keySet()) {
                                String string = bundleM2543f.getString(str3);
                                do0.m2306i(string);
                                map2.put(str3, string);
                            }
                            m3040k(sb, ij0Var, lj0.m5085f(ij0Var, map2));
                            break;
                        case 11:
                            pt1.m6581o("Method does not accept concrete type.");
                            return;
                        default:
                            xv2.m8662e(String.valueOf(i2).length() + 25, "Unknown field out type = ", i2);
                            return;
                    }
                } else if (ij0Var.f5613e) {
                    sb.append("[");
                    switch (i2) {
                        case 0:
                            int[] iArrM2549i = e20.m2549i(parcel, i);
                            int length = iArrM2549i.length;
                            for (int i3 = 0; i3 < length; i3++) {
                                if (i3 != 0) {
                                    sb.append(",");
                                }
                                sb.append(iArrM2549i[i3]);
                            }
                            break;
                        case 1:
                            int iM2524Q2 = e20.m2524Q(parcel, i);
                            int iDataPosition2 = parcel.dataPosition();
                            if (iM2524Q2 == 0) {
                                bigIntegerArr = null;
                            } else {
                                int i4 = parcel.readInt();
                                bigIntegerArr = new BigInteger[i4];
                                for (int i5 = 0; i5 < i4; i5++) {
                                    bigIntegerArr[i5] = new BigInteger(parcel.createByteArray());
                                }
                                parcel.setDataPosition(iDataPosition2 + iM2524Q2);
                            }
                            int length2 = bigIntegerArr.length;
                            for (int i6 = 0; i6 < length2; i6++) {
                                if (i6 != 0) {
                                    sb.append(",");
                                }
                                sb.append(bigIntegerArr[i6]);
                            }
                            break;
                        case 2:
                            int iM2524Q3 = e20.m2524Q(parcel, i);
                            int iDataPosition3 = parcel.dataPosition();
                            if (iM2524Q3 == 0) {
                                jArrCreateLongArray = null;
                            } else {
                                jArrCreateLongArray = parcel.createLongArray();
                                parcel.setDataPosition(iDataPosition3 + iM2524Q3);
                            }
                            int length3 = jArrCreateLongArray.length;
                            for (int i7 = 0; i7 < length3; i7++) {
                                if (i7 != 0) {
                                    sb.append(",");
                                }
                                sb.append(jArrCreateLongArray[i7]);
                            }
                            break;
                        case 3:
                            int iM2524Q4 = e20.m2524Q(parcel, i);
                            int iDataPosition4 = parcel.dataPosition();
                            if (iM2524Q4 == 0) {
                                fArrCreateFloatArray = null;
                            } else {
                                fArrCreateFloatArray = parcel.createFloatArray();
                                parcel.setDataPosition(iDataPosition4 + iM2524Q4);
                            }
                            int length4 = fArrCreateFloatArray.length;
                            for (int i8 = 0; i8 < length4; i8++) {
                                if (i8 != 0) {
                                    sb.append(",");
                                }
                                sb.append(fArrCreateFloatArray[i8]);
                            }
                            break;
                        case 4:
                            int iM2524Q5 = e20.m2524Q(parcel, i);
                            int iDataPosition5 = parcel.dataPosition();
                            if (iM2524Q5 == 0) {
                                dArrCreateDoubleArray = null;
                            } else {
                                dArrCreateDoubleArray = parcel.createDoubleArray();
                                parcel.setDataPosition(iDataPosition5 + iM2524Q5);
                            }
                            int length5 = dArrCreateDoubleArray.length;
                            for (int i9 = 0; i9 < length5; i9++) {
                                if (i9 != 0) {
                                    sb.append(",");
                                }
                                sb.append(dArrCreateDoubleArray[i9]);
                            }
                            break;
                        case 5:
                            int iM2524Q6 = e20.m2524Q(parcel, i);
                            int iDataPosition6 = parcel.dataPosition();
                            if (iM2524Q6 == 0) {
                                bigDecimalArr = null;
                            } else {
                                int i10 = parcel.readInt();
                                bigDecimalArr = new BigDecimal[i10];
                                for (int i11 = 0; i11 < i10; i11++) {
                                    bigDecimalArr[i11] = new BigDecimal(new BigInteger(parcel.createByteArray()), parcel.readInt());
                                }
                                parcel.setDataPosition(iDataPosition6 + iM2524Q6);
                            }
                            int length6 = bigDecimalArr.length;
                            for (int i12 = 0; i12 < length6; i12++) {
                                if (i12 != 0) {
                                    sb.append(",");
                                }
                                sb.append(bigDecimalArr[i12]);
                            }
                            break;
                        case 6:
                            int iM2524Q7 = e20.m2524Q(parcel, i);
                            int iDataPosition7 = parcel.dataPosition();
                            if (iM2524Q7 == 0) {
                                zArrCreateBooleanArray = null;
                            } else {
                                zArrCreateBooleanArray = parcel.createBooleanArray();
                                parcel.setDataPosition(iDataPosition7 + iM2524Q7);
                            }
                            int length7 = zArrCreateBooleanArray.length;
                            for (int i13 = 0; i13 < length7; i13++) {
                                if (i13 != 0) {
                                    sb.append(",");
                                }
                                sb.append(zArrCreateBooleanArray[i13]);
                            }
                            break;
                        case 7:
                            int iM2524Q8 = e20.m2524Q(parcel, i);
                            int iDataPosition8 = parcel.dataPosition();
                            if (iM2524Q8 == 0) {
                                strArrCreateStringArray = null;
                            } else {
                                strArrCreateStringArray = parcel.createStringArray();
                                parcel.setDataPosition(iDataPosition8 + iM2524Q8);
                            }
                            int length8 = strArrCreateStringArray.length;
                            for (int i14 = 0; i14 < length8; i14++) {
                                if (i14 != 0) {
                                    sb.append(",");
                                }
                                sb.append("\"");
                                sb.append(strArrCreateStringArray[i14]);
                                sb.append("\"");
                            }
                            break;
                        case 8:
                        case 9:
                        case 10:
                            throw new UnsupportedOperationException("List of type BASE64, BASE64_URL_SAFE, or STRING_MAP is not supported");
                        case 11:
                            int iM2524Q9 = e20.m2524Q(parcel, i);
                            int iDataPosition9 = parcel.dataPosition();
                            if (iM2524Q9 == 0) {
                                parcelArr = null;
                            } else {
                                int i15 = parcel.readInt();
                                Parcel[] parcelArr2 = new Parcel[i15];
                                for (int i16 = 0; i16 < i15; i16++) {
                                    int i17 = parcel.readInt();
                                    if (i17 != 0) {
                                        int iDataPosition10 = parcel.dataPosition();
                                        Parcel parcelObtain2 = Parcel.obtain();
                                        parcelObtain2.appendFrom(parcel, iDataPosition10, i17);
                                        parcelArr2[i16] = parcelObtain2;
                                        parcel.setDataPosition(iDataPosition10 + i17);
                                    } else {
                                        parcelArr2[i16] = null;
                                    }
                                }
                                parcel.setDataPosition(iDataPosition9 + iM2524Q9);
                                parcelArr = parcelArr2;
                            }
                            int length9 = parcelArr.length;
                            for (int i18 = 0; i18 < length9; i18++) {
                                if (i18 > 0) {
                                    sb.append(",");
                                }
                                parcelArr[i18].setDataPosition(0);
                                do0.m2306i(str2);
                                do0.m2306i(ij0Var.f5618p);
                                Map map3 = (Map) ij0Var.f5618p.f15276b.get(str2);
                                do0.m2306i(map3);
                                m3038i(sb, map3, parcelArr[i18]);
                            }
                            break;
                        default:
                            C0933v1.m7860g("Unknown field type out.");
                            return;
                    }
                    sb.append("]");
                } else {
                    switch (i2) {
                        case 0:
                            sb.append(e20.m2516I(parcel, i));
                            break;
                        case 1:
                            int iM2524Q10 = e20.m2524Q(parcel, i);
                            int iDataPosition11 = parcel.dataPosition();
                            if (iM2524Q10 == 0) {
                                bigInteger = null;
                            } else {
                                byte[] bArrCreateByteArray2 = parcel.createByteArray();
                                parcel.setDataPosition(iDataPosition11 + iM2524Q10);
                                bigInteger = new BigInteger(bArrCreateByteArray2);
                            }
                            sb.append(bigInteger);
                            break;
                        case 2:
                            sb.append(e20.m2518K(parcel, i));
                            break;
                        case 3:
                            e20.m2544f0(parcel, i, 4);
                            sb.append(parcel.readFloat());
                            break;
                        case 4:
                            e20.m2544f0(parcel, i, 8);
                            sb.append(parcel.readDouble());
                            break;
                        case 5:
                            sb.append(e20.m2541e(parcel, i));
                            break;
                        case 6:
                            sb.append(e20.m2513F(parcel, i));
                            break;
                        case 7:
                            String strM2553k = e20.m2553k(parcel, i);
                            sb.append("\"");
                            sb.append(y91.m8769a(strM2553k));
                            sb.append("\"");
                            break;
                        case 8:
                            byte[] bArrM2545g = e20.m2545g(parcel, i);
                            sb.append("\"");
                            sb.append(bArrM2545g == null ? null : Base64.encodeToString(bArrM2545g, 0));
                            sb.append("\"");
                            break;
                        case 9:
                            byte[] bArrM2545g2 = e20.m2545g(parcel, i);
                            sb.append("\"");
                            sb.append(bArrM2545g2 == null ? null : Base64.encodeToString(bArrM2545g2, 10));
                            sb.append("\"");
                            break;
                        case 10:
                            Bundle bundleM2543f2 = e20.m2543f(parcel, i);
                            Set<String> setKeySet = bundleM2543f2.keySet();
                            sb.append("{");
                            boolean z2 = true;
                            for (String str4 : setKeySet) {
                                if (!z2) {
                                    sb.append(",");
                                }
                                sb.append("\"");
                                sb.append(str4);
                                sb.append("\":\"");
                                sb.append(y91.m8769a(bundleM2543f2.getString(str4)));
                                sb.append("\"");
                                z2 = false;
                            }
                            sb.append("}");
                            break;
                        case 11:
                            int iM2524Q11 = e20.m2524Q(parcel, i);
                            int iDataPosition12 = parcel.dataPosition();
                            if (iM2524Q11 == 0) {
                                parcelObtain = null;
                            } else {
                                parcelObtain = Parcel.obtain();
                                parcelObtain.appendFrom(parcel, iDataPosition12, iM2524Q11);
                                parcel.setDataPosition(iDataPosition12 + iM2524Q11);
                            }
                            parcelObtain.setDataPosition(0);
                            do0.m2306i(str2);
                            do0.m2306i(ij0Var.f5618p);
                            Map map4 = (Map) ij0Var.f5618p.f15276b.get(str2);
                            do0.m2306i(map4);
                            m3038i(sb, map4, parcelObtain);
                            break;
                        default:
                            C0933v1.m7860g("Unknown field type out");
                            return;
                    }
                }
                z = true;
            }
        }
        if (parcel.dataPosition() == iM2532Z) {
            sb.append('}');
            return;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(iM2532Z).length() + 26);
        sb2.append("Overread allowed size end=");
        sb2.append(iM2532Z);
        throw new C0961vt(sb2.toString(), parcel);
    }

    /* JADX INFO: renamed from: j */
    public static final void m3039j(StringBuilder sb, int i, Object obj) {
        switch (i) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                sb.append(obj);
                break;
            case 7:
                sb.append("\"");
                do0.m2306i(obj);
                sb.append(y91.m8769a(obj.toString()));
                sb.append("\"");
                break;
            case 8:
                sb.append("\"");
                byte[] bArr = (byte[]) obj;
                sb.append(bArr != null ? Base64.encodeToString(bArr, 0) : null);
                sb.append("\"");
                break;
            case 9:
                sb.append("\"");
                byte[] bArr2 = (byte[]) obj;
                sb.append(bArr2 != null ? Base64.encodeToString(bArr2, 10) : null);
                sb.append("\"");
                break;
            case 10:
                do0.m2306i(obj);
                xk1.m8574J(sb, (HashMap) obj);
                break;
            case 11:
                pt1.m6581o("Method does not accept concrete type.");
                break;
            default:
                xv2.m8662e(String.valueOf(i).length() + 15, "Unknown type = ", i);
                break;
        }
    }

    /* JADX INFO: renamed from: k */
    public static final void m3040k(StringBuilder sb, ij0 ij0Var, Object obj) {
        boolean z = ij0Var.f5611c;
        int i = ij0Var.f5610b;
        if (!z) {
            m3039j(sb, i, obj);
            return;
        }
        ArrayList arrayList = (ArrayList) obj;
        sb.append("[");
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (i2 != 0) {
                sb.append(",");
            }
            m3039j(sb, i, arrayList.get(i2));
        }
        sb.append("]");
    }

    @Override // p000.lj0
    /* JADX INFO: renamed from: a */
    public final Map mo3041a() {
        z63 z63Var = this.f3884d;
        if (z63Var == null) {
            return null;
        }
        String str = this.f3885e;
        do0.m2306i(str);
        return (Map) z63Var.f15276b.get(str);
    }

    @Override // p000.lj0
    /* JADX INFO: renamed from: c */
    public final Object mo3042c() {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // p000.lj0
    /* JADX INFO: renamed from: e */
    public final boolean mo3043e() {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    /* JADX INFO: renamed from: h */
    public final Parcel m3044h() {
        int i = this.f3886f;
        Parcel parcel = this.f3882b;
        if (i != 0) {
            if (i != 1) {
                return parcel;
            }
            f40.m2926d0(parcel, this.f3887m);
            this.f3886f = 2;
            return parcel;
        }
        int iM2916W = f40.m2916W(parcel, 20293);
        this.f3887m = iM2916W;
        f40.m2926d0(parcel, iM2916W);
        this.f3886f = 2;
        return parcel;
    }

    @Override // p000.lj0
    public final String toString() {
        z63 z63Var = this.f3884d;
        do0.m2307j(z63Var, "Cannot convert to JSON on client side.");
        Parcel parcelM3044h = m3044h();
        parcelM3044h.setDataPosition(0);
        StringBuilder sb = new StringBuilder(100);
        String str = this.f3885e;
        do0.m2306i(str);
        Map map = (Map) z63Var.f15276b.get(str);
        do0.m2306i(map);
        m3038i(sb, map, parcelM3044h);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM2916W = f40.m2916W(parcel, 20293);
        f40.m2915V(parcel, 1, 4);
        parcel.writeInt(this.f3881a);
        Parcel parcelM3044h = m3044h();
        if (parcelM3044h != null) {
            int iM2916W2 = f40.m2916W(parcel, 2);
            parcel.appendFrom(parcelM3044h, 0, parcelM3044h.dataSize());
            f40.m2926d0(parcel, iM2916W2);
        }
        f40.m2903H(parcel, 3, this.f3883c != 0 ? this.f3884d : null, i, false);
        f40.m2926d0(parcel, iM2916W);
    }
}
