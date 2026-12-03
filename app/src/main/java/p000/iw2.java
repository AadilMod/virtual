package p000;

import android.content.Context;
import android.content.UriPermission;
import android.content.res.ColorStateList;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.DocumentsContract;
import android.view.View;
import android.view.ViewParent;
import android.widget.ImageView;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class iw2 {

    /* JADX INFO: renamed from: c */
    public static volatile Handler f5849c;

    /* JADX INFO: renamed from: h */
    public static boolean f5854h;

    /* JADX INFO: renamed from: i */
    public static int f5855i;

    /* JADX INFO: renamed from: a */
    public static final char[] f5847a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: b */
    public static final char[] f5848b = new char[64];

    /* JADX INFO: renamed from: d */
    public static final char[] f5850d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: e */
    public static final oh0 f5851e = new oh0(0);

    /* JADX INFO: renamed from: f */
    public static final boolean[] f5852f = new boolean[3];

    /* JADX INFO: renamed from: g */
    public static final Object f5853g = new Object();

    /* JADX INFO: renamed from: j */
    public static final int[] f5856j = {0, 3, 6, 9, 12, 16, 19, 22, 25, 28};

    /* JADX INFO: renamed from: k */
    public static final int[] f5857k = {0, 2, 3, 5, 6, 0, 1, 3, 4, 6};

    /* JADX INFO: renamed from: l */
    public static final int[] f5858l = {67108863, 33554431};

    /* JADX INFO: renamed from: m */
    public static final int[] f5859m = {26, 25};

    /* JADX INFO: renamed from: A */
    public static boolean m4229A(int i, int i2) {
        if (i > 0 || i == Integer.MIN_VALUE) {
            return i2 > 0 || i2 == Integer.MIN_VALUE;
        }
        return false;
    }

    /* JADX INFO: renamed from: B */
    public static List m4230B(Context context) {
        context.getClass();
        Uri uriM4237I = m4237I(context);
        if (uriM4237I == null) {
            return hf0.f4949a;
        }
        Uri uriBuildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(uriM4237I, DocumentsContract.getTreeDocumentId(uriM4237I));
        ArrayList arrayList = new ArrayList();
        try {
            Cursor cursorQuery = context.getContentResolver().query(uriBuildChildDocumentsUriUsingTree, new String[]{"document_id", "_display_name", "last_modified"}, null, null, null);
            if (cursorQuery != null) {
                while (cursorQuery.moveToNext()) {
                    try {
                        String string = cursorQuery.getString(1);
                        if (string != null && il2.m4148B(string, ".so", true)) {
                            Uri uriBuildDocumentUriUsingTree = DocumentsContract.buildDocumentUriUsingTree(uriM4237I, cursorQuery.getString(0));
                            uriBuildDocumentUriUsingTree.getClass();
                            arrayList.add(new s70(string, uriBuildDocumentUriUsingTree, cursorQuery.getLong(2)));
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            ho3.m3799c(cursorQuery, th);
                            throw th2;
                        }
                    }
                }
                cursorQuery.close();
            }
        } catch (Throwable unused) {
        }
        return AbstractC0617ms.m5437W(arrayList, new kj2(7));
    }

    /* JADX INFO: renamed from: C */
    public static void m4231C(String str, Bitmap bitmap, int i, int i2) {
        m4265o(bitmap.getConfig());
        bitmap.getWidth();
        bitmap.getHeight();
        m4265o(bitmap.getConfig());
        m4264n(bitmap);
        System.identityHashCode(bitmap);
        bitmap.getWidth();
        bitmap.getHeight();
        String str2 = Build.DEVICE;
        bitmap.getWidth();
        bitmap.getHeight();
    }

    /* JADX INFO: renamed from: D */
    public static void m4232D(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int[] drawableState = textInputLayout.getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
        int colorForState = colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor());
        Drawable drawableMutate = drawable.mutate();
        drawableMutate.setTintList(ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(drawableMutate);
    }

    /* JADX INFO: renamed from: E */
    public static final void m4233E(int i, int i2, Object[] objArr) {
        objArr.getClass();
        while (i < i2) {
            objArr[i] = null;
            i++;
        }
    }

    /* JADX INFO: renamed from: F */
    public static void m4234F(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        boolean zHasOnClickListeners = checkableImageButton.hasOnClickListeners();
        boolean z = onLongClickListener != null;
        boolean z2 = zHasOnClickListeners || z;
        checkableImageButton.setFocusable(z2);
        checkableImageButton.setClickable(zHasOnClickListeners);
        checkableImageButton.setPressable(zHasOnClickListeners);
        if (Build.VERSION.SDK_INT >= 26 || !z2 || z) {
            checkableImageButton.setLongClickable(z);
        }
        checkableImageButton.setImportantForAccessibility(z2 ? 1 : 2);
    }

    /* JADX INFO: renamed from: G */
    public static void m4235G(View view, sj1 sj1Var) {
        ce0 ce0Var = sj1Var.f11998b.f11004b;
        if (ce0Var == null || !ce0Var.f1664a) {
            return;
        }
        float elevation = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            elevation += ((View) parent).getElevation();
        }
        qj1 qj1Var = sj1Var.f11998b;
        if (qj1Var.f11014l != elevation) {
            qj1Var.f11014l = elevation;
            sj1Var.m7312s();
        }
    }

    /* JADX INFO: renamed from: H */
    public static final void m4236H(Object obj) {
        if (obj instanceof e92) {
            throw ((e92) obj).f3394a;
        }
    }

    /* JADX INFO: renamed from: I */
    public static Uri m4237I(Context context) {
        context.getClass();
        e80.INSTANCE.getClass();
        String string = context.getApplicationContext().getSharedPreferences("dev_apps", 0).getString("lib_folder", "");
        String str = string != null ? string : "";
        if (al2.m260O(str)) {
            str = null;
        }
        if (str != null) {
            Uri uri = Uri.parse(str);
            List<UriPermission> persistedUriPermissions = context.getContentResolver().getPersistedUriPermissions();
            persistedUriPermissions.getClass();
            if (!persistedUriPermissions.isEmpty()) {
                for (UriPermission uriPermission : persistedUriPermissions) {
                    if (mb1.m5298b(uriPermission.getUri(), uri) && uriPermission.isReadPermission()) {
                        return uri;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: J */
    public static void m4238J(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener, CharSequence charSequence) {
        if (!checkableImageButton.isFocusable()) {
            charSequence = null;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            checkableImageButton.setTooltipText(charSequence);
        } else if (onLongClickListener == null) {
            dy0.m2471x(checkableImageButton, charSequence);
        }
    }

    /* JADX INFO: renamed from: K */
    public static int m4239K(int i, int i2) {
        if (i2 < 0) {
            pt1.m6581o("cannot store more than Integer.MAX_VALUE elements");
            return 0;
        }
        if (i2 <= i) {
            return i;
        }
        int i3 = i + (i >> 1) + 1;
        if (i3 < i2) {
            int iHighestOneBit = Integer.highestOneBit(i2 - 1);
            i3 = iHighestOneBit + iHighestOneBit;
        }
        if (i3 < 0) {
            return Integer.MAX_VALUE;
        }
        return i3;
    }

    /* JADX INFO: renamed from: L */
    public static ym3 m4240L(am3 am3Var) {
        if (am3Var == am3.f333d) {
            return new dv1(16, 4, (byte) 0);
        }
        if (am3Var == am3.f334e) {
            return new dv1(32, 4, (byte) 0);
        }
        if (am3Var == am3.f335f) {
            return new rk3(11);
        }
        pt1.m6581o("Unrecognized HPKE AEAD identifier");
        return null;
    }

    /* JADX INFO: renamed from: M */
    public static void m4241M(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[19];
        m4244P(jArr4, jArr2, jArr3);
        m4247S(jArr4);
        m4246R(jArr4);
        System.arraycopy(jArr4, 0, jArr, 0, 10);
    }

    /* JADX INFO: renamed from: N */
    public static boolean m4242N(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* JADX INFO: renamed from: O */
    public static ii3 m4243O(bm3 bm3Var) {
        int i = 7;
        if (bm3Var == bm3.f1347d) {
            return new ii3("HmacSha256", i);
        }
        if (bm3Var == bm3.f1348e) {
            return new ii3("HmacSha384", i);
        }
        if (bm3Var == bm3.f1349f) {
            return new ii3("HmacSha512", i);
        }
        pt1.m6581o("Unrecognized HPKE KDF identifier");
        return null;
    }

    /* JADX INFO: renamed from: P */
    public static void m4244P(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr[0] = jArr2[0] * jArr3[0];
        long j = jArr2[0];
        long j2 = jArr3[1] * j;
        long j3 = jArr2[1];
        long j4 = jArr3[0];
        jArr[1] = (j3 * j4) + j2;
        long j5 = jArr2[1];
        long j6 = jArr3[1];
        jArr[2] = ((j5 + j5) * j6) + (jArr3[2] * j) + (jArr2[2] * j4);
        long j7 = jArr3[2];
        long j8 = jArr2[2];
        jArr[3] = (j5 * j7) + (j8 * j6) + (jArr3[3] * j) + (jArr2[3] * j4);
        long j9 = jArr3[3];
        long j10 = jArr2[3];
        long j11 = (j5 * j9) + (j10 * j6);
        jArr[4] = j11 + j11 + (j8 * j7) + (jArr3[4] * j) + (jArr2[4] * j4);
        long j12 = jArr3[4];
        long j13 = jArr2[4];
        jArr[5] = (j8 * j9) + (j10 * j7) + (j5 * j12) + (j13 * j6) + (jArr3[5] * j) + (jArr2[5] * j4);
        long j14 = jArr3[5];
        long j15 = jArr2[5];
        long j16 = (j10 * j9) + (j5 * j14) + (j15 * j6);
        jArr[6] = j16 + j16 + (j8 * j12) + (j13 * j7) + (jArr3[6] * j) + (jArr2[6] * j4);
        long j17 = jArr3[6];
        long j18 = jArr2[6];
        jArr[7] = (j10 * j12) + (j13 * j9) + (j8 * j14) + (j15 * j7) + (j5 * j17) + (j18 * j6) + (jArr3[7] * j) + (jArr2[7] * j4);
        long j19 = jArr3[7];
        long j20 = jArr2[7];
        long j21 = (j10 * j14) + (j15 * j9) + (j5 * j19) + (j20 * j6);
        jArr[8] = j21 + j21 + (j13 * j12) + (j8 * j17) + (j18 * j7) + (jArr3[8] * j) + (jArr2[8] * j4);
        long j22 = jArr3[8];
        long j23 = jArr2[8];
        jArr[9] = (j13 * j14) + (j15 * j12) + (j10 * j17) + (j18 * j9) + (j8 * j19) + (j20 * j7) + (j5 * j22) + (j23 * j6) + (j * jArr3[9]) + (jArr2[9] * j4);
        long j24 = jArr3[9];
        long j25 = jArr2[9];
        long j26 = (j15 * j14) + (j10 * j19) + (j20 * j9) + (j5 * j24) + (j6 * j25);
        jArr[10] = j26 + j26 + (j13 * j17) + (j18 * j12) + (j8 * j22) + (j23 * j7);
        jArr[11] = (j15 * j17) + (j18 * j14) + (j13 * j19) + (j20 * j12) + (j10 * j22) + (j23 * j9) + (j8 * j24) + (j7 * j25);
        long j27 = (j15 * j19) + (j20 * j14) + (j10 * j24) + (j9 * j25);
        jArr[12] = j27 + j27 + (j18 * j17) + (j13 * j22) + (j23 * j12);
        jArr[13] = (j18 * j19) + (j20 * j17) + (j15 * j22) + (j23 * j14) + (j13 * j24) + (j12 * j25);
        long j28 = (j20 * j19) + (j15 * j24) + (j14 * j25);
        jArr[14] = j28 + j28 + (j18 * j22) + (j23 * j17);
        jArr[15] = (j20 * j22) + (j23 * j19) + (j18 * j24) + (j17 * j25);
        long j29 = (j19 * j25) + (j20 * j24);
        jArr[16] = j29 + j29 + (j23 * j22);
        jArr[17] = (j22 * j25) + (j23 * j24);
        jArr[18] = (j25 + j25) * j24;
    }

    /* JADX INFO: renamed from: Q */
    public static sy2 m4245Q(cm3 cm3Var) {
        if (cm3Var == cm3.f1759g) {
            return new sy2(new ii3("HmacSha256", 7));
        }
        if (cm3Var == cm3.f1756d) {
            return sy2.m7370A(ma3.f7687a);
        }
        if (cm3Var == cm3.f1757e) {
            return sy2.m7370A(ma3.f7688b);
        }
        if (cm3Var == cm3.f1758f) {
            return sy2.m7370A(ma3.f7689c);
        }
        pt1.m6581o("Unrecognized HPKE KEM identifier");
        return null;
    }

    /* JADX INFO: renamed from: R */
    public static void m4246R(long[] jArr) {
        jArr[10] = 0;
        int i = 0;
        while (i < 10) {
            long j = jArr[i];
            long j2 = j / 67108864;
            jArr[i] = j - (j2 << 26);
            int i2 = i + 1;
            long j3 = jArr[i2] + j2;
            jArr[i2] = j3;
            long j4 = j3 / 33554432;
            jArr[i2] = j3 - (j4 << 25);
            i += 2;
            jArr[i] = jArr[i] + j4;
        }
        long j5 = jArr[0];
        long j6 = jArr[10];
        long j7 = j5 + (j6 << 4);
        jArr[0] = j7;
        long j8 = j6 + j6 + j7;
        jArr[0] = j8;
        long j9 = j8 + j6;
        jArr[0] = j9;
        jArr[10] = 0;
        long j10 = j9 / 67108864;
        jArr[0] = j9 - (j10 << 26);
        jArr[1] = jArr[1] + j10;
    }

    /* JADX INFO: renamed from: S */
    public static void m4247S(long[] jArr) {
        long j = jArr[8];
        long j2 = jArr[18];
        long j3 = j + (j2 << 4);
        jArr[8] = j3;
        long j4 = j2 + j2 + j3;
        jArr[8] = j4;
        jArr[8] = j4 + j2;
        long j5 = jArr[7];
        long j6 = jArr[17];
        long j7 = j5 + (j6 << 4);
        jArr[7] = j7;
        long j8 = j6 + j6 + j7;
        jArr[7] = j8;
        jArr[7] = j8 + j6;
        long j9 = jArr[6];
        long j10 = jArr[16];
        long j11 = j9 + (j10 << 4);
        jArr[6] = j11;
        long j12 = j10 + j10 + j11;
        jArr[6] = j12;
        jArr[6] = j12 + j10;
        long j13 = jArr[5];
        long j14 = jArr[15];
        long j15 = j13 + (j14 << 4);
        jArr[5] = j15;
        long j16 = j14 + j14 + j15;
        jArr[5] = j16;
        jArr[5] = j16 + j14;
        long j17 = jArr[4];
        long j18 = jArr[14];
        long j19 = j17 + (j18 << 4);
        jArr[4] = j19;
        long j20 = j18 + j18 + j19;
        jArr[4] = j20;
        jArr[4] = j20 + j18;
        long j21 = jArr[3];
        long j22 = jArr[13];
        long j23 = j21 + (j22 << 4);
        jArr[3] = j23;
        long j24 = j22 + j22 + j23;
        jArr[3] = j24;
        jArr[3] = j24 + j22;
        long j25 = jArr[2];
        long j26 = jArr[12];
        long j27 = j25 + (j26 << 4);
        jArr[2] = j27;
        long j28 = j26 + j26 + j27;
        jArr[2] = j28;
        jArr[2] = j28 + j26;
        long j29 = jArr[1];
        long j30 = jArr[11];
        long j31 = j29 + (j30 << 4);
        jArr[1] = j31;
        long j32 = j30 + j30 + j31;
        jArr[1] = j32;
        jArr[1] = j32 + j30;
        long j33 = jArr[0];
        long j34 = jArr[10];
        long j35 = j33 + (j34 << 4);
        jArr[0] = j35;
        long j36 = j34 + j34 + j35;
        jArr[0] = j36;
        jArr[0] = j36 + j34;
    }

    /* JADX INFO: renamed from: T */
    public static void m4248T(long[] jArr, long[] jArr2) {
        long j = jArr2[0];
        long j2 = j * j;
        long j3 = j + j;
        long j4 = jArr2[1];
        long j5 = j3 * j4;
        long j6 = jArr2[2];
        long j7 = (j * j6) + (j4 * j4);
        long j8 = jArr2[3];
        long j9 = (j * j8) + (j4 * j6);
        long j10 = jArr2[4];
        long j11 = (j6 * j6) + (j4 * 4 * j8) + (j3 * j10);
        long j12 = jArr2[5];
        long j13 = (j6 * j8) + (j4 * j10) + (j * j12);
        long j14 = jArr2[6];
        long j15 = (j8 * j8) + (j6 * j10) + (j * j14) + ((j4 + j4) * j12);
        long j16 = jArr2[7];
        long j17 = (j8 * j10) + (j6 * j12) + (j4 * j14) + (j * j16);
        long j18 = jArr2[8];
        long j19 = (j8 * j12) + (j4 * j16);
        long j20 = j19 + j19 + (j6 * j14) + (j * j18);
        long j21 = j20 + j20 + (j10 * j10);
        long j22 = jArr2[9];
        long j23 = (j10 * j12) + (j8 * j14) + (j6 * j16) + (j4 * j18) + (j * j22);
        long j24 = (j4 * j22) + (j8 * j16);
        long j25 = j24 + j24 + (j12 * j12) + (j10 * j14) + (j6 * j18);
        long j26 = (j12 * j14) + (j10 * j16) + (j8 * j18) + (j6 * j22);
        long j27 = (j8 * j22) + (j12 * j16);
        long j28 = j27 + j27 + (j10 * j18);
        long j29 = j28 + j28 + (j14 * j14);
        long j30 = (j14 * j16) + (j12 * j18) + (j10 * j22);
        long j31 = (j16 * j16) + (j14 * j18) + ((j12 + j12) * j22);
        long j32 = (j14 * j22) + (j16 * j18);
        long[] jArr3 = {j2, j5, j7 + j7, j9 + j9, j11, j13 + j13, j15 + j15, j17 + j17, j21, j23 + j23, j25 + j25, j26 + j26, j29, j30 + j30, j31 + j31, j32 + j32, (j16 * 4 * j22) + (j18 * j18), (j18 + j18) * j22, (j22 + j22) * j22};
        m4247S(jArr3);
        m4246R(jArr3);
        System.arraycopy(jArr3, 0, jArr, 0, 10);
    }

    /* JADX INFO: renamed from: U */
    public static void m4249U(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i = 0; i < 10; i++) {
            jArr[i] = jArr2[i] - jArr3[i];
        }
    }

    /* JADX INFO: renamed from: V */
    public static void m4250V(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i = 0; i < 10; i++) {
            jArr[i] = jArr2[i] + jArr3[i];
        }
    }

    /* JADX INFO: renamed from: W */
    public static byte[] m4251W(long[] jArr) {
        long j;
        int[] iArr;
        int i;
        int[] iArr2;
        long[] jArrCopyOf = Arrays.copyOf(jArr, 10);
        int i2 = 0;
        int i3 = 0;
        while (true) {
            j = 19;
            iArr = f5859m;
            if (i3 >= 2) {
                break;
            }
            int i4 = 0;
            while (i4 < 9) {
                long j2 = jArrCopyOf[i4];
                int i5 = iArr[i4 & 1];
                int i6 = -((int) (((j2 >> 31) & j2) >> i5));
                jArrCopyOf[i4] = j2 + ((long) (i6 << i5));
                i4++;
                jArrCopyOf[i4] = jArrCopyOf[i4] - ((long) i6);
            }
            long j3 = jArrCopyOf[9];
            int i7 = -((int) (((j3 >> 31) & j3) >> 25));
            jArrCopyOf[9] = j3 + ((long) (i7 << 25));
            jArrCopyOf[0] = jArrCopyOf[0] - (((long) i7) * 19);
            i3++;
        }
        long j4 = jArrCopyOf[0];
        int i8 = -((int) (((j4 >> 31) & j4) >> 26));
        jArrCopyOf[0] = j4 + ((long) (i8 << 26));
        jArrCopyOf[1] = jArrCopyOf[1] - ((long) i8);
        int i9 = 0;
        while (true) {
            iArr2 = f5858l;
            if (i9 >= 2) {
                break;
            }
            int i10 = i2;
            while (i10 < 9) {
                long j5 = jArrCopyOf[i10];
                int i11 = i10 & 1;
                int i12 = i2;
                long j6 = j5 >> iArr[i11];
                jArrCopyOf[i10] = ((long) iArr2[i11]) & j5;
                i10++;
                jArrCopyOf[i10] = jArrCopyOf[i10] + ((long) ((int) j6));
                i2 = i12;
                i9 = i9;
                j = j;
            }
            i9++;
        }
        int i13 = i2;
        long j7 = jArrCopyOf[9];
        jArrCopyOf[9] = j7 & 33554431;
        long j8 = (((long) ((int) (j7 >> 25))) * j) + jArrCopyOf[i13];
        jArrCopyOf[i13] = j8;
        int i14 = ~((((int) j8) - 67108845) >> 31);
        for (int i15 = 1; i15 < 10; i15++) {
            int i16 = ~(((int) jArrCopyOf[i15]) ^ iArr2[i15 & 1]);
            int i17 = i16 & (i16 << 16);
            int i18 = i17 & (i17 << 8);
            int i19 = i18 & (i18 << 4);
            int i20 = i19 & (i19 << 2);
            i14 &= (i20 & (i20 + i20)) >> 31;
        }
        jArrCopyOf[i13] = jArrCopyOf[i13] - ((long) (67108845 & i14));
        long j9 = 33554431 & i14;
        jArrCopyOf[1] = jArrCopyOf[1] - j9;
        for (i = 2; i < 10; i += 2) {
            jArrCopyOf[i] = jArrCopyOf[i] - ((long) (67108863 & i14));
            int i21 = i + 1;
            jArrCopyOf[i21] = jArrCopyOf[i21] - j9;
        }
        for (int i22 = i13; i22 < 10; i22++) {
            jArrCopyOf[i22] = jArrCopyOf[i22] << f5857k[i22];
        }
        byte[] bArr = new byte[32];
        for (int i23 = i13; i23 < 10; i23++) {
            int i24 = f5856j[i23];
            long j10 = bArr[i24];
            long j11 = jArrCopyOf[i23];
            bArr[i24] = (byte) (j10 | (j11 & 255));
            int i25 = i24 + 1;
            bArr[i25] = (byte) (((long) bArr[i25]) | ((j11 >> 8) & 255));
            int i26 = i24 + 2;
            bArr[i26] = (byte) (((long) bArr[i26]) | ((j11 >> 16) & 255));
            int i27 = i24 + 3;
            bArr[i27] = (byte) (((long) bArr[i27]) | ((j11 >> 24) & 255));
        }
        return bArr;
    }

    /* JADX INFO: renamed from: a */
    public static final String m4252a(Object[] objArr, int i, int i2, AbstractC0858t0 abstractC0858t0) {
        StringBuilder sb = new StringBuilder((i2 * 3) + 2);
        sb.append("[");
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i + i3];
            if (obj == abstractC0858t0) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    public static void m4253b(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = drawable.mutate();
            if (colorStateList == null || !colorStateList.isStateful()) {
                drawable.setTintList(colorStateList);
            } else {
                int[] drawableState = textInputLayout.getDrawableState();
                int[] drawableState2 = checkableImageButton.getDrawableState();
                int length = drawableState.length;
                int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
                System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
                drawable.setTintList(ColorStateList.valueOf(colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor())));
            }
            if (mode != null) {
                drawable.setTintMode(mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m4254c() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        pt1.m6581o("You must call this method on the main thread");
    }

    /* JADX INFO: renamed from: d */
    public static boolean m4255d(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* JADX INFO: renamed from: f */
    public static void m4256f(C1001ww c1001ww, ed1 ed1Var, C0964vw c0964vw) {
        c0964vw.f13616o = -1;
        C0438hw c0438hw = c0964vw.f13573L;
        int[] iArr = c0964vw.f13617o0;
        C0438hw c0438hw2 = c0964vw.f13572K;
        C0438hw c0438hw3 = c0964vw.f13570I;
        C0438hw c0438hw4 = c0964vw.f13571J;
        C0438hw c0438hw5 = c0964vw.f13569H;
        c0964vw.f13618p = -1;
        int[] iArr2 = c1001ww.f13617o0;
        if (iArr2[0] != 2 && iArr[0] == 4) {
            int i = c0438hw5.f5257g;
            int iM8074o = c1001ww.m8074o() - c0438hw4.f5257g;
            c0438hw5.f5259i = ed1Var.m2663k(c0438hw5);
            c0438hw4.f5259i = ed1Var.m2663k(c0438hw4);
            ed1Var.m2656d(c0438hw5.f5259i, i);
            ed1Var.m2656d(c0438hw4.f5259i, iM8074o);
            c0964vw.f13616o = 2;
            c0964vw.f13585X = i;
            int i2 = iM8074o - i;
            c0964vw.f13581T = i2;
            int i3 = c0964vw.f13589a0;
            if (i2 < i3) {
                c0964vw.f13581T = i3;
            }
        }
        if (iArr2[1] == 2 || iArr[1] != 4) {
            return;
        }
        int i4 = c0438hw3.f5257g;
        int iM8070i = c1001ww.m8070i() - c0438hw2.f5257g;
        c0438hw3.f5259i = ed1Var.m2663k(c0438hw3);
        c0438hw2.f5259i = ed1Var.m2663k(c0438hw2);
        ed1Var.m2656d(c0438hw3.f5259i, i4);
        ed1Var.m2656d(c0438hw2.f5259i, iM8070i);
        if (c0964vw.f13587Z > 0 || c0964vw.f13599f0 == 8) {
            mi2 mi2VarM2663k = ed1Var.m2663k(c0438hw);
            c0438hw.f5259i = mi2VarM2663k;
            ed1Var.m2656d(mi2VarM2663k, c0964vw.f13587Z + i4);
        }
        c0964vw.f13618p = 2;
        c0964vw.f13586Y = i4;
        int i5 = iM8070i - i4;
        c0964vw.f13582U = i5;
        int i6 = c0964vw.f13591b0;
        if (i5 < i6) {
            c0964vw.f13582U = i6;
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m4257g(int i, String str) {
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i);
    }

    /* JADX INFO: renamed from: h */
    public static ImageView.ScaleType m4258h(int i) {
        if (i == 0) {
            return ImageView.ScaleType.FIT_XY;
        }
        if (i == 1) {
            return ImageView.ScaleType.FIT_START;
        }
        if (i == 2) {
            return ImageView.ScaleType.FIT_CENTER;
        }
        if (i == 3) {
            return ImageView.ScaleType.FIT_END;
        }
        if (i != 5) {
            return i != 6 ? ImageView.ScaleType.CENTER : ImageView.ScaleType.CENTER_INSIDE;
        }
        return ImageView.ScaleType.CENTER_CROP;
    }

    /* JADX INFO: renamed from: i */
    public static zx0 m4259i(int i) {
        if (i != 0) {
            return i != 1 ? new ta2() : new o10();
        }
        return new ta2();
    }

    /* JADX INFO: renamed from: j */
    public static final e92 m4260j(Throwable th) {
        th.getClass();
        return new e92(th);
    }

    /* JADX INFO: renamed from: k */
    public static final boolean m4261k(int i, int i2) {
        return (i & i2) == i2;
    }

    /* JADX INFO: renamed from: l */
    public static void m4262l(String str, Object... objArr) {
        throw new AssertionError("INTERNAL ASSERTION FAILED: ".concat(String.format(str, objArr)));
    }

    /* JADX INFO: renamed from: m */
    public static String m4263m(Context context) {
        Object e92Var;
        context.getClass();
        e80.INSTANCE.getClass();
        String string = context.getApplicationContext().getSharedPreferences("dev_apps", 0).getString("lib_folder", "");
        if (string == null) {
            string = "";
        }
        if (al2.m260O(string)) {
            string = null;
        }
        if (string == null) {
            return "";
        }
        try {
            String treeDocumentId = DocumentsContract.getTreeDocumentId(Uri.parse(string));
            treeDocumentId.getClass();
            int iM261P = al2.m261P(treeDocumentId, ':', 0, 6);
            String strSubstring = iM261P == -1 ? treeDocumentId : treeDocumentId.substring(iM261P + 1, treeDocumentId.length());
            boolean zM260O = al2.m260O(strSubstring);
            e92Var = strSubstring;
            if (zM260O) {
                e92Var = "Internal storage";
            }
        } catch (Throwable th) {
            e92Var = new e92(th);
        }
        String str = (String) (e92Var instanceof e92 ? null : e92Var);
        return str != null ? str : "";
    }

    /* JADX INFO: renamed from: n */
    public static int m4264n(Bitmap bitmap) {
        if (!bitmap.isRecycled()) {
            try {
                return bitmap.getAllocationByteCount();
            } catch (NullPointerException unused) {
                return bitmap.getRowBytes() * bitmap.getHeight();
            }
        }
        StringBuilder sb = new StringBuilder("Cannot obtain size for recycled Bitmap: ");
        sb.append(bitmap);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap.Config config = bitmap.getConfig();
        sb.append("[");
        sb.append(width);
        sb.append("x");
        sb.append(height);
        sb.append("] ");
        sb.append(config);
        throw new IllegalStateException(sb.toString());
    }

    /* JADX INFO: renamed from: o */
    public static int m4265o(Bitmap.Config config) {
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        int i = hw2.f5264a[config.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2 && i != 3) {
                return i != 4 ? 4 : 8;
            }
        }
        return i2;
    }

    /* JADX INFO: renamed from: p */
    public static final String m4266p(n42 n42Var) {
        ArrayList arrayList = n42Var.f8207c;
        if (m4268r(n42Var) != cy1.f2778a) {
            return null;
        }
        m4271v(!arrayList.isEmpty(), "Pipeline source is Collection but stages are empty.", new Object[0]);
        cj2 cj2Var = (cj2) AbstractC0617ms.m5426L(arrayList);
        if (cj2Var instanceof C0580ls) {
            return ((C0580ls) cj2Var).f7424c.mo5642q();
        }
        return null;
    }

    /* JADX INFO: renamed from: q */
    public static final String[] m4267q(n42 n42Var) {
        ArrayList arrayList = n42Var.f8207c;
        if (m4268r(n42Var) != cy1.f2780c) {
            return null;
        }
        m4271v(!arrayList.isEmpty(), "Pipeline source is Documents but stages are empty.", new Object[0]);
        cj2 cj2Var = (cj2) AbstractC0617ms.m5426L(arrayList);
        if (!(cj2Var instanceof yb0)) {
            return null;
        }
        v82[] v82VarArr = ((yb0) cj2Var).f14822c;
        ArrayList arrayList2 = new ArrayList(v82VarArr.length);
        for (v82 v82Var : v82VarArr) {
            arrayList2.add(v82Var.mo5642q());
        }
        return (String[]) arrayList2.toArray(new String[0]);
    }

    /* JADX INFO: renamed from: r */
    public static final cy1 m4268r(n42 n42Var) {
        ArrayList arrayList = n42Var.f8207c;
        m4271v(!arrayList.isEmpty(), "Pipeline must have at least one stage to determine its source.", new Object[0]);
        cj2 cj2Var = (cj2) AbstractC0617ms.m5426L(arrayList);
        if (cj2Var instanceof C0580ls) {
            return cy1.f2778a;
        }
        if (cj2Var instanceof C0506js) {
            return cy1.f2779b;
        }
        return cj2Var instanceof yb0 ? cy1.f2780c : cy1.f2781d;
    }

    /* JADX INFO: renamed from: t */
    public static ArrayList m4269t(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (Object obj : collection) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: u */
    public static Handler m4270u() {
        if (f5849c == null) {
            synchronized (iw2.class) {
                try {
                    if (f5849c == null) {
                        f5849c = new Handler(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f5849c;
    }

    /* JADX INFO: renamed from: v */
    public static void m4271v(boolean z, String str, Object... objArr) {
        if (z) {
            return;
        }
        m4262l(str, objArr);
        throw null;
    }

    /* JADX INFO: renamed from: w */
    public static void m4272w(Object obj, String str, Object... objArr) {
        if (obj != null) {
            return;
        }
        m4262l(str, objArr);
        throw null;
    }

    /* JADX INFO: renamed from: x */
    public static int m4273x(int i, int i2) {
        return (i2 * 31) + i;
    }

    /* JADX INFO: renamed from: y */
    public static int m4274y(int i, Object obj) {
        return m4273x(obj == null ? 0 : obj.hashCode(), i);
    }

    /* JADX INFO: renamed from: z */
    public static boolean m4275z(byte b) {
        return b > -65;
    }

    /* JADX INFO: renamed from: e */
    public String m4276e() {
        int i = 1;
        if (this instanceof jp2) {
            return AbstractC0617ms.m5431Q(((jp2) this).f6312n.m5542b(), "|", null, null, new lw1(i), 30);
        }
        if (!(this instanceof kp2)) {
            p41.m6402a();
            return null;
        }
        ap2 ap2Var = ((kp2) this).f6896n;
        String str = ap2Var.f920e;
        long j = ap2Var.f921f;
        C0645nj c0645nj = ap2Var.f923h;
        C0645nj c0645nj2 = ap2Var.f922g;
        String str2 = ap2Var.f916a;
        if (str2 != null) {
            return str2;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(ap2Var.f919d.mo5642q());
        if (str != null) {
            sb.append("|cg:");
            sb.append(str);
        }
        sb.append("|f:");
        Iterator it = ap2Var.f918c.iterator();
        while (it.hasNext()) {
            sb.append(((zl0) it.next()).mo5092a());
        }
        sb.append("|ob:");
        for (yu1 yu1Var : ap2Var.f917b) {
            sb.append(yu1Var.f15131b.mo5642q());
            sb.append(li2.m5061b(yu1Var.f15130a, 1) ? "asc" : "desc");
        }
        if (j != -1) {
            sb.append("|l:");
            sb.append(j);
        }
        if (c0645nj2 != null) {
            sb.append("|lb:");
            sb.append(c0645nj2.f8493a ? "b:" : "a:");
            sb.append(c0645nj2.m5629a());
        }
        if (c0645nj != null) {
            sb.append("|ub:");
            sb.append(c0645nj.f8493a ? "a:" : "b:");
            sb.append(c0645nj.m5629a());
        }
        String string = sb.toString();
        ap2Var.f916a = string;
        return string;
    }

    /* JADX INFO: renamed from: s */
    public v82 m4277s() {
        String[] strArrM4267q;
        if (this instanceof jp2) {
            n42 n42Var = ((jp2) this).f6312n;
            if (m4268r(n42Var) == cy1.f2780c && (strArrM4267q = m4267q(n42Var)) != null && strArrM4267q.length == 1) {
                return v82.m7942z(strArrM4267q[0]);
            }
        } else {
            if (!(this instanceof kp2)) {
                p41.m6402a();
                return null;
            }
            ap2 ap2Var = ((kp2) this).f6896n;
            if (ap2Var.m602d()) {
                return ap2Var.f919d;
            }
        }
        return null;
    }
}
