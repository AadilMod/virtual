package p000;

/* JADX INFO: loaded from: classes.dex */
public final class wm0 {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || wm0.class != obj.getClass()) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return -240479208;
    }

    public final String toString() {
        return "FirebaseFirestoreSettings{host=firestore.googleapis.com, sslEnabled=true, persistenceEnabled=true, cacheSizeBytes=104857600, grpcFlowControlWindow=262144, cacheSettings=null}";
    }
}
