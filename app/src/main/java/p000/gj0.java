package p000;

import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.TimeZone;
import java.util.logging.Logger;
import javax.crypto.Cipher;

/* JADX INFO: loaded from: classes.dex */
public final class gj0 extends ThreadLocal {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4545a;

    public /* synthetic */ gj0(int i) {
        this.f4545a = i;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0045  */
    /* JADX WARN: Code duplicated, block: B:68:0x0040 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        SecureRandom secureRandom;
        Cipher cipher = null;
        Provider provider = null;
        cipher = null;
        cipher = null;
        switch (this.f4545a) {
            case 0:
                return new Random();
            case 1:
                CharsetDecoder charsetDecoderNewDecoder = Charset.forName("UTF8").newDecoder();
                CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
                charsetDecoderNewDecoder.onMalformedInput(codingErrorAction);
                charsetDecoderNewDecoder.onUnmappableCharacter(codingErrorAction);
                return charsetDecoderNewDecoder;
            case 2:
                CharsetEncoder charsetEncoderNewEncoder = Charset.forName("UTF8").newEncoder();
                CodingErrorAction codingErrorAction2 = CodingErrorAction.REPORT;
                charsetEncoderNewEncoder.onMalformedInput(codingErrorAction2);
                charsetEncoderNewEncoder.onUnmappableCharacter(codingErrorAction2);
                return charsetEncoderNewEncoder;
            case 3:
                return Boolean.FALSE;
            case 4:
                try {
                    ja2 ja2Var = ja2.f6091n;
                    List list = Collections.EMPTY_LIST;
                    return (Cipher) ja2Var.m4424E("AES/CTR/NoPadding");
                } catch (GeneralSecurityException e) {
                    throw new IllegalStateException(e);
                }
            case 5:
                try {
                    ja2 ja2Var2 = ja2.f6091n;
                    List list2 = Collections.EMPTY_LIST;
                    return (Cipher) ja2Var2.m4424E("AES/CTR/NOPADDING");
                } catch (GeneralSecurityException e2) {
                    throw new IllegalStateException(e2);
                }
            case 6:
                try {
                    ja2 ja2Var3 = ja2.f6091n;
                    List list3 = Collections.EMPTY_LIST;
                    return (Cipher) ja2Var3.m4424E("AES/CTR/NoPadding");
                } catch (GeneralSecurityException e3) {
                    throw new IllegalStateException(e3);
                }
            case 7:
                Logger logger = se3.f11935a;
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.ENGLISH);
                GregorianCalendar gregorianCalendar = new GregorianCalendar(TimeZone.getTimeZone("UTC"));
                gregorianCalendar.setGregorianChange(new Date(Long.MIN_VALUE));
                simpleDateFormat.setCalendar(gregorianCalendar);
                return simpleDateFormat;
            case 8:
                return 0L;
            case 9:
                try {
                    ja2 ja2Var4 = ja2.f6091n;
                    List list4 = Collections.EMPTY_LIST;
                    return (Cipher) ja2Var4.m4424E("AES/GCM/NoPadding");
                } catch (GeneralSecurityException e4) {
                    throw new IllegalStateException(e4);
                }
            case 10:
                try {
                    ja2 ja2Var5 = ja2.f6091n;
                    List list5 = Collections.EMPTY_LIST;
                    Cipher cipher2 = (Cipher) ja2Var5.m4424E("AES/GCM-SIV/NoPadding");
                    if (xk3.m8609c(cipher2)) {
                        return cipher2;
                    }
                } catch (GeneralSecurityException unused) {
                }
                Provider provider2 = gl3.f4570a;
                if (provider2 != null) {
                    try {
                        Cipher cipher3 = Cipher.getInstance("AES/GCM-SIV/NoPadding", provider2);
                        if (xk3.m8609c(cipher3)) {
                            cipher = cipher3;
                        }
                    } catch (GeneralSecurityException unused2) {
                    }
                }
                return cipher;
            case 11:
                Provider providerM8829H = ye3.m8829H();
                if (providerM8829H == null) {
                    provider = (Provider) Class.forName("org.conscrypt.Conscrypt").getMethod("newProvider", null).invoke(null, null);
                    if (provider != null) {
                        secureRandom = SecureRandom.getInstance("SHA1PRNG", provider);
                    } else {
                        secureRandom = new SecureRandom();
                    }
                    break;
                } else {
                    try {
                        secureRandom = SecureRandom.getInstance("SHA1PRNG", providerM8829H);
                    } catch (GeneralSecurityException unused3) {
                        try {
                            provider = (Provider) Class.forName("org.conscrypt.Conscrypt").getMethod("newProvider", null).invoke(null, null);
                        } catch (Throwable unused4) {
                        }
                        if (provider != null) {
                            try {
                                secureRandom = SecureRandom.getInstance("SHA1PRNG", provider);
                            } catch (GeneralSecurityException unused5) {
                                secureRandom = new SecureRandom();
                            }
                        } else {
                            secureRandom = new SecureRandom();
                        }
                    }
                    break;
                }
                secureRandom.nextLong();
                return secureRandom;
            default:
                try {
                    ja2 ja2Var6 = ja2.f6091n;
                    List list6 = Collections.EMPTY_LIST;
                    return (Cipher) ja2Var6.m4424E("AES/ECB/NoPadding");
                } catch (GeneralSecurityException e5) {
                    throw new IllegalStateException(e5);
                }
        }
    }
}
