package org.reactome.verifier;

import java.io.IOException;
import org.reactome.release.verifier.DefaultVerifier;
import org.reactome.release.verifier.Verifier;

/**
 * @author Joel Weiser (joel.weiser@oicr.on.ca)
 * Created 1/27/2025
 */
public class SBMLExportVerifier {

    public static void main(String[] args) throws IOException {
        Verifier verifier = new DefaultVerifier("sbml_exporter");
        verifier.parseCommandLineArgs(args);
        verifier.run();
    }
}
