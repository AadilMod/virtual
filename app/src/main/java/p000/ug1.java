package p000;

import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import com.aadil.virtual.helper.NativeBridge;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.io.ByteArrayOutputStream;
import java.io.Serializable;
import java.math.RoundingMode;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.PriorityQueue;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes.dex */
public class ug1 implements w82, InterfaceC0822s2, sm3 {

    /* JADX INFO: renamed from: d */
    public static final ib0 f12782d = new ib0(6);

    /* JADX INFO: renamed from: e */
    public static final byte[][] f12783e = {new byte[]{0, 0}, new byte[]{-128, 0}, new byte[]{-64, 0}, new byte[]{-32, 0}, new byte[]{-16, 0}, new byte[]{-8, 0}, new byte[]{-4, 0}, new byte[]{-2, 0}, new byte[]{-1, 0}, new byte[]{-1, -128}, new byte[]{-1, -64}};

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12784a;

    /* JADX INFO: renamed from: b */
    public int f12785b;

    /* JADX INFO: renamed from: c */
    public Object f12786c;

    public ug1(int i, byte b) {
        this.f12784a = i;
        switch (i) {
            case 8:
                this.f12785b = 1;
                this.f12786c = Collections.singletonList(null);
                break;
            default:
                this.f12786c = Bitmap.CompressFormat.JPEG;
                this.f12785b = 100;
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.sm3
    /* JADX INFO: renamed from: a */
    public byte[] mo2400a(int i, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArrM6256x;
        byte[] bArrMo1149b;
        switch (this.f12784a) {
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                int length = bArr2.length;
                if (length < i) {
                    xv2.m8669l("ciphertext too short");
                    return null;
                }
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr2, i, length);
                ki3 ki3Var = (ki3) this.f12786c;
                byte[] bArrCopyOf = Arrays.copyOf(bArr, ki3Var.f6797a);
                int i2 = ki3Var.f6797a;
                byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, i2, ki3Var.f6798b + i2);
                ya3 ya3Var = new ya3(5);
                ya3Var.f14817c = ki3Var;
                ya3Var.f14816b = new z42(sa3.m7230a(bArrCopyOf));
                ya3Var.f14818d = new z42(sa3.m7230a(bArrCopyOfRange2));
                return oa3.m5830c(ya3Var.m8784g()).mo2779a(bArrCopyOfRange, r43.f11365f);
            default:
                int length2 = bArr2.length;
                if (length2 < i) {
                    xv2.m8669l("ciphertext too short");
                    return null;
                }
                byte[] bArrCopyOfRange3 = Arrays.copyOfRange(bArr2, i, length2);
                ml3 ml3Var = (ml3) this.f12786c;
                za3 za3Var = new za3(10, 0 == true ? 1 : 0);
                za3Var.f15362b = ml3Var;
                za3Var.f15363c = new z42(sa3.m7230a(bArr));
                jl3 jl3VarM9105i = za3Var.m9105i();
                ja3 ja3Var = new ja3(((sa3) jl3VarM9105i.f6253j.f15249a).m7231b(), jl3VarM9105i.f6254k);
                byte[][] bArr3 = {r43.f11365f};
                byte[] bArr4 = ja3Var.f6103c;
                int length3 = bArr4.length;
                int length4 = bArrCopyOfRange3.length;
                int i3 = length3 + 16;
                if (length4 < i3) {
                    xv2.m8669l("Ciphertext too short.");
                    return null;
                }
                if (!jp3.m4563b(bArr4, bArrCopyOfRange3)) {
                    xv2.m8669l("Decryption failed (OutputPrefix mismatch).");
                    return null;
                }
                Cipher cipher = (Cipher) ja3.f6100f.get();
                byte[] bArrCopyOfRange4 = Arrays.copyOfRange(bArrCopyOfRange3, length3, i3);
                byte[] bArr5 = (byte[]) bArrCopyOfRange4.clone();
                bArr5[8] = (byte) (bArr5[8] & 127);
                bArr5[12] = (byte) (bArr5[12] & 127);
                cipher.init(2, new SecretKeySpec(ja3Var.f6102b, "AES"), new IvParameterSpec(bArr5));
                int i4 = length4 - i3;
                byte[] bArrDoFinal = cipher.doFinal(bArrCopyOfRange3, i3, i4);
                if (i4 == 0 && bArrDoFinal == null && "The Android Project".equals(System.getProperty("java.vendor"))) {
                    bArrDoFinal = new byte[0];
                }
                byte[][] bArr6 = (byte[][]) Arrays.copyOf(bArr3, 2);
                bArr6[1] = bArrDoFinal;
                int length5 = bArr6.length;
                eq3 eq3Var = ja3Var.f6101a;
                if (length5 == 0) {
                    bArrMo1149b = eq3Var.mo1149b(ja3.f6099e, 16);
                } else {
                    byte[] bArrMo1149b2 = eq3Var.mo1149b(ja3.f6098d, 16);
                    int i5 = 0;
                    while (true) {
                        int length6 = bArr6.length - 1;
                        if (i5 < length6) {
                            byte[] bArr7 = bArr6[i5];
                            if (bArr7 == null) {
                                bArr7 = new byte[0];
                            }
                            bArrMo1149b2 = AbstractC0694on.m6256x(do0.m2298L(bArrMo1149b2), eq3Var.mo1149b(bArr7, 16));
                            i5++;
                        } else {
                            byte[] bArr8 = bArr6[length6];
                            int length7 = bArr8.length;
                            if (length7 >= 16) {
                                int length8 = bArrMo1149b2.length;
                                if (length7 < length8) {
                                    pt1.m6581o("xorEnd requires a.length >= b.length");
                                    return null;
                                }
                                bArrM6256x = Arrays.copyOf(bArr8, length7);
                                for (int i6 = 0; i6 < bArrMo1149b2.length; i6++) {
                                    int i7 = (length7 - length8) + i6;
                                    bArrM6256x[i7] = (byte) (bArrM6256x[i7] ^ bArrMo1149b2[i6]);
                                }
                            } else {
                                int length9 = bArr8.length;
                                if (length9 >= 16) {
                                    pt1.m6581o("x must be smaller than a block.");
                                    return null;
                                }
                                byte[] bArrCopyOf2 = Arrays.copyOf(bArr8, 16);
                                bArrCopyOf2[length9] = -128;
                                bArrM6256x = AbstractC0694on.m6256x(bArrCopyOf2, do0.m2298L(bArrMo1149b2));
                            }
                            bArrMo1149b = eq3Var.mo1149b(bArrM6256x, 16);
                        }
                    }
                }
                if (MessageDigest.isEqual(bArrCopyOfRange4, bArrMo1149b)) {
                    return bArrDoFinal;
                }
                throw new AEADBadTagException("Integrity check failed.");
        }
    }

    /* JADX INFO: renamed from: b */
    public void m7692b(Long l) {
        PriorityQueue priorityQueue = (PriorityQueue) this.f12786c;
        if (priorityQueue.size() < this.f12785b) {
            priorityQueue.add(l);
            return;
        }
        if (l.longValue() < ((Long) priorityQueue.peek()).longValue()) {
            priorityQueue.poll();
            priorityQueue.add(l);
        }
    }

    /* JADX INFO: renamed from: c */
    public int m7693c(int i) {
        CharSequence charSequence = (CharSequence) this.f12786c;
        return xk1.m8586d((i <= 0 || i > charSequence.length()) ? -1 : Character.codePointBefore(charSequence, i), i < charSequence.length() ? Character.codePointAt(charSequence, i) : -1);
    }

    /* JADX INFO: renamed from: d */
    public DialogInterfaceC0787r4 mo232d() {
        C0630n4 c0630n4 = (C0630n4) this.f12786c;
        DialogInterfaceC0787r4 dialogInterfaceC0787r4 = new DialogInterfaceC0787r4(c0630n4.f8188a, this.f12785b);
        View view = c0630n4.f8192e;
        C0749q4 c0749q4 = dialogInterfaceC0787r4.f11357m;
        if (view != null) {
            c0749q4.f10678p = view;
        } else {
            CharSequence charSequence = c0630n4.f8191d;
            if (charSequence != null) {
                c0749q4.f10666d = charSequence;
                TextView textView = c0749q4.f10676n;
                if (textView != null) {
                    textView.setText(charSequence);
                }
                c0749q4.f10665c.setTitle(charSequence);
            }
            Drawable drawable = c0630n4.f8190c;
            if (drawable != null) {
                c0749q4.f10674l = drawable;
                ImageView imageView = c0749q4.f10675m;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    c0749q4.f10675m.setImageDrawable(drawable);
                }
            }
        }
        if (c0630n4.f8195h != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) c0630n4.f8189b.inflate(c0749q4.f10682t, (ViewGroup) null);
            int i = c0630n4.f8198k ? c0749q4.f10683u : c0749q4.f10684v;
            ListAdapter c0712p4 = c0630n4.f8195h;
            if (c0712p4 == null) {
                c0712p4 = new C0712p4(c0630n4.f8188a, i, R.id.text1, null);
            }
            c0749q4.f10679q = c0712p4;
            c0749q4.f10680r = c0630n4.f8199l;
            if (c0630n4.f8196i != null) {
                alertController$RecycleListView.setOnItemClickListener(new C0593m4(c0630n4, c0749q4));
            }
            if (c0630n4.f8198k) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            c0749q4.f10667e = alertController$RecycleListView;
        }
        View view2 = c0630n4.f8197j;
        if (view2 != null) {
            c0749q4.f10668f = view2;
            c0749q4.f10669g = false;
        }
        dialogInterfaceC0787r4.setCancelable(c0630n4.f8193f);
        if (c0630n4.f8193f) {
            dialogInterfaceC0787r4.setCanceledOnTouchOutside(true);
        }
        dialogInterfaceC0787r4.setOnCancelListener(null);
        dialogInterfaceC0787r4.setOnDismissListener(null);
        fl1 fl1Var = c0630n4.f8194g;
        if (fl1Var != null) {
            dialogInterfaceC0787r4.setOnKeyListener(fl1Var);
        }
        return dialogInterfaceC0787r4;
    }

    /* JADX INFO: renamed from: e */
    public void m7694e(int i) {
        int i2 = i + this.f12785b;
        byte[] bArr = (byte[]) this.f12786c;
        if (i2 <= bArr.length) {
            return;
        }
        int length = bArr.length * 2;
        if (length >= i2) {
            i2 = length;
        }
        this.f12786c = Arrays.copyOf(bArr, i2);
    }

    @Override // p000.InterfaceC0822s2
    /* JADX INFO: renamed from: f */
    public boolean mo819f(View view) {
        ((BottomSheetBehavior) this.f12786c).m1551K(this.f12785b);
        return true;
    }

    /* JADX INFO: renamed from: g */
    public String m7695g(int i) {
        return ((String) this.f12786c).substring(i, this.f12785b);
    }

    /* JADX INFO: renamed from: h */
    public void m7696h(int i, C0344fc c0344fc) {
        while (true) {
            int i2 = i >> 1;
            if (i2 == 0) {
                break;
            }
            C0344fc c0344fc2 = ((C0344fc[]) this.f12786c)[i2];
            c0344fc2.getClass();
            if (mb1.m5300d(0L, c0344fc.f3879g - c0344fc2.f3879g) <= 0) {
                break;
            }
            c0344fc2.f3878f = i;
            ((C0344fc[]) this.f12786c)[i] = c0344fc2;
            i = i2;
        }
        ((C0344fc[]) this.f12786c)[i] = c0344fc;
        c0344fc.f3878f = i;
    }

    /* JADX INFO: renamed from: i */
    public boolean m7697i(char c) {
        return ((String) this.f12786c).charAt(this.f12785b) == c;
    }

    /* JADX INFO: renamed from: j */
    public boolean m7698j(String str) {
        return m7704q().startsWith(str);
    }

    /* JADX INFO: renamed from: k */
    public boolean m7699k() {
        return this.f12785b < ((String) this.f12786c).length();
    }

    /* JADX INFO: renamed from: l */
    public void m7700l(String str, int i, String str2) {
        int iM5079t;
        HashSet hashSet = (HashSet) this.f12786c;
        if (li2.m5079t(i) >= li2.m5079t(this.f12785b)) {
            if ((hashSet != null && li2.m5079t(i) <= 0 && !hashSet.contains(str)) || (iM5079t = li2.m5079t(i)) == 0 || iM5079t == 1) {
                return;
            }
            if (iM5079t == 2) {
                Log.w(str, str2);
            } else if (iM5079t == 3) {
                Log.e(str, str2);
            } else {
                pt1.m6575i("Should not reach here!");
            }
        }
    }

    @Override // p000.w82
    /* JADX INFO: renamed from: m */
    public j82 mo3393m(j82 j82Var, xu1 xu1Var) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ((Bitmap) j82Var.get()).compress((Bitmap.CompressFormat) this.f12786c, this.f12785b, byteArrayOutputStream);
        j82Var.mo3710e();
        return new C0937v5(byteArrayOutputStream.toByteArray());
    }

    /* JADX INFO: renamed from: n */
    public int m7701n() {
        return ((String) this.f12786c).codePointAt(this.f12785b);
    }

    /* JADX INFO: renamed from: o */
    public int m7702o() {
        int iCodePointAt = ((String) this.f12786c).codePointAt(this.f12785b);
        this.f12785b = Character.charCount(iCodePointAt) + this.f12785b;
        return iCodePointAt;
    }

    /* JADX INFO: renamed from: p */
    public void m7703p(C0344fc c0344fc) {
        C0344fc c0344fc2;
        int i = c0344fc.f3878f;
        if (i == -1) {
            pt1.m6581o("Failed requirement.");
            return;
        }
        int i2 = this.f12785b;
        C0344fc c0344fc3 = ((C0344fc[]) this.f12786c)[i2];
        c0344fc3.getClass();
        c0344fc.f3878f = -1;
        ((C0344fc[]) this.f12786c)[i2] = null;
        this.f12785b = i2 - 1;
        if (c0344fc == c0344fc3) {
            return;
        }
        int iM5300d = mb1.m5300d(0L, c0344fc3.f3879g - c0344fc.f3879g);
        if (iM5300d == 0) {
            ((C0344fc[]) this.f12786c)[i] = c0344fc3;
            c0344fc3.f3878f = i;
            return;
        }
        if (iM5300d >= 0) {
            m7696h(i, c0344fc3);
            return;
        }
        while (true) {
            int i3 = i << 1;
            int i4 = i3 + 1;
            int i5 = this.f12785b;
            if (i4 > i5) {
                if (i3 > i5) {
                    break;
                }
                c0344fc2 = ((C0344fc[]) this.f12786c)[i3];
                c0344fc2.getClass();
            } else {
                c0344fc2 = ((C0344fc[]) this.f12786c)[i3];
                c0344fc2.getClass();
                C0344fc c0344fc4 = ((C0344fc[]) this.f12786c)[i4];
                c0344fc4.getClass();
                if (mb1.m5300d(0L, c0344fc4.f3879g - c0344fc2.f3879g) >= 0) {
                    c0344fc2 = c0344fc4;
                }
            }
            if (mb1.m5300d(0L, c0344fc2.f3879g - c0344fc3.f3879g) <= 0) {
                break;
            }
            int i6 = c0344fc2.f3878f;
            c0344fc2.f3878f = i;
            ((C0344fc[]) this.f12786c)[i] = c0344fc2;
            i = i6;
        }
        ((C0344fc[]) this.f12786c)[i] = c0344fc3;
        c0344fc3.f3878f = i;
    }

    /* JADX INFO: renamed from: q */
    public String m7704q() {
        return ((String) this.f12786c).substring(this.f12785b);
    }

    /* JADX INFO: renamed from: r */
    public void m7705r(int i) {
        this.f12785b += i;
    }

    /* JADX INFO: renamed from: s */
    public int m7706s(int i) {
        if (i >= this.f12785b) {
            return -8;
        }
        int iCodePointAt = Character.codePointAt((CharSequence) this.f12786c, i);
        return Character.charCount(iCodePointAt) | (iCodePointAt << 3);
    }

    /* JADX INFO: renamed from: t */
    public void m7707t(byte b) {
        if (b == 0) {
            m7709v((byte) 0);
            m7709v((byte) -1);
        } else if (b != -1) {
            m7709v(b);
        } else {
            m7709v((byte) -1);
            m7709v((byte) 0);
        }
    }

    public String toString() {
        switch (this.f12784a) {
            case 7:
                return "ExistenceFilter{count=" + this.f12785b + ", unchangedNames=" + ((C0838si) this.f12786c) + '}';
            case 11:
                return m7704q();
            default:
                return super.toString();
        }
    }

    /* JADX INFO: renamed from: u */
    public void m7708u(byte b) {
        if (b == 0) {
            m7710w((byte) 0);
            m7710w((byte) -1);
        } else if (b != -1) {
            m7710w(b);
        } else {
            m7710w((byte) -1);
            m7710w((byte) 0);
        }
    }

    /* JADX INFO: renamed from: v */
    public void m7709v(byte b) {
        m7694e(1);
        byte[] bArr = (byte[]) this.f12786c;
        int i = this.f12785b;
        this.f12785b = i + 1;
        bArr[i] = b;
    }

    /* JADX INFO: renamed from: w */
    public void m7710w(byte b) {
        m7694e(1);
        byte[] bArr = (byte[]) this.f12786c;
        int i = this.f12785b;
        this.f12785b = i + 1;
        bArr[i] = (byte) (~b);
    }

    /* JADX INFO: renamed from: x */
    public void m7711x(long j) {
        int i;
        long j2 = j < 0 ? ~j : j;
        byte[][] bArr = f12783e;
        if (j2 < 64) {
            m7694e(1);
            byte[] bArr2 = (byte[]) this.f12786c;
            int i2 = this.f12785b;
            this.f12785b = i2 + 1;
            bArr2[i2] = (byte) (((long) bArr[1][0]) ^ j);
            return;
        }
        if (j2 < 0) {
            j2 = ~j2;
        }
        int iNumberOfLeadingZeros = 65 - Long.numberOfLeadingZeros(j2);
        RoundingMode roundingMode = RoundingMode.UP;
        int iM2311n = do0.m2311n(iNumberOfLeadingZeros, 7);
        m7694e(iM2311n);
        if (iM2311n < 2) {
            throw new AssertionError(String.format("Invalid length (%d) returned by signedNumLength", Integer.valueOf(iM2311n)));
        }
        byte b = j < 0 ? (byte) -1 : (byte) 0;
        int i3 = this.f12785b;
        if (iM2311n == 10) {
            i = i3 + 2;
            byte[] bArr3 = (byte[]) this.f12786c;
            bArr3[i3] = b;
            bArr3[i3 + 1] = b;
        } else if (iM2311n == 9) {
            i = i3 + 1;
            ((byte[]) this.f12786c)[i3] = b;
        } else {
            i = i3;
        }
        int i4 = (iM2311n - 1) + i3;
        while (true) {
            byte[] bArr4 = (byte[]) this.f12786c;
            if (i4 < i) {
                int i5 = this.f12785b;
                byte b2 = bArr4[i5];
                byte[] bArr5 = bArr[iM2311n];
                bArr4[i5] = (byte) (b2 ^ bArr5[0]);
                int i6 = i5 + 1;
                bArr4[i6] = (byte) (bArr5[1] ^ bArr4[i6]);
                this.f12785b = i5 + iM2311n;
                return;
            }
            bArr4[i4] = (byte) (255 & j);
            j >>= 8;
            i4--;
        }
    }

    @Override // p000.sm3
    public int zza() {
        switch (this.f12784a) {
            case NativeBridge.STR_DF_PROJECT /* 14 */:
                break;
        }
        return this.f12785b;
    }

    public /* synthetic */ ug1(int i, Serializable serializable) {
        this.f12784a = i;
        this.f12785b = 0;
        this.f12786c = serializable;
    }

    public /* synthetic */ ug1(int i, Object obj, int i2) {
        this.f12784a = i2;
        this.f12786c = obj;
        this.f12785b = i;
    }

    public ug1(C0926uv c0926uv, int i) {
        this.f12784a = 13;
        do0.m2306i(c0926uv);
        this.f12786c = c0926uv;
        this.f12785b = i;
    }

    public ug1(ki3 ki3Var) {
        this.f12784a = 14;
        this.f12786c = ki3Var;
        this.f12785b = ki3Var.f6797a + ki3Var.f6798b;
    }

    public ug1(ml3 ml3Var) {
        this.f12784a = 15;
        this.f12786c = ml3Var;
        this.f12785b = ml3Var.f7903a;
    }

    public /* synthetic */ ug1(char c, int i) {
        this.f12784a = i;
    }

    public ug1(int i, C0838si c0838si) {
        this.f12784a = 7;
        this.f12785b = i;
        this.f12786c = c0838si;
    }

    public ug1(int i, int i2) {
        this.f12784a = i2;
        switch (i2) {
            case 3:
                this.f12786c = null;
                this.f12785b = i;
                break;
            default:
                this.f12785b = i;
                this.f12786c = new PriorityQueue(i, f12782d);
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ug1(Context context) {
        this(context, DialogInterfaceC0787r4.m6892g(context, 0));
        this.f12784a = 2;
    }

    public ug1(Context context, int i) {
        this.f12784a = 2;
        this.f12786c = new C0630n4(new ContextThemeWrapper(context, DialogInterfaceC0787r4.m6892g(context, i)));
        this.f12785b = i;
    }
}
