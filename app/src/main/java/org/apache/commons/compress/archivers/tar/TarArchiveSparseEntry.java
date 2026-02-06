package org.apache.commons.compress.archivers.tar;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class TarArchiveSparseEntry implements TarConstants {
    private final boolean isExtended;
    private List<TarArchiveStructSparse> sparseHeaders = new ArrayList();

    public TarArchiveSparseEntry(byte[] bArr) throws IOException {
        for (int i = 0; i < 21; i++) {
            TarArchiveStructSparse sparse = TarUtils.parseSparse(bArr, (i * 24) + 0);
            if (sparse.getOffset() > 0 || sparse.getNumbytes() > 0) {
                this.sparseHeaders.add(sparse);
            }
        }
        this.isExtended = TarUtils.parseBoolean(bArr, 504);
    }

    public List<TarArchiveStructSparse> getSparseHeaders() {
        return this.sparseHeaders;
    }

    public boolean isExtended() {
        return this.isExtended;
    }
}
