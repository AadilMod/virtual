package p000;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.aadil.virtual.helper.NativeBridge;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: uw */
/* JADX INFO: loaded from: classes.dex */
public final class C0927uw {

    /* JADX INFO: renamed from: d */
    public static final int[] f13015d = {0, 4, 8};

    /* JADX INFO: renamed from: e */
    public static final SparseIntArray f13016e;

    /* JADX INFO: renamed from: f */
    public static final SparseIntArray f13017f;

    /* JADX INFO: renamed from: a */
    public final HashMap f13018a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final boolean f13019b = true;

    /* JADX INFO: renamed from: c */
    public final HashMap f13020c = new HashMap();

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f13016e = sparseIntArray;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        f13017f = sparseIntArray2;
        sparseIntArray.append(82, 25);
        sparseIntArray.append(83, 26);
        sparseIntArray.append(85, 29);
        sparseIntArray.append(86, 30);
        sparseIntArray.append(92, 36);
        sparseIntArray.append(91, 35);
        sparseIntArray.append(63, 4);
        sparseIntArray.append(62, 3);
        sparseIntArray.append(58, 1);
        sparseIntArray.append(60, 91);
        sparseIntArray.append(59, 92);
        sparseIntArray.append(101, 6);
        sparseIntArray.append(102, 7);
        sparseIntArray.append(70, 17);
        sparseIntArray.append(71, 18);
        sparseIntArray.append(72, 19);
        sparseIntArray.append(54, 99);
        sparseIntArray.append(0, 27);
        sparseIntArray.append(87, 32);
        sparseIntArray.append(88, 33);
        sparseIntArray.append(69, 10);
        sparseIntArray.append(68, 9);
        sparseIntArray.append(106, 13);
        sparseIntArray.append(109, 16);
        sparseIntArray.append(107, 14);
        sparseIntArray.append(104, 11);
        sparseIntArray.append(108, 15);
        sparseIntArray.append(105, 12);
        sparseIntArray.append(95, 40);
        sparseIntArray.append(80, 39);
        sparseIntArray.append(79, 41);
        sparseIntArray.append(94, 42);
        sparseIntArray.append(78, 20);
        sparseIntArray.append(93, 37);
        sparseIntArray.append(67, 5);
        sparseIntArray.append(81, 87);
        sparseIntArray.append(90, 87);
        sparseIntArray.append(84, 87);
        sparseIntArray.append(61, 87);
        sparseIntArray.append(57, 87);
        sparseIntArray.append(5, 24);
        sparseIntArray.append(7, 28);
        sparseIntArray.append(23, 31);
        sparseIntArray.append(24, 8);
        sparseIntArray.append(6, 34);
        sparseIntArray.append(8, 2);
        sparseIntArray.append(3, 23);
        sparseIntArray.append(4, 21);
        sparseIntArray.append(96, 95);
        sparseIntArray.append(73, 96);
        sparseIntArray.append(2, 22);
        sparseIntArray.append(13, 43);
        sparseIntArray.append(26, 44);
        sparseIntArray.append(21, 45);
        sparseIntArray.append(22, 46);
        sparseIntArray.append(20, 60);
        sparseIntArray.append(18, 47);
        sparseIntArray.append(19, 48);
        sparseIntArray.append(14, 49);
        sparseIntArray.append(15, 50);
        sparseIntArray.append(16, 51);
        sparseIntArray.append(17, 52);
        sparseIntArray.append(25, 53);
        sparseIntArray.append(97, 54);
        sparseIntArray.append(74, 55);
        sparseIntArray.append(98, 56);
        sparseIntArray.append(75, 57);
        sparseIntArray.append(99, 58);
        sparseIntArray.append(76, 59);
        sparseIntArray.append(64, 61);
        sparseIntArray.append(66, 62);
        sparseIntArray.append(65, 63);
        sparseIntArray.append(28, 64);
        sparseIntArray.append(121, 65);
        sparseIntArray.append(35, 66);
        sparseIntArray.append(122, 67);
        sparseIntArray.append(113, 79);
        sparseIntArray.append(1, 38);
        sparseIntArray.append(112, 68);
        sparseIntArray.append(100, 69);
        sparseIntArray.append(77, 70);
        sparseIntArray.append(111, 97);
        sparseIntArray.append(32, 71);
        sparseIntArray.append(30, 72);
        sparseIntArray.append(31, 73);
        sparseIntArray.append(33, 74);
        sparseIntArray.append(29, 75);
        sparseIntArray.append(114, 76);
        sparseIntArray.append(89, 77);
        sparseIntArray.append(123, 78);
        sparseIntArray.append(56, 80);
        sparseIntArray.append(55, 81);
        sparseIntArray.append(116, 82);
        sparseIntArray.append(120, 83);
        sparseIntArray.append(119, 84);
        sparseIntArray.append(118, 85);
        sparseIntArray.append(117, 86);
        sparseIntArray2.append(85, 6);
        sparseIntArray2.append(85, 7);
        sparseIntArray2.append(0, 27);
        sparseIntArray2.append(89, 13);
        sparseIntArray2.append(92, 16);
        sparseIntArray2.append(90, 14);
        sparseIntArray2.append(87, 11);
        sparseIntArray2.append(91, 15);
        sparseIntArray2.append(88, 12);
        sparseIntArray2.append(78, 40);
        sparseIntArray2.append(71, 39);
        sparseIntArray2.append(70, 41);
        sparseIntArray2.append(77, 42);
        sparseIntArray2.append(69, 20);
        sparseIntArray2.append(76, 37);
        sparseIntArray2.append(60, 5);
        sparseIntArray2.append(72, 87);
        sparseIntArray2.append(75, 87);
        sparseIntArray2.append(73, 87);
        sparseIntArray2.append(57, 87);
        sparseIntArray2.append(56, 87);
        sparseIntArray2.append(5, 24);
        sparseIntArray2.append(7, 28);
        sparseIntArray2.append(23, 31);
        sparseIntArray2.append(24, 8);
        sparseIntArray2.append(6, 34);
        sparseIntArray2.append(8, 2);
        sparseIntArray2.append(3, 23);
        sparseIntArray2.append(4, 21);
        sparseIntArray2.append(79, 95);
        sparseIntArray2.append(64, 96);
        sparseIntArray2.append(2, 22);
        sparseIntArray2.append(13, 43);
        sparseIntArray2.append(26, 44);
        sparseIntArray2.append(21, 45);
        sparseIntArray2.append(22, 46);
        sparseIntArray2.append(20, 60);
        sparseIntArray2.append(18, 47);
        sparseIntArray2.append(19, 48);
        sparseIntArray2.append(14, 49);
        sparseIntArray2.append(15, 50);
        sparseIntArray2.append(16, 51);
        sparseIntArray2.append(17, 52);
        sparseIntArray2.append(25, 53);
        sparseIntArray2.append(80, 54);
        sparseIntArray2.append(65, 55);
        sparseIntArray2.append(81, 56);
        sparseIntArray2.append(66, 57);
        sparseIntArray2.append(82, 58);
        sparseIntArray2.append(67, 59);
        sparseIntArray2.append(59, 62);
        sparseIntArray2.append(58, 63);
        sparseIntArray2.append(28, 64);
        sparseIntArray2.append(105, 65);
        sparseIntArray2.append(34, 66);
        sparseIntArray2.append(106, 67);
        sparseIntArray2.append(96, 79);
        sparseIntArray2.append(1, 38);
        sparseIntArray2.append(97, 98);
        sparseIntArray2.append(95, 68);
        sparseIntArray2.append(83, 69);
        sparseIntArray2.append(68, 70);
        sparseIntArray2.append(32, 71);
        sparseIntArray2.append(30, 72);
        sparseIntArray2.append(31, 73);
        sparseIntArray2.append(33, 74);
        sparseIntArray2.append(29, 75);
        sparseIntArray2.append(98, 76);
        sparseIntArray2.append(74, 77);
        sparseIntArray2.append(107, 78);
        sparseIntArray2.append(55, 80);
        sparseIntArray2.append(54, 81);
        sparseIntArray2.append(100, 82);
        sparseIntArray2.append(104, 83);
        sparseIntArray2.append(103, 84);
        sparseIntArray2.append(102, 85);
        sparseIntArray2.append(101, 86);
        sparseIntArray2.append(94, 97);
    }

    /* JADX INFO: renamed from: b */
    public static int[] m7818b(C0348fg c0348fg, String str) {
        int iIntValue;
        String[] strArrSplit = str.split(",");
        Context context = c0348fg.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i = 0;
        int i2 = 0;
        while (i < strArrSplit.length) {
            String strTrim = strArrSplit[i].trim();
            Object obj = null;
            try {
                iIntValue = y22.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && c0348fg.isInEditMode() && (c0348fg.getParent() instanceof ConstraintLayout)) {
                ConstraintLayout constraintLayout = (ConstraintLayout) c0348fg.getParent();
                if (strTrim != null) {
                    HashMap map = constraintLayout.f606s;
                    if (map != null && map.containsKey(strTrim)) {
                        obj = constraintLayout.f606s.get(strTrim);
                    }
                } else {
                    constraintLayout.getClass();
                }
                if (obj != null && (obj instanceof Integer)) {
                    iIntValue = ((Integer) obj).intValue();
                }
            }
            iArr[i2] = iIntValue;
            i++;
            i2++;
        }
        return i2 != strArrSplit.length ? Arrays.copyOf(iArr, i2) : iArr;
    }

    /* JADX INFO: renamed from: c */
    public static C0740pw m7819c(Context context, AttributeSet attributeSet, boolean z) {
        int i;
        int i2;
        C0740pw c0740pw = new C0740pw();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z ? c32.f1555c : c32.f1553a);
        String[] strArr = r43.f11360a;
        C0852sw c0852sw = c0740pw.f10532b;
        C0890tw c0890tw = c0740pw.f10535e;
        C0815rw c0815rw = c0740pw.f10533c;
        C0778qw c0778qw = c0740pw.f10534d;
        int[] iArr = f13015d;
        SparseIntArray sparseIntArray = f13016e;
        if (z) {
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            C0703ow c0703ow = new C0703ow();
            c0703ow.f9995a = new int[10];
            c0703ow.f9996b = new int[10];
            c0703ow.f9997c = 0;
            c0703ow.f9998d = new int[10];
            c0703ow.f9999e = new float[10];
            c0703ow.f10000f = 0;
            c0703ow.f10001g = new int[5];
            c0703ow.f10002h = new String[5];
            c0703ow.f10003i = 0;
            c0703ow.f10004j = new int[4];
            c0703ow.f10005k = new boolean[4];
            c0703ow.f10006l = 0;
            c0815rw.getClass();
            c0778qw.getClass();
            c0890tw.getClass();
            int i3 = 0;
            while (i3 < indexCount) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                int i4 = indexCount;
                switch (f13017f.get(index)) {
                    case 2:
                        i2 = i3;
                        c0703ow.m6360b(2, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0778qw.f11195I));
                        continue;
                        i3 = i2 + 1;
                        indexCount = i4;
                        break;
                    case 3:
                    case 4:
                    case 9:
                    case 10:
                    case 25:
                    case 26:
                    case 29:
                    case 30:
                    case 32:
                    case 33:
                    case 35:
                    case 36:
                    case 61:
                    case 88:
                    case 89:
                    case 90:
                    case 91:
                    case 92:
                    default:
                        StringBuilder sb = new StringBuilder("Unknown attribute 0x");
                        i2 = i3;
                        sb.append(Integer.toHexString(index));
                        sb.append("   ");
                        sb.append(sparseIntArray.get(index));
                        Log.w("ConstraintSet", sb.toString());
                        break;
                    case 5:
                        i2 = i3;
                        c0703ow.m6361c(5, typedArrayObtainStyledAttributes.getString(index));
                        continue;
                        i3 = i2 + 1;
                        indexCount = i4;
                        break;
                    case 6:
                        i2 = i3;
                        c0703ow.m6360b(6, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0778qw.f11189C));
                        break;
                    case 7:
                        i2 = i3;
                        c0703ow.m6360b(7, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0778qw.f11190D));
                        break;
                    case 8:
                        i2 = i3;
                        c0703ow.m6360b(8, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0778qw.f11196J));
                        break;
                    case 11:
                        i2 = i3;
                        c0703ow.m6360b(11, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0778qw.f11202P));
                        break;
                    case 12:
                        i2 = i3;
                        c0703ow.m6360b(12, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0778qw.f11203Q));
                        break;
                    case 13:
                        i2 = i3;
                        c0703ow.m6360b(13, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0778qw.f11199M));
                        break;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        i2 = i3;
                        c0703ow.m6360b(14, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0778qw.f11201O));
                        break;
                    case 15:
                        i2 = i3;
                        c0703ow.m6360b(15, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0778qw.f11204R));
                        break;
                    case 16:
                        i2 = i3;
                        c0703ow.m6360b(16, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0778qw.f11200N));
                        break;
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        i2 = i3;
                        c0703ow.m6360b(17, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0778qw.f11219d));
                        break;
                    case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                        i2 = i3;
                        c0703ow.m6360b(18, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0778qw.f11221e));
                        break;
                    case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                        i2 = i3;
                        c0703ow.m6359a(19, typedArrayObtainStyledAttributes.getFloat(index, c0778qw.f11223f));
                        break;
                    case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                        i2 = i3;
                        c0703ow.m6359a(20, typedArrayObtainStyledAttributes.getFloat(index, c0778qw.f11250w));
                        break;
                    case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                        i2 = i3;
                        c0703ow.m6360b(21, typedArrayObtainStyledAttributes.getLayoutDimension(index, c0778qw.f11217c));
                        break;
                    case gx2.VARIABLE_REFERENCE_VALUE_FIELD_NUMBER /* 22 */:
                        i2 = i3;
                        c0703ow.m6360b(22, iArr[typedArrayObtainStyledAttributes.getInt(index, c0852sw.f12128a)]);
                        break;
                    case 23:
                        i2 = i3;
                        c0703ow.m6360b(23, typedArrayObtainStyledAttributes.getLayoutDimension(index, c0778qw.f11215b));
                        break;
                    case 24:
                        i2 = i3;
                        c0703ow.m6360b(24, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0778qw.f11192F));
                        break;
                    case 27:
                        i2 = i3;
                        c0703ow.m6360b(27, typedArrayObtainStyledAttributes.getInt(index, c0778qw.f11191E));
                        break;
                    case 28:
                        i2 = i3;
                        c0703ow.m6360b(28, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0778qw.f11193G));
                        break;
                    case 31:
                        i2 = i3;
                        c0703ow.m6360b(31, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0778qw.f11197K));
                        break;
                    case 34:
                        i2 = i3;
                        c0703ow.m6360b(34, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0778qw.f11194H));
                        break;
                    case 37:
                        i2 = i3;
                        c0703ow.m6359a(37, typedArrayObtainStyledAttributes.getFloat(index, c0778qw.f11251x));
                        break;
                    case 38:
                        i2 = i3;
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, c0740pw.f10531a);
                        c0740pw.f10531a = resourceId;
                        c0703ow.m6360b(38, resourceId);
                        break;
                    case 39:
                        i2 = i3;
                        c0703ow.m6359a(39, typedArrayObtainStyledAttributes.getFloat(index, c0778qw.f11207U));
                        break;
                    case 40:
                        i2 = i3;
                        c0703ow.m6359a(40, typedArrayObtainStyledAttributes.getFloat(index, c0778qw.f11206T));
                        break;
                    case 41:
                        i2 = i3;
                        c0703ow.m6360b(41, typedArrayObtainStyledAttributes.getInt(index, c0778qw.f11208V));
                        break;
                    case 42:
                        i2 = i3;
                        c0703ow.m6360b(42, typedArrayObtainStyledAttributes.getInt(index, c0778qw.f11209W));
                        break;
                    case 43:
                        i2 = i3;
                        c0703ow.m6359a(43, typedArrayObtainStyledAttributes.getFloat(index, c0852sw.f12130c));
                        break;
                    case 44:
                        i2 = i3;
                        c0703ow.m6362d(44, true);
                        c0703ow.m6359a(44, typedArrayObtainStyledAttributes.getDimension(index, c0890tw.f12553m));
                        break;
                    case 45:
                        i2 = i3;
                        c0703ow.m6359a(45, typedArrayObtainStyledAttributes.getFloat(index, c0890tw.f12542b));
                        break;
                    case 46:
                        i2 = i3;
                        c0703ow.m6359a(46, typedArrayObtainStyledAttributes.getFloat(index, c0890tw.f12543c));
                        break;
                    case 47:
                        i2 = i3;
                        c0703ow.m6359a(47, typedArrayObtainStyledAttributes.getFloat(index, c0890tw.f12544d));
                        break;
                    case 48:
                        i2 = i3;
                        c0703ow.m6359a(48, typedArrayObtainStyledAttributes.getFloat(index, c0890tw.f12545e));
                        break;
                    case 49:
                        i2 = i3;
                        c0703ow.m6359a(49, typedArrayObtainStyledAttributes.getDimension(index, c0890tw.f12546f));
                        break;
                    case 50:
                        i2 = i3;
                        c0703ow.m6359a(50, typedArrayObtainStyledAttributes.getDimension(index, c0890tw.f12547g));
                        break;
                    case 51:
                        i2 = i3;
                        c0703ow.m6359a(51, typedArrayObtainStyledAttributes.getDimension(index, c0890tw.f12549i));
                        break;
                    case 52:
                        i2 = i3;
                        c0703ow.m6359a(52, typedArrayObtainStyledAttributes.getDimension(index, c0890tw.f12550j));
                        break;
                    case 53:
                        i2 = i3;
                        c0703ow.m6359a(53, typedArrayObtainStyledAttributes.getDimension(index, c0890tw.f12551k));
                        break;
                    case 54:
                        i2 = i3;
                        c0703ow.m6360b(54, typedArrayObtainStyledAttributes.getInt(index, c0778qw.f11210X));
                        break;
                    case 55:
                        i2 = i3;
                        c0703ow.m6360b(55, typedArrayObtainStyledAttributes.getInt(index, c0778qw.f11211Y));
                        break;
                    case 56:
                        i2 = i3;
                        c0703ow.m6360b(56, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0778qw.f11212Z));
                        break;
                    case 57:
                        i2 = i3;
                        c0703ow.m6360b(57, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0778qw.f11214a0));
                        break;
                    case 58:
                        i2 = i3;
                        c0703ow.m6360b(58, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0778qw.f11216b0));
                        break;
                    case 59:
                        i2 = i3;
                        c0703ow.m6360b(59, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0778qw.f11218c0));
                        break;
                    case 60:
                        i2 = i3;
                        c0703ow.m6359a(60, typedArrayObtainStyledAttributes.getFloat(index, c0890tw.f12541a));
                        break;
                    case 62:
                        i2 = i3;
                        c0703ow.m6360b(62, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0778qw.f11187A));
                        break;
                    case 63:
                        i2 = i3;
                        c0703ow.m6359a(63, typedArrayObtainStyledAttributes.getFloat(index, c0778qw.f11188B));
                        break;
                    case 64:
                        i2 = i3;
                        c0703ow.m6360b(64, m7820e(typedArrayObtainStyledAttributes, index, c0815rw.f11692a));
                        break;
                    case 65:
                        i2 = i3;
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            c0703ow.m6361c(65, typedArrayObtainStyledAttributes.getString(index));
                        } else {
                            c0703ow.m6361c(65, strArr[typedArrayObtainStyledAttributes.getInteger(index, 0)]);
                        }
                        break;
                    case 66:
                        i2 = i3;
                        c0703ow.m6360b(66, typedArrayObtainStyledAttributes.getInt(index, 0));
                        break;
                    case 67:
                        i2 = i3;
                        c0703ow.m6359a(67, typedArrayObtainStyledAttributes.getFloat(index, c0815rw.f11696e));
                        break;
                    case 68:
                        i2 = i3;
                        c0703ow.m6359a(68, typedArrayObtainStyledAttributes.getFloat(index, c0852sw.f12131d));
                        break;
                    case 69:
                        i2 = i3;
                        c0703ow.m6359a(69, typedArrayObtainStyledAttributes.getFloat(index, 1.0f));
                        break;
                    case 70:
                        i2 = i3;
                        c0703ow.m6359a(70, typedArrayObtainStyledAttributes.getFloat(index, 1.0f));
                        break;
                    case 71:
                        i2 = i3;
                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                        break;
                    case 72:
                        i2 = i3;
                        c0703ow.m6360b(72, typedArrayObtainStyledAttributes.getInt(index, c0778qw.f11224f0));
                        break;
                    case 73:
                        i2 = i3;
                        c0703ow.m6360b(73, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0778qw.f11226g0));
                        break;
                    case 74:
                        i2 = i3;
                        c0703ow.m6361c(74, typedArrayObtainStyledAttributes.getString(index));
                        break;
                    case 75:
                        i2 = i3;
                        c0703ow.m6362d(75, typedArrayObtainStyledAttributes.getBoolean(index, c0778qw.f11240n0));
                        break;
                    case 76:
                        i2 = i3;
                        c0703ow.m6360b(76, typedArrayObtainStyledAttributes.getInt(index, c0815rw.f11694c));
                        break;
                    case 77:
                        i2 = i3;
                        c0703ow.m6361c(77, typedArrayObtainStyledAttributes.getString(index));
                        break;
                    case 78:
                        i2 = i3;
                        c0703ow.m6360b(78, typedArrayObtainStyledAttributes.getInt(index, c0852sw.f12129b));
                        break;
                    case 79:
                        i2 = i3;
                        c0703ow.m6359a(79, typedArrayObtainStyledAttributes.getFloat(index, c0815rw.f11695d));
                        break;
                    case 80:
                        i2 = i3;
                        c0703ow.m6362d(80, typedArrayObtainStyledAttributes.getBoolean(index, c0778qw.f11236l0));
                        break;
                    case 81:
                        i2 = i3;
                        c0703ow.m6362d(81, typedArrayObtainStyledAttributes.getBoolean(index, c0778qw.f11238m0));
                        break;
                    case 82:
                        i2 = i3;
                        c0703ow.m6360b(82, typedArrayObtainStyledAttributes.getInteger(index, c0815rw.f11693b));
                        break;
                    case 83:
                        i2 = i3;
                        c0703ow.m6360b(83, m7820e(typedArrayObtainStyledAttributes, index, c0890tw.f12548h));
                        break;
                    case 84:
                        i2 = i3;
                        c0703ow.m6360b(84, typedArrayObtainStyledAttributes.getInteger(index, c0815rw.f11698g));
                        break;
                    case 85:
                        i2 = i3;
                        c0703ow.m6359a(85, typedArrayObtainStyledAttributes.getFloat(index, c0815rw.f11697f));
                        break;
                    case 86:
                        i2 = i3;
                        int i5 = typedArrayObtainStyledAttributes.peekValue(index).type;
                        if (i5 == 1) {
                            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            c0815rw.f11700i = resourceId2;
                            c0703ow.m6360b(89, resourceId2);
                            if (c0815rw.f11700i != -1) {
                                c0703ow.m6360b(88, -2);
                            }
                        } else if (i5 == 3) {
                            String string = typedArrayObtainStyledAttributes.getString(index);
                            c0815rw.f11699h = string;
                            c0703ow.m6361c(90, string);
                            if (c0815rw.f11699h.indexOf("/") > 0) {
                                int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                c0815rw.f11700i = resourceId3;
                                c0703ow.m6360b(89, resourceId3);
                                c0703ow.m6360b(88, -2);
                            } else {
                                c0703ow.m6360b(88, -1);
                            }
                        } else {
                            c0703ow.m6360b(88, typedArrayObtainStyledAttributes.getInteger(index, c0815rw.f11700i));
                        }
                        break;
                    case 87:
                        i2 = i3;
                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                        break;
                    case 93:
                        i2 = i3;
                        c0703ow.m6360b(93, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0778qw.f11198L));
                        break;
                    case 94:
                        i2 = i3;
                        c0703ow.m6360b(94, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0778qw.f11205S));
                        break;
                    case 95:
                        i2 = i3;
                        m7821f(c0703ow, typedArrayObtainStyledAttributes, index, 0);
                        break;
                    case 96:
                        i2 = i3;
                        m7821f(c0703ow, typedArrayObtainStyledAttributes, index, 1);
                        break;
                    case 97:
                        i2 = i3;
                        c0703ow.m6360b(97, typedArrayObtainStyledAttributes.getInt(index, c0778qw.f11242o0));
                        break;
                    case 98:
                        i2 = i3;
                        int i6 = yo1.f15070w;
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            c0740pw.f10531a = typedArrayObtainStyledAttributes.getResourceId(index, c0740pw.f10531a);
                        }
                        break;
                    case 99:
                        i2 = i3;
                        c0703ow.m6362d(99, typedArrayObtainStyledAttributes.getBoolean(index, c0778qw.f11225g));
                        break;
                }
                i3 = i2 + 1;
                indexCount = i4;
            }
        } else {
            int i7 = 0;
            for (int indexCount2 = typedArrayObtainStyledAttributes.getIndexCount(); i7 < indexCount2; indexCount2 = i) {
                int index2 = typedArrayObtainStyledAttributes.getIndex(i7);
                if (index2 != 1 && 23 != index2) {
                    if (24 != index2) {
                        c0815rw.getClass();
                        c0778qw.getClass();
                        c0890tw.getClass();
                    }
                }
                switch (sparseIntArray.get(index2)) {
                    case 1:
                        i = indexCount2;
                        c0778qw.f11243p = m7820e(typedArrayObtainStyledAttributes, index2, c0778qw.f11243p);
                        continue;
                        i7++;
                        break;
                    case 2:
                        i = indexCount2;
                        c0778qw.f11195I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0778qw.f11195I);
                        continue;
                        i7++;
                        break;
                    case 3:
                        i = indexCount2;
                        c0778qw.f11241o = m7820e(typedArrayObtainStyledAttributes, index2, c0778qw.f11241o);
                        continue;
                        i7++;
                        break;
                    case 4:
                        i = indexCount2;
                        c0778qw.f11239n = m7820e(typedArrayObtainStyledAttributes, index2, c0778qw.f11239n);
                        continue;
                        i7++;
                        break;
                    case 5:
                        i = indexCount2;
                        c0778qw.f11252y = typedArrayObtainStyledAttributes.getString(index2);
                        continue;
                        i7++;
                        break;
                    case 6:
                        i = indexCount2;
                        c0778qw.f11189C = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, c0778qw.f11189C);
                        continue;
                        i7++;
                        break;
                    case 7:
                        i = indexCount2;
                        c0778qw.f11190D = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, c0778qw.f11190D);
                        continue;
                        i7++;
                        break;
                    case 8:
                        i = indexCount2;
                        c0778qw.f11196J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0778qw.f11196J);
                        continue;
                        i7++;
                        break;
                    case 9:
                        i = indexCount2;
                        c0778qw.f11249v = m7820e(typedArrayObtainStyledAttributes, index2, c0778qw.f11249v);
                        continue;
                        i7++;
                        break;
                    case 10:
                        i = indexCount2;
                        c0778qw.f11248u = m7820e(typedArrayObtainStyledAttributes, index2, c0778qw.f11248u);
                        continue;
                        i7++;
                        break;
                    case 11:
                        i = indexCount2;
                        c0778qw.f11202P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0778qw.f11202P);
                        continue;
                        i7++;
                        break;
                    case 12:
                        i = indexCount2;
                        c0778qw.f11203Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0778qw.f11203Q);
                        continue;
                        i7++;
                        break;
                    case 13:
                        i = indexCount2;
                        c0778qw.f11199M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0778qw.f11199M);
                        continue;
                        i7++;
                        break;
                    case NativeBridge.STR_DF_PROJECT /* 14 */:
                        i = indexCount2;
                        c0778qw.f11201O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0778qw.f11201O);
                        continue;
                        i7++;
                        break;
                    case 15:
                        i = indexCount2;
                        c0778qw.f11204R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0778qw.f11204R);
                        continue;
                        i7++;
                        break;
                    case 16:
                        i = indexCount2;
                        c0778qw.f11200N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0778qw.f11200N);
                        continue;
                        i7++;
                        break;
                    case gx2.STRING_VALUE_FIELD_NUMBER /* 17 */:
                        i = indexCount2;
                        c0778qw.f11219d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, c0778qw.f11219d);
                        continue;
                        i7++;
                        break;
                    case gx2.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                        i = indexCount2;
                        c0778qw.f11221e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, c0778qw.f11221e);
                        continue;
                        i7++;
                        break;
                    case gx2.FIELD_REFERENCE_VALUE_FIELD_NUMBER /* 19 */:
                        i = indexCount2;
                        c0778qw.f11223f = typedArrayObtainStyledAttributes.getFloat(index2, c0778qw.f11223f);
                        continue;
                        i7++;
                        break;
                    case gx2.FUNCTION_VALUE_FIELD_NUMBER /* 20 */:
                        i = indexCount2;
                        c0778qw.f11250w = typedArrayObtainStyledAttributes.getFloat(index2, c0778qw.f11250w);
                        continue;
                        i7++;
                        break;
                    case gx2.PIPELINE_VALUE_FIELD_NUMBER /* 21 */:
                        i = indexCount2;
                        c0778qw.f11217c = typedArrayObtainStyledAttributes.getLayoutDimension(index2, c0778qw.f11217c);
                        continue;
                        i7++;
                        break;
                    case gx2.VARIABLE_REFERENCE_VALUE_FIELD_NUMBER /* 22 */:
                        i = indexCount2;
                        int i8 = typedArrayObtainStyledAttributes.getInt(index2, c0852sw.f12128a);
                        c0852sw.f12128a = i8;
                        c0852sw.f12128a = iArr[i8];
                        continue;
                        i7++;
                        break;
                    case 23:
                        i = indexCount2;
                        c0778qw.f11215b = typedArrayObtainStyledAttributes.getLayoutDimension(index2, c0778qw.f11215b);
                        continue;
                        i7++;
                        break;
                    case 24:
                        i = indexCount2;
                        c0778qw.f11192F = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0778qw.f11192F);
                        continue;
                        i7++;
                        break;
                    case 25:
                        i = indexCount2;
                        c0778qw.f11227h = m7820e(typedArrayObtainStyledAttributes, index2, c0778qw.f11227h);
                        continue;
                        i7++;
                        break;
                    case 26:
                        i = indexCount2;
                        c0778qw.f11229i = m7820e(typedArrayObtainStyledAttributes, index2, c0778qw.f11229i);
                        continue;
                        i7++;
                        break;
                    case 27:
                        i = indexCount2;
                        c0778qw.f11191E = typedArrayObtainStyledAttributes.getInt(index2, c0778qw.f11191E);
                        continue;
                        i7++;
                        break;
                    case 28:
                        i = indexCount2;
                        c0778qw.f11193G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0778qw.f11193G);
                        continue;
                        i7++;
                        break;
                    case 29:
                        i = indexCount2;
                        c0778qw.f11231j = m7820e(typedArrayObtainStyledAttributes, index2, c0778qw.f11231j);
                        continue;
                        i7++;
                        break;
                    case 30:
                        i = indexCount2;
                        c0778qw.f11233k = m7820e(typedArrayObtainStyledAttributes, index2, c0778qw.f11233k);
                        continue;
                        i7++;
                        break;
                    case 31:
                        i = indexCount2;
                        c0778qw.f11197K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0778qw.f11197K);
                        continue;
                        i7++;
                        break;
                    case 32:
                        i = indexCount2;
                        c0778qw.f11246s = m7820e(typedArrayObtainStyledAttributes, index2, c0778qw.f11246s);
                        continue;
                        i7++;
                        break;
                    case 33:
                        i = indexCount2;
                        c0778qw.f11247t = m7820e(typedArrayObtainStyledAttributes, index2, c0778qw.f11247t);
                        continue;
                        i7++;
                        break;
                    case 34:
                        i = indexCount2;
                        c0778qw.f11194H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0778qw.f11194H);
                        continue;
                        i7++;
                        break;
                    case 35:
                        i = indexCount2;
                        c0778qw.f11237m = m7820e(typedArrayObtainStyledAttributes, index2, c0778qw.f11237m);
                        continue;
                        i7++;
                        break;
                    case 36:
                        i = indexCount2;
                        c0778qw.f11235l = m7820e(typedArrayObtainStyledAttributes, index2, c0778qw.f11235l);
                        continue;
                        i7++;
                        break;
                    case 37:
                        i = indexCount2;
                        c0778qw.f11251x = typedArrayObtainStyledAttributes.getFloat(index2, c0778qw.f11251x);
                        continue;
                        i7++;
                        break;
                    case 38:
                        i = indexCount2;
                        c0740pw.f10531a = typedArrayObtainStyledAttributes.getResourceId(index2, c0740pw.f10531a);
                        continue;
                        i7++;
                        break;
                    case 39:
                        i = indexCount2;
                        c0778qw.f11207U = typedArrayObtainStyledAttributes.getFloat(index2, c0778qw.f11207U);
                        continue;
                        i7++;
                        break;
                    case 40:
                        i = indexCount2;
                        c0778qw.f11206T = typedArrayObtainStyledAttributes.getFloat(index2, c0778qw.f11206T);
                        continue;
                        i7++;
                        break;
                    case 41:
                        i = indexCount2;
                        c0778qw.f11208V = typedArrayObtainStyledAttributes.getInt(index2, c0778qw.f11208V);
                        continue;
                        i7++;
                        break;
                    case 42:
                        i = indexCount2;
                        c0778qw.f11209W = typedArrayObtainStyledAttributes.getInt(index2, c0778qw.f11209W);
                        continue;
                        i7++;
                        break;
                    case 43:
                        i = indexCount2;
                        c0852sw.f12130c = typedArrayObtainStyledAttributes.getFloat(index2, c0852sw.f12130c);
                        continue;
                        i7++;
                        break;
                    case 44:
                        i = indexCount2;
                        c0890tw.f12552l = true;
                        c0890tw.f12553m = typedArrayObtainStyledAttributes.getDimension(index2, c0890tw.f12553m);
                        continue;
                        i7++;
                        break;
                    case 45:
                        i = indexCount2;
                        c0890tw.f12542b = typedArrayObtainStyledAttributes.getFloat(index2, c0890tw.f12542b);
                        continue;
                        i7++;
                        break;
                    case 46:
                        i = indexCount2;
                        c0890tw.f12543c = typedArrayObtainStyledAttributes.getFloat(index2, c0890tw.f12543c);
                        continue;
                        i7++;
                        break;
                    case 47:
                        i = indexCount2;
                        c0890tw.f12544d = typedArrayObtainStyledAttributes.getFloat(index2, c0890tw.f12544d);
                        continue;
                        i7++;
                        break;
                    case 48:
                        i = indexCount2;
                        c0890tw.f12545e = typedArrayObtainStyledAttributes.getFloat(index2, c0890tw.f12545e);
                        continue;
                        i7++;
                        break;
                    case 49:
                        i = indexCount2;
                        c0890tw.f12546f = typedArrayObtainStyledAttributes.getDimension(index2, c0890tw.f12546f);
                        continue;
                        i7++;
                        break;
                    case 50:
                        i = indexCount2;
                        c0890tw.f12547g = typedArrayObtainStyledAttributes.getDimension(index2, c0890tw.f12547g);
                        continue;
                        i7++;
                        break;
                    case 51:
                        i = indexCount2;
                        c0890tw.f12549i = typedArrayObtainStyledAttributes.getDimension(index2, c0890tw.f12549i);
                        continue;
                        i7++;
                        break;
                    case 52:
                        i = indexCount2;
                        c0890tw.f12550j = typedArrayObtainStyledAttributes.getDimension(index2, c0890tw.f12550j);
                        continue;
                        i7++;
                        break;
                    case 53:
                        i = indexCount2;
                        c0890tw.f12551k = typedArrayObtainStyledAttributes.getDimension(index2, c0890tw.f12551k);
                        continue;
                        i7++;
                        break;
                    case 54:
                        i = indexCount2;
                        c0778qw.f11210X = typedArrayObtainStyledAttributes.getInt(index2, c0778qw.f11210X);
                        continue;
                        i7++;
                        break;
                    case 55:
                        i = indexCount2;
                        c0778qw.f11211Y = typedArrayObtainStyledAttributes.getInt(index2, c0778qw.f11211Y);
                        continue;
                        i7++;
                        break;
                    case 56:
                        i = indexCount2;
                        c0778qw.f11212Z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0778qw.f11212Z);
                        continue;
                        i7++;
                        break;
                    case 57:
                        i = indexCount2;
                        c0778qw.f11214a0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0778qw.f11214a0);
                        continue;
                        i7++;
                        break;
                    case 58:
                        i = indexCount2;
                        c0778qw.f11216b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0778qw.f11216b0);
                        continue;
                        i7++;
                        break;
                    case 59:
                        i = indexCount2;
                        c0778qw.f11218c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0778qw.f11218c0);
                        continue;
                        i7++;
                        break;
                    case 60:
                        i = indexCount2;
                        c0890tw.f12541a = typedArrayObtainStyledAttributes.getFloat(index2, c0890tw.f12541a);
                        continue;
                        i7++;
                        break;
                    case 61:
                        i = indexCount2;
                        c0778qw.f11253z = m7820e(typedArrayObtainStyledAttributes, index2, c0778qw.f11253z);
                        continue;
                        i7++;
                        break;
                    case 62:
                        i = indexCount2;
                        c0778qw.f11187A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0778qw.f11187A);
                        continue;
                        i7++;
                        break;
                    case 63:
                        i = indexCount2;
                        c0778qw.f11188B = typedArrayObtainStyledAttributes.getFloat(index2, c0778qw.f11188B);
                        continue;
                        i7++;
                        break;
                    case 64:
                        i = indexCount2;
                        c0815rw.f11692a = m7820e(typedArrayObtainStyledAttributes, index2, c0815rw.f11692a);
                        continue;
                        i7++;
                        break;
                    case 65:
                        i = indexCount2;
                        if (typedArrayObtainStyledAttributes.peekValue(index2).type == 3) {
                            typedArrayObtainStyledAttributes.getString(index2);
                            c0815rw.getClass();
                        } else {
                            String str = strArr[typedArrayObtainStyledAttributes.getInteger(index2, 0)];
                            c0815rw.getClass();
                        }
                        i7++;
                        break;
                    case 66:
                        i = indexCount2;
                        typedArrayObtainStyledAttributes.getInt(index2, 0);
                        c0815rw.getClass();
                        continue;
                        i7++;
                        break;
                    case 67:
                        i = indexCount2;
                        c0815rw.f11696e = typedArrayObtainStyledAttributes.getFloat(index2, c0815rw.f11696e);
                        break;
                    case 68:
                        i = indexCount2;
                        c0852sw.f12131d = typedArrayObtainStyledAttributes.getFloat(index2, c0852sw.f12131d);
                        break;
                    case 69:
                        i = indexCount2;
                        c0778qw.f11220d0 = typedArrayObtainStyledAttributes.getFloat(index2, 1.0f);
                        break;
                    case 70:
                        i = indexCount2;
                        c0778qw.f11222e0 = typedArrayObtainStyledAttributes.getFloat(index2, 1.0f);
                        break;
                    case 71:
                        i = indexCount2;
                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                        break;
                    case 72:
                        i = indexCount2;
                        c0778qw.f11224f0 = typedArrayObtainStyledAttributes.getInt(index2, c0778qw.f11224f0);
                        break;
                    case 73:
                        i = indexCount2;
                        c0778qw.f11226g0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0778qw.f11226g0);
                        break;
                    case 74:
                        i = indexCount2;
                        c0778qw.f11232j0 = typedArrayObtainStyledAttributes.getString(index2);
                        break;
                    case 75:
                        i = indexCount2;
                        c0778qw.f11240n0 = typedArrayObtainStyledAttributes.getBoolean(index2, c0778qw.f11240n0);
                        break;
                    case 76:
                        i = indexCount2;
                        c0815rw.f11694c = typedArrayObtainStyledAttributes.getInt(index2, c0815rw.f11694c);
                        break;
                    case 77:
                        i = indexCount2;
                        c0778qw.f11234k0 = typedArrayObtainStyledAttributes.getString(index2);
                        break;
                    case 78:
                        i = indexCount2;
                        c0852sw.f12129b = typedArrayObtainStyledAttributes.getInt(index2, c0852sw.f12129b);
                        break;
                    case 79:
                        i = indexCount2;
                        c0815rw.f11695d = typedArrayObtainStyledAttributes.getFloat(index2, c0815rw.f11695d);
                        break;
                    case 80:
                        i = indexCount2;
                        c0778qw.f11236l0 = typedArrayObtainStyledAttributes.getBoolean(index2, c0778qw.f11236l0);
                        break;
                    case 81:
                        i = indexCount2;
                        c0778qw.f11238m0 = typedArrayObtainStyledAttributes.getBoolean(index2, c0778qw.f11238m0);
                        break;
                    case 82:
                        i = indexCount2;
                        c0815rw.f11693b = typedArrayObtainStyledAttributes.getInteger(index2, c0815rw.f11693b);
                        break;
                    case 83:
                        i = indexCount2;
                        c0890tw.f12548h = m7820e(typedArrayObtainStyledAttributes, index2, c0890tw.f12548h);
                        break;
                    case 84:
                        i = indexCount2;
                        c0815rw.f11698g = typedArrayObtainStyledAttributes.getInteger(index2, c0815rw.f11698g);
                        break;
                    case 85:
                        i = indexCount2;
                        c0815rw.f11697f = typedArrayObtainStyledAttributes.getFloat(index2, c0815rw.f11697f);
                        break;
                    case 86:
                        i = indexCount2;
                        int i9 = typedArrayObtainStyledAttributes.peekValue(index2).type;
                        if (i9 == 1) {
                            c0815rw.f11700i = typedArrayObtainStyledAttributes.getResourceId(index2, -1);
                        } else if (i9 == 3) {
                            String string2 = typedArrayObtainStyledAttributes.getString(index2);
                            c0815rw.f11699h = string2;
                            if (string2.indexOf("/") > 0) {
                                c0815rw.f11700i = typedArrayObtainStyledAttributes.getResourceId(index2, -1);
                            }
                        } else {
                            typedArrayObtainStyledAttributes.getInteger(index2, c0815rw.f11700i);
                        }
                        break;
                    case 87:
                        i = indexCount2;
                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index2) + "   " + sparseIntArray.get(index2));
                        break;
                    case 88:
                    case 89:
                    case 90:
                    default:
                        StringBuilder sb2 = new StringBuilder("Unknown attribute 0x");
                        i = indexCount2;
                        sb2.append(Integer.toHexString(index2));
                        sb2.append("   ");
                        sb2.append(sparseIntArray.get(index2));
                        Log.w("ConstraintSet", sb2.toString());
                        break;
                    case 91:
                        i = indexCount2;
                        c0778qw.f11244q = m7820e(typedArrayObtainStyledAttributes, index2, c0778qw.f11244q);
                        break;
                    case 92:
                        i = indexCount2;
                        c0778qw.f11245r = m7820e(typedArrayObtainStyledAttributes, index2, c0778qw.f11245r);
                        break;
                    case 93:
                        i = indexCount2;
                        c0778qw.f11198L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0778qw.f11198L);
                        break;
                    case 94:
                        i = indexCount2;
                        c0778qw.f11205S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0778qw.f11205S);
                        break;
                    case 95:
                        i = indexCount2;
                        m7821f(c0778qw, typedArrayObtainStyledAttributes, index2, 0);
                        continue;
                        i7++;
                        break;
                    case 96:
                        i = indexCount2;
                        m7821f(c0778qw, typedArrayObtainStyledAttributes, index2, 1);
                        break;
                    case 97:
                        i = indexCount2;
                        c0778qw.f11242o0 = typedArrayObtainStyledAttributes.getInt(index2, c0778qw.f11242o0);
                        break;
                }
                i7++;
            }
            if (c0778qw.f11232j0 != null) {
                c0778qw.f11230i0 = null;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return c0740pw;
    }

    /* JADX INFO: renamed from: e */
    public static int m7820e(TypedArray typedArray, int i, int i2) {
        int resourceId = typedArray.getResourceId(i, i2);
        return resourceId == -1 ? typedArray.getInt(i, -1) : resourceId;
    }

    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    /* JADX WARN: Code duplicated, block: B:22:0x003a  */
    /* JADX WARN: Code duplicated, block: B:24:0x003f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0044  */
    /* JADX WARN: Code duplicated, block: B:28:0x0048  */
    /* JADX WARN: Code duplicated, block: B:30:0x004c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0051  */
    /* JADX WARN: Code duplicated, block: B:34:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x005a  */
    /* JADX WARN: Code duplicated, block: B:38:0x005e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0067  */
    /* JADX INFO: renamed from: f */
    public static void m7821f(Object obj, TypedArray typedArray, int i, int i2) {
        int dimensionPixelSize;
        C0703ow c0703ow;
        C0778qw c0778qw;
        C0584lw c0584lw;
        if (obj == null) {
            return;
        }
        int i3 = typedArray.peekValue(i).type;
        boolean z = true;
        int i4 = 0;
        if (i3 != 3) {
            if (i3 != 5) {
                dimensionPixelSize = typedArray.getInt(i, 0);
                if (dimensionPixelSize == -4) {
                    i4 = -2;
                } else if (dimensionPixelSize == -3 || (dimensionPixelSize != -2 && dimensionPixelSize != -1)) {
                    z = false;
                }
                if (obj instanceof C0584lw) {
                    c0584lw = (C0584lw) obj;
                    if (i2 == 0) {
                        ((ViewGroup.MarginLayoutParams) c0584lw).width = i4;
                        c0584lw.f7500W = z;
                        return;
                    } else {
                        ((ViewGroup.MarginLayoutParams) c0584lw).height = i4;
                        c0584lw.f7501X = z;
                        return;
                    }
                }
                if (obj instanceof C0778qw) {
                    c0778qw = (C0778qw) obj;
                    if (i2 == 0) {
                        c0778qw.f11215b = i4;
                        c0778qw.f11236l0 = z;
                        return;
                    } else {
                        c0778qw.f11217c = i4;
                        c0778qw.f11238m0 = z;
                        return;
                    }
                }
                if (obj instanceof C0703ow) {
                    c0703ow = (C0703ow) obj;
                    if (i2 == 0) {
                        c0703ow.m6360b(23, i4);
                        c0703ow.m6362d(80, z);
                        return;
                    } else {
                        c0703ow.m6360b(21, i4);
                        c0703ow.m6362d(81, z);
                        return;
                    }
                }
                return;
            }
            dimensionPixelSize = typedArray.getDimensionPixelSize(i, 0);
            z = false;
            i4 = dimensionPixelSize;
            if (obj instanceof C0584lw) {
                c0584lw = (C0584lw) obj;
                if (i2 == 0) {
                    ((ViewGroup.MarginLayoutParams) c0584lw).width = i4;
                    c0584lw.f7500W = z;
                    return;
                } else {
                    ((ViewGroup.MarginLayoutParams) c0584lw).height = i4;
                    c0584lw.f7501X = z;
                    return;
                }
            }
            if (obj instanceof C0778qw) {
                c0778qw = (C0778qw) obj;
                if (i2 == 0) {
                    c0778qw.f11215b = i4;
                    c0778qw.f11236l0 = z;
                    return;
                } else {
                    c0778qw.f11217c = i4;
                    c0778qw.f11238m0 = z;
                    return;
                }
            }
            if (obj instanceof C0703ow) {
                c0703ow = (C0703ow) obj;
                if (i2 == 0) {
                    c0703ow.m6360b(23, i4);
                    c0703ow.m6362d(80, z);
                    return;
                } else {
                    c0703ow.m6360b(21, i4);
                    c0703ow.m6362d(81, z);
                    return;
                }
            }
            return;
        }
        String string = typedArray.getString(i);
        if (string == null) {
            return;
        }
        int iIndexOf = string.indexOf(61);
        int length = string.length();
        if (iIndexOf <= 0 || iIndexOf >= length - 1) {
            return;
        }
        String strSubstring = string.substring(0, iIndexOf);
        String strSubstring2 = string.substring(iIndexOf + 1);
        if (strSubstring2.length() > 0) {
            String strTrim = strSubstring.trim();
            String strTrim2 = strSubstring2.trim();
            if ("ratio".equalsIgnoreCase(strTrim)) {
                if (obj instanceof C0584lw) {
                    C0584lw c0584lw2 = (C0584lw) obj;
                    if (i2 == 0) {
                        ((ViewGroup.MarginLayoutParams) c0584lw2).width = 0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) c0584lw2).height = 0;
                    }
                    m7822g(c0584lw2, strTrim2);
                    return;
                }
                if (obj instanceof C0778qw) {
                    ((C0778qw) obj).f11252y = strTrim2;
                    return;
                } else {
                    if (obj instanceof C0703ow) {
                        ((C0703ow) obj).m6361c(5, strTrim2);
                        return;
                    }
                    return;
                }
            }
            try {
                if ("weight".equalsIgnoreCase(strTrim)) {
                    float f = Float.parseFloat(strTrim2);
                    if (obj instanceof C0584lw) {
                        C0584lw c0584lw3 = (C0584lw) obj;
                        if (i2 == 0) {
                            ((ViewGroup.MarginLayoutParams) c0584lw3).width = 0;
                            c0584lw3.f7485H = f;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) c0584lw3).height = 0;
                            c0584lw3.f7486I = f;
                            return;
                        }
                    }
                    if (obj instanceof C0778qw) {
                        C0778qw c0778qw2 = (C0778qw) obj;
                        if (i2 == 0) {
                            c0778qw2.f11215b = 0;
                            c0778qw2.f11207U = f;
                            return;
                        } else {
                            c0778qw2.f11217c = 0;
                            c0778qw2.f11206T = f;
                            return;
                        }
                    }
                    if (obj instanceof C0703ow) {
                        C0703ow c0703ow2 = (C0703ow) obj;
                        if (i2 == 0) {
                            c0703ow2.m6360b(23, 0);
                            c0703ow2.m6359a(39, f);
                            return;
                        } else {
                            c0703ow2.m6360b(21, 0);
                            c0703ow2.m6359a(40, f);
                            return;
                        }
                    }
                    return;
                }
                if ("parent".equalsIgnoreCase(strTrim)) {
                    float fMax = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(strTrim2)));
                    if (obj instanceof C0584lw) {
                        C0584lw c0584lw4 = (C0584lw) obj;
                        if (i2 == 0) {
                            ((ViewGroup.MarginLayoutParams) c0584lw4).width = 0;
                            c0584lw4.f7495R = fMax;
                            c0584lw4.f7489L = 2;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) c0584lw4).height = 0;
                            c0584lw4.f7496S = fMax;
                            c0584lw4.f7490M = 2;
                            return;
                        }
                    }
                    if (obj instanceof C0778qw) {
                        C0778qw c0778qw3 = (C0778qw) obj;
                        if (i2 == 0) {
                            c0778qw3.f11215b = 0;
                            c0778qw3.f11220d0 = fMax;
                            c0778qw3.f11210X = 2;
                            return;
                        } else {
                            c0778qw3.f11217c = 0;
                            c0778qw3.f11222e0 = fMax;
                            c0778qw3.f11211Y = 2;
                            return;
                        }
                    }
                    if (obj instanceof C0703ow) {
                        C0703ow c0703ow3 = (C0703ow) obj;
                        if (i2 == 0) {
                            c0703ow3.m6360b(23, 0);
                            c0703ow3.m6360b(54, 2);
                        } else {
                            c0703ow3.m6360b(21, 0);
                            c0703ow3.m6360b(55, 2);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m7822g(C0584lw c0584lw, String str) {
        if (str != null) {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            int i = 0;
            int i2 = -1;
            if (iIndexOf > 0 && iIndexOf < length - 1) {
                String strSubstring = str.substring(0, iIndexOf);
                if (!strSubstring.equalsIgnoreCase("W")) {
                    i = strSubstring.equalsIgnoreCase("H") ? 1 : -1;
                }
                i2 = i;
                i = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i);
                    if (strSubstring2.length() > 0) {
                        Float.parseFloat(strSubstring2);
                    }
                } else {
                    String strSubstring3 = str.substring(i, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                        float f = Float.parseFloat(strSubstring3);
                        float f2 = Float.parseFloat(strSubstring4);
                        if (f > 0.0f && f2 > 0.0f) {
                            if (i2 == 1) {
                                Math.abs(f2 / f);
                            } else {
                                Math.abs(f / f2);
                            }
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        c0584lw.f7484G = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m7823a(Context context, int i) {
        ConstraintLayout constraintLayout;
        int i2;
        HashMap map;
        int i3;
        int i4;
        C0927uw c0927uw = this;
        ConstraintLayout constraintLayout2 = (ConstraintLayout) LayoutInflater.from(context).inflate(i, (ViewGroup) null);
        int childCount = constraintLayout2.getChildCount();
        HashMap map2 = c0927uw.f13020c;
        map2.clear();
        int i5 = 0;
        while (i5 < childCount) {
            View childAt = constraintLayout2.getChildAt(i5);
            C0584lw c0584lw = (C0584lw) childAt.getLayoutParams();
            int id = childAt.getId();
            if (c0927uw.f13019b && id == -1) {
                pt1.m6575i("All children of ConstraintLayout must have ids to use ConstraintSet");
                return;
            }
            if (!map2.containsKey(Integer.valueOf(id))) {
                map2.put(Integer.valueOf(id), new C0740pw());
            }
            C0740pw c0740pw = (C0740pw) map2.get(Integer.valueOf(id));
            if (c0740pw == null) {
                constraintLayout = constraintLayout2;
                i2 = childCount;
                map = map2;
                i3 = i5;
            } else {
                C0852sw c0852sw = c0740pw.f10532b;
                C0778qw c0778qw = c0740pw.f10534d;
                C0890tw c0890tw = c0740pw.f10535e;
                constraintLayout = constraintLayout2;
                HashMap map3 = new HashMap();
                i2 = childCount;
                Class<?> cls = childAt.getClass();
                map = map2;
                HashMap map4 = c0927uw.f13018a;
                for (String str : map4.keySet()) {
                    C0473iw c0473iw = (C0473iw) map4.get(str);
                    HashMap map5 = map4;
                    try {
                        if (str.equals("BackgroundColor")) {
                            i4 = i5;
                            try {
                                map3.put(str, new C0473iw(c0473iw, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor())));
                            } catch (IllegalAccessException e) {
                                e = e;
                                StringBuilder sbM5073n = li2.m5073n(" Custom Attribute \"", str, "\" not found on ");
                                sbM5073n.append(cls.getName());
                                Log.e("TransitionLayout", sbM5073n.toString(), e);
                            } catch (NoSuchMethodException e2) {
                                e = e2;
                                Log.e("TransitionLayout", cls.getName() + " must have a method " + str, e);
                            } catch (InvocationTargetException e3) {
                                e = e3;
                                StringBuilder sbM5073n2 = li2.m5073n(" Custom Attribute \"", str, "\" not found on ");
                                sbM5073n2.append(cls.getName());
                                Log.e("TransitionLayout", sbM5073n2.toString(), e);
                            }
                        } else {
                            i4 = i5;
                            map3.put(str, new C0473iw(c0473iw, cls.getMethod("getMap" + str, null).invoke(childAt, null)));
                        }
                    } catch (IllegalAccessException e4) {
                        e = e4;
                        i4 = i5;
                    } catch (NoSuchMethodException e5) {
                        e = e5;
                        i4 = i5;
                    } catch (InvocationTargetException e6) {
                        e = e6;
                        i4 = i5;
                    }
                    map4 = map5;
                    i5 = i4;
                }
                i3 = i5;
                c0740pw.f10536f = map3;
                c0740pw.f10531a = id;
                c0778qw.f11227h = c0584lw.f7512e;
                c0778qw.f11229i = c0584lw.f7514f;
                c0778qw.f11231j = c0584lw.f7516g;
                c0778qw.f11233k = c0584lw.f7518h;
                c0778qw.f11235l = c0584lw.f7520i;
                c0778qw.f11237m = c0584lw.f7522j;
                c0778qw.f11239n = c0584lw.f7524k;
                c0778qw.f11241o = c0584lw.f7526l;
                c0778qw.f11243p = c0584lw.f7528m;
                c0778qw.f11244q = c0584lw.f7530n;
                c0778qw.f11245r = c0584lw.f7532o;
                c0778qw.f11246s = c0584lw.f7538s;
                c0778qw.f11247t = c0584lw.f7539t;
                c0778qw.f11248u = c0584lw.f7540u;
                c0778qw.f11249v = c0584lw.f7541v;
                c0778qw.f11250w = c0584lw.f7482E;
                c0778qw.f11251x = c0584lw.f7483F;
                c0778qw.f11252y = c0584lw.f7484G;
                c0778qw.f11253z = c0584lw.f7534p;
                c0778qw.f11187A = c0584lw.f7536q;
                c0778qw.f11188B = c0584lw.f7537r;
                c0778qw.f11189C = c0584lw.f7497T;
                c0778qw.f11190D = c0584lw.f7498U;
                c0778qw.f11191E = c0584lw.f7499V;
                c0778qw.f11223f = c0584lw.f7508c;
                c0778qw.f11219d = c0584lw.f7504a;
                c0778qw.f11221e = c0584lw.f7506b;
                c0778qw.f11215b = ((ViewGroup.MarginLayoutParams) c0584lw).width;
                c0778qw.f11217c = ((ViewGroup.MarginLayoutParams) c0584lw).height;
                c0778qw.f11192F = ((ViewGroup.MarginLayoutParams) c0584lw).leftMargin;
                c0778qw.f11193G = ((ViewGroup.MarginLayoutParams) c0584lw).rightMargin;
                c0778qw.f11194H = ((ViewGroup.MarginLayoutParams) c0584lw).topMargin;
                c0778qw.f11195I = ((ViewGroup.MarginLayoutParams) c0584lw).bottomMargin;
                c0778qw.f11198L = c0584lw.f7481D;
                c0778qw.f11206T = c0584lw.f7486I;
                c0778qw.f11207U = c0584lw.f7485H;
                c0778qw.f11209W = c0584lw.f7488K;
                c0778qw.f11208V = c0584lw.f7487J;
                c0778qw.f11236l0 = c0584lw.f7500W;
                c0778qw.f11238m0 = c0584lw.f7501X;
                c0778qw.f11210X = c0584lw.f7489L;
                c0778qw.f11211Y = c0584lw.f7490M;
                c0778qw.f11212Z = c0584lw.f7493P;
                c0778qw.f11214a0 = c0584lw.f7494Q;
                c0778qw.f11216b0 = c0584lw.f7491N;
                c0778qw.f11218c0 = c0584lw.f7492O;
                c0778qw.f11220d0 = c0584lw.f7495R;
                c0778qw.f11222e0 = c0584lw.f7496S;
                c0778qw.f11234k0 = c0584lw.f7502Y;
                c0778qw.f11200N = c0584lw.f7543x;
                c0778qw.f11202P = c0584lw.f7545z;
                c0778qw.f11199M = c0584lw.f7542w;
                c0778qw.f11201O = c0584lw.f7544y;
                c0778qw.f11204R = c0584lw.f7478A;
                c0778qw.f11203Q = c0584lw.f7479B;
                c0778qw.f11205S = c0584lw.f7480C;
                c0778qw.f11242o0 = c0584lw.f7503Z;
                c0778qw.f11196J = c0584lw.getMarginEnd();
                c0778qw.f11197K = c0584lw.getMarginStart();
                c0852sw.f12128a = childAt.getVisibility();
                c0852sw.f12130c = childAt.getAlpha();
                c0890tw.f12541a = childAt.getRotation();
                c0890tw.f12542b = childAt.getRotationX();
                c0890tw.f12543c = childAt.getRotationY();
                c0890tw.f12544d = childAt.getScaleX();
                c0890tw.f12545e = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    c0890tw.f12546f = pivotX;
                    c0890tw.f12547g = pivotY;
                }
                c0890tw.f12549i = childAt.getTranslationX();
                c0890tw.f12550j = childAt.getTranslationY();
                c0890tw.f12551k = childAt.getTranslationZ();
                if (c0890tw.f12552l) {
                    c0890tw.f12553m = childAt.getElevation();
                }
                if (childAt instanceof C0348fg) {
                    C0348fg c0348fg = (C0348fg) childAt;
                    c0778qw.f11240n0 = c0348fg.getAllowsGoneWidget();
                    c0778qw.f11230i0 = c0348fg.getReferencedIds();
                    c0778qw.f11224f0 = c0348fg.getType();
                    c0778qw.f11226g0 = c0348fg.getMargin();
                }
            }
            i5 = i3 + 1;
            c0927uw = this;
            constraintLayout2 = constraintLayout;
            childCount = i2;
            map2 = map;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m7824d(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    C0740pw c0740pwM7819c = m7819c(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        c0740pwM7819c.f10534d.f11213a = true;
                    }
                    this.f13020c.put(Integer.valueOf(c0740pwM7819c.f10531a), c0740pwM7819c);
                }
            }
        } catch (IOException e) {
            Log.e("ConstraintSet", "Error parsing resource: " + i, e);
        } catch (XmlPullParserException e2) {
            Log.e("ConstraintSet", "Error parsing resource: " + i, e2);
        }
    }
}
