package p000;

import android.graphics.ImageDecoder;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class x51 implements m82 {

    /* JADX INFO: renamed from: a */
    public final C0460ii f14248a = new C0460ii(0);

    /* JADX INFO: renamed from: b */
    public final ArrayList f14249b;

    /* JADX INFO: renamed from: c */
    public final boolean f14250c;

    /* JADX INFO: renamed from: d */
    public final cw1 f14251d;

    /* JADX INFO: renamed from: e */
    public final boolean f14252e;

    public x51(ArrayList arrayList, boolean z, cw1 cw1Var, boolean z2) {
        this.f14249b = arrayList;
        this.f14250c = z;
        this.f14251d = cw1Var;
        this.f14252e = z2;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0074 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x0076  */
    /* JADX WARN: Code duplicated, block: B:41:0x007f A[LOOP:3: B:40:0x007d->B:41:0x007f, LOOP_END] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p000.m82
    /* JADX INFO: renamed from: a */
    public final j82 mo3083a(Object obj, int i, int i2, xu1 xu1Var) throws Throwable {
        ByteBuffer byteBufferM5637b;
        cw1 cw1Var;
        byte[] bArr;
        boolean z;
        int size;
        int i3;
        InputStream inputStream = (InputStream) obj;
        boolean z2 = this.f14252e;
        boolean z3 = this.f14250c;
        if (!z2 || (cw1Var = this.f14251d) == null) {
            byteBufferM5637b = AbstractC0646nk.m5637b(inputStream, z3);
        } else {
            AtomicReference atomicReference = AbstractC0646nk.f8511a;
            ArrayList arrayList = new ArrayList();
            int i4 = 0;
            int i5 = 0;
            do {
                bArr = null;
                try {
                    byte[] bArr2 = (byte[]) cw1Var.m2040g(16384, byte[].class);
                    i3 = 0;
                    while (i3 < 16384) {
                        try {
                            int i6 = inputStream.read(bArr2, i3, 16384 - i3);
                            if (i6 == -1) {
                                break;
                            }
                            i3 += i6;
                        } catch (Throwable th) {
                            th = th;
                            z = false;
                            bArr = bArr2;
                            if (!z) {
                                if (bArr != null) {
                                    cw1Var.m2053y(bArr);
                                }
                                size = arrayList.size();
                                while (i4 < size) {
                                    Object obj2 = arrayList.get(i4);
                                    i4++;
                                    cw1Var.m2053y((byte[]) obj2);
                                }
                            }
                            throw th;
                        }
                    }
                    if (i3 == 0) {
                        cw1Var.m2053y(bArr2);
                        break;
                    }
                    arrayList.add(bArr2);
                    i5 += i3;
                } catch (Throwable th2) {
                    th = th2;
                    z = false;
                }
            } while (i3 >= 16384);
            ByteBuffer byteBufferAllocate = z3 ? ByteBuffer.allocate(i5) : ByteBuffer.allocateDirect(i5);
            int size2 = arrayList.size();
            int i7 = 0;
            while (i7 < size2) {
                Object obj3 = arrayList.get(i7);
                i7++;
                byte[] bArr3 = (byte[]) obj3;
                int iMin = Math.min(i5, 16384);
                byteBufferAllocate.put(bArr3, 0, iMin);
                i5 -= iMin;
                cw1Var.m2053y(bArr3);
            }
            arrayList.clear();
            try {
                byteBufferM5637b = AbstractC0646nk.m5638c(byteBufferAllocate);
            } catch (Throwable th3) {
                th = th3;
                z = true;
                if (!z) {
                    if (bArr != null) {
                        cw1Var.m2053y(bArr);
                    }
                    size = arrayList.size();
                    while (i4 < size) {
                        Object obj4 = arrayList.get(i4);
                        i4++;
                        cw1Var.m2053y((byte[]) obj4);
                    }
                }
                throw th;
            }
        }
        return this.f14248a.m4106c(ImageDecoder.createSource(byteBufferM5637b), i, i2, xu1Var);
    }

    @Override // p000.m82
    /* JADX INFO: renamed from: b */
    public final boolean mo3084b(Object obj, xu1 xu1Var) {
        InputStream inputStream = (InputStream) obj;
        if (!this.f14252e) {
            return true;
        }
        cw1 cw1Var = this.f14251d;
        return (cw1Var == null || e20.m2568x(this.f14249b, inputStream, cw1Var) == ImageHeaderParser$ImageType.UNKNOWN) ? false : true;
    }
}
