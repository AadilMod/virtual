package p000;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class q12 {

    /* JADX INFO: renamed from: a */
    public static final LinkedHashMap f10631a;

    static {
        wv1[] wv1VarArr = {new wv1(og0.UNKNOWN_ERR, new C0405h(26)), new wv1(og0.ABORT_ERR, new C0405h(0)), new wv1(og0.ATTESTATION_NOT_PRIVATE_ERR, new C0405h(16)), new wv1(og0.CONSTRAINT_ERR, new C0405h(1)), new wv1(og0.DATA_ERR, new C0405h(3)), new wv1(og0.INVALID_STATE_ERR, new C0405h(10)), new wv1(og0.ENCODING_ERR, new C0405h(4)), new wv1(og0.NETWORK_ERR, new C0405h(12)), new wv1(og0.NOT_ALLOWED_ERR, new C0405h(14)), new wv1(og0.NOT_SUPPORTED_ERR, new C0405h(17)), new wv1(og0.SECURITY_ERR, new C0405h(22)), new wv1(og0.TIMEOUT_ERR, new C0405h(24))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(ui1.m7721R(12));
        ui1.m7723T(linkedHashMap, wv1VarArr);
        f10631a = linkedHashMap;
    }
}
