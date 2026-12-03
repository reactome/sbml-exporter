package org.reactome.server.tools.sbml.converter;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import org.junit.jupiter.api.Test;
import org.sbml.jsbml.CVTerm;
import org.sbml.jsbml.Species;

/**
 * Identifiers are written as identifiers.org URLs (spec 001, FR-005), as the
 * reference and today's files have them. It was a static flag, off unless the
 * relational converter turned it on, so the graph-only converter wrote the
 * databases' own URLs.
 */
class HelperIdentifierUrlTest {

    private static final String CHEBI = "http://www.ebi.ac.uk/chebi/searchId.do?chebiId=CHEBI:";

    @Test
    void mappedUrlsBecomeIdentifiersOrg() {
        assertEquals("https://identifiers.org/CHEBI:15377", written(CHEBI + "15377"));
    }

    @Test
    void unmappedUrlsAreKept() {
        assertEquals("https://example.org/unmapped/1", written("https://example.org/unmapped/1"));
    }

    @Test
    void convertersInParallelAllWriteIdentifiersOrg() throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(8);
        try {
            List<Callable<String>> calls = new ArrayList<>();
            for (int i = 0; i < 200; i++) {
                String id = String.valueOf(i);
                calls.add(() -> written(CHEBI + id));
            }
            List<Future<String>> results = pool.invokeAll(calls);
            for (int i = 0; i < results.size(); i++) {
                assertEquals(
                        "https://identifiers.org/CHEBI:" + i, results.get(i).get());
            }
        } finally {
            pool.shutdown();
        }
    }

    @Test
    void aMissingUrlIsPassedOverNotThrownOn() {
        // a literature reference with no PubMed id has no URL (review of 20 Nov)
        Species species = new Species("s", 3, 1);
        Helper.addCVTerm(species, CVTerm.Qualifier.BQB_IS_DESCRIBED_BY, null, CHEBI + "15377", null);
        assertEquals(1, species.getCVTermCount());
        assertEquals(1, species.getCVTerm(0).getResourceCount());
        assertEquals("https://identifiers.org/CHEBI:15377", species.getCVTerm(0).getResourceURI(0));
    }

    @Test
    void onlyMissingUrlsMakeNoTerm() {
        Species species = new Species("s", 3, 1);
        Helper.addCVTerm(species, CVTerm.Qualifier.BQB_IS_DESCRIBED_BY, (String) null);
        assertEquals(0, species.getCVTermCount());
    }

    private static String written(String url) {
        Species species = new Species("s", 3, 1);
        Helper.addCVTerm(species, CVTerm.Qualifier.BQB_IS, url);
        return species.getCVTerm(0).getResourceURI(0);
    }
}
