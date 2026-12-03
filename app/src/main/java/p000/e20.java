package p000;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.util.Xml;
import com.aadil.gamespace.GameSpaceCore;
import com.aadil.gamespace.core.system.user.BUserInfo;
import com.aadil.gamespace.entity.pm.InstallResult;
import com.aadil.gamespace.fake.frameworks.BUserManager;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPrivateKeySpec;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.crypto.KeyAgreement;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: loaded from: classes.dex */
public abstract class e20 {

    /* JADX INFO: renamed from: a */
    public static final Object f3294a = new Object();

    /* JADX INFO: renamed from: b */
    public static final ae0 f3295b = new ae0(20);

    /* JADX INFO: renamed from: c */
    public static final byte[] f3296c = {112, 114, 111, 0};

    /* JADX INFO: renamed from: d */
    public static final byte[] f3297d = {112, 114, 109, 0};

    /* JADX INFO: renamed from: e */
    public static final di1 f3298e = new di1(19);

    /* JADX INFO: renamed from: f */
    public static Boolean f3299f;

    /* JADX INFO: renamed from: g */
    public static Boolean f3300g;

    /* JADX INFO: renamed from: h */
    public static Boolean f3301h;

    /* JADX INFO: renamed from: i */
    public static Boolean f3302i;

    /* JADX INFO: renamed from: A */
    public static String m2508A(int i, String str) {
        str.getClass();
        if (!m2564t(i)) {
            return hl0.m3740e(i, "Could not create slot ");
        }
        InstallResult installResultInstallPackageAsUser = m2566v().installPackageAsUser(str, i);
        if (installResultInstallPackageAsUser.success) {
            return null;
        }
        String str2 = installResultInstallPackageAsUser.msg;
        return str2 == null ? "unknown error" : str2;
    }

    /* JADX INFO: renamed from: B */
    public static boolean m2509B() {
        return Build.VERSION.SDK_INT >= 26;
    }

    /* JADX INFO: renamed from: C */
    public static boolean m2510C(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f3299f == null) {
            f3299f = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        f3299f.booleanValue();
        if (f3300g == null) {
            f3300g = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        if (f3300g.booleanValue()) {
            return !m2509B() || Build.VERSION.SDK_INT >= 30;
        }
        return false;
    }

    /* JADX INFO: renamed from: D */
    public static ArrayList m2511D(Object... objArr) {
        int length = objArr.length;
        iw2.m4257g(length, "arraySize");
        ArrayList arrayList = new ArrayList(yx0.m8976q(((long) length) + 5 + ((long) (length / 10))));
        Collections.addAll(arrayList, objArr);
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x003e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: E */
    public static void m2512E(Context context, String str) {
        synchronized (f3294a) {
            if (str.equals("")) {
                context.deleteFile("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                return;
            }
            try {
                FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file", 0);
                XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
                try {
                    try {
                        xmlSerializerNewSerializer.setOutput(fileOutputStreamOpenFileOutput, null);
                        xmlSerializerNewSerializer.startDocument("UTF-8", Boolean.TRUE);
                        xmlSerializerNewSerializer.startTag(null, "locales");
                        xmlSerializerNewSerializer.attribute(null, "application_locales", str);
                        xmlSerializerNewSerializer.endTag(null, "locales");
                        xmlSerializerNewSerializer.endDocument();
                        if (fileOutputStreamOpenFileOutput != null) {
                            try {
                                fileOutputStreamOpenFileOutput.close();
                            } catch (IOException unused) {
                            }
                        }
                    } catch (Throwable th) {
                        if (fileOutputStreamOpenFileOutput != null) {
                            try {
                                fileOutputStreamOpenFileOutput.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                } catch (Exception e) {
                    Log.w("AppLocalesStorageHelper", "Storing App Locales : Failed to persist app-locales in storage ", e);
                    if (fileOutputStreamOpenFileOutput != null) {
                        fileOutputStreamOpenFileOutput.close();
                    }
                }
            } catch (FileNotFoundException unused3) {
                Log.w("AppLocalesStorageHelper", "Storing App Locales : FileNotFoundException: Cannot open file androidx.appcompat.app.AppCompatDelegate.application_locales_record_file for writing ");
            }
        }
    }

    /* JADX INFO: renamed from: F */
    public static boolean m2513F(Parcel parcel, int i) {
        m2544f0(parcel, i, 4);
        return parcel.readInt() != 0;
    }

    /* JADX INFO: renamed from: G */
    public static int[] m2514G(ByteArrayInputStream byteArrayInputStream, int i) {
        int[] iArr = new int[i];
        int iM8603u = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iM8603u += (int) xk1.m8603u(byteArrayInputStream, 2);
            iArr[i2] = iM8603u;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: H */
    public static IBinder m2515H(Parcel parcel, int i) {
        int iM2524Q = m2524Q(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM2524Q == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iM2524Q);
        return strongBinder;
    }

    /* JADX INFO: renamed from: I */
    public static int m2516I(Parcel parcel, int i) {
        m2544f0(parcel, i, 4);
        return parcel.readInt();
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0046 A[EXC_TOP_SPLITTER, PHI: r1
      0x0046: PHI (r1v2 java.lang.String) = (r1v0 java.lang.String), (r1v4 java.lang.String) binds: [B:29:0x0053, B:23:0x0044] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX INFO: renamed from: J */
    public static String m2517J(Context context) {
        String attributeValue;
        synchronized (f3294a) {
            attributeValue = "";
            try {
                FileInputStream fileInputStreamOpenFileInput = context.openFileInput("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                try {
                    try {
                        XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                        xmlPullParserNewPullParser.setInput(fileInputStreamOpenFileInput, "UTF-8");
                        int depth = xmlPullParserNewPullParser.getDepth();
                        while (true) {
                            int next = xmlPullParserNewPullParser.next();
                            if (next != 1 && (next != 3 || xmlPullParserNewPullParser.getDepth() > depth)) {
                                if (next != 3 && next != 4 && xmlPullParserNewPullParser.getName().equals("locales")) {
                                    attributeValue = xmlPullParserNewPullParser.getAttributeValue(null, "application_locales");
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        if (fileInputStreamOpenFileInput != null) {
                            try {
                                fileInputStreamOpenFileInput.close();
                            } catch (IOException unused) {
                            }
                        }
                    } catch (IOException | XmlPullParserException unused2) {
                        Log.w("AppLocalesStorageHelper", "Reading app Locales : Unable to parse through file :androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                        if (fileInputStreamOpenFileInput != null) {
                            fileInputStreamOpenFileInput.close();
                        }
                    }
                    if (attributeValue.isEmpty()) {
                        context.deleteFile("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                    }
                } catch (Throwable th) {
                    if (fileInputStreamOpenFileInput != null) {
                        try {
                            fileInputStreamOpenFileInput.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th;
                }
            } catch (FileNotFoundException unused4) {
                return "";
            }
        }
        return attributeValue;
    }

    /* JADX INFO: renamed from: K */
    public static long m2518K(Parcel parcel, int i) {
        m2544f0(parcel, i, 8);
        return parcel.readLong();
    }

    /* JADX INFO: renamed from: L */
    public static Long m2519L(Parcel parcel, int i) {
        int iM2524Q = m2524Q(parcel, i);
        if (iM2524Q == 0) {
            return null;
        }
        m2548h0(parcel, iM2524Q, 8);
        return Long.valueOf(parcel.readLong());
    }

    /* JADX INFO: renamed from: M */
    public static w80[] m2520M(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, w80[] w80VarArr) throws IOException {
        byte[] bArr3 = f40.f3774q;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, f40.f3775r)) {
                C0933v1.m7860g("Unsupported meta version");
                return null;
            }
            int iM8603u = (int) xk1.m8603u(fileInputStream, 2);
            byte[] bArrM8602t = xk1.m8602t(fileInputStream, (int) xk1.m8603u(fileInputStream, 4), (int) xk1.m8603u(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                C0933v1.m7860g("Content found after the end of file");
                return null;
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM8602t);
            try {
                w80[] w80VarArrM2522O = m2522O(byteArrayInputStream, bArr2, iM8603u, w80VarArr);
                byteArrayInputStream.close();
                return w80VarArrM2522O;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(f40.f3769l, bArr2)) {
            C0933v1.m7860g("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            return null;
        }
        if (!Arrays.equals(bArr, bArr3)) {
            C0933v1.m7860g("Unsupported meta version");
            return null;
        }
        int iM8603u2 = (int) xk1.m8603u(fileInputStream, 1);
        byte[] bArrM8602t2 = xk1.m8602t(fileInputStream, (int) xk1.m8603u(fileInputStream, 4), (int) xk1.m8603u(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            C0933v1.m7860g("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrM8602t2);
        try {
            w80[] w80VarArrM2521N = m2521N(byteArrayInputStream2, iM8603u2, w80VarArr);
            byteArrayInputStream2.close();
            return w80VarArrM2521N;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    /* JADX INFO: renamed from: N */
    public static w80[] m2521N(ByteArrayInputStream byteArrayInputStream, int i, w80[] w80VarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new w80[0];
        }
        if (i != w80VarArr.length) {
            C0933v1.m7860g("Mismatched number of dex files found in metadata");
            return null;
        }
        String[] strArr = new String[i];
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            int iM8603u = (int) xk1.m8603u(byteArrayInputStream, 2);
            iArr[i2] = (int) xk1.m8603u(byteArrayInputStream, 2);
            strArr[i2] = new String(xk1.m8601s(byteArrayInputStream, iM8603u), StandardCharsets.UTF_8);
        }
        for (int i3 = 0; i3 < i; i3++) {
            w80 w80Var = w80VarArr[i3];
            if (!w80Var.f13768b.equals(strArr[i3])) {
                C0933v1.m7860g("Order of dexfiles in metadata did not match baseline");
                return null;
            }
            int i4 = iArr[i3];
            w80Var.f13771e = i4;
            w80Var.f13774h = m2514G(byteArrayInputStream, i4);
        }
        return w80VarArr;
    }

    /* JADX INFO: renamed from: O */
    public static w80[] m2522O(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i, w80[] w80VarArr) {
        w80 w80Var;
        if (byteArrayInputStream.available() == 0) {
            return new w80[0];
        }
        if (i != w80VarArr.length) {
            C0933v1.m7860g("Mismatched number of dex files found in metadata");
            return null;
        }
        for (int i2 = 0; i2 < i; i2++) {
            xk1.m8603u(byteArrayInputStream, 2);
            String str = new String(xk1.m8601s(byteArrayInputStream, (int) xk1.m8603u(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long jM8603u = xk1.m8603u(byteArrayInputStream, 4);
            int iM8603u = (int) xk1.m8603u(byteArrayInputStream, 2);
            if (w80VarArr.length <= 0) {
                w80Var = null;
                break;
            }
            int iIndexOf = str.indexOf("!");
            if (iIndexOf < 0) {
                iIndexOf = str.indexOf(":");
            }
            String strSubstring = iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
            int i3 = 0;
            while (true) {
                if (i3 >= w80VarArr.length) {
                    w80Var = null;
                    break;
                }
                if (w80VarArr[i3].f13768b.equals(strSubstring)) {
                    w80Var = w80VarArr[i3];
                    break;
                }
                i3++;
            }
            if (w80Var == null) {
                C0933v1.m7860g("Missing profile key: ".concat(str));
                return null;
            }
            w80Var.f13770d = jM8603u;
            int[] iArrM2514G = m2514G(byteArrayInputStream, iM8603u);
            if (Arrays.equals(bArr, f40.f3773p)) {
                w80Var.f13771e = iM8603u;
                w80Var.f13774h = iArrM2514G;
            }
        }
        return w80VarArr;
    }

    /* JADX INFO: renamed from: P */
    public static w80[] m2523P(FileInputStream fileInputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, f40.f3770m)) {
            C0933v1.m7860g("Unsupported version");
            return null;
        }
        int iM8603u = (int) xk1.m8603u(fileInputStream, 1);
        byte[] bArrM8602t = xk1.m8602t(fileInputStream, (int) xk1.m8603u(fileInputStream, 4), (int) xk1.m8603u(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            C0933v1.m7860g("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM8602t);
        try {
            w80[] w80VarArrM2525R = m2525R(byteArrayInputStream, str, iM8603u);
            byteArrayInputStream.close();
            return w80VarArrM2525R;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: Q */
    public static int m2524Q(Parcel parcel, int i) {
        return (i & (-65536)) != -65536 ? (char) (i >> 16) : parcel.readInt();
    }

    /* JADX INFO: renamed from: R */
    public static w80[] m2525R(ByteArrayInputStream byteArrayInputStream, String str, int i) throws IOException {
        int i2 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new w80[0];
        }
        w80[] w80VarArr = new w80[i];
        for (int i3 = 0; i3 < i; i3++) {
            int iM8603u = (int) xk1.m8603u(byteArrayInputStream, 2);
            int iM8603u2 = (int) xk1.m8603u(byteArrayInputStream, 2);
            w80VarArr[i3] = new w80(str, new String(xk1.m8601s(byteArrayInputStream, iM8603u), StandardCharsets.UTF_8), xk1.m8603u(byteArrayInputStream, 4), iM8603u2, (int) xk1.m8603u(byteArrayInputStream, 4), (int) xk1.m8603u(byteArrayInputStream, 4), new int[iM8603u2], new TreeMap());
        }
        int i4 = 0;
        while (i4 < i) {
            w80 w80Var = w80VarArr[i4];
            int iAvailable = byteArrayInputStream.available();
            int i5 = w80Var.f13772f;
            int i6 = w80Var.f13773g;
            TreeMap treeMap = w80Var.f13775i;
            int i7 = iAvailable - i5;
            int iM8603u3 = i2;
            while (byteArrayInputStream.available() > i7) {
                iM8603u3 += (int) xk1.m8603u(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(iM8603u3), 1);
                int iM8603u4 = (int) xk1.m8603u(byteArrayInputStream, 2);
                while (iM8603u4 > 0) {
                    xk1.m8603u(byteArrayInputStream, 2);
                    int iM8603u5 = (int) xk1.m8603u(byteArrayInputStream, 1);
                    if (iM8603u5 != 6 && iM8603u5 != 7) {
                        while (iM8603u5 > 0) {
                            xk1.m8603u(byteArrayInputStream, 1);
                            int i8 = i2;
                            int i9 = i4;
                            for (int iM8603u6 = (int) xk1.m8603u(byteArrayInputStream, 1); iM8603u6 > 0; iM8603u6--) {
                                xk1.m8603u(byteArrayInputStream, 2);
                            }
                            iM8603u5--;
                            i2 = i8;
                            i4 = i9;
                        }
                    }
                    iM8603u4--;
                    i2 = i2;
                    i4 = i4;
                }
            }
            int i10 = i2;
            int i11 = i4;
            if (byteArrayInputStream.available() != i7) {
                C0933v1.m7860g("Read too much data during profile line parse");
                return null;
            }
            w80Var.f13774h = m2514G(byteArrayInputStream, w80Var.f13771e);
            BitSet bitSetValueOf = BitSet.valueOf(xk1.m8601s(byteArrayInputStream, (((i6 * 2) + 7) & (-8)) / 8));
            for (int i12 = i10; i12 < i6; i12++) {
                int i13 = bitSetValueOf.get(i12) ? 2 : i10;
                if (bitSetValueOf.get(i12 + i6)) {
                    i13 |= 4;
                }
                if (i13 != 0) {
                    Integer numValueOf = (Integer) treeMap.get(Integer.valueOf(i12));
                    if (numValueOf == null) {
                        numValueOf = Integer.valueOf(i10);
                    }
                    treeMap.put(Integer.valueOf(i12), Integer.valueOf(i13 | numValueOf.intValue()));
                }
            }
            i4 = i11 + 1;
            i2 = i10;
        }
        return w80VarArr;
    }

    /* JADX INFO: renamed from: S */
    public static void m2526S(Status status, Object obj, TaskCompletionSource taskCompletionSource) {
        if (status.m1513c()) {
            taskCompletionSource.setResult(obj);
        } else {
            taskCompletionSource.setException(v41.m7891k(status));
        }
    }

    /* JADX INFO: renamed from: U */
    public static void m2527U(Parcel parcel, int i) {
        parcel.setDataPosition(parcel.dataPosition() + m2524Q(parcel, i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [hf0] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.ArrayList] */
    /* JADX INFO: renamed from: V */
    public static void m2528V(ArrayList arrayList) {
        ?? arrayList2;
        Iterator it = m2531Y().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            try {
                List installedPackages = m2566v().getInstalledPackages(0, iIntValue);
                installedPackages.getClass();
                arrayList2 = new ArrayList(AbstractC0699os.m6302H(installedPackages, 10));
                Iterator it2 = installedPackages.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((PackageInfo) it2.next()).packageName);
                }
            } catch (Throwable unused) {
                arrayList2 = hf0.f4949a;
            }
            for (Object obj : AbstractC0617ms.m5445e0(AbstractC0617ms.m5433S(arrayList2, arrayList))) {
                obj.getClass();
                try {
                    m2566v().stopPackage((String) obj, iIntValue);
                } catch (Throwable unused2) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: W */
    public static boolean m2529W(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, w80[] w80VarArr) throws IOException {
        int i;
        long j;
        int length;
        byte[] bArr2 = f40.f3773p;
        byte[] bArr3 = f40.f3772o;
        byte[] bArr4 = f40.f3769l;
        int i2 = 0;
        if (!Arrays.equals(bArr, bArr4)) {
            byte[] bArr5 = f40.f3770m;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] bArrM2547h = m2547h(w80VarArr, bArr5);
                xk1.m8575K(byteArrayOutputStream, w80VarArr.length, 1);
                xk1.m8575K(byteArrayOutputStream, bArrM2547h.length, 4);
                byte[] bArrM8585c = xk1.m8585c(bArrM2547h);
                xk1.m8575K(byteArrayOutputStream, bArrM8585c.length, 4);
                byteArrayOutputStream.write(bArrM8585c);
                return true;
            }
            if (Arrays.equals(bArr, bArr3)) {
                xk1.m8575K(byteArrayOutputStream, w80VarArr.length, 1);
                for (w80 w80Var : w80VarArr) {
                    int size = w80Var.f13775i.size() * 4;
                    String strM2565u = m2565u(w80Var.f13767a, w80Var.f13768b, bArr3);
                    Charset charset = StandardCharsets.UTF_8;
                    xk1.m8576L(byteArrayOutputStream, strM2565u.getBytes(charset).length);
                    xk1.m8576L(byteArrayOutputStream, w80Var.f13774h.length);
                    xk1.m8575K(byteArrayOutputStream, size, 4);
                    xk1.m8575K(byteArrayOutputStream, w80Var.f13769c, 4);
                    byteArrayOutputStream.write(strM2565u.getBytes(charset));
                    Iterator it = w80Var.f13775i.keySet().iterator();
                    while (it.hasNext()) {
                        xk1.m8576L(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        xk1.m8576L(byteArrayOutputStream, 0);
                    }
                    for (int i3 : w80Var.f13774h) {
                        xk1.m8576L(byteArrayOutputStream, i3);
                    }
                }
                return true;
            }
            byte[] bArr6 = f40.f3771n;
            if (Arrays.equals(bArr, bArr6)) {
                byte[] bArrM2547h2 = m2547h(w80VarArr, bArr6);
                xk1.m8575K(byteArrayOutputStream, w80VarArr.length, 1);
                xk1.m8575K(byteArrayOutputStream, bArrM2547h2.length, 4);
                byte[] bArrM8585c2 = xk1.m8585c(bArrM2547h2);
                xk1.m8575K(byteArrayOutputStream, bArrM8585c2.length, 4);
                byteArrayOutputStream.write(bArrM8585c2);
                return true;
            }
            if (!Arrays.equals(bArr, bArr2)) {
                return false;
            }
            xk1.m8576L(byteArrayOutputStream, w80VarArr.length);
            for (w80 w80Var2 : w80VarArr) {
                String str = w80Var2.f13767a;
                TreeMap treeMap = w80Var2.f13775i;
                String strM2565u2 = m2565u(str, w80Var2.f13768b, bArr2);
                Charset charset2 = StandardCharsets.UTF_8;
                xk1.m8576L(byteArrayOutputStream, strM2565u2.getBytes(charset2).length);
                xk1.m8576L(byteArrayOutputStream, treeMap.size());
                xk1.m8576L(byteArrayOutputStream, w80Var2.f13774h.length);
                xk1.m8575K(byteArrayOutputStream, w80Var2.f13769c, 4);
                byteArrayOutputStream.write(strM2565u2.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    xk1.m8576L(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i4 : w80Var2.f13774h) {
                    xk1.m8576L(byteArrayOutputStream, i4);
                }
            }
            return true;
        }
        ArrayList arrayList = new ArrayList(3);
        ArrayList arrayList2 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            xk1.m8576L(byteArrayOutputStream2, w80VarArr.length);
            int i5 = 2;
            int i6 = 2;
            for (w80 w80Var3 : w80VarArr) {
                xk1.m8575K(byteArrayOutputStream2, w80Var3.f13769c, 4);
                xk1.m8575K(byteArrayOutputStream2, w80Var3.f13770d, 4);
                xk1.m8575K(byteArrayOutputStream2, w80Var3.f13773g, 4);
                String strM2565u3 = m2565u(w80Var3.f13767a, w80Var3.f13768b, bArr4);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = strM2565u3.getBytes(charset3).length;
                xk1.m8576L(byteArrayOutputStream2, length2);
                i6 = i6 + 14 + length2;
                byteArrayOutputStream2.write(strM2565u3.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i6 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i6 + ", does not match actual size " + byteArray.length);
            }
            x33 x33Var = new x33(1, byteArray, false);
            byteArrayOutputStream2.close();
            arrayList.add(x33Var);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i7 = 0;
            int i8 = 0;
            while (i7 < w80VarArr.length) {
                try {
                    w80 w80Var4 = w80VarArr[i7];
                    xk1.m8576L(byteArrayOutputStream3, i7);
                    xk1.m8576L(byteArrayOutputStream3, w80Var4.f13771e);
                    i8 = i8 + 4 + (w80Var4.f13771e * i5);
                    int[] iArr = w80Var4.f13774h;
                    int length3 = iArr.length;
                    int i9 = i2;
                    while (i2 < length3) {
                        int i10 = iArr[i2];
                        xk1.m8576L(byteArrayOutputStream3, i10 - i9);
                        i2++;
                        i5 = i5;
                        i9 = i10;
                    }
                    i7++;
                    i2 = 0;
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream3.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
            int i11 = i5;
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i8 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i8 + ", does not match actual size " + byteArray2.length);
            }
            x33 x33Var2 = new x33(3, byteArray2, true);
            byteArrayOutputStream3.close();
            arrayList.add(x33Var2);
            ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
            int i12 = 0;
            for (int i13 = 0; i13 < w80VarArr.length; i13++) {
                try {
                    w80 w80Var5 = w80VarArr[i13];
                    Iterator it3 = w80Var5.f13775i.entrySet().iterator();
                    int iIntValue = 0;
                    while (it3.hasNext()) {
                        iIntValue |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                    try {
                        m2538c0(byteArrayOutputStream5, iIntValue, w80Var5);
                        byte[] byteArray3 = byteArrayOutputStream5.toByteArray();
                        byteArrayOutputStream5.close();
                        ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                        try {
                            m2540d0(byteArrayOutputStream6, w80Var5);
                            byte[] byteArray4 = byteArrayOutputStream6.toByteArray();
                            byteArrayOutputStream6.close();
                            xk1.m8576L(byteArrayOutputStream4, i13);
                            int length4 = byteArray3.length + 2 + byteArray4.length;
                            int i14 = i12 + 6;
                            xk1.m8575K(byteArrayOutputStream4, length4, 4);
                            xk1.m8576L(byteArrayOutputStream4, iIntValue);
                            byteArrayOutputStream4.write(byteArray3);
                            byteArrayOutputStream4.write(byteArray4);
                            i12 = i14 + length4;
                        } catch (Throwable th3) {
                            try {
                                byteArrayOutputStream6.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    } catch (Throwable th5) {
                        try {
                            byteArrayOutputStream5.close();
                            throw th5;
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                            throw th5;
                        }
                    }
                } catch (Throwable th7) {
                    try {
                        byteArrayOutputStream4.close();
                        throw th7;
                    } catch (Throwable th8) {
                        th7.addSuppressed(th8);
                        throw th7;
                    }
                }
            }
            byte[] byteArray5 = byteArrayOutputStream4.toByteArray();
            if (i12 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i12 + ", does not match actual size " + byteArray5.length);
            }
            x33 x33Var3 = new x33(4, byteArray5, true);
            byteArrayOutputStream4.close();
            arrayList.add(x33Var3);
            long size2 = 12 + ((long) (arrayList.size() * 16));
            xk1.m8575K(byteArrayOutputStream, arrayList.size(), 4);
            int i15 = 0;
            while (i15 < arrayList.size()) {
                x33 x33Var4 = (x33) arrayList.get(i15);
                int i16 = x33Var4.f14224a;
                byte[] bArr7 = x33Var4.f14225b;
                if (i16 != 1) {
                    i = i11;
                    if (i16 == i) {
                        j = 1;
                    } else if (i16 == 3) {
                        j = 2;
                    } else if (i16 == 4) {
                        j = 3;
                    } else {
                        if (i16 != 5) {
                            throw null;
                        }
                        j = 4;
                    }
                } else {
                    i = i11;
                    j = 0;
                }
                xk1.m8575K(byteArrayOutputStream, j, 4);
                xk1.m8575K(byteArrayOutputStream, size2, 4);
                if (x33Var4.f14226c) {
                    long length5 = bArr7.length;
                    byte[] bArrM8585c3 = xk1.m8585c(bArr7);
                    arrayList2.add(bArrM8585c3);
                    xk1.m8575K(byteArrayOutputStream, bArrM8585c3.length, 4);
                    xk1.m8575K(byteArrayOutputStream, length5, 4);
                    length = bArrM8585c3.length;
                } else {
                    arrayList2.add(bArr7);
                    xk1.m8575K(byteArrayOutputStream, bArr7.length, 4);
                    xk1.m8575K(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += (long) length;
                i15++;
                i11 = i;
            }
            for (int i17 = 0; i17 < arrayList2.size(); i17++) {
                byteArrayOutputStream.write((byte[]) arrayList2.get(i17));
            }
            return true;
        } catch (Throwable th9) {
            try {
                byteArrayOutputStream2.close();
                throw th9;
            } catch (Throwable th10) {
                th9.addSuppressed(th10);
                throw th9;
            }
        }
    }

    /* JADX INFO: renamed from: X */
    public static boolean m2530X(Status status, Object obj, TaskCompletionSource taskCompletionSource) {
        return status.m1513c() ? taskCompletionSource.trySetResult(obj) : taskCompletionSource.trySetException(v41.m7891k(status));
    }

    /* JADX INFO: renamed from: Y */
    public static List m2531Y() {
        hf0 hf0Var = hf0.f4949a;
        try {
            List users = BUserManager.get().getUsers();
            if (users == null) {
                users = hf0Var;
            }
            ArrayList arrayList = new ArrayList(AbstractC0699os.m6302H(users, 10));
            Iterator it = users.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((BUserInfo) it.next()).id));
            }
            return AbstractC0617ms.m5436V(arrayList);
        } catch (Throwable unused) {
            return hf0Var;
        }
    }

    /* JADX INFO: renamed from: Z */
    public static int m2532Z(Parcel parcel) {
        int i = parcel.readInt();
        int iM2524Q = m2524Q(parcel, i);
        char c = (char) i;
        int iDataPosition = parcel.dataPosition();
        if (c != 20293) {
            throw new C0961vt("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(i))), parcel);
        }
        int i2 = iM2524Q + iDataPosition;
        if (i2 >= iDataPosition && i2 <= parcel.dataSize()) {
            return i2;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(iDataPosition).length() + 32 + String.valueOf(i2).length());
        sb.append("Size read is invalid start=");
        sb.append(iDataPosition);
        sb.append(" end=");
        sb.append(i2);
        throw new C0961vt(sb.toString(), parcel);
    }

    /* JADX INFO: renamed from: a */
    public static final int m2533a(char c) {
        if ('0' <= c && c < ':') {
            return c - '0';
        }
        if ('a' <= c && c < 'g') {
            return c - 'W';
        }
        if ('A' <= c && c < 'G') {
            return c - '7';
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c);
    }

    /* JADX INFO: renamed from: a0 */
    public static void m2534a0(ByteArrayOutputStream byteArrayOutputStream, w80 w80Var) throws IOException {
        m2540d0(byteArrayOutputStream, w80Var);
        int i = w80Var.f13773g;
        int[] iArr = w80Var.f13774h;
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int i4 = iArr[i2];
            xk1.m8576L(byteArrayOutputStream, i4 - i3);
            i2++;
            i3 = i4;
        }
        byte[] bArr = new byte[(((i * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : w80Var.f13775i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if ((iIntValue2 & 2) != 0) {
                int i5 = iIntValue / 8;
                bArr[i5] = (byte) (bArr[i5] | (1 << (iIntValue % 8)));
            }
            if ((iIntValue2 & 4) != 0) {
                int i6 = iIntValue + i;
                int i7 = i6 / 8;
                bArr[i7] = (byte) ((1 << (i6 % 8)) | bArr[i7]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    /* JADX INFO: renamed from: b */
    public static float m2535b(float f, float f2, float f3) {
        if (f < f2) {
            return f2;
        }
        return f > f3 ? f3 : f;
    }

    /* JADX INFO: renamed from: b0 */
    public static void m2536b0(ByteArrayOutputStream byteArrayOutputStream, w80 w80Var, String str) throws IOException {
        Charset charset = StandardCharsets.UTF_8;
        xk1.m8576L(byteArrayOutputStream, str.getBytes(charset).length);
        xk1.m8576L(byteArrayOutputStream, w80Var.f13771e);
        xk1.m8575K(byteArrayOutputStream, w80Var.f13772f, 4);
        xk1.m8575K(byteArrayOutputStream, w80Var.f13769c, 4);
        xk1.m8575K(byteArrayOutputStream, w80Var.f13773g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    /* JADX INFO: renamed from: c */
    public static int m2537c(int i, int i2, int i3) {
        if (i < i2) {
            return i2;
        }
        return i > i3 ? i3 : i;
    }

    /* JADX INFO: renamed from: c0 */
    public static void m2538c0(ByteArrayOutputStream byteArrayOutputStream, int i, w80 w80Var) throws IOException {
        int i2 = w80Var.f13773g;
        byte[] bArr = new byte[(((Integer.bitCount(i & (-2)) * i2) + 7) & (-8)) / 8];
        for (Map.Entry entry : w80Var.f13775i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            int i3 = 0;
            for (int i4 = 1; i4 <= 4; i4 <<= 1) {
                if (i4 != 1 && (i4 & i) != 0) {
                    if ((i4 & iIntValue2) == i4) {
                        int i5 = (i3 * i2) + iIntValue;
                        int i6 = i5 / 8;
                        bArr[i6] = (byte) ((1 << (i5 % 8)) | bArr[i6]);
                    }
                    i3++;
                }
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    /* JADX INFO: renamed from: d */
    public static int m2539d(Comparable comparable, Comparable comparable2) {
        if (comparable == null) {
            return comparable2 == null ? 0 : -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    /* JADX INFO: renamed from: d0 */
    public static void m2540d0(ByteArrayOutputStream byteArrayOutputStream, w80 w80Var) {
        int i = 0;
        for (Map.Entry entry : w80Var.f13775i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                xk1.m8576L(byteArrayOutputStream, iIntValue - i);
                xk1.m8576L(byteArrayOutputStream, 0);
                i = iIntValue;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static BigDecimal m2541e(Parcel parcel, int i) {
        int iM2524Q = m2524Q(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM2524Q == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        int i2 = parcel.readInt();
        parcel.setDataPosition(iDataPosition + iM2524Q);
        return new BigDecimal(new BigInteger(bArrCreateByteArray), i2);
    }

    /* JADX INFO: renamed from: e0 */
    public static String m2542e0(String str, Object... objArr) {
        int length;
        int length2;
        int iIndexOf;
        String strM5069j;
        int i = 0;
        int i2 = 0;
        while (true) {
            length = objArr.length;
            if (i2 >= length) {
                break;
            }
            Object obj = objArr[i2];
            if (obj == null) {
                strM5069j = "null";
            } else {
                try {
                    strM5069j = obj.toString();
                } catch (Exception e) {
                    String strM5068i = li2.m5068i(obj.getClass().getName(), "@", Integer.toHexString(System.identityHashCode(obj)));
                    Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(strM5068i), (Throwable) e);
                    strM5069j = li2.m5069j("<", strM5068i, " threw ", e.getClass().getName(), ">");
                }
            }
            objArr[i2] = strM5069j;
            i2++;
        }
        StringBuilder sb = new StringBuilder(str.length() + (length * 16));
        int i3 = 0;
        while (true) {
            length2 = objArr.length;
            if (i >= length2 || (iIndexOf = str.indexOf("%s", i3)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i3, iIndexOf);
            sb.append(objArr[i]);
            i++;
            i3 = iIndexOf + 2;
        }
        sb.append((CharSequence) str, i3, str.length());
        if (i < length2) {
            sb.append(" [");
            sb.append(objArr[i]);
            for (int i4 = i + 1; i4 < objArr.length; i4++) {
                sb.append(", ");
                sb.append(objArr[i4]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: f */
    public static Bundle m2543f(Parcel parcel, int i) {
        int iM2524Q = m2524Q(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM2524Q == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iM2524Q);
        return bundle;
    }

    /* JADX INFO: renamed from: f0 */
    public static void m2544f0(Parcel parcel, int i, int i2) {
        int iM2524Q = m2524Q(parcel, i);
        if (iM2524Q == i2) {
            return;
        }
        String hexString = Integer.toHexString(iM2524Q);
        int length = String.valueOf(i2).length();
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + length + 19 + String.valueOf(iM2524Q).length() + 4 + 1);
        sb.append("Expected size ");
        sb.append(i2);
        sb.append(" got ");
        sb.append(iM2524Q);
        sb.append(" (0x");
        sb.append(hexString);
        sb.append(")");
        throw new C0961vt(sb.toString(), parcel);
    }

    /* JADX INFO: renamed from: g */
    public static byte[] m2545g(Parcel parcel, int i) {
        int iM2524Q = m2524Q(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM2524Q == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iM2524Q);
        return bArrCreateByteArray;
    }

    /* JADX INFO: renamed from: g0 */
    public static void m2546g0(int i, int i2) {
        String strM8373L;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strM8373L = wx0.m8373L("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    xv2.m8662e(String.valueOf(i2).length() + 15, "negative size: ", i2);
                    return;
                }
                strM8373L = wx0.m8373L("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strM8373L);
        }
    }

    /* JADX INFO: renamed from: h */
    public static byte[] m2547h(w80[] w80VarArr, byte[] bArr) throws IOException {
        int i = 0;
        int length = 0;
        for (w80 w80Var : w80VarArr) {
            length += ((((w80Var.f13773g * 2) + 7) & (-8)) / 8) + (w80Var.f13771e * 2) + m2565u(w80Var.f13767a, w80Var.f13768b, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + w80Var.f13772f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        if (Arrays.equals(bArr, f40.f3771n)) {
            int length2 = w80VarArr.length;
            while (i < length2) {
                w80 w80Var2 = w80VarArr[i];
                m2536b0(byteArrayOutputStream, w80Var2, m2565u(w80Var2.f13767a, w80Var2.f13768b, bArr));
                m2534a0(byteArrayOutputStream, w80Var2);
                i++;
            }
        } else {
            for (w80 w80Var3 : w80VarArr) {
                m2536b0(byteArrayOutputStream, w80Var3, m2565u(w80Var3.f13767a, w80Var3.f13768b, bArr));
            }
            int length3 = w80VarArr.length;
            while (i < length3) {
                m2534a0(byteArrayOutputStream, w80VarArr[i]);
                i++;
            }
        }
        if (byteArrayOutputStream.size() == length) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + length);
    }

    /* JADX INFO: renamed from: h0 */
    public static void m2548h0(Parcel parcel, int i, int i2) {
        if (i == i2) {
            return;
        }
        String hexString = Integer.toHexString(i);
        int length = String.valueOf(i2).length();
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + length + 19 + String.valueOf(i).length() + 4 + 1);
        sb.append("Expected size ");
        sb.append(i2);
        sb.append(" got ");
        sb.append(i);
        sb.append(" (0x");
        sb.append(hexString);
        sb.append(")");
        throw new C0961vt(sb.toString(), parcel);
    }

    /* JADX INFO: renamed from: i */
    public static int[] m2549i(Parcel parcel, int i) {
        int iM2524Q = m2524Q(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM2524Q == 0) {
            return null;
        }
        int[] iArrCreateIntArray = parcel.createIntArray();
        parcel.setDataPosition(iDataPosition + iM2524Q);
        return iArrCreateIntArray;
    }

    /* JADX INFO: renamed from: i0 */
    public static ECPrivateKey m2550i0(ma3 ma3Var, byte[] bArr) throws NoSuchAlgorithmException {
        ECPrivateKeySpec eCPrivateKeySpec = new ECPrivateKeySpec(new BigInteger(1, bArr), m2556l0(ma3Var));
        ja2 ja2Var = ja2.f6095r;
        List list = Collections.EMPTY_LIST;
        return (ECPrivateKey) ((KeyFactory) ja2Var.m4424E("EC")).generatePrivate(eCPrivateKeySpec);
    }

    /* JADX INFO: renamed from: j */
    public static Parcelable m2551j(Parcel parcel, int i, Parcelable.Creator creator) {
        int iM2524Q = m2524Q(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM2524Q == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iM2524Q);
        return parcelable;
    }

    /* JADX INFO: renamed from: j0 */
    public static void m2552j0(int i, int i2, int i3) {
        String strM2554k0;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strM2554k0 = m2554k0(i, i3, "start index");
            } else {
                strM2554k0 = (i2 < 0 || i2 > i3) ? m2554k0(i2, i3, "end index") : wx0.m8373L("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strM2554k0);
        }
    }

    /* JADX INFO: renamed from: k */
    public static String m2553k(Parcel parcel, int i) {
        int iM2524Q = m2524Q(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM2524Q == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iM2524Q);
        return string;
    }

    /* JADX INFO: renamed from: k0 */
    public static String m2554k0(int i, int i2, String str) {
        if (i < 0) {
            return wx0.m8373L("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return wx0.m8373L("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        xv2.m8662e(String.valueOf(i2).length() + 15, "negative size: ", i2);
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static ArrayList m2555l(Parcel parcel, int i) {
        int iM2524Q = m2524Q(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM2524Q == 0) {
            return null;
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(iDataPosition + iM2524Q);
        return arrayListCreateStringArrayList;
    }

    /* JADX INFO: renamed from: l0 */
    public static ECParameterSpec m2556l0(ma3 ma3Var) throws NoSuchAlgorithmException {
        int iOrdinal = ma3Var.ordinal();
        if (iOrdinal == 0) {
            return sn3.f12068a;
        }
        if (iOrdinal == 1) {
            return sn3.f12069b;
        }
        if (iOrdinal == 2) {
            return sn3.f12070c;
        }
        throw new NoSuchAlgorithmException("curve not implemented:".concat(ma3Var.toString()));
    }

    /* JADX INFO: renamed from: m */
    public static Object[] m2557m(Parcel parcel, int i, Parcelable.Creator creator) {
        int iM2524Q = m2524Q(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM2524Q == 0) {
            return null;
        }
        Object[] objArrCreateTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iM2524Q);
        return objArrCreateTypedArray;
    }

    /* JADX INFO: renamed from: m0 */
    public static ECPoint m2558m0(EllipticCurve ellipticCurve, na3 na3Var, byte[] bArr) throws GeneralSecurityException {
        int iBitLength = (sn3.m7331d(ellipticCurve).subtract(BigInteger.ONE).bitLength() + 7) / 8;
        int iOrdinal = na3Var.ordinal();
        boolean z = false;
        if (iOrdinal == 0) {
            int length = bArr.length;
            if (length != iBitLength + iBitLength + 1) {
                xv2.m8669l("invalid point size");
                return null;
            }
            if (bArr[0] != 4) {
                xv2.m8669l("invalid point format");
                return null;
            }
            int i = iBitLength + 1;
            ECPoint eCPoint = new ECPoint(new BigInteger(1, Arrays.copyOfRange(bArr, 1, i)), new BigInteger(1, Arrays.copyOfRange(bArr, i, length)));
            sn3.m7333f(eCPoint, ellipticCurve);
            return eCPoint;
        }
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                throw new GeneralSecurityException("invalid format:".concat(na3Var.toString()));
            }
            int i2 = iBitLength + iBitLength;
            int length2 = bArr.length;
            if (length2 != i2) {
                xv2.m8669l("invalid point size");
                return null;
            }
            ECPoint eCPoint2 = new ECPoint(new BigInteger(1, Arrays.copyOf(bArr, iBitLength)), new BigInteger(1, Arrays.copyOfRange(bArr, iBitLength, length2)));
            sn3.m7333f(eCPoint2, ellipticCurve);
            return eCPoint2;
        }
        int i3 = iBitLength + 1;
        BigInteger bigIntegerM7331d = sn3.m7331d(ellipticCurve);
        int length3 = bArr.length;
        if (length3 != i3) {
            xv2.m8669l("compressed point has wrong length");
            return null;
        }
        byte b = bArr[0];
        if (b != 2) {
            if (b != 3) {
                xv2.m8669l("invalid format");
                return null;
            }
            z = true;
        }
        BigInteger bigInteger = new BigInteger(1, Arrays.copyOfRange(bArr, 1, length3));
        if (bigInteger.signum() != -1 && bigInteger.compareTo(bigIntegerM7331d) < 0) {
            return new ECPoint(bigInteger, m2561o0(bigInteger, z, ellipticCurve));
        }
        xv2.m8669l("x is out of range");
        return null;
    }

    /* JADX INFO: renamed from: n */
    public static ArrayList m2559n(Parcel parcel, int i, Parcelable.Creator creator) {
        int iM2524Q = m2524Q(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iM2524Q == 0) {
            return null;
        }
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(iDataPosition + iM2524Q);
        return arrayListCreateTypedArrayList;
    }

    /* JADX INFO: renamed from: n0 */
    public static byte[] m2560n0(ECPrivateKey eCPrivateKey, ECPublicKey eCPublicKey) throws GeneralSecurityException {
        try {
            if (!sn3.m7334g(eCPublicKey.getParams(), eCPrivateKey.getParams())) {
                throw new GeneralSecurityException("invalid public key spec");
            }
            ECPoint w = eCPublicKey.getW();
            sn3.m7333f(w, eCPrivateKey.getParams().getCurve());
            ECPublicKeySpec eCPublicKeySpec = new ECPublicKeySpec(w, eCPrivateKey.getParams());
            ja2 ja2Var = ja2.f6095r;
            List list = Collections.EMPTY_LIST;
            PublicKey publicKeyGeneratePublic = ((KeyFactory) ja2Var.m4424E("EC")).generatePublic(eCPublicKeySpec);
            KeyAgreement keyAgreement = (KeyAgreement) ja2.f6093p.m4424E("ECDH");
            keyAgreement.init(eCPrivateKey);
            try {
                keyAgreement.doPhase(publicKeyGeneratePublic, true);
                byte[] bArrGenerateSecret = keyAgreement.generateSecret();
                EllipticCurve curve = eCPrivateKey.getParams().getCurve();
                BigInteger bigInteger = new BigInteger(1, bArrGenerateSecret);
                if (bigInteger.signum() == -1 || bigInteger.compareTo(sn3.m7331d(curve)) >= 0) {
                    throw new GeneralSecurityException("shared secret is out of range");
                }
                m2561o0(bigInteger, true, curve);
                return bArrGenerateSecret;
            } catch (IllegalStateException e) {
                throw new GeneralSecurityException(e);
            }
        } catch (IllegalArgumentException | NullPointerException e2) {
            throw new GeneralSecurityException(e2);
        }
    }

    /* JADX INFO: renamed from: o0 */
    public static BigInteger m2561o0(BigInteger bigInteger, boolean z, EllipticCurve ellipticCurve) throws GeneralSecurityException {
        BigInteger bigIntegerM7331d = sn3.m7331d(ellipticCurve);
        BigInteger bigIntegerMod = bigInteger.multiply(bigInteger).add(ellipticCurve.getA()).multiply(bigInteger).add(ellipticCurve.getB()).mod(bigIntegerM7331d);
        if (bigIntegerM7331d.signum() != 1) {
            throw new InvalidAlgorithmParameterException("p must be positive");
        }
        BigInteger bigIntegerMod2 = bigIntegerMod.mod(bigIntegerM7331d);
        BigInteger bigIntegerAdd = BigInteger.ZERO;
        if (!bigIntegerMod2.equals(bigIntegerAdd)) {
            if (bigIntegerM7331d.testBit(0) && bigIntegerM7331d.testBit(1)) {
                bigIntegerAdd = bigIntegerMod2.modPow(bigIntegerM7331d.add(BigInteger.ONE).shiftRight(2), bigIntegerM7331d);
            } else if (!bigIntegerM7331d.testBit(0) || bigIntegerM7331d.testBit(1)) {
                bigIntegerAdd = null;
            } else {
                bigIntegerAdd = BigInteger.ONE;
                BigInteger bigIntegerShiftRight = bigIntegerM7331d.subtract(bigIntegerAdd).shiftRight(1);
                int i = 0;
                while (true) {
                    BigInteger bigIntegerMod3 = bigIntegerAdd.multiply(bigIntegerAdd).subtract(bigIntegerMod2).mod(bigIntegerM7331d);
                    if (!bigIntegerMod3.equals(BigInteger.ZERO)) {
                        BigInteger bigIntegerModPow = bigIntegerMod3.modPow(bigIntegerShiftRight, bigIntegerM7331d);
                        BigInteger bigIntegerMod4 = BigInteger.ONE;
                        if (bigIntegerModPow.add(bigIntegerMod4).equals(bigIntegerM7331d)) {
                            BigInteger bigIntegerShiftRight2 = bigIntegerM7331d.add(bigIntegerMod4).shiftRight(1);
                            BigInteger bigIntegerMod5 = bigIntegerAdd;
                            for (int iBitLength = bigIntegerShiftRight2.bitLength() - 2; iBitLength >= 0; iBitLength--) {
                                BigInteger bigIntegerMultiply = bigIntegerMod5.multiply(bigIntegerMod4);
                                bigIntegerMod5 = bigIntegerMod5.multiply(bigIntegerMod5).add(bigIntegerMod4.multiply(bigIntegerMod4).mod(bigIntegerM7331d).multiply(bigIntegerMod3)).mod(bigIntegerM7331d);
                                BigInteger bigIntegerMod6 = bigIntegerMultiply.add(bigIntegerMultiply).mod(bigIntegerM7331d);
                                if (bigIntegerShiftRight2.testBit(iBitLength)) {
                                    BigInteger bigIntegerMod7 = bigIntegerMod5.multiply(bigIntegerAdd).add(bigIntegerMod6.multiply(bigIntegerMod3)).mod(bigIntegerM7331d);
                                    bigIntegerMod4 = bigIntegerAdd.multiply(bigIntegerMod6).add(bigIntegerMod5).mod(bigIntegerM7331d);
                                    bigIntegerMod5 = bigIntegerMod7;
                                } else {
                                    bigIntegerMod4 = bigIntegerMod6;
                                }
                            }
                            bigIntegerAdd = bigIntegerMod5;
                        } else {
                            if (!bigIntegerModPow.equals(bigIntegerMod4)) {
                                throw new InvalidAlgorithmParameterException("p is not prime");
                            }
                            bigIntegerAdd = bigIntegerAdd.add(bigIntegerMod4);
                            i++;
                            if (i == 128 && !bigIntegerM7331d.isProbablePrime(80)) {
                                throw new InvalidAlgorithmParameterException("p is not prime");
                            }
                        }
                    }
                }
            }
            if (bigIntegerAdd != null && bigIntegerAdd.multiply(bigIntegerAdd).mod(bigIntegerM7331d).compareTo(bigIntegerMod2) != 0) {
                xv2.m8669l("Could not find a modular square root");
                return null;
            }
        }
        return z != bigIntegerAdd.testBit(0) ? bigIntegerM7331d.subtract(bigIntegerAdd).mod(bigIntegerM7331d) : bigIntegerAdd;
    }

    /* JADX INFO: renamed from: q */
    public static int m2562q(String str, byte[] bArr, int i, int i2) {
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        if (bytes.length - i > i2) {
            throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
        }
        System.arraycopy(bytes, 0, bArr, i, bytes.length);
        return i + bytes.length;
    }

    /* JADX INFO: renamed from: s */
    public static void m2563s(Parcel parcel, int i) {
        if (parcel.dataPosition() == i) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 26);
        sb.append("Overread allowed size end=");
        sb.append(i);
        throw new C0961vt(sb.toString(), parcel);
    }

    /* JADX INFO: renamed from: t */
    public static boolean m2564t(int i) {
        if (m2531Y().contains(Integer.valueOf(i))) {
            return true;
        }
        try {
            return BUserManager.get().createUser(i) != null || m2531Y().contains(Integer.valueOf(i));
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: u */
    public static String m2565u(String str, String str2, byte[] bArr) {
        byte[] bArr2 = f40.f3772o;
        byte[] bArr3 = f40.f3773p;
        Object obj = (Arrays.equals(bArr, bArr3) || Arrays.equals(bArr, bArr2)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(obj)) {
                return str2.replace(":", "!");
            }
            if (":".equals(obj)) {
                return str2.replace("!", ":");
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (str2.contains("!") || str2.contains(":")) {
                if ("!".equals(obj)) {
                    return str2.replace(":", "!");
                }
                if (":".equals(obj)) {
                    return str2.replace("!", ":");
                }
            } else if (!str2.endsWith(".apk")) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                return li2.m5071l(sb, (Arrays.equals(bArr, bArr3) || Arrays.equals(bArr, bArr2)) ? ":" : "!", str2);
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: v */
    public static GameSpaceCore m2566v() {
        GameSpaceCore gameSpaceCore = GameSpaceCore.get();
        gameSpaceCore.getClass();
        return gameSpaceCore;
    }

    /* JADX INFO: renamed from: w */
    public static int m2567w(List list, InputStream inputStream, cw1 cw1Var) throws IOException {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new p42(inputStream, cw1Var);
        }
        inputStream.mark(5242880);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                int iMo227e = ((q31) list.get(i)).mo227e(inputStream, cw1Var);
                inputStream.reset();
                if (iMo227e != -1) {
                    return iMo227e;
                }
            } catch (Throwable th) {
                inputStream.reset();
                throw th;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: x */
    public static ImageHeaderParser$ImageType m2568x(List list, InputStream inputStream, cw1 cw1Var) throws IOException {
        if (inputStream == null) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new p42(inputStream, cw1Var);
        }
        inputStream.mark(5242880);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                ImageHeaderParser$ImageType imageHeaderParser$ImageTypeMo225c = ((q31) list.get(i)).mo225c(inputStream);
                inputStream.reset();
                if (imageHeaderParser$ImageTypeMo225c != ImageHeaderParser$ImageType.UNKNOWN) {
                    return imageHeaderParser$ImageTypeMo225c;
                }
            } catch (Throwable th) {
                inputStream.reset();
                throw th;
            }
        }
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    /* JADX INFO: renamed from: y */
    public static ImageHeaderParser$ImageType m2569y(List list, ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                ImageHeaderParser$ImageType imageHeaderParser$ImageTypeMo223a = ((q31) list.get(i)).mo223a(byteBuffer);
                AtomicReference atomicReference = AbstractC0646nk.f8511a;
                if (imageHeaderParser$ImageTypeMo223a != ImageHeaderParser$ImageType.UNKNOWN) {
                    return imageHeaderParser$ImageTypeMo223a;
                }
            } catch (Throwable th) {
                AtomicReference atomicReference2 = AbstractC0646nk.f8511a;
                throw th;
            }
        }
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    /* JADX INFO: renamed from: T */
    public abstract void mo2570T(Drawable drawable, float f);

    /* JADX INFO: renamed from: o */
    public abstract String mo741o(byte[] bArr, int i, int i2);

    /* JADX INFO: renamed from: p */
    public abstract int mo742p(String str, byte[] bArr, int i, int i2);

    /* JADX INFO: renamed from: r */
    public int mo2055r(String str) {
        int length = str.length();
        int i = 0;
        while (i < length && str.charAt(i) < 128) {
            i++;
        }
        int iM3173a = length;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt >= 2048) {
                try {
                    iM3173a += fw2.m3173a(i, str);
                    break;
                } catch (dw2 unused) {
                    return str.getBytes(StandardCharsets.UTF_8).length;
                }
            }
            iM3173a += (127 - cCharAt) >>> 31;
            i++;
        }
        if (iM3173a >= length) {
            return iM3173a;
        }
        xv2.m8663f(((long) iM3173a) + 4294967296L);
        return 0;
    }

    /* JADX INFO: renamed from: z */
    public abstract float mo2571z(Drawable drawable);
}
