package in.iaf.util.imageValidation;


import java.io.File;

/**
 * Interface to define detection methods.
 *
 */
public interface IdocumentDetector {
	
	boolean isSafe(File f);

}
